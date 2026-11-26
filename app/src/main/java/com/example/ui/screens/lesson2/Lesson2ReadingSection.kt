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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.SpeechHelper
import com.example.core.SpeechState
import com.example.data.Lesson2Data
import com.example.ui.components.InteractiveMcqCard
import com.example.ui.components.MineralIllustration
import com.example.ui.components.SectionHeaderCard
import com.example.ui.theme.CopperOrange
import com.example.ui.theme.DesertGold
import com.example.ui.theme.DesertGoldDark
import com.example.ui.theme.DesertGoldLight
import com.example.ui.theme.DiamondSapphire
import kotlinx.coroutines.delay

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson2ReadingSection(
    speechHelper: SpeechHelper,
    speechState: SpeechState,
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var selectedGlossaryWord by remember { mutableStateOf<String?>(null) }
    var readAlongActive by remember { mutableStateOf(false) }
    var spotlightParagraph by remember { mutableIntStateOf(-1) }
    val compAnswers = remember { mutableStateMapOf<String, Int>() }

    // Text-based Read-Along spotlight mode when audio TTS is unavailable on the device
    LaunchedEffect(readAlongActive) {
        if (readAlongActive) {
            for (i in Lesson2Data.readingParagraphs.indices) {
                spotlightParagraph = i
                delay(4500L)
            }
            readAlongActive = false
            spotlightParagraph = -1
        } else {
            spotlightParagraph = -1
        }
    }

    SectionHeaderCard(
        title = "Reading & Listening: ${Lesson2Data.READING_TITLE}",
        arabicInstruction = "اقرأ واستمع إلى النص الأصلي: الكنوز المخفية، واضغط على الكلمات المظللة لمعرفة معناها",
        icon = Icons.Filled.AutoStories,
        gradientColors = listOf(DesertGoldDark, CopperOrange)
    )

    // Illustrated Banner + Audio / Guided Reading Controls
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Image(
                painter = painterResource(id = R.drawable.img_hidden_treasures_1795719980412),
                contentDescription = "Hidden Treasures under Egypt's Eastern Desert",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(190.dp)
                    .clip(RoundedCornerShape(16.dp))
            )

            Text(
                text = Lesson2Data.READING_TITLE,
                style = MaterialTheme.typography.headlineMedium,
                color = DesertGoldDark,
                fontWeight = FontWeight.ExtraBold
            )

            if (speechState.isAvailable) {
                val isPlayingFull = speechState.activeUtteranceId == "l2_full_passage"
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = {
                            if (isPlayingFull) {
                                speechHelper.stop()
                            } else {
                                speechHelper.speak(Lesson2Data.fullReadingPassage, "l2_full_passage")
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = if (isPlayingFull) CopperOrange else DesertGold),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("l2_reading_listen_full")
                    ) {
                        Icon(
                            imageVector = if (isPlayingFull) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (isPlayingFull) "Stop Audio" else "Listen to Full Passage", fontWeight = FontWeight.Bold)
                    }
                }
            } else {
                // Working text-based guided reading alternative (no fake audio controls)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { readAlongActive = !readAlongActive },
                        colors = ButtonDefaults.buttonColors(containerColor = DiamondSapphire),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("l2_reading_spotlight_toggle")
                    ) {
                        Icon(
                            imageVector = if (readAlongActive) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (readAlongActive) "Stop Guided Read-Along" else "Start Guided Read-Along",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Text(
                    text = "Tip: Guided Read-Along highlights one paragraph at a time for focused reading practice.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }

    // Glossary Popup Card when student taps any highlighted vocabulary chip
    AnimatedVisibility(visible = selectedGlossaryWord != null) {
        selectedGlossaryWord?.let { word ->
            val meaning = Lesson2Data.readingGlossary[word]
                ?: Lesson2Data.readingGlossary[word.lowercase()]
                ?: "Important Lesson 2 vocabulary word"
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = DesertGoldLight,
                border = BorderStroke(1.5.dp, DesertGold),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = word,
                            style = MaterialTheme.typography.titleMedium,
                            color = DesertGoldDark,
                            fontWeight = FontWeight.ExtraBold
                        )
                        Text(
                            text = meaning,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color(0xFF451A03)
                        )
                    }
                    OutlinedButton(onClick = { selectedGlossaryWord = null }) {
                        Text("Close")
                    }
                }
            }
        }
    }

    // Exact Verbatim Illustrated Paragraphs
    Lesson2Data.readingParagraphs.forEach { para ->
        val paraUtteranceId = "l2_para_${para.index}"
        val isHighlighted = spotlightParagraph == para.index || speechState.activeUtteranceId == paraUtteranceId

        val styledText = remember(para.text, para.highlightedWords) {
            buildAnnotatedString {
                append(para.text)
                val lowerText = para.text.lowercase()
                para.highlightedWords.forEach { kw ->
                    val lowerKw = kw.lowercase()
                    var start = lowerText.indexOf(lowerKw)
                    while (start >= 0) {
                        addStyle(
                            style = SpanStyle(
                                color = DesertGoldDark,
                                fontWeight = FontWeight.ExtraBold,
                                background = DesertGoldLight
                            ),
                            start = start,
                            end = start + kw.length
                        )
                        start = lowerText.indexOf(lowerKw, start + kw.length)
                    }
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isHighlighted) DesertGoldLight.copy(alpha = 0.5f)
                else MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                width = if (isHighlighted) 2.dp else 1.dp,
                color = if (isHighlighted) DesertGold else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            )
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    MineralIllustration(visual = para.visual, size = 56.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Paragraph ${para.index + 1}",
                            style = MaterialTheme.typography.labelMedium,
                            color = DesertGold
                        )
                        Text(
                            text = para.caption,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    if (speechState.isAvailable) {
                        OutlinedButton(
                            onClick = {
                                if (speechState.activeUtteranceId == paraUtteranceId) {
                                    speechHelper.stop()
                                } else {
                                    speechHelper.speak(para.text, paraUtteranceId)
                                }
                            },
                            modifier = Modifier.testTag("l2_para_listen_${para.index}")
                        ) {
                            Icon(
                                imageVector = if (speechState.activeUtteranceId == paraUtteranceId) Icons.Filled.Stop else Icons.Filled.VolumeUp,
                                contentDescription = "Listen to paragraph ${para.index + 1}",
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }
                }

                // Exact verbatim paragraph text
                Text(
                    text = styledText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                // Tappable highlighted vocabulary chips
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    para.highlightedWords.forEach { kw ->
                        SuggestionChip(
                            onClick = { selectedGlossaryWord = kw },
                            label = { Text(kw, style = MaterialTheme.typography.labelMedium) }
                        )
                    }
                }
            }
        }
    }

    // D. MAIN READING POINTS (Exact 5 textbook sentences)
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
        border = BorderStroke(1.5.dp, DesertGold.copy(alpha = 0.5f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Star, contentDescription = null, tint = DesertGold)
                Text(
                    text = "Main Reading Points • النقاط الرئيسية",
                    style = MaterialTheme.typography.titleLarge,
                    color = DesertGoldDark,
                    fontWeight = FontWeight.ExtraBold
                )
            }
            Lesson2Data.mainReadingPoints.forEachIndexed { idx, sentence ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "${idx + 1}. $sentence",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }

    // Interactive Reading Comprehension Questions
    Text(
        text = "Reading Comprehension Check • أسئلة الفهم",
        style = MaterialTheme.typography.titleLarge,
        color = DesertGoldDark,
        fontWeight = FontWeight.Bold
    )

    Lesson2Data.readingComprehension.forEach { q ->
        InteractiveMcqCard(
            item = q,
            selectedIndex = compAnswers[q.id],
            onSelect = { idx ->
                compAnswers[q.id] = idx
                if (compAnswers.size == Lesson2Data.readingComprehension.size) onComplete()
            }
        )
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = DesertGold),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l2_reading_next_button")
    ) {
        Text("Learn Grammar: Comparative Adjectives", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}
