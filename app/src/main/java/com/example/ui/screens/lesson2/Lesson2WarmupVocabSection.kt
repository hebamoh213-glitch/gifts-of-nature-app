package com.example.ui.screens.lesson2

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.SpeechHelper
import com.example.core.SpeechState
import com.example.data.Lesson2Data
import com.example.data.Lesson2VocabCategory
import com.example.ui.components.DragAndDropMatchingBoard
import com.example.ui.components.MatchPairItem
import com.example.ui.components.MineralIllustration
import com.example.ui.components.SectionHeaderCard
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.CopperOrange
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenBorder
import com.example.ui.theme.DesertGold
import com.example.ui.theme.DesertGoldDark
import com.example.ui.theme.DiamondSapphire

@Composable
fun Lesson2WarmUpSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    val explored = remember { mutableStateMapOf<Int, Boolean>() }

    SectionHeaderCard(
        title = "Warm-Up: Metals & Minerals",
        arabicInstruction = Lesson2Data.WARM_UP_QUESTION_AR,
        icon = Icons.Filled.Diamond,
        gradientColors = listOf(DesertGold, CopperOrange)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Image(
                painter = painterResource(id = R.drawable.img_lesson2_minerals_1795719978473),
                contentDescription = "Gold ring, coins, diamond, copper wires and iron bridge illustration",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(185.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Text(
                text = Lesson2Data.WARM_UP_QUESTION,
                style = MaterialTheme.typography.headlineSmall,
                color = DesertGoldDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Look at the gold ring, shiny diamond, copper wires, and iron bridge! Tap each treasure below to discover what it is made of.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    Lesson2Data.warmUpShowcases.forEachIndexed { idx, (title, arabic, visualAndDesc) ->
        val (visual, desc) = visualAndDesc
        val isOpen = explored[idx] == true
        Card(
            onClick = {
                explored[idx] = !isOpen
                if (explored.values.count { it } >= 2) onComplete()
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("l2_warmup_card_$idx"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isOpen) CorrectGreenBg.copy(alpha = 0.45f) else MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                width = 1.5.dp,
                color = if (isOpen) CorrectGreenBorder else DesertGold.copy(alpha = 0.35f)
            )
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    MineralIllustration(visual = visual, size = 62.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(text = arabic, style = MaterialTheme.typography.bodyMedium, color = DesertGoldDark)
                    }
                    if (isOpen) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = "Explored", tint = CorrectGreen)
                    } else {
                        Text("Explore", style = MaterialTheme.typography.labelMedium, color = DesertGold)
                    }
                }
                AnimatedVisibility(visible = isOpen) {
                    Text(text = desc, style = MaterialTheme.typography.bodyLarge)
                }
            }
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l2_warmup_next_button")
    ) {
        Text("Continue to Lesson 2 Vocabulary", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

private enum class L2VocabTab(val label: String) {
    KEY("Key Vocab"),
    ADJECTIVES("Adjectives"),
    MINERALS("Minerals"),
    EXTRA("Extra Vocab"),
    VERBS("Verbs"),
    EXPRESSIONS("Expressions"),
    MATCH_GAME("Match Game")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson2VocabularySection(
    speechHelper: SpeechHelper,
    speechState: SpeechState,
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var activeTab by remember { mutableStateOf(L2VocabTab.KEY) }

    SectionHeaderCard(
        title = "Lesson 2 Vocabulary",
        arabicInstruction = "المفردات والصفات والمعادن والأفعال والتعبيرات المهمة مع النطق والمعنى بالعربية",
        icon = Icons.Filled.MenuBook,
        gradientColors = listOf(DesertGold, DiamondSapphire)
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        L2VocabTab.entries.forEach { tab ->
            FilterChip(
                selected = activeTab == tab,
                onClick = { activeTab = tab },
                label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("l2_vocab_tab_${tab.name.lowercase()}")
            )
        }
    }

    when (activeTab) {
        L2VocabTab.KEY, L2VocabTab.ADJECTIVES, L2VocabTab.MINERALS, L2VocabTab.EXTRA -> {
            val category = when (activeTab) {
                L2VocabTab.KEY -> Lesson2VocabCategory.KEY_VOCABULARY
                L2VocabTab.ADJECTIVES -> Lesson2VocabCategory.ADJECTIVES
                L2VocabTab.MINERALS -> Lesson2VocabCategory.MINERALS
                else -> Lesson2VocabCategory.EXTRA_VOCABULARY
            }
            val list = Lesson2Data.vocabulary.filter { it.category == category }
            Text(
                text = "${category.title} • ${category.arabicTitle}",
                style = MaterialTheme.typography.titleMedium,
                color = DesertGoldDark,
                fontWeight = FontWeight.Bold
            )
            list.forEach { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        MineralIllustration(visual = item.visual, size = 62.dp)
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.word,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = DesertGoldDark,
                                    modifier = Modifier.weight(1f)
                                )
                                SpeakPillButton(
                                    isAvailable = speechState.isAvailable,
                                    isSpeaking = speechState.activeUtteranceId == item.id,
                                    label = "Hear",
                                    onClick = { speechHelper.speak(item.word, item.id) }
                                )
                            }
                            Text(
                                text = item.arabic,
                                style = MaterialTheme.typography.titleMedium,
                                color = DiamondSapphire,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = item.example,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        L2VocabTab.VERBS -> {
            val regular = Lesson2Data.verbs.filter { it.isRegular }
            val irregular = Lesson2Data.verbs.filter { !it.isRegular }

            VerbTableCard(
                title = "Regular Verbs (الأفعال المنتظمة)",
                accent = DesertGold,
                verbs = regular,
                speechHelper = speechHelper,
                speechState = speechState
            )
            VerbTableCard(
                title = "Irregular Verbs (الأفعال غير المنتظمة)",
                accent = DiamondSapphire,
                verbs = irregular,
                speechHelper = speechHelper,
                speechState = speechState
            )
        }

        L2VocabTab.EXPRESSIONS -> {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Important Expressions • تعبيرات هامة",
                        style = MaterialTheme.typography.titleLarge,
                        color = DesertGoldDark,
                        fontWeight = FontWeight.Bold
                    )
                    Lesson2Data.expressions.forEachIndexed { idx, expr ->
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${idx + 1}. ${expr.phrase}",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = expr.arabic,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = DesertGoldDark
                                    )
                                }
                                SpeakPillButton(
                                    isAvailable = speechState.isAvailable,
                                    isSpeaking = speechState.activeUtteranceId == "expr_$idx",
                                    label = "Hear",
                                    onClick = { speechHelper.speak(expr.phrase, "expr_$idx") }
                                )
                            }
                        }
                    }
                }
            }
        }

        L2VocabTab.MATCH_GAME -> {
            DragAndDropMatchingBoard(
                boardId = "l2_vocab_match",
                title = "Drag & Drop: Metals & Minerals Match",
                subtitle = "Match each Lesson 2 mineral or term with its textbook meaning.",
                items = Lesson2Data.vocabMatchPairs.mapIndexed { idx, (word, desc) ->
                    MatchPairItem(
                        id = "l2m_$idx",
                        chipLabel = word,
                        targetDescription = desc
                    )
                },
                accentColor = DesertGold,
                onAllMatchedCorrectly = onComplete
            )
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l2_vocab_next_button")
    ) {
        Text("Read & Listen: HIDDEN TREASURES", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun VerbTableCard(
    title: String,
    accent: Color,
    verbs: List<com.example.data.VerbFormItem>,
    speechHelper: SpeechHelper,
    speechState: SpeechState
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            verbs.forEachIndexed { idx, v ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${v.present}  →  ${v.past}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = v.arabic,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    SpeakPillButton(
                        isAvailable = speechState.isAvailable,
                        isSpeaking = speechState.activeUtteranceId == "verb_${v.present}",
                        label = "Hear",
                        onClick = { speechHelper.speak("${v.present}. ${v.past}", "verb_${v.present}") }
                    )
                }
                if (idx < verbs.lastIndex) HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            }
        }
    }
}
