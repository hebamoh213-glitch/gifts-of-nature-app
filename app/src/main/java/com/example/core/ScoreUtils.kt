package com.example.core

import kotlin.math.roundToInt

enum class PerformanceTier {
    EXCELLENT,
    VERY_GOOD,
    GOOD_EFFORT,
    PRACTICE_AGAIN
}

data class ScoreSummary(
    val totalQuestions: Int,
    val correctAnswers: Int,
    val incorrectAnswers: Int,
    val percentage: Int,
    val message: String,
    val arabicMessage: String,
    val tier: PerformanceTier
)

object ScoreUtils {
    fun calculate(total: Int, correct: Int): ScoreSummary {
        val safeTotal = total.coerceAtLeast(1)
        val safeCorrect = correct.coerceIn(0, safeTotal)
        val incorrect = safeTotal - safeCorrect
        val pct = ((safeCorrect.toDouble() / safeTotal.toDouble()) * 100.0).roundToInt()

        val (message, arabic, tier) = when {
            pct >= 90 -> Triple("Excellent!", "ممتاز! عمل رائع", PerformanceTier.EXCELLENT)
            pct >= 75 -> Triple("Very Good!", "جيد جداً! أحسنت", PerformanceTier.VERY_GOOD)
            pct >= 50 -> Triple("Good effort! Keep practicing.", "مجهود جيد! استمر في التدريب", PerformanceTier.GOOD_EFFORT)
            else -> Triple("Let's practice again!", "هيا نتدرب مرة أخرى!", PerformanceTier.PRACTICE_AGAIN)
        }

        return ScoreSummary(
            totalQuestions = safeTotal,
            correctAnswers = safeCorrect,
            incorrectAnswers = incorrect,
            percentage = pct,
            message = message,
            arabicMessage = arabic,
            tier = tier
        )
    }

    fun normalizeAnswer(input: String): String {
        return input
            .trim()
            .lowercase()
            .replace(Regex("\\s+"), " ")
            .trimEnd('.', '?', '!')
    }

    fun answersMatch(userInput: String, expected: String): Boolean {
        return normalizeAnswer(userInput) == normalizeAnswer(expected)
    }
}
