package com.example.lecturequizconverter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.lecturequizconverter.data.LectureQuizResult
import com.example.lecturequizconverter.viewmodel.LectureQuizUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    uiState: LectureQuizUiState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onStartQuiz: () -> Unit
) {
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
        ) {
            when (uiState) {
                LectureQuizUiState.Idle -> EmptyResultContent("No generated result yet.")
                LectureQuizUiState.Loading -> LoadingContent()
                is LectureQuizUiState.Error -> ErrorContent(
                    message = uiState.message,
                    onRetry = onRetry
                )
                is LectureQuizUiState.Success -> ResultContent(
                    result = uiState.result,
                    onStartQuiz = onStartQuiz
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
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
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
private fun EmptyResultContent(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(message)
    }
}

@Composable
private fun ResultContent(
    result: LectureQuizResult,
    onStartQuiz: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = androidx.compose.foundation.layout.PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionCard(title = "Summary") {
                TextBulletList(result.summary)
            }
        }
        item {
            SectionCard(title = "Key Points") {
                TextBulletList(result.keyPoints)
            }
        }
        item {
            SectionCard(title = "Quiz") {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (result.quiz.isEmpty()) {
                        Text("No quiz questions found.")
                    } else {
                        Text("Ready to answer ${result.quiz.size} questions interactively.")
                        result.quiz.forEachIndexed { index, question ->
                            Text(
                                text = "${index + 1}. ${question.question}",
                                fontWeight = FontWeight.Medium
                            )
                        }
                        Button(
                            modifier = Modifier.fillMaxWidth(),
                            onClick = onStartQuiz
                        ) {
                            Text("Start Quiz")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TextBulletList(items: List<String>) {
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
