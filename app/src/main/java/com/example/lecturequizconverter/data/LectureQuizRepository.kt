package com.example.lecturequizconverter.data

import com.example.lecturequizconverter.db.LectureQuizDao
import com.example.lecturequizconverter.db.NoteEntity
import com.example.lecturequizconverter.db.QuizResultEntity
import com.example.lecturequizconverter.network.GeminiApiService
import com.example.lecturequizconverter.network.GeminiContent
import com.example.lecturequizconverter.network.GeminiGenerateRequest
import com.example.lecturequizconverter.network.GeminiGenerateResponse
import com.example.lecturequizconverter.network.GeminiPart
import com.example.lecturequizconverter.network.GeminiSystemInstruction
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LectureQuizRepository(
    private val apiService: GeminiApiService,
    private val dao: LectureQuizDao,
    private val gson: Gson = Gson()
) {
    val notes: Flow<List<NoteEntity>> = dao.getAllNotes()
    val stats: Flow<StatsSummary> = dao.getAllResults().map { results ->
        val totalQuizzesTaken = results.size
        val totalScore = results.sumOf { it.score }
        val totalQuestions = results.sumOf { it.total }

        StatsSummary(
            totalQuizzesTaken = totalQuizzesTaken,
            averageScore = if (totalQuizzesTaken == 0) 0.0 else totalScore.toDouble() / totalQuizzesTaken,
            accuracyPercent = if (totalQuestions == 0) 0.0 else (totalScore.toDouble() / totalQuestions) * 100
        )
    }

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

        return LectureQuizParser.parse(lectureText, text)
    }

    suspend fun saveGeneratedNote(result: LectureQuizResult): Long {
        return dao.insertNote(
            NoteEntity(
                content = result.content,
                summary = result.summary.joinToString(separator = "\n"),
                keyPoints = result.keyPoints.joinToString(separator = "\n"),
                quizJson = gson.toJson(result.quiz),
                date = System.currentTimeMillis()
            )
        )
    }

    suspend fun saveQuizResult(noteId: Long, score: Int, total: Int) {
        dao.insertQuizResult(
            QuizResultEntity(
                noteId = noteId,
                score = score,
                total = total,
                date = System.currentTimeMillis()
            )
        )
    }

    suspend fun getNoteResult(noteId: Long): LectureQuizResult? {
        val note = dao.getNoteById(noteId) ?: return null
        return LectureQuizResult(
            content = note.content,
            summary = note.summary.lines().map { it.trim() }.filter { it.isNotBlank() },
            keyPoints = note.keyPoints.lines().map { it.trim() }.filter { it.isNotBlank() },
            quiz = deserializeQuiz(note.quizJson),
            rawResponse = ""
        )
    }

    private fun deserializeQuiz(quizJson: String): List<QuizQuestion> {
        if (quizJson.isBlank()) return emptyList()
        val listType = object : TypeToken<List<QuizQuestion>>() {}.type
        return gson.fromJson<List<QuizQuestion>>(quizJson, listType).orEmpty()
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
