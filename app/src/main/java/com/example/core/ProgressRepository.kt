package com.example.core

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.progressDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "unit5_our_world_local_progress"
)

data class LessonProgress(
    val completedSections: Set<String> = emptySet(),
    val finalTestTaken: Boolean = false,
    val finalTestTotal: Int = 0,
    val finalTestCorrect: Int = 0,
    val bestPercentage: Int = 0
) {
    val lastPercentage: Int
        get() = if (finalTestTotal > 0) {
            ScoreUtils.calculate(finalTestTotal, finalTestCorrect).percentage
        } else 0
}

data class AppProgressState(
    val lesson1: LessonProgress = LessonProgress(),
    val lesson2: LessonProgress = LessonProgress(),
    val lesson2WritingDraft: String = ""
)

class ProgressRepository(private val context: Context) {

    private object Keys {
        // Strictly separate Lesson 1 keys
        val L1_SECTIONS = stringSetPreferencesKey("l1_completed_sections")
        val L1_TEST_TOTAL = intPreferencesKey("l1_test_total")
        val L1_TEST_CORRECT = intPreferencesKey("l1_test_correct")
        val L1_BEST_PCT = intPreferencesKey("l1_best_percentage")

        // Strictly separate Lesson 2 keys
        val L2_SECTIONS = stringSetPreferencesKey("l2_completed_sections")
        val L2_TEST_TOTAL = intPreferencesKey("l2_test_total")
        val L2_TEST_CORRECT = intPreferencesKey("l2_test_correct")
        val L2_BEST_PCT = intPreferencesKey("l2_best_percentage")
        val L2_WRITING_DRAFT = stringPreferencesKey("l2_writing_treasures_of_egypt")
    }

    val progressFlow: Flow<AppProgressState> = context.progressDataStore.data.map { prefs ->
        val l1Total = prefs[Keys.L1_TEST_TOTAL] ?: 0
        val l1Correct = prefs[Keys.L1_TEST_CORRECT] ?: 0
        val l1Best = prefs[Keys.L1_BEST_PCT] ?: 0

        val l2Total = prefs[Keys.L2_TEST_TOTAL] ?: 0
        val l2Correct = prefs[Keys.L2_TEST_CORRECT] ?: 0
        val l2Best = prefs[Keys.L2_BEST_PCT] ?: 0

        AppProgressState(
            lesson1 = LessonProgress(
                completedSections = prefs[Keys.L1_SECTIONS] ?: emptySet(),
                finalTestTaken = l1Total > 0,
                finalTestTotal = l1Total,
                finalTestCorrect = l1Correct,
                bestPercentage = l1Best
            ),
            lesson2 = LessonProgress(
                completedSections = prefs[Keys.L2_SECTIONS] ?: emptySet(),
                finalTestTaken = l2Total > 0,
                finalTestTotal = l2Total,
                finalTestCorrect = l2Correct,
                bestPercentage = l2Best
            ),
            lesson2WritingDraft = prefs[Keys.L2_WRITING_DRAFT] ?: ""
        )
    }

    suspend fun markLesson1SectionComplete(sectionId: String) {
        context.progressDataStore.edit { prefs ->
            val current = prefs[Keys.L1_SECTIONS] ?: emptySet()
            prefs[Keys.L1_SECTIONS] = current + sectionId
        }
    }

    suspend fun saveLesson1FinalTest(total: Int, correct: Int) {
        val summary = ScoreUtils.calculate(total, correct)
        context.progressDataStore.edit { prefs ->
            prefs[Keys.L1_TEST_TOTAL] = summary.totalQuestions
            prefs[Keys.L1_TEST_CORRECT] = summary.correctAnswers
            val prevBest = prefs[Keys.L1_BEST_PCT] ?: 0
            prefs[Keys.L1_BEST_PCT] = maxOf(prevBest, summary.percentage)
            val current = prefs[Keys.L1_SECTIONS] ?: emptySet()
            prefs[Keys.L1_SECTIONS] = current + "final_test"
        }
    }

    suspend fun resetLesson1Progress() {
        context.progressDataStore.edit { prefs ->
            prefs.remove(Keys.L1_SECTIONS)
            prefs.remove(Keys.L1_TEST_TOTAL)
            prefs.remove(Keys.L1_TEST_CORRECT)
            prefs.remove(Keys.L1_BEST_PCT)
        }
    }

    suspend fun markLesson2SectionComplete(sectionId: String) {
        context.progressDataStore.edit { prefs ->
            val current = prefs[Keys.L2_SECTIONS] ?: emptySet()
            prefs[Keys.L2_SECTIONS] = current + sectionId
        }
    }

    suspend fun saveLesson2FinalTest(total: Int, correct: Int) {
        val summary = ScoreUtils.calculate(total, correct)
        context.progressDataStore.edit { prefs ->
            prefs[Keys.L2_TEST_TOTAL] = summary.totalQuestions
            prefs[Keys.L2_TEST_CORRECT] = summary.correctAnswers
            val prevBest = prefs[Keys.L2_BEST_PCT] ?: 0
            prefs[Keys.L2_BEST_PCT] = maxOf(prevBest, summary.percentage)
            val current = prefs[Keys.L2_SECTIONS] ?: emptySet()
            prefs[Keys.L2_SECTIONS] = current + "final_test"
        }
    }

    suspend fun saveLesson2WritingDraft(text: String) {
        context.progressDataStore.edit { prefs ->
            prefs[Keys.L2_WRITING_DRAFT] = text
        }
    }

    suspend fun resetLesson2Progress() {
        context.progressDataStore.edit { prefs ->
            prefs.remove(Keys.L2_SECTIONS)
            prefs.remove(Keys.L2_TEST_TOTAL)
            prefs.remove(Keys.L2_TEST_CORRECT)
            prefs.remove(Keys.L2_BEST_PCT)
        }
    }
}
