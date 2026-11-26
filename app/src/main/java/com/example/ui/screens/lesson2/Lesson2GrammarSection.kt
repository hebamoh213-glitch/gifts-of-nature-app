package com.example.ui.screens.lesson2

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import com.example.data.ComparativeExample
import com.example.data.Lesson2Data
import com.example.ui.components.InteractiveFillBlankCard
import com.example.ui.components.InteractiveMcqCard
import com.example.ui.components.SectionHeaderCard
import com.example.ui.theme.CopperOrange
import com.example.ui.theme.DesertGold
import com.example.ui.theme.DesertGoldDark
import com.example.ui.theme.DiamondSapphire
import com.example.ui.theme.MeadowEmerald

private enum class L2GrammarTab(val label: String) {
    RULES("Grammar Rules"),
    CHOOSE("Choose Answer (9)"),
    COMPLETE("Complete Sentences (12)")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson2GrammarSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var activeTab by remember { mutableStateOf(L2GrammarTab.RULES) }

    SectionHeaderCard(
        title = "Grammar: Comparative Adjectives",
        arabicInstruction = "صفات المقارنة بين شيئين: الصفات القصيرة والطويلة والشاذة + 21 تدريباً تفاعلياً",
        icon = Icons.Filled.EditNote,
        gradientColors = listOf(DiamondSapphire, DesertGold)
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        L2GrammarTab.entries.forEach { tab ->
            FilterChip(
                selected = activeTab == tab,
                onClick = { activeTab = tab },
                label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("l2_grammar_tab_${tab.name.lowercase()}")
            )
        }
    }

    when (activeTab) {
        L2GrammarTab.RULES -> {
            ComparativeRuleCard(
                title = "1. Short Adjectives (الصفات القصيرة)",
                ruleFormula = "Adjective + er + than",
                tip = "Add -r if it ends in -e (safe → safer). Double the last letter for short vowel + consonant (big → bigger). Change -y to -ier (happy → happier).",
                accent = MeadowEmerald,
                examples = Lesson2Data.shortAdjectiveExamples
            )
            ComparativeRuleCard(
                title = "2. Long Adjectives (الصفات الطويلة)",
                ruleFormula = "more / less + Adjective + than",
                tip = "Use 'more' or 'less' before long adjectives, and 'than' after them.",
                accent = DiamondSapphire,
                examples = Lesson2Data.longAdjectiveExamples
            )
            ComparativeRuleCard(
                title = "3. Irregular Comparatives (الصفات الشاذة)",
                ruleFormula = "Memorize these special forms!",
                tip = "These adjectives change completely and do not take -er or more.",
                accent = CopperOrange,
                examples = Lesson2Data.irregularComparativeExamples
            )
        }

        L2GrammarTab.CHOOSE -> {
            var resetKey by remember { mutableIntStateOf(0) }
            val answers = remember(resetKey) { mutableStateMapOf<String, Int>() }
            val correctCount = Lesson2Data.comparativeChooseQuestions.count { q -> answers[q.id] == q.correctIndex }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Choose the Correct Answer ($correctCount/${Lesson2Data.comparativeChooseQuestions.size})",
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

            Lesson2Data.comparativeChooseQuestions.forEach { q ->
                InteractiveMcqCard(
                    item = q,
                    selectedIndex = answers[q.id],
                    onSelect = { idx ->
                        answers[q.id] = idx
                        if (answers.size == Lesson2Data.comparativeChooseQuestions.size) onComplete()
                    }
                )
            }
        }

        L2GrammarTab.COMPLETE -> {
            var resetKey by remember { mutableIntStateOf(0) }
            val solved = remember(resetKey) { mutableStateMapOf<String, Boolean>() }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Complete the Sentences (${solved.values.count { it }}/${Lesson2Data.comparativeCompleteQuestions.size})",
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

            Lesson2Data.comparativeCompleteQuestions.forEach { item ->
                InteractiveFillBlankCard(
                    id = item.id,
                    promptDisplay = "${item.beforeBlank}______ ${item.bracketHint.orEmpty()}${item.afterBlank}",
                    bracketWord = item.bracketHint,
                    correctAnswer = item.correctAnswer,
                    explanation = item.explanation,
                    resetKey = resetKey,
                    onResult = { ok ->
                        solved[item.id] = ok
                        if (solved.size == Lesson2Data.comparativeCompleteQuestions.size) onComplete()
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
            .testTag("l2_grammar_next_button")
    ) {
        Text("Go to Question Bank & General Exercises", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun ComparativeRuleCard(
    title: String,
    ruleFormula: String,
    tip: String,
    accent: Color,
    examples: List<ComparativeExample>
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = accent,
                fontWeight = FontWeight.Bold
            )
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = accent.copy(alpha = 0.12f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = ruleFormula,
                    style = MaterialTheme.typography.titleMedium,
                    color = accent,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Text(
                text = tip,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            HorizontalDivider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
            examples.forEach { ex ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${ex.base}  →  ${ex.comparative}",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = ex.note,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
        }
    }
}
