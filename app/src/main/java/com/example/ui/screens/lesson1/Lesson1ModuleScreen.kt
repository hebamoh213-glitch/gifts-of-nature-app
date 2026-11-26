package com.example.ui.screens.lesson1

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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.WbSunny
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
import com.example.data.Lesson1Data
import com.example.ui.components.LessonTopBar
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.NileTeal

enum class Lesson1Tab(
    val id: String,
    val label: String,
    val icon: ImageVector
) {
    WARM_UP("warmup", "Warm-Up", Icons.Filled.WbSunny),
    VOCABULARY("vocabulary", "Vocabulary", Icons.Filled.MenuBook),
    GRAMMAR("grammar", "Grammar", Icons.Filled.EditNote),
    GAMES("games", "Games", Icons.Filled.SportsEsports),
    HOMEWORK("homework", "Homework", Icons.Filled.Assignment),
    FINAL_TEST("final_test", "Final Test", Icons.Filled.EmojiEvents)
}

@Composable
fun Lesson1ModuleScreen(
    progress: LessonProgress,
    speechHelper: SpeechHelper,
    speechState: SpeechState,
    onMarkSectionComplete: (String) -> Unit,
    onSaveFinalTest: (total: Int, correct: Int) -> Unit,
    onNavigateHome: () -> Unit
) {
    var activeTab by rememberSaveable { mutableStateOf(Lesson1Tab.WARM_UP) }
    val scrollState = rememberScrollState()

    BackHandler {
        if (activeTab != Lesson1Tab.WARM_UP) {
            activeTab = Lesson1Tab.WARM_UP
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
                lessonTag = "LESSON 1 • UNIT 5",
                title = "The Gifts of Nature",
                accentColor = NileTeal,
                completedCount = progress.completedSections.size,
                totalSections = Lesson1Data.sectionIds.size,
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
            // Section Navigation Strip
            LazyRow(
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(Lesson1Tab.entries) { tab ->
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
                                    else -> NileTeal
                                },
                                modifier = Modifier.size(18.dp)
                            )
                        },
                        shape = RoundedCornerShape(14.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = NileTeal,
                            selectedLabelColor = Color.White,
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        modifier = Modifier.testTag("l1_tab_${tab.id}")
                    )
                }
            }

            // Content Area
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
                        Lesson1Tab.WARM_UP -> Lesson1WarmUpSection(
                            onComplete = { onMarkSectionComplete("warmup") },
                            onNextSection = {
                                onMarkSectionComplete("warmup")
                                activeTab = Lesson1Tab.VOCABULARY
                            }
                        )
                        Lesson1Tab.VOCABULARY -> Lesson1VocabularySection(
                            speechHelper = speechHelper,
                            speechState = speechState,
                            onComplete = { onMarkSectionComplete("vocabulary") },
                            onNextSection = {
                                onMarkSectionComplete("vocabulary")
                                activeTab = Lesson1Tab.GRAMMAR
                            }
                        )
                        Lesson1Tab.GRAMMAR -> Lesson1GrammarSection(
                            onComplete = { onMarkSectionComplete("grammar") },
                            onNextSection = {
                                onMarkSectionComplete("grammar")
                                activeTab = Lesson1Tab.GAMES
                            }
                        )
                        Lesson1Tab.GAMES -> Lesson1GamesSection(
                            onComplete = { onMarkSectionComplete("games") },
                            onNextSection = {
                                onMarkSectionComplete("games")
                                activeTab = Lesson1Tab.HOMEWORK
                            }
                        )
                        Lesson1Tab.HOMEWORK -> Lesson1HomeworkSection(
                            onComplete = { onMarkSectionComplete("homework") },
                            onNextSection = {
                                onMarkSectionComplete("homework")
                                activeTab = Lesson1Tab.FINAL_TEST
                            }
                        )
                        Lesson1Tab.FINAL_TEST -> Lesson1FinalTestSection(
                            onSaveScore = onSaveFinalTest,
                            onNavigateHome = onNavigateHome
                        )
                    }
                }
            }
        }
    }
}
