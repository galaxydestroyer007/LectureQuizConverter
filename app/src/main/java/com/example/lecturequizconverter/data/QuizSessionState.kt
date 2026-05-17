package com.example.lecturequizconverter.data

data class QuizSessionState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentQuestionIndex: Int = 0,
    val hasSubmittedCurrentQuestion: Boolean = false,
    val score: Int = 0,
    val completed: Boolean = false
) {
    val currentQuestion: QuizQuestion?
        get() = questions.getOrNull(currentQuestionIndex)
}

