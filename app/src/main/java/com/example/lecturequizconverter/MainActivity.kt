package com.example.lecturequizconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.example.lecturequizconverter.ui.screens.InputScreen
import com.example.lecturequizconverter.ui.screens.ResultScreen
import com.example.lecturequizconverter.ui.theme.LectureQuizConverterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LectureQuizConverterTheme {
                var lectureText by rememberSaveable { mutableStateOf<String?>(null) }

                if (lectureText == null) {
                    InputScreen(
                        onGenerate = { input -> lectureText = input }
                    )
                } else {
                    ResultScreen(
                        lectureText = lectureText.orEmpty(),
                        apiKey = BuildConfig.GEMINI_API_KEY,
                        onBack = { lectureText = null }
                    )
                }
            }
        }
    }
}
