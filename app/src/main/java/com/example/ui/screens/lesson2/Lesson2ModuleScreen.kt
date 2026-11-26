package com.example.ui.screens.lesson2

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.LessonProgress
import com.example.core.SpeechHelper
import com.example.core.SpeechState
import com.example.data.Lesson2Data
import com.example.ui.components.LessonTopBar
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.DesertGold

enum class Lesson2Tab(
    val id: String,
    val label: String,
    val icon: ImageVector
) {
    WARM_UP("warmup", "Warm-Up", Icons.Filled.Diamond),
    VOCABULARY("vocabulary", "Vocabulary", Icons.Filled.MenuBook),
    READING("reading", "Reading", Icons.Filled.AutoStories),
    GRAMMAR("grammar", "Grammar", Icons.Filled.EditNote),
    PRACTICE("practice", "Practice", Icons.Filled.Quiz),
    HOMEWORK("homework", "Homework", Icons.Filled.Assignment),
    FINAL_TEST("final_test", "Final Test", Icons.Filled.EmojiEvents)
}

@Composable
fun Lesson2ModuleScreen(
    progress: LessonProgress,
    writingDraft: String,
    speechHelper: SpeechHelper,
    speechState: SpeechState,
    onMarkSectionComplete: (String) -> Unit,
    onSaveWritingDraft: (String) -> Unit,
    onSaveFinalTest: (total: Int, correct: Int) -> Unit,
    onNavigateHome: () -> Unit
) {
    var activeTab by rememberSaveable { mutableStateOf(Lesson2Tab.WARM_UP) }
    val scrollState = rememberScrollState()

    BackHandler {
        if (activeTab != Lesson2Tab.WARM_UP) {
            speechHelper.stop()
            activeTab = Lesson2Tab.WARM_UP
        } else {
            speechHelper.stop()
            onNavigateHome()
        }
    }

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            LessonTopBar(
                lessonTag = "LESSON 2 • UNIT 5",
                title = "Metals and Minerals in Our World",
                accentColor = DesertGold,
                completedCount = progress.completedSections.size,
                totalSections = Lesson2Data.sectionIds.size,
                onNavigateHome = {
                    speechHelper.stop()
                    onNavigateHome()
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(Lesson2Tab.entries) { tab ->
                    val isSelected = activeTab == tab
                    val isDone = tab.id in progress.completedSections
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            speechHelper.stop()
                            activeTab = tab
                        },
                        label = {
                            Text(
                                text = tab.label,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = if (isDone && !isSelected) Icons.Filled.CheckCircle else tab.icon,
                                contentDescription = null,
                                tint = when {
                                    isSelected -> Color.White
                                    isDone -> CorrectGreen
                                    else -> DesertGold
                                },
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = DesertGold,
                            selectedLabelColor = Color.White,
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.testTag("l2_tab_${tab.id}")
                    )
                }
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentAlignment = Alignment.TopCenter
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 840.dp)
                        .verticalScroll(scrollState)
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    when (activeTab) {
                        Lesson2Tab.WARM_UP -> Lesson2WarmUpSection(
                            onComplete = { onMarkSectionComplete("warmup") },
                            onNextSection = {
                                onMarkSectionComplete("warmup")
                                activeTab = Lesson2Tab.VOCABULARY
                            }
                        )
                        Lesson2Tab.VOCABULARY -> Lesson2VocabularySection(
                            speechHelper = speechHelper,
                            speechState = speechState,
                            onComplete = { onMarkSectionComplete("vocabulary") },
                            onNextSection = {
                                onMarkSectionComplete("vocabulary")
                                activeTab = Lesson2Tab.READING
                            }
                        )
                        Lesson2Tab.READING -> Lesson2ReadingSection(
                            speechHelper = speechHelper,
                            speechState = speechState,
                            onComplete = { onMarkSectionComplete("reading") },
                            onNextSection = {
                                speechHelper.stop()
                                onMarkSectionComplete("reading")
                                activeTab = Lesson2Tab.GRAMMAR
                            }
                        )
                        Lesson2Tab.GRAMMAR -> Lesson2GrammarSection(
                            onComplete = { onMarkSectionComplete("grammar") },
                            onNextSection = {
                                onMarkSectionComplete("grammar")
                                activeTab = Lesson2Tab.PRACTICE
                            }
                        )
                        Lesson2Tab.PRACTICE -> Lesson2PracticeSection(
                            onComplete = { onMarkSectionComplete("practice") },
                            onNextSection = {
                                onMarkSectionComplete("practice")
                                activeTab = Lesson2Tab.HOMEWORK
                            }
                        )
                        Lesson2Tab.HOMEWORK -> Lesson2HomeworkSection(
                            writingDraft = writingDraft,
                            onSaveWritingDraft = onSaveWritingDraft,
                            onComplete = { onMarkSectionComplete("homework") },
                            onNextSection = {
                                onMarkSectionComplete("homework")
                                activeTab = Lesson2Tab.FINAL_TEST
                            }
                        )
                        Lesson2Tab.FINAL_TEST -> Lesson2FinalTestSection(
                            onSaveScore = onSaveFinalTest,
                            onNavigateHome = onNavigateHome
                        )
                    }
                }
            }
        }
    }
}
