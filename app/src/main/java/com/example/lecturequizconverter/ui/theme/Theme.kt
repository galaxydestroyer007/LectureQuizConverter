package com.example.lecturequizconverter.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF276EF1),
    onPrimary = Color.White,
    secondary = Color(0xFF13795B),
    background = Color(0xFFF7F8FA),
    surface = Color.White,
    onBackground = Color(0xFF17202A),
    onSurface = Color(0xFF17202A)
)

@Composable
fun LectureQuizConverterTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
