package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Air
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Cable
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.DirectionsBoat
import androidx.compose.material.icons.filled.Engineering
import androidx.compose.material.icons.filled.Flight
import androidx.compose.material.icons.filled.Grass
import androidx.compose.material.icons.filled.HourglassBottom
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.Landscape
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.LocalGasStation
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.Plumbing
import androidx.compose.material.icons.filled.Terrain
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.data.MineralVisual
import com.example.data.ResourceVisual
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun ResourceIllustration(
    visual: ResourceVisual,
    modifier: Modifier = Modifier,
    size: Dp = 76.dp
) {
    val bgBrush = when (visual) {
        ResourceVisual.WATER -> Brush.linearGradient(listOf(Color(0xFF0EA5E9), Color(0xFF0369A1)))
        ResourceVisual.SUNLIGHT -> Brush.linearGradient(listOf(Color(0xFFFDE047), Color(0xFFF59E0B)))
        ResourceVisual.SOIL -> Brush.linearGradient(listOf(Color(0xFF65A30D), Color(0xFF78350F)))
        ResourceVisual.WIND -> Brush.linearGradient(listOf(Color(0xFF38BDF8), Color(0xFF0D9488)))
        ResourceVisual.MINERALS -> Brush.linearGradient(listOf(Color(0xFF8B5CF6), Color(0xFF4338CA)))
        ResourceVisual.FOSSIL_FUEL -> Brush.linearGradient(listOf(Color(0xFF334155), Color(0xFF0F172A)))
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(20.dp))
            .background(bgBrush),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = this.size.width
            val h = this.size.height
            when (visual) {
                ResourceVisual.WATER -> {
                    // Flowing Nile waves
                    val wave1 = Path().apply {
                        moveTo(0f, h * 0.65f)
                        quadraticTo(w * 0.25f, h * 0.50f, w * 0.5f, h * 0.65f)
                        quadraticTo(w * 0.75f, h * 0.80f, w, h * 0.65f)
                        lineTo(w, h)
                        lineTo(0f, h)
                        close()
                    }
                    drawPath(wave1, Color(0x66BAE6FD))
                    // Bright water drop
                    val drop = Path().apply {
                        moveTo(w * 0.5f, h * 0.16f)
                        cubicTo(w * 0.72f, h * 0.44f, w * 0.74f, h * 0.68f, w * 0.5f, h * 0.72f)
                        cubicTo(w * 0.26f, h * 0.68f, w * 0.28f, h * 0.44f, w * 0.5f, h * 0.16f)
                        close()
                    }
                    drawPath(drop, Color.White)
                    drawCircle(Color(0xFF7DD3FC), radius = w * 0.07f, center = Offset(w * 0.43f, h * 0.50f))
                }
                ResourceVisual.SUNLIGHT -> {
                    val center = Offset(w * 0.5f, h * 0.5f)
                    val innerR = w * 0.24f
                    val outerR = w * 0.39f
                    for (i in 0 until 8) {
                        val angle = (i * 45.0) * PI / 180.0
                        drawLine(
                            color = Color.White,
                            start = Offset(center.x + (innerR * 1.15f) * cos(angle).toFloat(), center.y + (innerR * 1.15f) * sin(angle).toFloat()),
                            end = Offset(center.x + outerR * cos(angle).toFloat(), center.y + outerR * sin(angle).toFloat()),
                            strokeWidth = w * 0.075f,
                            cap = StrokeCap.Round
                        )
                    }
                    drawCircle(Color(0xFFFFFBEB), radius = innerR, center = center)
                    drawCircle(Color(0xFFF59E0B), radius = innerR * 0.72f, center = center)
                }
                ResourceVisual.SOIL -> {
                    // Rich soil mound
                    drawRoundRect(
                        color = Color(0xFF5C2D0C),
                        topLeft = Offset(0f, h * 0.58f),
                        size = Size(w, h * 0.42f),
                        cornerRadius = CornerRadius(12f, 12f)
                    )
                    // Green stem & twin leaves
                    drawLine(
                        color = Color(0xFFD9F99D),
                        start = Offset(w * 0.5f, h * 0.64f),
                        end = Offset(w * 0.5f, h * 0.28f),
                        strokeWidth = w * 0.07f,
                        cap = StrokeCap.Round
                    )
                    val leftLeaf = Path().apply {
                        moveTo(w * 0.5f, h * 0.46f)
                        quadraticTo(w * 0.22f, h * 0.36f, w * 0.28f, h * 0.20f)
                        quadraticTo(w * 0.48f, h * 0.24f, w * 0.5f, h * 0.46f)
                        close()
                    }
                    val rightLeaf = Path().apply {
                        moveTo(w * 0.5f, h * 0.42f)
                        quadraticTo(w * 0.78f, h * 0.32f, w * 0.72f, h * 0.16f)
                        quadraticTo(w * 0.52f, h * 0.22f, w * 0.5f, h * 0.42f)
                        close()
                    }
                    drawPath(leftLeaf, Color(0xFFECFCCB))
                    drawPath(rightLeaf, Color(0xFFBBF7D0))
                }
                ResourceVisual.WIND -> {
                    // Flowing wind ribbons
                    val stroke = Stroke(width = w * 0.08f, cap = StrokeCap.Round)
                    val p1 = Path().apply {
                        moveTo(w * 0.16f, h * 0.36f)
                        lineTo(w * 0.66f, h * 0.36f)
                        quadraticTo(w * 0.82f, h * 0.36f, w * 0.78f, h * 0.22f)
                    }
                    val p2 = Path().apply {
                        moveTo(w * 0.12f, h * 0.54f)
                        lineTo(w * 0.76f, h * 0.54f)
                        quadraticTo(w * 0.88f, h * 0.54f, w * 0.84f, h * 0.68f)
                    }
                    val p3 = Path().apply {
                        moveTo(w * 0.22f, h * 0.72f)
                        lineTo(w * 0.56f, h * 0.72f)
                    }
                    drawPath(p1, Color.White, style = stroke)
                    drawPath(p2, Color(0xFFE0F2FE), style = stroke)
                    drawPath(p3, Color(0xFFCCFBF1), style = stroke)
                }
                ResourceVisual.MINERALS -> {
                    // Faceted crystal cluster
                    val gem = Path().apply {
                        moveTo(w * 0.5f, h * 0.16f)
                        lineTo(w * 0.76f, h * 0.40f)
                        lineTo(w * 0.66f, h * 0.80f)
                        lineTo(w * 0.34f, h * 0.80f)
                        lineTo(w * 0.24f, h * 0.40f)
                        close()
                    }
                    drawPath(gem, Color(0xFFE0E7FF))
                    val innerFacet = Path().apply {
                        moveTo(w * 0.5f, h * 0.16f)
                        lineTo(w * 0.62f, h * 0.42f)
                        lineTo(w * 0.5f, h * 0.80f)
                        lineTo(w * 0.38f, h * 0.42f)
                        close()
                    }
                    drawPath(innerFacet, Color(0xFFC4B5FD))
                    drawCircle(Color(0xFFFDE047), radius = w * 0.06f, center = Offset(w * 0.78f, h * 0.24f))
                }
                ResourceVisual.FOSSIL_FUEL -> {
                    // Oil drop + bright flame
                    val oilDrop = Path().apply {
                        moveTo(w * 0.44f, h * 0.18f)
                        cubicTo(w * 0.68f, h * 0.48f, w * 0.66f, h * 0.78f, w * 0.44f, h * 0.80f)
                        cubicTo(w * 0.22f, h * 0.78f, w * 0.20f, h * 0.48f, w * 0.44f, h * 0.18f)
                        close()
                    }
                    drawPath(oilDrop, Color(0xFF94A3B8))
                    val flame = Path().apply {
                        moveTo(w * 0.68f, h * 0.34f)
                        quadraticTo(w * 0.86f, h * 0.58f, w * 0.68f, h * 0.76f)
                        quadraticTo(w * 0.50f, h * 0.58f, w * 0.68f, h * 0.34f)
                        close()
                    }
                    drawPath(flame, Color(0xFFF59E0B))
                    drawCircle(Color(0xFFFEF08A), radius = w * 0.07f, center = Offset(w * 0.68f, h * 0.62f))
                }
            }
        }
    }
}

@Composable
fun MineralIllustration(
    visual: MineralVisual,
    modifier: Modifier = Modifier,
    size: Dp = 68.dp
) {
    val (colors, icon) = mineralStyle(visual)
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(18.dp))
            .background(Brush.linearGradient(colors)),
        contentAlignment = Alignment.Center
    ) {
        when (visual) {
            MineralVisual.GOLD, MineralVisual.RING -> {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Gleaming gold ring
                    drawCircle(
                        color = Color(0xFFFEF08A),
                        radius = w * 0.26f,
                        center = Offset(w * 0.5f, h * 0.56f),
                        style = Stroke(width = w * 0.11f)
                    )
                    // Top sparkle gem on ring
                    val diamond = Path().apply {
                        moveTo(w * 0.5f, h * 0.14f)
                        lineTo(w * 0.63f, h * 0.28f)
                        lineTo(w * 0.5f, h * 0.38f)
                        lineTo(w * 0.37f, h * 0.28f)
                        close()
                    }
                    drawPath(diamond, Color.White)
                }
            }
            MineralVisual.DIAMOND -> {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    val outer = Path().apply {
                        moveTo(w * 0.26f, h * 0.28f)
                        lineTo(w * 0.74f, h * 0.28f)
                        lineTo(w * 0.86f, h * 0.44f)
                        lineTo(w * 0.5f, h * 0.82f)
                        lineTo(w * 0.14f, h * 0.44f)
                        close()
                    }
                    drawPath(outer, Color(0xFFE0F2FE))
                    val topFacet = Path().apply {
                        moveTo(w * 0.26f, h * 0.28f)
                        lineTo(w * 0.74f, h * 0.28f)
                        lineTo(w * 0.62f, h * 0.44f)
                        lineTo(w * 0.38f, h * 0.44f)
                        close()
                    }
                    drawPath(topFacet, Color.White)
                    drawLine(
                        color = Color(0xFF38BDF8),
                        start = Offset(w * 0.14f, h * 0.44f),
                        end = Offset(w * 0.86f, h * 0.44f),
                        strokeWidth = 3f
                    )
                }
            }
            MineralVisual.COPPER -> {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = this.size.width
                    val h = this.size.height
                    // Coiled copper rings
                    for (i in 0..2) {
                        drawCircle(
                            color = if (i == 1) Color(0xFFFFEDD5) else Color(0xFFFDBA74),
                            radius = w * (0.30f - i * 0.07f),
                            center = Offset(w * 0.5f, h * 0.5f),
                            style = Stroke(width = w * 0.06f)
                        )
                    }
                    drawCircle(Color.White, radius = w * 0.07f, center = Offset(w * 0.5f, h * 0.5f))
                }
            }
            else -> {
                Icon(
                    imageVector = icon,
                    contentDescription = visual.name.lowercase().replace('_', ' '),
                    tint = Color.White,
                    modifier = Modifier.size(size * 0.54f)
                )
            }
        }
    }
}

private fun mineralStyle(visual: MineralVisual): Pair<List<Color>, ImageVector> = when (visual) {
    MineralVisual.GOLD -> listOf(Color(0xFFF59E0B), Color(0xFFB45309)) to Icons.Filled.MonetizationOn
    MineralVisual.DIAMOND -> listOf(Color(0xFF38BDF8), Color(0xFF1D4ED8)) to Icons.Filled.Diamond
    MineralVisual.COPPER -> listOf(Color(0xFFEA580C), Color(0xFF9A3412)) to Icons.Filled.Cable
    MineralVisual.IRON -> listOf(Color(0xFF64748B), Color(0xFF334155)) to Icons.Filled.Construction
    MineralVisual.MINERAL_RESOURCES -> listOf(Color(0xFF7C3AED), Color(0xFF4338CA)) to Icons.Filled.Layers
    MineralVisual.ELECTRICAL_WIRES -> listOf(Color(0xFFF97316), Color(0xFFC2410C)) to Icons.Filled.Cable
    MineralVisual.MINERS -> listOf(Color(0xFFD97706), Color(0xFF78350F)) to Icons.Filled.Engineering
    MineralVisual.COINS -> listOf(Color(0xFFEAB308), Color(0xFFA16207)) to Icons.Filled.MonetizationOn
    MineralVisual.TOOLS -> listOf(Color(0xFF475569), Color(0xFF1E293B)) to Icons.Filled.Build
    MineralVisual.PIPES -> listOf(Color(0xFF0E7490), Color(0xFF155E75)) to Icons.Filled.Plumbing
    MineralVisual.NON_RENEWABLE -> listOf(Color(0xFFDC2626), Color(0xFF991B1B)) to Icons.Filled.HourglassBottom
    MineralVisual.RING -> listOf(Color(0xFFF59E0B), Color(0xFFB45309)) to Icons.Filled.AutoAwesome
    MineralVisual.AIRPLANE -> listOf(Color(0xFF0284C7), Color(0xFF1E40AF)) to Icons.Filled.Flight
    MineralVisual.HIDDEN_TREASURES -> listOf(Color(0xFFD97706), Color(0xFF92400E)) to Icons.Filled.AutoAwesome
    MineralVisual.MATERIALS -> listOf(Color(0xFF0D9488), Color(0xFF115E59)) to Icons.Filled.Inventory2
    MineralVisual.SHIP -> listOf(Color(0xFF0369A1), Color(0xFF0C4A6E)) to Icons.Filled.DirectionsBoat
    MineralVisual.BRIDGE -> listOf(Color(0xFF475569), Color(0xFF0F172A)) to Icons.Filled.Landscape
    MineralVisual.EASTERN_DESERT -> listOf(Color(0xFFD97706), Color(0xFF9A3412)) to Icons.Filled.Terrain
    MineralVisual.SPARKLE -> listOf(Color(0xFFF59E0B), Color(0xFFD97706)) to Icons.Filled.AutoAwesome
}
