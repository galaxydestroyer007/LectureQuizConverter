package com.example.lecturequizconverter.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@Composable
fun InputScreen(
    onGenerate: (String) -> Unit
) {
    var lectureText by rememberSaveable { mutableStateOf("") }
    var showError by rememberSaveable { mutableStateOf(false) }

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

            OutlinedTextField(
                value = lectureText,
                onValueChange = {
                    lectureText = it
                    showError = false
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                label = { Text("Paste lecture notes") },
                supportingText = {
                    if (showError) {
                        Text("Lecture content cannot be empty.")
                    }
                },
                isError = showError
            )

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    val trimmed = lectureText.trim()
                    if (trimmed.isEmpty()) {
                        showError = true
                    } else {
                        onGenerate(trimmed)
                    }
                }
            ) {
                Text("Generate")
            }

            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}
