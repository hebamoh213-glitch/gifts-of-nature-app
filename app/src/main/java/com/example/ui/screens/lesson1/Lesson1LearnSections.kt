package com.example.ui.screens.lesson1

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.WbSunny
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.SpeechHelper
import com.example.core.SpeechState
import com.example.data.Lesson1Data
import com.example.data.Lesson1VocabItem
import com.example.data.McqItem
import com.example.ui.components.DragAndDropMatchingBoard
import com.example.ui.components.FeedbackBanner
import com.example.ui.components.InteractiveFillBlankCard
import com.example.ui.components.InteractiveMcqCard
import com.example.ui.components.MatchPairItem
import com.example.ui.components.ResourceIllustration
import com.example.ui.components.SectionHeaderCard
import com.example.ui.components.SpeakPillButton
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenBorder
import com.example.ui.theme.IncorrectRedBg
import com.example.ui.theme.IncorrectRedBorder
import com.example.ui.theme.MeadowEmerald
import com.example.ui.theme.NileTeal
import com.example.ui.theme.NileTealDark

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson1WarmUpSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    val exploredIds = remember { mutableStateMapOf<String, Boolean>() }
    val usedTodayIds = remember { mutableStateMapOf<String, Boolean>() }

    SectionHeaderCard(
        title = "Warm-Up: The Gifts of Nature",
        arabicInstruction = Lesson1Data.WARM_UP_QUESTION_AR,
        icon = Icons.Filled.WbSunny,
        gradientColors = listOf(NileTeal, MeadowEmerald)
    )

    // Main Warm-Up Question Card
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Image(
                painter = painterResource(id = R.drawable.img_lesson1_nature_1795719977710),
                contentDescription = "Egypt's natural resources illustration",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(16.dp))
            )
            Text(
                text = Lesson1Data.WARM_UP_QUESTION,
                style = MaterialTheme.typography.headlineSmall,
                color = NileTealDark,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Tap each gift of nature below to explore how we use it in daily life! اضغط على كل مورد طبيعي لتكتشف كيف نستخدمه يومياً.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }

    // Interactive Exploration Cards
    Lesson1Data.vocabulary.forEach { item ->
        val isExpanded = exploredIds[item.id] == true
        Card(
            onClick = {
                exploredIds[item.id] = !isExpanded
                if (exploredIds.values.count { it } >= 3) onComplete()
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("l1_warmup_card_${item.id}"),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isExpanded) CorrectGreenBg.copy(alpha = 0.45f)
                else MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                width = 1.5.dp,
                color = if (isExpanded) CorrectGreenBorder else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
            )
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    ResourceIllustration(visual = item.visual, size = 64.dp)
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.word,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = item.arabic,
                            style = MaterialTheme.typography.bodyMedium,
                            color = NileTeal
                        )
                    }
                    if (isExpanded) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Explored",
                            tint = CorrectGreen
                        )
                    } else {
                        Text(
                            text = "Tap to discover",
                            style = MaterialTheme.typography.labelMedium,
                            color = NileTeal
                        )
                    }
                }
                AnimatedVisibility(visible = isExpanded) {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = item.dailyLifeUse,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = item.arabicUse,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }

    // Daily Life Reflection Poll
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(
                text = "Quick Check-In: Which gifts of nature did you use today?",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Lesson1Data.vocabulary.forEach { item ->
                    val picked = usedTodayIds[item.id] == true
                    FilterChip(
                        selected = picked,
                        onClick = {
                            usedTodayIds[item.id] = !picked
                            onComplete()
                        },
                        label = { Text("${item.word} (${item.arabic})") }
                    )
                }
            }
            if (usedTodayIds.values.any { it }) {
                Text(
                    text = "Wonderful! Nature gives us essential resources every single day.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CorrectGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = NileTeal),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l1_warmup_next_button")
    ) {
        Text("Continue to Vocabulary", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

private enum class L1VocabMode(val label: String) {
    LEARN("Flashcards"),
    PICTURE_MATCH("1. Picture Match"),
    CHOOSE_PICTURE("2. Choose Picture"),
    WORD_RECOGNITION("3. Word Quiz"),
    DRAG_DROP("4. Drag & Drop")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Lesson1VocabularySection(
    speechHelper: SpeechHelper,
    speechState: SpeechState,
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var mode by remember { mutableStateOf(L1VocabMode.LEARN) }

    SectionHeaderCard(
        title = "Lesson 1 Vocabulary",
        arabicInstruction = "تعلّم كلمات الموارد الطبيعية وتدرّب على 4 أنشطة تفاعلية",
        icon = Icons.Filled.MenuBook,
        gradientColors = listOf(NileTeal, Color(0xFF0284C7))
    )

    FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        L1VocabMode.entries.forEach { tab ->
            FilterChip(
                selected = mode == tab,
                onClick = { mode = tab },
                label = { Text(tab.label, fontWeight = FontWeight.Bold) },
                modifier = Modifier.testTag("l1_vocab_mode_${tab.name.lowercase()}")
            )
        }
    }

    when (mode) {
        L1VocabMode.LEARN -> {
            Lesson1Data.vocabulary.forEach { item ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        ResourceIllustration(visual = item.visual, size = 72.dp)
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = item.word,
                                    style = MaterialTheme.typography.titleLarge,
                                    fontWeight = FontWeight.Bold,
                                    color = NileTealDark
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
                                color = MeadowEmerald,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = item.exampleSentence,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        L1VocabMode.PICTURE_MATCH -> {
            Lesson1PictureWordMatchActivity(onComplete = onComplete)
        }

        L1VocabMode.CHOOSE_PICTURE -> {
            Lesson1ChoosePictureActivity(onComplete = onComplete)
        }

        L1VocabMode.WORD_RECOGNITION -> {
            Lesson1WordRecognitionActivity(onComplete = onComplete)
        }

        L1VocabMode.DRAG_DROP -> {
            DragAndDropMatchingBoard(
                boardId = "l1_vocab_dnd",
                title = "Drag & Drop: Natural Resources",
                subtitle = "Drag each natural resource word onto its matching picture and clue (or tap a word then tap a card).",
                items = Lesson1Data.vocabulary.map { item ->
                    MatchPairItem(
                        id = item.id,
                        chipLabel = item.word,
                        targetDescription = item.matchClue,
                        badge = { ResourceIllustration(visual = item.visual, size = 54.dp) }
                    )
                },
                accentColor = NileTeal,
                onAllMatchedCorrectly = onComplete
            )
        }
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = NileTeal),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l1_vocab_next_button")
    ) {
        Text("Continue to Grammar Practice", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}

@Composable
private fun Lesson1PictureWordMatchActivity(onComplete: () -> Unit) {
    var seed by remember { mutableIntStateOf(0) }
    val shuffledWords = remember(seed) { Lesson1Data.vocabulary.shuffled() }
    var selectedPicId by remember(seed) { mutableStateOf<String?>(null) }
    val matchedIds = remember(seed) { mutableStateMapOf<String, Boolean>() }
    var feedback by remember(seed) { mutableStateOf<Pair<Boolean, String>?>(null) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "1. Tap a Picture, then tap its Word",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTeal
                )
                OutlinedButton(onClick = { seed++ }) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Reset")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Pictures column
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Pictures", style = MaterialTheme.typography.labelLarge, color = NileTeal)
                    Lesson1Data.vocabulary.forEach { item ->
                        val isMatched = matchedIds[item.id] == true
                        val isSelected = selectedPicId == item.id
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = when {
                                isMatched -> CorrectGreenBg
                                isSelected -> NileTeal.copy(alpha = 0.16f)
                                else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            },
                            border = BorderStroke(
                                width = if (isSelected || isMatched) 2.dp else 1.dp,
                                color = if (isMatched) CorrectGreenBorder else if (isSelected) NileTeal else Color.Transparent
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("l1_pic_match_pic_${item.id}")
                                .clickable(enabled = !isMatched) { selectedPicId = item.id }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                ResourceIllustration(visual = item.visual, size = 52.dp)
                            }
                        }
                    }
                }

                // Words column
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Words", style = MaterialTheme.typography.labelLarge, color = NileTeal)
                    shuffledWords.forEach { item ->
                        val isMatched = matchedIds[item.id] == true
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = if (isMatched) CorrectGreenBg else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                            border = BorderStroke(
                                1.5.dp,
                                if (isMatched) CorrectGreenBorder else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 72.dp)
                                .testTag("l1_pic_match_word_${item.id}")
                                .clickable(enabled = !isMatched && selectedPicId != null) {
                                    if (selectedPicId == item.id) {
                                        matchedIds[item.id] = true
                                        feedback = true to "Matched! ${item.word} (${item.arabic})"
                                        selectedPicId = null
                                        if (matchedIds.size == Lesson1Data.vocabulary.size) onComplete()
                                    } else {
                                        val chosenPic = Lesson1Data.vocabulary.first { it.id == selectedPicId }
                                        feedback = false to "That picture is ${chosenPic.word}, not ${item.word}. Try again!"
                                    }
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(
                                    text = item.word,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center
                                )
                                if (isMatched) {
                                    Text(
                                        text = item.arabic,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = CorrectGreen
                                    )
                                }
                            }
                        }
                    }
                }
            }

            feedback?.let { (ok, msg) ->
                FeedbackBanner(isCorrect = ok, correctAnswerText = msg)
            }
        }
    }
}

@Composable
private fun Lesson1ChoosePictureActivity(onComplete: () -> Unit) {
    var seed by remember { mutableIntStateOf(0) }
    val rounds = remember(seed) { Lesson1Data.vocabulary.shuffled() }
    var currentIdx by remember(seed) { mutableIntStateOf(0) }
    var pickedId by remember(seed, currentIdx) { mutableStateOf<String?>(null) }
    var score by remember(seed) { mutableIntStateOf(0) }

    val target: Lesson1VocabItem = rounds[currentIdx]
    val options = remember(seed, currentIdx) {
        (listOf(target) + Lesson1Data.vocabulary.filter { it.id != target.id }.shuffled().take(3)).shuffled()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "2. Choose the Correct Picture (${currentIdx + 1}/${rounds.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTeal
                )
                Text("Score: $score", style = MaterialTheme.typography.labelLarge, color = CorrectGreen)
            }

            Surface(
                color = NileTeal.copy(alpha = 0.1f),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Which picture shows:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${target.word} • ${target.arabic}",
                        style = MaterialTheme.typography.headlineSmall,
                        color = NileTealDark,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            // 2x2 grid of illustrated picture options
            for (rowIdx in 0..1) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    for (colIdx in 0..1) {
                        val opt = options[rowIdx * 2 + colIdx]
                        val answered = pickedId != null
                        val isCorrectOpt = opt.id == target.id
                        val isPicked = pickedId == opt.id

                        val bg = when {
                            answered && isCorrectOpt -> CorrectGreenBg
                            answered && isPicked && !isCorrectOpt -> IncorrectRedBg
                            else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                        }
                        val border = when {
                            answered && isCorrectOpt -> CorrectGreenBorder
                            answered && isPicked && !isCorrectOpt -> IncorrectRedBorder
                            else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                        }

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = bg,
                            border = BorderStroke(2.dp, border),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 112.dp)
                                .testTag("l1_choose_pic_${opt.id}")
                                .clickable(enabled = !answered) {
                                    pickedId = opt.id
                                    if (opt.id == target.id) score++
                                    if (currentIdx == rounds.lastIndex) onComplete()
                                }
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                ResourceIllustration(visual = opt.visual, size = 68.dp)
                                if (answered) {
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = opt.word,
                                        style = MaterialTheme.typography.labelLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (pickedId != null) {
                val isCorrect = pickedId == target.id
                FeedbackBanner(
                    isCorrect = isCorrect,
                    correctAnswerText = "${target.word} (${target.arabic})"
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    if (currentIdx < rounds.lastIndex) {
                        Button(
                            onClick = { currentIdx++ },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                        ) {
                            Text("Next Picture")
                        }
                    } else {
                        Button(
                            onClick = { seed++ },
                            modifier = Modifier.weight(1f).heightIn(min = 48.dp)
                        ) {
                            Text("Play Again")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun Lesson1WordRecognitionActivity(onComplete: () -> Unit) {
    var seed by remember { mutableIntStateOf(0) }
    val questions = remember(seed) {
        Lesson1Data.vocabulary.shuffled().map { item ->
            val distractors = Lesson1Data.vocabulary.filter { it.id != item.id }.shuffled().take(3)
            val opts = (listOf(item) + distractors).shuffled()
            McqItem(
                id = "wr_${item.id}",
                question = "Clue: ${item.matchClue}",
                options = opts.map { it.word },
                correctIndex = opts.indexOfFirst { it.id == item.id },
                explanation = "${item.word} (${item.arabic}): ${item.exampleSentence}"
            )
        }
    }
    val selections = remember(seed) { mutableStateMapOf<String, Int>() }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "3. Word Recognition Quiz",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = NileTeal
        )
        OutlinedButton(onClick = { seed++ }) {
            Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(6.dp))
            Text("Shuffle")
        }
    }

    questions.forEach { q ->
        InteractiveMcqCard(
            item = q,
            selectedIndex = selections[q.id],
            onSelect = { idx ->
                selections[q.id] = idx
                if (selections.size == questions.size) onComplete()
            }
        )
    }
}

@Composable
fun Lesson1GrammarSection(
    onComplete: () -> Unit,
    onNextSection: () -> Unit
) {
    var resetKey by remember { mutableIntStateOf(0) }
    val results = remember(resetKey) { mutableStateMapOf<String, Boolean>() }
    val correctCount = results.values.count { it }

    SectionHeaderCard(
        title = "Grammar & Language Practice",
        arabicInstruction = "اقرأ واكتب الصيغة الصحيحة للكلمات بين القوسين",
        icon = Icons.Filled.EditNote,
        gradientColors = listOf(Color(0xFF0F766E), NileTeal)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Read and write the correct form of the words between brackets.",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = NileTealDark
                )
                Text(
                    text = "Solved correctly: $correctCount / ${Lesson1Data.bracketExercises.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NileTeal
                )
            }
            OutlinedButton(
                onClick = { resetKey++ },
                modifier = Modifier.testTag("l1_grammar_reset_all")
            ) {
                Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Reset")
            }
        }
    }

    Lesson1Data.bracketExercises.forEach { ex ->
        InteractiveFillBlankCard(
            id = ex.id,
            promptDisplay = "${ex.number}. ${ex.promptBefore}${ex.bracketWord}${ex.promptAfter}",
            bracketWord = ex.bracketWord,
            correctAnswer = ex.correctAnswer,
            hint = ex.hint,
            resetKey = resetKey,
            onResult = { ok ->
                results[ex.id] = ok
                if (results.size == Lesson1Data.bracketExercises.size) onComplete()
            }
        )
    }

    Button(
        onClick = onNextSection,
        colors = ButtonDefaults.buttonColors(containerColor = NileTeal),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .testTag("l1_grammar_next_button")
    ) {
        Text("Play Lesson 1 Games!", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
    }
    Spacer(modifier = Modifier.height(16.dp))
}
