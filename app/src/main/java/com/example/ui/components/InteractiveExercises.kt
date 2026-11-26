package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.core.PerformanceTier
import com.example.core.ScoreSummary
import com.example.core.ScoreUtils
import com.example.data.McqItem
import com.example.data.WordOrderItem
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenBorder
import com.example.ui.theme.DesertGold
import com.example.ui.theme.HintAmber
import com.example.ui.theme.HintAmberBg
import com.example.ui.theme.IncorrectRed
import com.example.ui.theme.IncorrectRedBg
import com.example.ui.theme.IncorrectRedBorder

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonTopBar(
    lessonTag: String,
    title: String,
    accentColor: Color,
    completedCount: Int,
    totalSections: Int,
    onNavigateHome: () -> Unit
) {
    TopAppBar(
        title = {
            Column {
                Text(
                    text = lessonTag,
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = onNavigateHome,
                modifier = Modifier.testTag("lesson_back_home_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Return to Home Screen"
                )
            }
        },
        actions = {
            Surface(
                color = accentColor.copy(alpha = 0.14f),
                shape = RoundedCornerShape(50),
                modifier = Modifier.padding(end = 6.dp)
            ) {
                Text(
                    text = "$completedCount/$totalSections",
                    style = MaterialTheme.typography.labelMedium,
                    color = accentColor,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
            IconButton(
                onClick = onNavigateHome,
                modifier = Modifier.testTag("lesson_home_icon_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Home,
                    contentDescription = "Home",
                    tint = accentColor
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background
        )
    )
}

@Composable
fun SectionHeaderCard(
    title: String,
    arabicInstruction: String,
    icon: ImageVector,
    gradientColors: List<Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.horizontalGradient(gradientColors))
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(26.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = arabicInstruction,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.92f)
                )
            }
        }
    }
}

@Composable
fun SpeakPillButton(
    isAvailable: Boolean,
    isSpeaking: Boolean,
    label: String = "Listen",
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    if (!isAvailable) return
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (isSpeaking) DesertGold else MaterialTheme.colorScheme.primaryContainer,
        modifier = modifier
            .heightIn(min = 40.dp)
            .testTag("speak_button_$label")
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.VolumeUp,
                contentDescription = label,
                tint = if (isSpeaking) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = if (isSpeaking) "Speaking..." else label,
                style = MaterialTheme.typography.labelMedium,
                color = if (isSpeaking) Color.White else MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
fun FeedbackBanner(
    isCorrect: Boolean,
    correctAnswerText: String,
    explanation: String? = null
) {
    val bg = if (isCorrect) CorrectGreenBg else IncorrectRedBg
    val border = if (isCorrect) CorrectGreenBorder else IncorrectRedBorder
    val fg = if (isCorrect) CorrectGreen else IncorrectRed

    Surface(
        color = bg,
        border = BorderStroke(1.5.dp, border),
        shape = RoundedCornerShape(14.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = if (isCorrect) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
                contentDescription = if (isCorrect) "Correct" else "Incorrect",
                tint = fg,
                modifier = Modifier.size(22.dp)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isCorrect) "Correct! Great job! • إجابة صحيحة!" else "Not quite! • حاول مرة أخرى",
                    style = MaterialTheme.typography.titleSmall,
                    color = fg,
                    fontWeight = FontWeight.Bold
                )
                if (!isCorrect) {
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = "Correct answer: $correctAnswerText",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFF7F1D1D),
                        fontWeight = FontWeight.Bold
                    )
                }
                if (!explanation.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = explanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = fg.copy(alpha = 0.9f)
                    )
                }
            }
        }
    }
}

@Composable
fun InteractiveMcqCard(
    item: McqItem,
    selectedIndex: Int?,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val answered = selectedIndex != null
    val optionLabels = listOf("a", "b", "c", "d")

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = item.question,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            item.options.forEachIndexed { idx, optionText ->
                val isSelected = selectedIndex == idx
                val isCorrectOption = idx == item.correctIndex

                val containerColor = when {
                    answered && isCorrectOption -> CorrectGreenBg
                    answered && isSelected && !isCorrectOption -> IncorrectRedBg
                    else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                }
                val borderColor = when {
                    answered && isCorrectOption -> CorrectGreenBorder
                    answered && isSelected && !isCorrectOption -> IncorrectRedBorder
                    else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                }
                val textColor = when {
                    answered && isCorrectOption -> CorrectGreen
                    answered && isSelected && !isCorrectOption -> IncorrectRed
                    else -> MaterialTheme.colorScheme.onSurface
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = containerColor,
                    border = BorderStroke(1.5.dp, borderColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("mcq_${item.id}_opt_$idx")
                        .clickable(enabled = !answered) { onSelect(idx) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(
                                    if (answered && isCorrectOption) CorrectGreen
                                    else if (answered && isSelected) IncorrectRed
                                    else MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = optionLabels.getOrElse(idx) { "${idx + 1}" },
                                style = MaterialTheme.typography.labelMedium,
                                color = if (answered && (isCorrectOption || isSelected)) Color.White
                                else MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = optionText,
                            style = MaterialTheme.typography.bodyLarge,
                            color = textColor,
                            fontWeight = if (isSelected || (answered && isCorrectOption)) FontWeight.Bold else FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )
                        if (answered && isCorrectOption) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Correct option",
                                tint = CorrectGreen,
                                modifier = Modifier.size(20.dp)
                            )
                        } else if (answered && isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Cancel,
                                contentDescription = "Incorrect option",
                                tint = IncorrectRed,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = answered) {
                val isCorrect = selectedIndex == item.correctIndex
                FeedbackBanner(
                    isCorrect = isCorrect,
                    correctAnswerText = "${optionLabels.getOrElse(item.correctIndex) { "" }}. ${item.options[item.correctIndex]}",
                    explanation = item.explanation
                )
            }
        }
    }
}

@Composable
fun InteractiveFillBlankCard(
    id: String,
    promptDisplay: String,
    bracketWord: String?,
    correctAnswer: String,
    hint: String? = null,
    explanation: String? = null,
    resetKey: Int = 0,
    onResult: (Boolean) -> Unit = {}
) {
    var input by remember(id, resetKey) { mutableStateOf("") }
    var checked by remember(id, resetKey) { mutableStateOf(false) }
    var isCorrect by remember(id, resetKey) { mutableStateOf(false) }
    var showHint by remember(id, resetKey) { mutableStateOf(false) }

    fun evaluate() {
        if (input.isBlank()) return
        val ok = ScoreUtils.answersMatch(input, correctAnswer)
        isCorrect = ok
        checked = true
        onResult(ok)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = 1.5.dp,
            color = when {
                checked && isCorrect -> CorrectGreenBorder
                checked && !isCorrect -> IncorrectRedBorder
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = promptDisplay,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (!bracketWord.isNullOrBlank()) {
                Surface(
                    color = HintAmberBg,
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, DesertGold.copy(alpha = 0.45f))
                ) {
                    Text(
                        text = "Word in brackets: $bracketWord",
                        style = MaterialTheme.typography.labelMedium,
                        color = HintAmber,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedTextField(
                    value = input,
                    onValueChange = {
                        input = it
                        if (checked) checked = false
                    },
                    placeholder = { Text("Type your answer...") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                    keyboardActions = KeyboardActions(onDone = { evaluate() }),
                    modifier = Modifier
                        .weight(1f)
                        .testTag("fill_input_$id")
                )
                Button(
                    onClick = { evaluate() },
                    enabled = input.isNotBlank(),
                    modifier = Modifier
                        .heightIn(min = 52.dp)
                        .testTag("fill_check_$id")
                ) {
                    Text("Check")
                }
            }

            if (!hint.isNullOrBlank() && !checked) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.heightIn(min = 40.dp)
                    ) {
                        Text(if (showHint) "Hide Hint" else "Show Hint")
                    }
                    if (showHint) {
                        Text(
                            text = hint,
                            style = MaterialTheme.typography.bodySmall,
                            color = HintAmber,
                            modifier = Modifier
                                .weight(1f)
                                .padding(start = 10.dp)
                        )
                    }
                }
            }

            AnimatedVisibility(visible = checked) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    FeedbackBanner(
                        isCorrect = isCorrect,
                        correctAnswerText = correctAnswer,
                        explanation = explanation
                    )
                    if (!isCorrect) {
                        OutlinedButton(
                            onClick = {
                                input = ""
                                checked = false
                            },
                            modifier = Modifier.testTag("fill_retry_$id")
                        ) {
                            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Try Again")
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InteractiveWordOrderCard(
    item: WordOrderItem,
    resetKey: Int = 0,
    onSolved: (Boolean) -> Unit = {}
) {
    val selectedIndices = remember(item.id, resetKey) { mutableStateListOf<Int>() }
    var checked by remember(item.id, resetKey) { mutableStateOf(false) }
    var isCorrect by remember(item.id, resetKey) { mutableStateOf(false) }

    val builtSentence = selectedIndices.joinToString(" ") { item.scrambledWords[it] }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(
            width = 1.5.dp,
            color = when {
                checked && isCorrect -> CorrectGreenBorder
                checked && !isCorrect -> IncorrectRedBorder
                else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            }
        )
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Sentence ${item.number}",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = item.arabicHint,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Answer tray
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 60.dp)
            ) {
                if (selectedIndices.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            text = "Tap the words below in the correct order...",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                } else {
                    FlowRow(
                        modifier = Modifier.padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selectedIndices.forEachIndexed { pos, wordIdx ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .heightIn(min = 42.dp)
                                    .clickable {
                                        selectedIndices.removeAt(pos)
                                        checked = false
                                    }
                            ) {
                                Text(
                                    text = item.scrambledWords[wordIdx],
                                    style = MaterialTheme.typography.labelLarge,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Scrambled word bank
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item.scrambledWords.forEachIndexed { idx, word ->
                    val isUsed = idx in selectedIndices
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isUsed) MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                        else MaterialTheme.colorScheme.secondaryContainer,
                        border = BorderStroke(
                            1.dp,
                            if (isUsed) MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                            else MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                        ),
                        modifier = Modifier
                            .heightIn(min = 44.dp)
                            .testTag("order_${item.id}_word_$idx")
                            .clickable(enabled = !isUsed) {
                                selectedIndices.add(idx)
                                checked = false
                            }
                    ) {
                        Text(
                            text = word,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isUsed) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                            else MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 13.dp, vertical = 10.dp)
                        )
                    }
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(
                    onClick = {
                        selectedIndices.clear()
                        checked = false
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("order_clear_${item.id}")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Reset")
                }
                Button(
                    onClick = {
                        val normalizedBuilt = ScoreUtils.normalizeAnswer(builtSentence).replace(",", "")
                        val normalizedExpected = ScoreUtils.normalizeAnswer(item.correctSentence).replace(",", "")
                        isCorrect = normalizedBuilt == normalizedExpected
                        checked = true
                        onSolved(isCorrect)
                    },
                    enabled = selectedIndices.size == item.scrambledWords.size,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("order_check_${item.id}")
                ) {
                    Text("Check Sentence")
                }
            }

            AnimatedVisibility(visible = checked) {
                FeedbackBanner(
                    isCorrect = isCorrect,
                    correctAnswerText = item.correctSentence
                )
            }
        }
    }
}

@Composable
fun ScoreReportCard(
    lessonTitle: String,
    summary: ScoreSummary,
    accentColor: Color,
    onRetry: () -> Unit,
    onReturnHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    val tierColor = when (summary.tier) {
        PerformanceTier.EXCELLENT -> CorrectGreen
        PerformanceTier.VERY_GOOD -> accentColor
        PerformanceTier.GOOD_EFFORT -> DesertGold
        PerformanceTier.PRACTICE_AGAIN -> IncorrectRed
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("score_report_card"),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(2.dp, tierColor.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(tierColor.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.EmojiEvents,
                    contentDescription = "Final Score Trophy",
                    tint = tierColor,
                    modifier = Modifier.size(40.dp)
                )
            }

            Text(
                text = lessonTitle,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Text(
                text = summary.message,
                style = MaterialTheme.typography.headlineMedium,
                color = tierColor,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Text(
                text = summary.arabicMessage,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Text(
                text = "${summary.percentage}%",
                style = MaterialTheme.typography.displaySmall,
                color = tierColor,
                fontWeight = FontWeight.ExtraBold
            )

            LinearProgressIndicator(
                progress = { summary.percentage / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(12.dp)
                    .clip(RoundedCornerShape(50)),
                color = tierColor,
                trackColor = tierColor.copy(alpha = 0.16f)
            )

            // Breakdown grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ScoreStatBox(
                    label = "Total",
                    value = "${summary.totalQuestions}",
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1f)
                )
                ScoreStatBox(
                    label = "Correct",
                    value = "${summary.correctAnswers}",
                    color = CorrectGreen,
                    modifier = Modifier.weight(1f)
                )
                ScoreStatBox(
                    label = "Incorrect",
                    value = "${summary.incorrectAnswers}",
                    color = IncorrectRed,
                    modifier = Modifier.weight(1f)
                )
                ScoreStatBox(
                    label = "Score",
                    value = "${summary.correctAnswers}/${summary.totalQuestions}",
                    color = DesertGold,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onReturnHome,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("score_home_button")
                ) {
                    Icon(Icons.Filled.Home, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Home")
                }
                Button(
                    onClick = onRetry,
                    colors = ButtonDefaults.buttonColors(containerColor = accentColor),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .testTag("score_retry_button")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Retry Test")
                }
            }
        }
    }
}

@Composable
private fun ScoreStatBox(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = color.copy(alpha = 0.10f)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                color = color,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
