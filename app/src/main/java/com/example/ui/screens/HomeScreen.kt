package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.core.AppProgressState
import com.example.core.LessonProgress
import com.example.data.Lesson1Data
import com.example.data.Lesson2Data
import com.example.ui.theme.DesertGold
import com.example.ui.theme.DesertGoldDark
import com.example.ui.theme.MeadowEmerald
import com.example.ui.theme.NileTeal
import com.example.ui.theme.NileTealDark

@Composable
fun HomeScreen(
    progressState: AppProgressState,
    onOpenLesson1: () -> Unit,
    onOpenLesson2: () -> Unit,
    onResetLesson1: () -> Unit,
    onResetLesson2: () -> Unit
) {
    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 960.dp)
            ) {
                val isWide = maxWidth >= 680.dp
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp)
                ) {
                    // Hero Banner Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(28.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(if (isWide) 240.dp else 210.dp)
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_home_hero_1795719976170),
                                contentDescription = "Illustration of Egypt's Nile River natural resources and Eastern Desert minerals",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                Color(0x330F172A),
                                                Color(0xCC0F172A)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(20.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    color = DesertGold,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.School,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "UNIT 5 • PRIMARY 5",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = Color.White,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                                Text(
                                    text = "OUR WORLD, OUR RESOURCES",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "الوحدة الخامسة: عالمنا ومواردنا • Choose a lesson to start learning!",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f)
                                )
                            }
                        }
                    }

                    // Friendly Welcome Tip
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = DesertGold,
                                modifier = Modifier.size(26.dp)
                            )
                            Column {
                                Text(
                                    text = "Two Independent Learning Modules",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Each lesson has its own vocabulary, grammar, games, homework, and separate score tracker. اختر الدرس الذي تريد دراسته.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Two Large Independent Lesson Cards
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            LessonModuleCard(
                                tag = "LESSON 1",
                                title = "THE GIFTS OF NATURE",
                                arabicTitle = "هبات الطبيعة",
                                description = "Explore water, sunlight, wind, soil, minerals, and fossil fuels with picture matching, grammar practice, 4 fun games, homework, and a final test.",
                                bannerRes = R.drawable.img_lesson1_nature_1795719977710,
                                bannerDescription = "Lesson 1 Gifts of Nature illustration",
                                icon = Icons.Filled.Eco,
                                primaryColor = NileTeal,
                                secondaryColor = MeadowEmerald,
                                progress = progressState.lesson1,
                                totalSections = Lesson1Data.sectionIds.size,
                                cardTestTag = "home_lesson1_card",
                                buttonTestTag = "open_lesson1_button",
                                onOpen = onOpenLesson1,
                                onReset = onResetLesson1,
                                modifier = Modifier.weight(1f)
                            )
                            LessonModuleCard(
                                tag = "LESSON 2",
                                title = "METALS AND MINERALS IN OUR WORLD",
                                arabicTitle = "المعادن والثروات المعدنية في عالمنا",
                                description = "Discover Hidden Treasures (gold, diamond, copper, iron), read & listen, master Comparative Adjectives, practice 13+ quiz questions, write about Egypt, and take the final test.",
                                bannerRes = R.drawable.img_lesson2_minerals_1795719978473,
                                bannerDescription = "Lesson 2 Metals and Minerals illustration",
                                icon = Icons.Filled.Diamond,
                                primaryColor = DesertGold,
                                secondaryColor = DesertGoldDark,
                                progress = progressState.lesson2,
                                totalSections = Lesson2Data.sectionIds.size,
                                cardTestTag = "home_lesson2_card",
                                buttonTestTag = "open_lesson2_button",
                                onOpen = onOpenLesson2,
                                onReset = onResetLesson2,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    } else {
                        LessonModuleCard(
                            tag = "LESSON 1",
                            title = "THE GIFTS OF NATURE",
                            arabicTitle = "هبات الطبيعة",
                            description = "Explore water, sunlight, wind, soil, minerals, and fossil fuels with picture matching, grammar practice, 4 fun games, homework, and a final test.",
                            bannerRes = R.drawable.img_lesson1_nature_1795719977710,
                            bannerDescription = "Lesson 1 Gifts of Nature illustration",
                            icon = Icons.Filled.Eco,
                            primaryColor = NileTeal,
                            secondaryColor = NileTealDark,
                            progress = progressState.lesson1,
                            totalSections = Lesson1Data.sectionIds.size,
                            cardTestTag = "home_lesson1_card",
                            buttonTestTag = "open_lesson1_button",
                            onOpen = onOpenLesson1,
                            onReset = onResetLesson1
                        )
                        LessonModuleCard(
                            tag = "LESSON 2",
                            title = "METALS AND MINERALS IN OUR WORLD",
                            arabicTitle = "المعادن والثروات المعدنية في عالمنا",
                            description = "Discover Hidden Treasures (gold, diamond, copper, iron), read & listen, master Comparative Adjectives, practice 13+ quiz questions, write about Egypt, and take the final test.",
                            bannerRes = R.drawable.img_lesson2_minerals_1795719978473,
                            bannerDescription = "Lesson 2 Metals and Minerals illustration",
                            icon = Icons.Filled.Diamond,
                            primaryColor = DesertGold,
                            secondaryColor = DesertGoldDark,
                            progress = progressState.lesson2,
                            totalSections = Lesson2Data.sectionIds.size,
                            cardTestTag = "home_lesson2_card",
                            buttonTestTag = "open_lesson2_button",
                            onOpen = onOpenLesson2,
                            onReset = onResetLesson2
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun LessonModuleCard(
    tag: String,
    title: String,
    arabicTitle: String,
    description: String,
    bannerRes: Int,
    bannerDescription: String,
    icon: ImageVector,
    primaryColor: Color,
    secondaryColor: Color,
    progress: LessonProgress,
    totalSections: Int,
    cardTestTag: String,
    buttonTestTag: String,
    onOpen: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    val completedCount = progress.completedSections.size.coerceAtMost(totalSections)
    val completionFraction = if (totalSections > 0) completedCount.toFloat() / totalSections.toFloat() else 0f

    Card(
        onClick = onOpen,
        modifier = modifier
            .fillMaxWidth()
            .testTag(cardTestTag),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        border = BorderStroke(1.5.dp, primaryColor.copy(alpha = 0.35f))
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(156.dp)
            ) {
                Image(
                    painter = painterResource(id = bannerRes),
                    contentDescription = bannerDescription,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(Color.Transparent, Color(0xBB0F172A))
                            )
                        )
                )
                Surface(
                    color = primaryColor,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                        Text(
                            text = tag,
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                }

                if (progress.finalTestTaken) {
                    Surface(
                        color = Color(0xEE15803D),
                        shape = RoundedCornerShape(50),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = "Best Test: ${progress.bestPercentage}%",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(14.dp)
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = arabicTitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Independent Progress Bar
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Module Progress: $completedCount / $totalSections sections",
                            style = MaterialTheme.typography.labelMedium,
                            color = primaryColor,
                            fontWeight = FontWeight.Bold
                        )
                        if (completedCount > 0 || progress.finalTestTaken) {
                            IconButton(
                                onClick = onReset,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Refresh,
                                    contentDescription = "Reset $tag progress",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                    LinearProgressIndicator(
                        progress = { completionFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50)),
                        color = primaryColor,
                        trackColor = primaryColor.copy(alpha = 0.16f)
                    )
                }

                Button(
                    onClick = onOpen,
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(vertical = 13.dp, horizontal = 18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag(buttonTestTag)
                ) {
                    Text(
                        text = "Start $tag",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
