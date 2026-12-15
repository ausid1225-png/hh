package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class LiquidGlassColors(
    val isDark: Boolean,
    val backgroundStart: Color,
    val backgroundMid: Color,
    val backgroundEnd: Color,
    val orbEmerald: Color,
    val orbGold: Color,
    val glassFill: Color,
    val glassFillElevated: Color,
    val glassBorderTop: Color,
    val glassBorderBottom: Color,
    val glassSpecularSheen: Color,
    val glassShadow: Color,
    val goldAccent: Color,
    val goldSubtleFill: Color,
    val emeraldAccent: Color,
    val navBarFill: Color,
    val navBarPill: Color
)

private val LightLiquidColors = LiquidGlassColors(
    isDark = false,
    backgroundStart = IvoryCanvas,
    backgroundMid = IvoryWarm,
    backgroundEnd = Color(0xFFEAE3D2),
    orbEmerald = Color(0xFF1A8A65).copy(alpha = 0.14f),
    orbGold = Color(0xFFD9AE58).copy(alpha = 0.18f),
    glassFill = Color.White.copy(alpha = 0.64f),
    glassFillElevated = Color.White.copy(alpha = 0.80f),
    glassBorderTop = Color.White.copy(alpha = 0.92f),
    glassBorderBottom = GoldChampagne.copy(alpha = 0.25f),
    glassSpecularSheen = Color.White.copy(alpha = 0.45f),
    glassShadow = Color(0xFF0B3B2B).copy(alpha = 0.08f),
    goldAccent = GoldChampagne,
    goldSubtleFill = GoldShimmer.copy(alpha = 0.42f),
    emeraldAccent = EmeraldPrimary,
    navBarFill = IvoryPure.copy(alpha = 0.78f),
    navBarPill = EmeraldPrimary.copy(alpha = 0.14f)
)

private val DarkLiquidColors = LiquidGlassColors(
    isDark = true,
    backgroundStart = NightEmeraldBg,
    backgroundMid = Color(0xFF082018),
    backgroundEnd = Color(0xFF04100C),
    orbEmerald = Color(0xFF28A47B).copy(alpha = 0.18f),
    orbGold = Color(0xFFE6C67E).copy(alpha = 0.12f),
    glassFill = NightEmeraldCard.copy(alpha = 0.58f),
    glassFillElevated = Color(0xFF164032).copy(alpha = 0.72f),
    glassBorderTop = Color.White.copy(alpha = 0.22f),
    glassBorderBottom = GoldChampagneLight.copy(alpha = 0.16f),
    glassSpecularSheen = Color.White.copy(alpha = 0.08f),
    glassShadow = Color.Black.copy(alpha = 0.35f),
    goldAccent = GoldChampagneLight,
    goldSubtleFill = GoldChampagne.copy(alpha = 0.18f),
    emeraldAccent = EmeraldLuminance,
    navBarFill = Color(0xFF0B251C).copy(alpha = 0.82f),
    navBarPill = EmeraldLuminance.copy(alpha = 0.20f)
)

val LocalLiquidGlassColors = staticCompositionLocalOf { LightLiquidColors }

private val LightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = IvoryPure,
    primaryContainer = EmeraldSoftTint,
    onPrimaryContainer = EmeraldDeep,
    secondary = GoldChampagne,
    onSecondary = InkEmerald,
    secondaryContainer = GoldShimmer,
    onSecondaryContainer = GoldDeep,
    tertiary = EmeraldLush,
    onTertiary = IvoryPure,
    background = IvoryCanvas,
    onBackground = InkEmerald,
    surface = IvoryPure,
    onSurface = InkEmerald,
    surfaceVariant = IvoryWarm,
    onSurfaceVariant = InkMuted,
    outline = GoldChampagne.copy(alpha = 0.45f)
)

private val DarkColorScheme = darkColorScheme(
    primary = EmeraldLuminance,
    onPrimary = NightEmeraldBg,
    primaryContainer = EmeraldDeep,
    onPrimaryContainer = EmeraldSoftTint,
    secondary = GoldChampagneLight,
    onSecondary = NightEmeraldBg,
    secondaryContainer = Color(0xFF3E3116),
    onSecondaryContainer = GoldShimmer,
    tertiary = EmeraldLush,
    onTertiary = NightIvoryText,
    background = NightEmeraldBg,
    onBackground = NightIvoryText,
    surface = NightEmeraldSurface,
    onSurface = NightIvoryText,
    surfaceVariant = NightEmeraldCard,
    onSurfaceVariant = NightMutedText,
    outline = GoldChampagneLight.copy(alpha = 0.35f)
)

val AthkariShapes = Shapes(
    small = RoundedCornerShape(14.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

enum class ThemeMode {
    SYSTEM, LIGHT, DARK
}

@Composable
fun AthkariTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (isDark) DarkColorScheme else LightColorScheme
    val liquidColors = if (isDark) DarkLiquidColors else LightLiquidColors

    CompositionLocalProvider(LocalLiquidGlassColors provides liquidColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AthkariTypography,
            shapes = AthkariShapes,
            content = content
        )
    }
}
