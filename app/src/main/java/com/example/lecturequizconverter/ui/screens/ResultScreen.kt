package com.example.lecturequizconverter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lecturequizconverter.data.QuizQuestion
import com.example.lecturequizconverter.viewmodel.LectureQuizUiState
import com.example.lecturequizconverter.viewmodel.LectureQuizViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    lectureText: String,
    apiKey: String,
    onBack: () -> Unit,
    viewModel: LectureQuizViewModel = viewModel(
        factory = LectureQuizViewModel.Factory(lectureText, apiKey)
    )
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Results") },
                navigationIcon = {
                    TextButton(onClick = onBack) {
                        Text("Back")
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            when (val state = uiState) {
                LectureQuizUiState.Loading -> LoadingContent()
                is LectureQuizUiState.Error -> ErrorContent(
                    message = state.message,
                    onRetry = viewModel::generate
                )
                is LectureQuizUiState.Success -> ResultContent(
                    summary = state.result.summary,
                    keyPoints = state.result.keyPoints,
                    quiz = state.result.quiz
                )
            }
        }
    }
}

@Composable
private fun LoadingContent() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator()
        Text(
            modifier = Modifier.padding(top = 16.dp),
            text = "Generating study material..."
        )
    }
}

@Composable
private fun ErrorContent(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            color = MaterialTheme.colorScheme.error,
            style = MaterialTheme.typography.bodyLarge
        )
        Button(
            modifier = Modifier.padding(top = 16.dp),
            onClick = onRetry
        ) {
            Text("Retry")
        }
    }
}

@Composable
private fun ResultContent(
    summary: List<String>,
    keyPoints: List<String>,
    quiz: List<QuizQuestion>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        TextListCard(title = "Summary", items = summary)
        TextListCard(title = "Key Points", items = keyPoints)
        QuizCard(quiz = quiz)
    }
}

@Composable
private fun TextListCard(
    title: String,
    items: List<String>
) {
    SectionCard(title = title) {
        if (items.isEmpty()) {
            Text("No content found for this section.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items.forEach { item ->
                    Text(text = "- $item")
                }
            }
        }
    }
}

@Composable
private fun QuizCard(quiz: List<QuizQuestion>) {
    val visibleAnswers = remember { mutableStateMapOf<Int, Boolean>() }

    SectionCard(title = "Quiz") {
        if (quiz.isEmpty()) {
            Text("No quiz questions found.")
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                quiz.forEachIndexed { index, question ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "${index + 1}. ${question.question}",
                            fontWeight = FontWeight.SemiBold
                        )
                        question.options.forEach { option ->
                            Text(text = option)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedButton(
                                onClick = {
                                    visibleAnswers[index] = !(visibleAnswers[index] ?: false)
                                }
                            ) {
                                Text(if (visibleAnswers[index] == true) "Hide Answer" else "Show Answer")
                            }

                            if (visibleAnswers[index] == true) {
                                Text(
                                    text = "Answer: ${question.answer}",
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionCard(
    title: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            content()
        }
    }
}
