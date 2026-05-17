package com.example.lecturequizconverter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InputScreen(
    lectureText: String,
    errorMessage: String?,
    onLectureTextChange: (String) -> Unit,
    onGenerate: () -> Unit,
    onHistoryClick: () -> Unit,
    onStatsClick: () -> Unit
) {
    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "LectureQuizConverter",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = onHistoryClick
                ) {
                    Text("History")
                }
                OutlinedButton(
                    modifier = Modifier.weight(1f),
                    onClick = onStatsClick
                ) {
                    Text("Stats")
                }
            }

            OutlinedTextField(
                value = lectureText,
                onValueChange = {
                    onLectureTextChange(it)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                label = { Text("Paste lecture notes") },
                supportingText = {
                    if (!errorMessage.isNullOrBlank()) {
                        Text(errorMessage)
                    }
                },
                isError = !errorMessage.isNullOrBlank()
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = onGenerate
            ) {
                Text("Generate")
            }
        }
    }
}
