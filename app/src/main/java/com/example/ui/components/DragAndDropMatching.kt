package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DragIndicator
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.boundsInRoot
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.CorrectGreenBorder
import com.example.ui.theme.IncorrectRed
import com.example.ui.theme.IncorrectRedBg
import com.example.ui.theme.IncorrectRedBorder
import kotlin.math.roundToInt

data class MatchPairItem(
    val id: String,
    val chipLabel: String,
    val targetDescription: String,
    val badge: (@Composable () -> Unit)? = null
)

/**
 * Interactive Drag-and-Drop matching board that supports BOTH:
 * 1) Real touch/mouse Drag-and-Drop onto drop target cards
 * 2) Accessible Tap-to-Select chip -> Tap-to-Drop onto target card
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DragAndDropMatchingBoard(
    boardId: String,
    title: String,
    subtitle: String,
    items: List<MatchPairItem>,
    accentColor: Color,
    onAllMatchedCorrectly: () -> Unit = {}
) {
    var shuffleSeed by remember(boardId) { mutableStateOf(0) }
    val shuffledChips = remember(boardId, shuffleSeed, items) { items.shuffled() }
    val shuffledTargets = remember(boardId, shuffleSeed, items) { items.shuffled() }

    // Map targetId -> placed chipId
    val placements = remember(boardId, shuffleSeed) { mutableStateMapOf<String, String>() }
    var selectedChipId by remember(boardId, shuffleSeed) { mutableStateOf<String?>(null) }
    var checked by remember(boardId, shuffleSeed) { mutableStateOf(false) }

    // Drag tracking in root coordinates
    val targetBounds = remember(boardId, shuffleSeed) { mutableStateMapOf<String, Rect>() }
    val chipOriginBounds = remember(boardId, shuffleSeed) { mutableStateMapOf<String, Rect>() }
    var draggingChipId by remember { mutableStateOf<String?>(null) }
    var dragDelta by remember { mutableStateOf(Offset.Zero) }
    var hoveredTargetId by remember { mutableStateOf<String?>(null) }

    val placedChipIds = placements.values.toSet()

    fun placeChip(targetId: String, chipId: String) {
        // Remove chip from any previous target
        val existingTarget = placements.entries.firstOrNull { it.value == chipId }?.key
        if (existingTarget != null) placements.remove(existingTarget)
        placements[targetId] = chipId
        selectedChipId = null
        checked = false
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        border = BorderStroke(1.dp, accentColor.copy(alpha = 0.28f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = accentColor
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            // Draggable Word Bank
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = accentColor.copy(alpha = 0.08f),
                modifier = Modifier
                    .fillMaxWidth()
                    .zIndex(if (draggingChipId != null) 10f else 1f)
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Drag a word (or tap to pick) • اسحب الكلمة أو اضغط لاختيارها:",
                        style = MaterialTheme.typography.labelMedium,
                        color = accentColor
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        shuffledChips.forEach { chip ->
                            val isPlaced = chip.id in placedChipIds
                            val isSelected = selectedChipId == chip.id
                            val isDragging = draggingChipId == chip.id

                            Box(
                                modifier = Modifier
                                    .zIndex(if (isDragging) 20f else 1f)
                                    .onGloballyPositioned { coords ->
                                        if (!isDragging) {
                                            chipOriginBounds[chip.id] = coords.boundsInRoot()
                                        }
                                    }
                                    .offset {
                                        if (isDragging) {
                                            IntOffset(dragDelta.x.roundToInt(), dragDelta.y.roundToInt())
                                        } else {
                                            IntOffset.Zero
                                        }
                                    }
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = when {
                                        isDragging -> accentColor
                                        isSelected -> accentColor
                                        isPlaced -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                                        else -> MaterialTheme.colorScheme.surface
                                    },
                                    border = BorderStroke(
                                        width = if (isSelected || isDragging) 2.dp else 1.2.dp,
                                        color = if (isPlaced) MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
                                        else accentColor
                                    ),
                                    shadowElevation = if (isDragging) 8.dp else 1.dp,
                                    modifier = Modifier
                                        .heightIn(min = 44.dp)
                                        .testTag("drag_chip_${boardId}_${chip.id}")
                                        .clickable(enabled = !isPlaced) {
                                            selectedChipId = if (selectedChipId == chip.id) null else chip.id
                                        }
                                        .pointerInput(chip.id, isPlaced) {
                                            if (isPlaced) return@pointerInput
                                            detectDragGestures(
                                                onDragStart = {
                                                    draggingChipId = chip.id
                                                    selectedChipId = chip.id
                                                    dragDelta = Offset.Zero
                                                },
                                                onDrag = { change, dragAmount ->
                                                    change.consume()
                                                    dragDelta += dragAmount
                                                    val origin = chipOriginBounds[chip.id]
                                                    if (origin != null) {
                                                        val pointerRoot = origin.center + dragDelta
                                                        hoveredTargetId = targetBounds.entries
                                                            .firstOrNull { it.value.contains(pointerRoot) }
                                                            ?.key
                                                    }
                                                },
                                                onDragEnd = {
                                                    val dropTarget = hoveredTargetId
                                                    if (dropTarget != null) {
                                                        placeChip(dropTarget, chip.id)
                                                    }
                                                    draggingChipId = null
                                                    dragDelta = Offset.Zero
                                                    hoveredTargetId = null
                                                },
                                                onDragCancel = {
                                                    draggingChipId = null
                                                    dragDelta = Offset.Zero
                                                    hoveredTargetId = null
                                                }
                                            )
                                        }
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.DragIndicator,
                                            contentDescription = null,
                                            tint = when {
                                                isDragging || isSelected -> Color.White
                                                isPlaced -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                                else -> accentColor
                                            },
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = chip.chipLabel,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = when {
                                                isDragging || isSelected -> Color.White
                                                isPlaced -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                                                else -> MaterialTheme.colorScheme.onSurface
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Drop Targets
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                shuffledTargets.forEach { target ->
                    val placedChipId = placements[target.id]
                    val placedChip = items.firstOrNull { it.id == placedChipId }
                    val isHovered = hoveredTargetId == target.id
                    val isCorrect = checked && placedChipId == target.id
                    val isWrong = checked && placedChipId != null && placedChipId != target.id

                    val targetBg = when {
                        isCorrect -> CorrectGreenBg
                        isWrong -> IncorrectRedBg
                        isHovered -> accentColor.copy(alpha = 0.18f)
                        selectedChipId != null && placedChip == null -> accentColor.copy(alpha = 0.08f)
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.42f)
                    }
                    val targetBorder = when {
                        isCorrect -> CorrectGreenBorder
                        isWrong -> IncorrectRedBorder
                        isHovered -> accentColor
                        selectedChipId != null && placedChip == null -> accentColor.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = targetBg,
                        border = BorderStroke(if (isHovered || isCorrect || isWrong) 2.dp else 1.2.dp, targetBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .onGloballyPositioned { coords ->
                                targetBounds[target.id] = coords.boundsInRoot()
                            }
                            .testTag("drop_target_${boardId}_${target.id}")
                            .clickable {
                                val pick = selectedChipId
                                if (pick != null) {
                                    placeChip(target.id, pick)
                                } else if (placedChip != null) {
                                    placements.remove(target.id)
                                    checked = false
                                }
                            }
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                target.badge?.invoke()
                                Text(
                                    text = target.targetDescription,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                if (placedChip != null) {
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = when {
                                            isCorrect -> CorrectGreen
                                            isWrong -> IncorrectRed
                                            else -> accentColor
                                        }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            Text(
                                                text = placedChip.chipLabel,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = Color.White
                                            )
                                            if (isCorrect) {
                                                Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = Color.White, modifier = Modifier.size(16.dp))
                                            } else if (isWrong) {
                                                Icon(Icons.Filled.Cancel, contentDescription = "Incorrect", tint = Color.White, modifier = Modifier.size(16.dp))
                                            }
                                        }
                                    }
                                    Text(
                                        text = "Tap to remove",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                } else {
                                    Text(
                                        text = if (selectedChipId != null) "Tap here to drop selected word" else "Drop word here",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = accentColor
                                    )
                                }
                            }

                            AnimatedVisibility(visible = isWrong) {
                                Text(
                                    text = "Correct match: ${target.chipLabel}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = IncorrectRed,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Action row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        placements.clear()
                        selectedChipId = null
                        checked = false
                        shuffleSeed++
                    },
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("match_reset_$boardId")
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Shuffle & Retry")
                }
                Button(
                    onClick = {
                        checked = true
                        val allCorrect = items.all { placements[it.id] == it.id }
                        if (allCorrect) onAllMatchedCorrectly()
                    },
                    enabled = placements.size == items.size,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("match_check_$boardId")
                ) {
                    Text("Check Matches (${placements.size}/${items.size})")
                }
            }

            AnimatedVisibility(visible = checked) {
                val correctCount = items.count { placements[it.id] == it.id }
                val allCorrect = correctCount == items.size
                FeedbackBanner(
                    isCorrect = allCorrect,
                    correctAnswerText = "You matched $correctCount out of ${items.size} correctly! Review the red cards above.",
                    explanation = if (allCorrect) "Awesome! Every item is matched perfectly!" else null
                )
            }
        }
    }
}
