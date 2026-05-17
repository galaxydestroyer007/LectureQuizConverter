package com.example.lecturequizconverter.data

data class LectureQuizResult(
    val content: String,
    val summary: List<String>,
    val keyPoints: List<String>,
    val quiz: List<QuizQuestion>,
    val rawResponse: String
)
