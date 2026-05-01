package com.example.lecturequizconverter.data

import com.example.lecturequizconverter.network.GeminiApiService
import com.example.lecturequizconverter.network.GeminiContent
import com.example.lecturequizconverter.network.GeminiGenerateRequest
import com.example.lecturequizconverter.network.GeminiGenerateResponse
import com.example.lecturequizconverter.network.GeminiPart
import com.example.lecturequizconverter.network.GeminiSystemInstruction

class LectureQuizRepository(
    private val apiService: GeminiApiService
) {
    suspend fun generate(lectureText: String, apiKey: String): LectureQuizResult {
        val request = GeminiGenerateRequest(
            systemInstruction = GeminiSystemInstruction(
                parts = listOf(
                    GeminiPart("You convert lecture notes into study material. Follow the exact headings: SUMMARY:, KEY POINTS:, QUIZ:.")
                )
            ),
            contents = listOf(
                GeminiContent(
                    parts = listOf(GeminiPart(buildPrompt(lectureText)))
                )
            )
        )

        val response = apiService.generateContent(
            apiKey = apiKey,
            request = request
        )

        if (!response.isSuccessful) {
            throw IllegalStateException("API request failed: ${response.code()} ${response.message()}")
        }

        val body = response.body() ?: throw IllegalStateException("API returned an empty response.")
        body.error?.message?.let { throw IllegalStateException(it) }

        val text = body.extractText()
        if (text.isBlank()) {
            throw IllegalStateException("API response did not include text output.")
        }

        return LectureQuizParser.parse(text)
    }

    private fun buildPrompt(lectureText: String): String {
        return """
            Summarize the following content in 5 bullet points.
            Then extract key points.
            Then generate 5 MCQs with 4 options each and mark the correct answer clearly.

            Use this exact response format:

            SUMMARY:
            - point 1
            - point 2

            KEY POINTS:
            - point 1
            - point 2

            QUIZ:
            1. Question
            A) option
            B) option
            C) option
            D) option
            Answer: X

            Content:
            ${"\"\"\""}
            $lectureText
            ${"\"\"\""}
        """.trimIndent()
    }

    private fun GeminiGenerateResponse.extractText(): String {
        return candidates
            ?.mapNotNull { it.content }
            ?.flatMap { it.parts }
            ?.joinToString(separator = "\n") { it.text }
            ?.trim()
            .orEmpty()
    }
}
