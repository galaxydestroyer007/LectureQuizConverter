package com.example.lecturequizconverter.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.lecturequizconverter.data.LectureQuizRepository
import com.example.lecturequizconverter.network.GeminiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LectureQuizViewModel(
    private val lectureText: String,
    private val apiKey: String,
    private val repository: LectureQuizRepository = LectureQuizRepository(GeminiClient.apiService)
) : ViewModel() {
    private val _uiState = MutableStateFlow<LectureQuizUiState>(LectureQuizUiState.Loading)
    val uiState: StateFlow<LectureQuizUiState> = _uiState.asStateFlow()

    init {
        generate()
    }

    fun generate() {
        if (apiKey.isBlank()) {
            _uiState.value = LectureQuizUiState.Error(
                "Missing Gemini API key. Add geminiApiKey=YOUR_KEY to local.properties and rebuild the app."
            )
            return
        }

        _uiState.value = LectureQuizUiState.Loading
        viewModelScope.launch {
            runCatching {
                repository.generate(lectureText, apiKey)
            }.onSuccess { result ->
                _uiState.value = LectureQuizUiState.Success(result)
            }.onFailure { throwable ->
                _uiState.value = LectureQuizUiState.Error(
                    throwable.message ?: "Something went wrong while generating study material."
                )
            }
        }
    }

    @Suppress("UNCHECKED_CAST")
    class Factory(
        private val lectureText: String,
        private val apiKey: String
    ) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return LectureQuizViewModel(lectureText, apiKey) as T
        }
    }
}
