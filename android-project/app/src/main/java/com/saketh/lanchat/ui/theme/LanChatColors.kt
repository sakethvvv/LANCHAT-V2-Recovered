package com.saketh.lanchat.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

object LanChatColors {
    val DarkBackground = Color(0xFF05070F)
    val DarkBackgroundGlow = Color(0xFF11152B)
    val DarkSurface = Color(0xFF1A1F33)
    val DarkSurfaceVariant = Color(0xFF252B43)
    val DarkPrimary = Color(0xFF4F7CFF)
    val DarkSecondary = Color(0xFF00D9FF)
    val DarkTertiary = Color(0xFF7B61FF)
    val DarkText = Color(0xFFF5F7FF)
    val DarkMutedText = Color(0xFFB8C0D8)
    val DarkBorder = Color(0x40FFFFFF)

    val LightBackground = Color(0xFFF6F9FF)
    val LightBackgroundGlow = Color(0xFFDCEBFA)
    val LightSurface = Color(0xEFFFFFFF)
    val LightSurfaceVariant = Color(0xFFE8EDF3)
    val LightPrimary = Color(0xFF4F7CFF)
    val LightSecondary = Color(0xFF22D3EE)
    val LightTertiary = Color(0xFFA78BFA)
    val LightText = Color(0xFF17212B)
    val LightMutedText = Color(0xFF596775)
    val LightBorder = Color(0x33748190)

    val Success = Color(0xFF54C69A)
    val Warning = Color(0xFFE8B45C)
    val Error = Color(0xFFE87979)
}

val DarkColors = darkColorScheme(
    primary = LanChatColors.DarkPrimary,
    onPrimary = Color(0xFF08213A),
    secondary = LanChatColors.DarkSecondary,
    onSecondary = Color(0xFF092426),
    tertiary = LanChatColors.DarkTertiary,
    onTertiary = Color(0xFF211D55),
    background = LanChatColors.DarkBackground,
    onBackground = LanChatColors.DarkText,
    surface = LanChatColors.DarkSurface,
    onSurface = LanChatColors.DarkText,
    surfaceVariant = LanChatColors.DarkSurfaceVariant,
    onSurfaceVariant = LanChatColors.DarkMutedText,
    outline = Color(0xFF687583),
    outlineVariant = Color(0xFF3A4652),
    error = LanChatColors.Error
)

val LightColors = lightColorScheme(
    primary = LanChatColors.LightPrimary,
    onPrimary = Color.White,
    secondary = LanChatColors.LightSecondary,
    onSecondary = Color.White,
    tertiary = LanChatColors.LightTertiary,
    onTertiary = Color.White,
    background = LanChatColors.LightBackground,
    onBackground = LanChatColors.LightText,
    surface = Color.White,
    onSurface = LanChatColors.LightText,
    surfaceVariant = LanChatColors.LightSurfaceVariant,
    onSurfaceVariant = LanChatColors.LightMutedText,
    outline = Color(0xFF758391),
    outlineVariant = Color(0xFFD1D9E1),
    error = Color(0xFFBA1A1A)
)

@Immutable
data class LanChatGlassPalette(
    val surface: Color,
    val surfaceStrong: Color,
    val border: Color,
    val highlight: Color,
    val success: Color,
    val warning: Color,
    val neutral: Color
)

val DarkGlassPalette = LanChatGlassPalette(
    surface = Color(0xF21A1F33),
    surfaceStrong = Color(0xFC1A1F33),
    border = LanChatColors.DarkBorder,
    highlight = Color(0x14FFFFFF),
    success = LanChatColors.Success,
    warning = LanChatColors.Warning,
    neutral = LanChatColors.DarkMutedText
)

val LightGlassPalette = LanChatGlassPalette(
    surface = LanChatColors.LightSurface,
    surfaceStrong = Color(0xF7FFFFFF),
    border = LanChatColors.LightBorder,
    highlight = Color(0x80FFFFFF),
    success = Color(0xFF268963),
    warning = Color(0xFF9A6500),
    neutral = LanChatColors.LightMutedText
)

val LocalLanChatGlassPalette = staticCompositionLocalOf { LightGlassPalette }
