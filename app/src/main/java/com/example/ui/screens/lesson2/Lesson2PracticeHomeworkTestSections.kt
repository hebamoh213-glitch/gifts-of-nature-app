package com.example.ui.screens.lesson2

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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.ScoreUtils
import com.example.data.Lesson2Data
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.InteractiveFillBlankCard
import com.example.ui.components.InteractiveMcqCard
import com.example.ui.components.InteractiveWordOrderCard
import com.example.ui.components.ScoreReportCard
import com.example.ui.components.SectionHeaderCard
import com.example.ui.theme.CopperOrange
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenBorder
import com.example.ui.theme.DesertGold
import com.example.ui.theme.DesertGoldDark
import com.example.ui.theme.DesertGoldLight
import com.example.ui.theme.DiamondSapphire
import com.example.ui.theme.IncorrectRed
import com.example.ui.theme.IncorrectRedBg
import com.example.ui.theme.IncorrectRedBorder

private enum class L2PracticeSubTab(val label: String) {
    QUESTION_BANK("Question Bank (13)"),
    COMPLETE_TEXT("A. Complete Text"),
    CORRECT_FORM("B. Correct Form"),
    REORDER("C. Reorder Words")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson2PracticeSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var subTab by remember { mutableStateOf(L2PracticeSubTab.QUESTION_BANK) }

    SectionHeaderCard(
        title = "Question Bank & General Exercises",
        arabicInstruction = "بنك أسئلة الدرس الثاني (13 سؤال اختياري) + تدريبات عامة شاملة",
        icon = Icons.Filled.Quiz,
        gradientColors = listOf(CopperOrange, DesertGold)
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        L2PracticeSubTab.entries.forEach { tab ->
            FilterChip(
                selected = subTab == tab,
                onClick = { subTab = tab },
                label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("l2_practice_tab_${tab.name.lowercase()}")
            )
        }
    }

    when (subTab) {
        L2PracticeSubTab.QUESTION_BANK -> {
            var seed by remember { mutableIntStateOf(0) }
            var shuffled by remember { mutableStateOf(false) }
            val questions = remember(seed, shuffled) {
                if (shuffled) Lesson2Data.questionBankMcq.shuffled() else Lesson2Data.questionBankMcq
            }
            val answers = remember(seed, shuffled) { mutableStateMapOf<String, Int>() }
            val correctCount = questions.count { q -> answers[q.id] == q.correctIndex }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Score: $correctCount / ${questions.size}",
                    style = MaterialTheme.typography.titleMedium,
                    color = DesertGoldDark,
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = {
                        shuffled = !shuffled
                        seed++
                    }) {
                        Icon(Icons.Filled.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(if (shuffled) "In Order" else "Shuffle")
                    }
                    OutlinedButton(onClick = { seed++ }) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reset")
                    }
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

        L2PracticeSubTab.COMPLETE_TEXT -> {
            Lesson2CompleteTextActivity(onComplete = onComplete)
        }

        L2PracticeSubTab.CORRECT_FORM -> {
            var resetKey by remember { mutableIntStateOf(0) }
            val results = remember(resetKey) { mutableStateMapOf<String, Boolean>() }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "B. Correct the Form",
                    style = MaterialTheme.typography.titleMedium,
                    color = DesertGoldDark,
                    fontWeight = FontWeight.Bold
                )
                OutlinedButton(onClick = { resetKey++ }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset")
                }
            }

            Lesson2Data.generalCorrectForm.forEach { item ->
                InteractiveFillBlankCard(
                    id = item.id,
                    promptDisplay = "${item.beforeBlank}______ ${item.bracketHint.orEmpty()}${item.afterBlank}",
                    bracketWord = item.bracketHint,
                    correctAnswer = item.correctAnswer,
                    explanation = item.explanation,
                    resetKey = resetKey,
                    onResult = { ok ->
                        results[item.id] = ok
                        if (results.size == Lesson2Data.generalCorrectForm.size) onComplete()
                    }
                )
            }
        }

        L2PracticeSubTab.REORDER -> {
            var resetKey by remember { mutableIntStateOf(0) }
            val results = remember(resetKey) { mutableStateMapOf<String, Boolean>() }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "C. Reorder the Words",
                    style = MaterialTheme.typography.titleMedium,
                    color = DesertGoldDark,
                    fontWeight = FontWeight.Bold
                )
                OutlinedButton(onClick = { resetKey++ }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset")
                }
            }

            Lesson2Data.generalWordOrder.forEach { item ->
                InteractiveWordOrderCard(
                    item = item,
                    resetKey = resetKey,
                    onSolved = { ok ->
                        results[item.id] = ok
                        if (results.size == Lesson2Data.generalWordOrder.size) onComplete()
                    }
                )
            }
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l2_practice_next_button")
    ) {
        Text("Go to Homework & Writing", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Lesson2CompleteTextActivity(onComplete: () -> Unit) {
    val blanks = remember { mutableStateListOf("", "", "", "") }
    var activeBlankIdx by remember { mutableIntStateOf(0) }
    var checked by remember { mutableStateOf(false) }

    val expected = Lesson2Data.completeTextAnswers

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "A. Complete the Text",
                style = MaterialTheme.typography.titleLarge,
                color = DesertGoldDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Tap a blank (1–4) below, then tap a word from the Word Box to fill it in! (One extra word is not used.)",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Word Box
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = DesertGoldLight,
                border = BorderStroke(1.5.dp, DesertGold),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Word Box:",
                        style = MaterialTheme.typography.labelLarge,
                        color = DesertGoldDark,
                        fontWeight = FontWeight.Bold
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Lesson2Data.completeTextWordBox.forEach { word ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, DesertGold),
                                modifier = Modifier
                                    .heightIn(min = 42.dp)
                                    .testTag("l2_wordbox_$word")
                                    .clickable {
                                        blanks[activeBlankIdx] = word
                                        checked = false
                                        val nextEmpty = blanks.indexOfFirst { it.isBlank() }
                                        if (nextEmpty >= 0) activeBlankIdx = nextEmpty
                                    }
                            ) {
                                Text(
                                    text = word,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = DesertGoldDark,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Passage preview with live blanks
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                val b1 = blanks[0].ifBlank { "(1) ______" }
                val b2 = blanks[1].ifBlank { "(2) ______" }
                val b3 = blanks[2].ifBlank { "(3) ______" }
                val b4 = blanks[3].ifBlank { "(4) ______" }
                Text(
                    text = "Deep under the earth, we discover valuable mineral resources. $b1 is used for beautiful jewelry, while diamond is even more valuable. Copper helps carry electricity, and $b2 is super strong for buildings. Since these minerals are $b3 and take millions of years to form, we must use them $b4 and avoid waste.",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(14.dp)
                )
            }

            // Interactive blank selectors
            for (i in 0..3) {
                val isSelected = activeBlankIdx == i
                val isCorrect = checked && ScoreUtils.answersMatch(blanks[i], expected[i])
                val isWrong = checked && !isCorrect
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = when {
                        isCorrect -> CorrectGreenBg
                        isWrong -> IncorrectRedBg
                        isSelected -> DesertGoldLight
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    },
                    border = BorderStroke(
                        width = if (isSelected || checked) 2.dp else 1.dp,
                        color = when {
                            isCorrect -> CorrectGreenBorder
                            isWrong -> IncorrectRedBorder
                            isSelected -> DesertGold
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        }
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("l2_complete_blank_${i + 1}")
                        .clickable { activeBlankIdx = i }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Blank (${i + 1}): ${blanks[i].ifBlank { "Tap to select..." }}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                isCorrect -> CorrectGreen
                                isWrong -> IncorrectRed
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                        )
                        if (isWrong) {
                            Text(
                                text = "Answer: ${expected[i]}",
                                style = MaterialTheme.typography.labelLarge,
                                color = IncorrectRed,
                                fontWeight = FontWeight.ExtraBold
                            )
                        }
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = {
                        for (i in 0..3) blanks[i] = ""
                        activeBlankIdx = 0
                        checked = false
                    },
                    modifier = Modifier.heightIn(min = 48.dp)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Clear")
                }
                Button(
                    onClick = {
                        checked = true
                        onComplete()
                    },
                    enabled = blanks.all { it.isNotBlank() },
                    colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
                    modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("l2_complete_text_check")
                ) {
                    Text("Check Passage")
                }
            }

            AnimatedVisibility(visible = checked) {
                val correctCount = (0..3).count { ScoreUtils.answersMatch(blanks[it], expected[it]) }
                FeedbackBanner(
                    isCorrect = correctCount == 4,
                    correctAnswerText = "(1) Gold, (2) Iron, (3) non-renewable, (4) wisely",
                    explanation = "Score: $correctCount / 4"
                )
            }
        }
    }
}

@Composable
fun Lesson2HomeworkSection(
    writingDraft: String,
    onSaveWritingDraft: (String) -> Unit,
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var paragraph by remember(writingDraft) { mutableStateOf(writingDraft) }
    var showSample by remember { mutableStateOf(false) }

    val wordCount = remember(paragraph) {
        paragraph.trim().split(Regex("\\s+")).count { it.isNotBlank() }
    }
    val wordProgress = (wordCount.toFloat() / Lesson2Data.WRITING_TARGET_WORDS.toFloat()).coerceIn(0f, 1f)
    val goalReached = wordCount >= Lesson2Data.WRITING_TARGET_WORDS

    SectionHeaderCard(
        title = "Lesson 2 Homework & Writing",
        arabicInstruction = "اكتب فقرة من 40 كلمة عن كنوز مصر + مراجعة شاملة قبل الاختبار النهائي",
        icon = Icons.Filled.Assignment,
        gradientColors = listOf(DiamondSapphire, CopperOrange)
    )

    // D. WRITING WORKSHOP
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.5.dp, DesertGold.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "D. Writing: \"${Lesson2Data.WRITING_TOPIC}\"",
                style = MaterialTheme.typography.titleLarge,
                color = DesertGoldDark,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Write a paragraph of FORTY (40) words about \"${Lesson2Data.WRITING_TOPIC}\". Your draft is automatically saved on your device.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Guiding Elements
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "Guiding Elements • العناصر الاسترشادية:",
                        style = MaterialTheme.typography.labelLarge,
                        color = DesertGoldDark,
                        fontWeight = FontWeight.Bold
                    )
                    Lesson2Data.writingGuidingElements.forEach { el ->
                        Text(text = "• $el", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }

            // Writing Input Area
            OutlinedTextField(
                value = paragraph,
                onValueChange = { updated ->
                    paragraph = updated
                    onSaveWritingDraft(updated)
                    if (updated.trim().split(Regex("\\s+")).count { it.isNotBlank() } >= 20) {
                        onComplete()
                    }
                },
                label = { Text("Write your paragraph here...") },
                minLines = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("l2_writing_input")
            )

            // Live Word Counter
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Word Count: $wordCount / ${Lesson2Data.WRITING_TARGET_WORDS} words",
                        style = MaterialTheme.typography.titleSmall,
                        color = if (goalReached) CorrectGreen else DesertGoldDark,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.testTag("l2_word_counter")
                    )
                    if (goalReached) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CorrectGreen, modifier = Modifier.size(18.dp))
                            Text("40-word goal reached!", style = MaterialTheme.typography.labelMedium, color = CorrectGreen)
                        }
                    }
                }
                LinearProgressIndicator(
                    progress = { wordProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = if (goalReached) CorrectGreen else DesertGold,
                    trackColor = DesertGold.copy(alpha = 0.18f)
                )
            }

            // Sample Answer Toggle (Clearly labeled as Example)
            OutlinedButton(
                onClick = { showSample = !showSample },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .testTag("l2_toggle_sample_answer")
            ) {
                Icon(Icons.Filled.Lightbulb, contentDescription = null, tint = DesertGold)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (showSample) "Hide Sample Answer (Example)" else "Show Sample Answer (Example Only)")
            }

            AnimatedVisibility(visible = showSample) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = DesertGoldLight,
                    border = BorderStroke(1.5.dp, DesertGold),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "SAMPLE ANSWER (EXAMPLE ONLY • نموذج استرشادي للمساعدة)",
                            style = MaterialTheme.typography.labelMedium,
                            color = DesertGoldDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = Lesson2Data.WRITING_SAMPLE_ANSWER,
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFF451A03)
                        )
                    }
                }
            }
        }
    }

    // Quick Homework Revision Reordering
    Text(
        text = "Homework Revision: Sentence Order",
        style = MaterialTheme.typography.titleMedium,
        color = DesertGoldDark,
        fontWeight = FontWeight.Bold
    )
    Lesson2Data.generalWordOrder.forEach { item ->
        InteractiveWordOrderCard(
            item = item,
            onSolved = { if (it) onComplete() }
        )
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l2_hw_next_button")
    ) {
        Text("Take Lesson 2 Final Test", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
fun Lesson2FinalTestSection(
    onSaveScore: (total: Int, correct: Int) -> Unit,
    onNavigateHome: () -> Unit
) {
    var attemptSeed by remember { mutableIntStateOf(0) }
    // Strictly Lesson 2 randomized 12-question test (7 Question Bank + 5 Comparative Adjectives)
    val questions = remember(attemptSeed) {
        val vocabAndReading = Lesson2Data.questionBankMcq.shuffled().take(7)
        val grammar = Lesson2Data.comparativeChooseQuestions.shuffled().take(5)
        (vocabAndReading + grammar).shuffled()
    }
    val answers = remember(attemptSeed) { mutableStateMapOf<String, Int>() }
    var submitted by remember(attemptSeed) { mutableStateOf(false) }

    SectionHeaderCard(
        title = "Lesson 2 Final Assessment",
        arabicInstruction = "الاختبار النهائي المستقل للدرس الثاني (المعادن والثروات المعدنية فقط)",
        icon = Icons.Filled.EmojiEvents,
        gradientColors = listOf(DesertGold, CopperOrange)
    )

    if (submitted) {
        val correct = questions.count { q -> answers[q.id] == q.correctIndex }
        val summary = ScoreUtils.calculate(questions.size, correct)
        ScoreReportCard(
            lessonTitle = "LESSON 2: METALS AND MINERALS IN OUR WORLD",
            summary = summary,
            accentColor = DesertGold,
            onRetry = { attemptSeed++ },
            onReturnHome = onNavigateHome
        )
    } else {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Answered: ${answers.size} / ${questions.size} • Randomized Lesson 2 questions only.",
                style = MaterialTheme.typography.titleSmall,
                color = DesertGoldDark,
                modifier = Modifier.padding(14.dp)
            )
        }

        questions.forEachIndexed { idx, q ->
            val cleanPrompt = q.question.replace(Regex("^\\d+\\.\\s*"), "")
            InteractiveMcqCard(
                item = q.copy(question = "${idx + 1}. $cleanPrompt"),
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
            colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 54.dp)
                .testTag("l2_submit_final_test")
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
