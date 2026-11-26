package com.example.ui.screens.lesson1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScoreUtils
import com.example.data.Lesson1Data
import com.example.ui.components.DragAndDropMatchingBoard
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.InteractiveFillBlankCard
import com.example.ui.components.InteractiveMcqCard
import com.example.ui.components.InteractiveWordOrderCard
import com.example.ui.components.MatchPairItem
import com.example.ui.components.ResourceIllustration
import com.example.ui.components.ScoreReportCard
import com.example.ui.components.SectionHeaderCard
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.MeadowEmerald
import com.example.ui.theme.NileTeal
import com.example.ui.theme.NileTealDark

private enum class L1GameType(val title: String) {
    MATCH("1. Match Resources"),
    MCQ("2. Choose Answer"),
    COMPLETE("3. Complete Sentence"),
    UNSCRAMBLE("4. Unscramble Words")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson1GamesSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var activeGame by remember { mutableStateOf(L1GameType.MATCH) }

    SectionHeaderCard(
        title = "Lesson 1 Interactive Games",
        arabicInstruction = "استمتع بـ 4 ألعاب تعليمية تفاعلية عن هبات الطبيعة",
        icon = Icons.Filled.SportsEsports,
        gradientColors = listOf(MeadowEmerald, NileTeal)
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        L1GameType.entries.forEach { game ->
            FilterChip(
                selected = activeGame == game,
                onClick = { activeGame = game },
                label = { Text(game.title, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("l1_game_${game.name.lowercase()}")
            )
        }
    }

    when (activeGame) {
        L1GameType.MATCH -> {
            DragAndDropMatchingBoard(
                boardId = "l1_game_match",
                title = "Game 1: Match the Natural Resources",
                subtitle = "Drag each resource onto how people use it in Egypt (or tap to pick and drop).",
                items = Lesson1Data.vocabulary.map { item ->
                    MatchPairItem(
                        id = item.id,
                        chipLabel = item.word,
                        targetDescription = item.dailyLifeUse,
                        badge = { ResourceIllustration(visual = item.visual, size = 50.dp) }
                    )
                },
                accentColor = MeadowEmerald,
                onAllMatchedCorrectly = onComplete
            )
        }

        L1GameType.MCQ -> {
            var seed by remember { mutableIntStateOf(0) }
            val questions = remember(seed) { Lesson1Data.gameMcqQuestions.shuffled() }
            val answers = remember(seed) { mutableStateMapOf<String, Int>() }
            val correctCount = questions.count { q -> answers[q.id] == q.correctIndex }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Game 2: Choose the Correct Answer ($correctCount/${questions.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTeal
                )
                OutlinedButton(onClick = { seed++ }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Restart")
                }
            }

            questions.forEach { q ->
                InteractiveMcqCard(
                    item = q,
                    selectedIndex = answers[q.id],
                    onSelect = { idx ->
                        answers[q.id] = idx
                        if (answers.size == questions.size) onComplete()
                    }
                )
            }
        }

        L1GameType.COMPLETE -> {
            var resetKey by remember { mutableIntStateOf(0) }
            val results = remember(resetKey) { mutableStateMapOf<String, Boolean>() }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Game 3: Complete the Sentence",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTeal
                )
                OutlinedButton(onClick = { resetKey++ }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Restart")
                }
            }

            Lesson1Data.gameFillBlanks.forEach { fb ->
                InteractiveFillBlankCard(
                    id = fb.id,
                    promptDisplay = "${fb.beforeBlank}______${fb.afterBlank}",
                    bracketWord = fb.bracketHint,
                    correctAnswer = fb.correctAnswer,
                    explanation = fb.explanation,
                    resetKey = resetKey,
                    onResult = { ok ->
                        results[fb.id] = ok
                        if (results.size == Lesson1Data.gameFillBlanks.size) onComplete()
                    }
                )
            }
        }

        L1GameType.UNSCRAMBLE -> {
            Lesson1UnscrambleGame(onComplete = onComplete)
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = NileTeal),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l1_games_next_button")
    ) {
        Text("Go to Lesson 1 Homework", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Lesson1UnscrambleGame(onComplete: () -> Unit) {
    var seed by remember { mutableIntStateOf(0) }
    val items = remember(seed) { Lesson1Data.gameUnscramble.shuffled() }
    var currentIdx by remember(seed) { mutableIntStateOf(0) }
    var score by remember(seed) { mutableIntStateOf(0) }

    val current = items[currentIdx]
    val cleanTarget = current.answer.replace(" ", "")
    val scrambledChars = remember(seed, currentIdx) {
        val list = cleanTarget.toList()
        var shuffled = list.shuffled()
        if (shuffled == list && list.size > 1) shuffled = list.reversed()
        shuffled
    }
    val chosenIndices = remember(seed, currentIdx) { mutableStateListOf<Int>() }
    var checked by remember(seed, currentIdx) { mutableStateOf(false) }
    var isCorrect by remember(seed, currentIdx) { mutableStateOf(false) }

    val builtWord = chosenIndices.map { scrambledChars[it] }.joinToString("")

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Game 4: Unscramble (${currentIdx + 1}/${items.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTeal
                )
                Text("Score: $score", style = MaterialTheme.typography.labelLarge, color = CorrectGreen)
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                current.visual?.let { ResourceIllustration(visual = it, size = 64.dp) }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = current.englishClue,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = "Arabic clue: ${current.arabicClue}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = NileTeal
                    )
                }
            }

            // Letter slots tray
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 58.dp)
            ) {
                FlowRow(
                    modifier = Modifier.padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (chosenIndices.isEmpty()) {
                        Text(
                            text = "Tap the letters below to spell the word...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(6.dp)
                        )
                    } else {
                        chosenIndices.forEachIndexed { pos, charIdx ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = NileTeal,
                                modifier = Modifier
                                    .size(42.dp)
                                    .clickable(enabled = !checked) {
                                        chosenIndices.removeAt(pos)
                                    }
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.Center
                                ) {
                                    Text(
                                        text = scrambledChars[charIdx].toString(),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Scrambled letter tiles
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                scrambledChars.forEachIndexed { idx, ch ->
                    val used = idx in chosenIndices
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (used) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)
                        else MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(1.dp, if (used) Color.Transparent else NileTeal.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .size(46.dp)
                            .testTag("unscramble_tile_$idx")
                            .clickable(enabled = !used && !checked) {
                                chosenIndices.add(idx)
                            }
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = ch.toString(),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.ExtraBold,
                                color = if (used) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                else MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = {
                        chosenIndices.clear()
                        checked = false
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Text("Clear")
                }
                Button(
                    onClick = {
                        isCorrect = builtWord.equals(cleanTarget, ignoreCase = true)
                        checked = true
                        if (isCorrect) score++
                        if (currentIdx == items.lastIndex) onComplete()
                    },
                    enabled = chosenIndices.size == scrambledChars.size && !checked,
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("unscramble_check")
                ) {
                    Text("Check Word")
                }
            }

            AnimatedVisibility(visible = checked) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    FeedbackBanner(
                        isCorrect = isCorrect,
                        correctAnswerText = current.answer
                    )
                    Button(
                        onClick = {
                            if (currentIdx < items.lastIndex) currentIdx++ else seed++
                        },
                        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                    ) {
                        Text(if (currentIdx < items.lastIndex) "Next Word" else "Play Again")
                    }
                }
            }
        }
    }
}

@Composable
fun Lesson1HomeworkSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var resetKey by remember { mutableIntStateOf(0) }
    val solved = remember(resetKey) { mutableStateMapOf<String, Boolean>() }

    SectionHeaderCard(
        title = "Lesson 1 Homework",
        arabicInstruction = "رتّب الكلمات لتكوين جمل صحيحة عن الموارد الطبيعية",
        icon = Icons.Filled.Assignment,
        gradientColors = listOf(Color(0xFF0369A1), NileTeal)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Put the words in the correct order to make sentences.",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTealDark
                )
                Text(
                    text = "Completed: ${solved.values.count { it }} / ${Lesson1Data.homeworkWordOrder.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NileTeal
                )
            }
            OutlinedButton(onClick = { resetKey++ }) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Reset")
            }
        }
    }

    Lesson1Data.homeworkWordOrder.forEach { item ->
        InteractiveWordOrderCard(
            item = item,
            resetKey = resetKey,
            onSolved = { ok ->
                solved[item.id] = ok
                if (solved.size == Lesson1Data.homeworkWordOrder.size) onComplete()
            }
        )
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = NileTeal),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l1_hw_next_button")
    ) {
        Text("Take Lesson 1 Final Test", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun Lesson1FinalTestSection(
    onSaveScore: (total: Int, correct: Int) -> Unit,
    onNavigateHome: () -> Unit
) {
    var attemptSeed by remember { mutableIntStateOf(0) }
    val questions = remember(attemptSeed) { Lesson1Data.finalTestQuestions.shuffled() }
    val answers = remember(attemptSeed) { mutableStateMapOf<String, Int>() }
    var submitted by remember(attemptSeed) { mutableStateOf(false) }

    SectionHeaderCard(
        title = "Lesson 1 Final Assessment",
        arabicInstruction = "الاختبار النهائي المستقل للدرس الأول (هبات الطبيعة فقط)",
        icon = Icons.Filled.EmojiEvents,
        gradientColors = listOf(NileTeal, MeadowEmerald)
    )

    if (submitted) {
        val correct = questions.count { q -> answers[q.id] == q.correctIndex }
        val summary = ScoreUtils.calculate(questions.size, correct)
        ScoreReportCard(
            lessonTitle = "LESSON 1: THE GIFTS OF NATURE",
            summary = summary,
            accentColor = NileTeal,
            onRetry = { attemptSeed++ },
            onReturnHome = onNavigateHome
        )
    } else {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Answered: ${answers.size} / ${questions.size} • Questions are randomized each attempt.",
                style = MaterialTheme.typography.titleSmall,
                color = NileTealDark,
                modifier = Modifier.padding(14.dp)
            )
        }

        questions.forEachIndexed { idx, q ->
            InteractiveMcqCard(
                item = q.copy(question = "${idx + 1}. ${q.question}"),
                selectedIndex = answers[q.id],
                onSelect = { optIdx -> answers[q.id] = optIdx }
            )
        }

        Button(
            onClick = {
                val correct = questions.count { q -> answers[q.id] == q.correctIndex }
                onSaveScore(questions.size, correct)
                submitted = true
            },
            enabled = answers.size == questions.size,
            colors = ButtonDefaults.buttonColors(containerColor = MeadowEmerald),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .testTag("l1_submit_final_test")
        ) {
            Text(
                text = if (answers.size == questions.size) "Finish & View My Score" else "Answer all ${questions.size} questions to finish",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
    Spacer(modifier = Modifier.height(16.dp))
}
