package com.example.lecturequizconverter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lecturequizconverter.data.QuizQuestion
import com.example.lecturequizconverter.data.QuizSessionState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    quizState: QuizSessionState,
    onBack: () -> Unit,
    onAnswerSelected: (String) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit
) {
    val currentQuestion = quizState.currentQuestion

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        if (currentQuestion == null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No quiz available.")
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = "Question ${quizState.currentQuestionIndex + 1} of ${quizState.questions.size}",
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = currentQuestion.question,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    currentQuestion.options.forEach { option ->
                        OptionCard(
                            option = option,
                            question = currentQuestion,
                            hasSubmitted = quizState.hasSubmittedCurrentQuestion,
                            onClick = { onAnswerSelected(option) }
                        )
                    }
                }

                if (quizState.hasSubmittedCurrentQuestion) {
                    Text(
                        text = if (currentQuestion.selectedAnswer == currentQuestion.correctAnswer) {
                            "Correct"
                        } else {
                            "Correct answer: ${currentQuestion.correctAnswer}"
                        },
                        color = if (currentQuestion.selectedAnswer == currentQuestion.correctAnswer) {
                            Color(0xFF1E8E3E)
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Button(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = if (quizState.hasSubmittedCurrentQuestion) onNext else onSubmit,
                    enabled = quizState.hasSubmittedCurrentQuestion || currentQuestion.selectedAnswer != null
                ) {
                    Text(
                        if (quizState.hasSubmittedCurrentQuestion && quizState.currentQuestionIndex == quizState.questions.lastIndex) {
                            "Finish Quiz"
                        } else if (quizState.hasSubmittedCurrentQuestion) {
                            "Next Question"
                        } else {
                            "Submit Answer"
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun OptionCard(
    option: String,
    question: QuizQuestion,
    hasSubmitted: Boolean,
    onClick: () -> Unit
) {
    val isSelected = question.selectedAnswer == option
    val isCorrect = question.correctAnswer == option
    val containerColor = when {
        hasSubmitted && isCorrect -> Color(0xFFE6F4EA)
        hasSubmitted && isSelected && !isCorrect -> Color(0xFFFCE8E6)
        isSelected -> MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
        else -> MaterialTheme.colorScheme.surface
    }

    val contentColor = when {
        hasSubmitted && isCorrect -> Color(0xFF1E8E3E)
        hasSubmitted && isSelected && !isCorrect -> MaterialTheme.colorScheme.error
        else -> MaterialTheme.colorScheme.onSurface
    }

    OutlinedCard(
        modifier = Modifier.fillMaxWidth(),
        enabled = !hasSubmitted,
        onClick = onClick,
        colors = CardDefaults.outlinedCardColors(
            containerColor = containerColor,
            contentColor = contentColor
        )
    ) {
        Text(
            modifier = Modifier.padding(16.dp),
            text = option,
            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal
        )
    }
}
