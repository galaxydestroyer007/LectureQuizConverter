package com.example.lecturequizconverter.data

object LectureQuizParser {
    fun parse(response: String): LectureQuizResult {
        val summaryText = sectionBetween(response, "SUMMARY", "KEY POINTS")
        val keyPointsText = sectionBetween(response, "KEY POINTS", "QUIZ")
        val quizText = sectionAfter(response, "QUIZ")

        return LectureQuizResult(
            summary = parseBullets(summaryText),
            keyPoints = parseBullets(keyPointsText),
            quiz = parseQuiz(quizText),
            rawResponse = response
        )
    }

    private fun sectionBetween(text: String, start: String, end: String): String {
        val startIndex = text.indexOf(start, ignoreCase = true)
        if (startIndex == -1) return ""

        val contentStart = text.indexOf(':', startIndex).takeIf { it != -1 }?.plus(1)
            ?: (startIndex + start.length)
        val endIndex = text.indexOf(end, contentStart, ignoreCase = true)

        return if (endIndex == -1) {
            text.substring(contentStart)
        } else {
            text.substring(contentStart, endIndex)
        }.trim()
    }

    private fun sectionAfter(text: String, start: String): String {
        val startIndex = text.indexOf(start, ignoreCase = true)
        if (startIndex == -1) return ""

        val contentStart = text.indexOf(':', startIndex).takeIf { it != -1 }?.plus(1)
            ?: (startIndex + start.length)
        return text.substring(contentStart).trim()
    }

    private fun parseBullets(section: String): List<String> {
        return section
            .lines()
            .map { line ->
                line.trim()
                    .removePrefix("-")
                    .removePrefix("*")
                    .replace(Regex("^\\d+[.)]\\s*"), "")
                    .trim()
            }
            .filter { it.isNotBlank() }
    }

    private fun parseQuiz(section: String): List<QuizQuestion> {
        val questionBlocks = section
            .split(Regex("(?m)(?=^\\s*\\d+[.)]\\s+)"))
            .map { it.trim() }
            .filter { it.isNotBlank() }

        return questionBlocks.mapNotNull { block ->
            val lines = block.lines().map { it.trim() }.filter { it.isNotBlank() }
            val question = lines.firstOrNull()
                ?.replace(Regex("^\\d+[.)]\\s*"), "")
                ?.trim()
                .orEmpty()

            val options = lines
                .filter { it.matches(Regex("^[A-Da-d][).]\\s+.*")) }
                .map { it.trim() }

            val answer = lines
                .firstOrNull { it.startsWith("Answer", ignoreCase = true) }
                ?.substringAfter(':', missingDelimiterValue = "")
                ?.trim()
                .orEmpty()

            if (question.isBlank() || options.isEmpty()) {
                null
            } else {
                QuizQuestion(question, options, answer)
            }
        }
    }
}
