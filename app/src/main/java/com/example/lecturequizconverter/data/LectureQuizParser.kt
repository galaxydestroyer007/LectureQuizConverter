package com.example.lecturequizconverter.data

object LectureQuizParser {
    fun parse(content: String, response: String): LectureQuizResult {
        val summaryText = sectionBetween(response, "SUMMARY", "KEY POINTS")
        val keyPointsText = sectionBetween(response, "KEY POINTS", "QUIZ")
        val quizText = sectionAfter(response, "QUIZ")

        return LectureQuizResult(
            content = content,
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

            val correctAnswer = normalizeCorrectAnswer(answer, options)

            if (question.isBlank() || options.isEmpty() || correctAnswer.isBlank()) {
                null
            } else {
                QuizQuestion(question, options, correctAnswer = correctAnswer)
            }
        }
    }

    private fun normalizeCorrectAnswer(answer: String, options: List<String>): String {
        if (answer.isBlank()) return ""

        val normalizedAnswer = answer.trim()
        val matchingOption = options.firstOrNull { option ->
            option.equals(normalizedAnswer, ignoreCase = true) ||
                option.startsWith(normalizedAnswer, ignoreCase = true)
        }

        if (matchingOption != null) return matchingOption

        val answerLabel = normalizedAnswer.firstOrNull()?.uppercaseChar()?.toString().orEmpty()
        if (answerLabel.isBlank()) return normalizedAnswer

        return options.firstOrNull { option ->
            option.trim().startsWith("$answerLabel)", ignoreCase = true) ||
                option.trim().startsWith("$answerLabel.", ignoreCase = true)
        } ?: normalizedAnswer
    }
}
