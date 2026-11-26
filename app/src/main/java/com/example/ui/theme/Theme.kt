package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = NileTeal,
    onPrimary = Color.White,
    primaryContainer = NileTealLight,
    onPrimaryContainer = NileTealDark,
    secondary = DesertGold,
    onSecondary = Color.White,
    secondaryContainer = DesertGoldLight,
    onSecondaryContainer = DesertGoldDark,
    tertiary = MeadowEmerald,
    onTertiary = Color.White,
    tertiaryContainer = MeadowEmeraldLight,
    onTertiaryContainer = Color(0xFF064E3B),
    background = WarmCream,
    onBackground = InkSlate,
    surface = CardWhite,
    onSurface = InkSlate,
    surfaceVariant = SoftSand,
    onSurfaceVariant = MutedSlate,
    outline = Color(0xFFD6CBB8),
    error = IncorrectRed,
    onError = Color.White,
    errorContainer = IncorrectRedBg,
    onErrorContainer = Color(0xFF7F1D1D)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF38BDF8),
    onPrimary = Color(0xFF062C3B),
    primaryContainer = Color(0xFF0E4D64),
    onPrimaryContainer = NileTealLight,
    secondary = Color(0xFFFBBF24),
    onSecondary = Color(0xFF451A03),
    secondaryContainer = Color(0xFF78350F),
    onSecondaryContainer = DesertGoldLight,
    tertiary = Color(0xFF34D399),
    onTertiary = Color(0xFF022C22),
    tertiaryContainer = Color(0xFF065F46),
    onTertiaryContainer = MeadowEmeraldLight,
    background = DarkCanvas,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = DarkSurfaceHigh,
    onSurfaceVariant = DarkTextSecondary,
    outline = Color(0xFF384B5E),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = IncorrectRedBg
)

val AppShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Composable
fun OurWorldTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
