package com.example.lecturequizconverter.viewmodel

import com.example.lecturequizconverter.data.LectureQuizResult

sealed interface LectureQuizUiState {
    data object Idle : LectureQuizUiState
    data object Loading : LectureQuizUiState
    data class Success(val result: LectureQuizResult) : LectureQuizUiState
    data class Error(val message: String) : LectureQuizUiState
}
