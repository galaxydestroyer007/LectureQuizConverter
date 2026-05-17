package com.example.lecturequizconverter.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lecturequizconverter.data.LectureQuizRepository
import com.example.lecturequizconverter.data.QuizQuestion
import com.example.lecturequizconverter.data.QuizSessionState
import com.example.lecturequizconverter.data.StatsSummary
import com.example.lecturequizconverter.db.NoteEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class LectureQuizViewModel(
    private val apiKey: String,
    private val repository: LectureQuizRepository
) : ViewModel() {
    private val _lectureInput = MutableStateFlow("")
    val lectureInput: StateFlow<String> = _lectureInput.asStateFlow()

    private val _uiState = MutableStateFlow<LectureQuizUiState>(LectureQuizUiState.Idle)
    val uiState: StateFlow<LectureQuizUiState> = _uiState.asStateFlow()

    private val _currentNoteId = MutableStateFlow<Long?>(null)
    val currentNoteId: StateFlow<Long?> = _currentNoteId.asStateFlow()

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    private val _lastQuizScore = MutableStateFlow(0)
    val lastQuizScore: StateFlow<Int> = _lastQuizScore.asStateFlow()

    private val _lastQuizTotal = MutableStateFlow(0)
    val lastQuizTotal: StateFlow<Int> = _lastQuizTotal.asStateFlow()

    val notes: StateFlow<List<NoteEntity>> = repository.notes.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    val stats: StateFlow<StatsSummary> = repository.stats.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = StatsSummary()
    )

    fun updateLectureInput(value: String) {
        _lectureInput.value = value
    }

    fun generate() {
        val lectureText = _lectureInput.value.trim()
        if (lectureText.isEmpty()) {
            _uiState.value = LectureQuizUiState.Error("Lecture content cannot be empty.")
            return
        }
        if (apiKey.isBlank()) {
            _uiState.value = LectureQuizUiState.Error(
                "Missing Gemini API key. Add geminiApiKey=YOUR_KEY to local.properties and rebuild the app."
            )
            return
        }

        _uiState.value = LectureQuizUiState.Loading
        viewModelScope.launch {
            runCatching {
                val result = repository.generate(lectureText, apiKey)
                val noteId = repository.saveGeneratedNote(result)
                noteId to result
            }.onSuccess { (noteId, result) ->
                _currentNoteId.value = noteId
                _uiState.value = LectureQuizUiState.Success(result)
                resetQuizState()
            }.onFailure { throwable ->
                _uiState.value = LectureQuizUiState.Error(
                    throwable.message ?: "Something went wrong while generating study material."
                )
            }
        }
    }

    fun loadSavedNote(noteId: Long) {
        _uiState.value = LectureQuizUiState.Loading
        viewModelScope.launch {
            runCatching {
                repository.getNoteResult(noteId)
            }.onSuccess { result ->
                if (result == null) {
                    _uiState.value = LectureQuizUiState.Error("Saved note could not be found.")
                } else {
                    _currentNoteId.value = noteId
                    _lectureInput.value = result.content
                    _uiState.value = LectureQuizUiState.Success(result)
                    resetQuizState()
                }
            }.onFailure { throwable ->
                _uiState.value = LectureQuizUiState.Error(
                    throwable.message ?: "Unable to open the saved note."
                )
            }
        }
    }

    fun startQuiz(): Boolean {
        val result = (uiState.value as? LectureQuizUiState.Success)?.result ?: return false
        if (result.quiz.isEmpty()) return false

        _quizState.value = QuizSessionState(
            questions = result.quiz.map { it.copy(selectedAnswer = null) }
        )
        _lastQuizScore.value = 0
        _lastQuizTotal.value = result.quiz.size
        return true
    }

    fun selectAnswer(answer: String) {
        val currentState = _quizState.value
        if (currentState.hasSubmittedCurrentQuestion || currentState.questions.isEmpty()) return

        val updatedQuestions = currentState.questions.toMutableList()
        val question = updatedQuestions[currentState.currentQuestionIndex]
        updatedQuestions[currentState.currentQuestionIndex] = question.copy(selectedAnswer = answer)

        _quizState.value = currentState.copy(questions = updatedQuestions)
    }

    fun submitCurrentQuestion() {
        val currentQuestion = _quizState.value.currentQuestion ?: return
        if (currentQuestion.selectedAnswer == null) return

        _quizState.value = _quizState.value.copy(hasSubmittedCurrentQuestion = true)
    }

    fun moveToNextQuestion(): Boolean {
        val currentState = _quizState.value
        if (!currentState.hasSubmittedCurrentQuestion) return false

        val isLastQuestion = currentState.currentQuestionIndex >= currentState.questions.lastIndex
        if (isLastQuestion) {
            completeQuiz(currentState.questions)
            return true
        }

        _quizState.value = currentState.copy(
            currentQuestionIndex = currentState.currentQuestionIndex + 1,
            hasSubmittedCurrentQuestion = false
        )
        return false
    }

    fun retryQuiz() {
        startQuiz()
    }

    fun clearResult() {
        _uiState.value = LectureQuizUiState.Idle
        resetQuizState()
    }

    private fun completeQuiz(questions: List<QuizQuestion>) {
        val score = questions.count { it.selectedAnswer == it.correctAnswer }
        _lastQuizScore.value = score
        _lastQuizTotal.value = questions.size
        _quizState.value = _quizState.value.copy(
            completed = true,
            hasSubmittedCurrentQuestion = true
        )

        val noteId = _currentNoteId.value ?: return
        viewModelScope.launch {
            runCatching {
                repository.saveQuizResult(noteId, score, questions.size)
            }.onFailure { throwable ->
                _uiState.value = LectureQuizUiState.Error(
                    throwable.message ?: "Quiz finished, but the result could not be saved."
                )
            }
        }
    }

    private fun resetQuizState() {
        _quizState.value = QuizSessionState()
        _lastQuizScore.value = 0
        _lastQuizTotal.value = 0
    }

    @Suppress("UNCHECKED_CAST")
    class Factory(
        private val apiKey: String,
        private val repository: LectureQuizRepository
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LectureQuizViewModel(apiKey, repository) as T
        }
    }
}
