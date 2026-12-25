package com.halil.ozel.rolldicegame.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Color(0xFF2459A6),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDCEAFF),
    onPrimaryContainer = Color(0xFF0F2D56),
    secondary = Color(0xFFD97706),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE8C2),
    onSecondaryContainer = Color(0xFF4B2B00),
    tertiary = Color(0xFF0F766E),
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFD8F3EF),
    onTertiaryContainer = Color(0xFF083D39),
    background = Color(0xFFF5F7FB),
    surface = Color.White,
    surfaceVariant = Color(0xFFE8EDF5),
    onSurface = Color(0xFF172033),
    onSurfaceVariant = Color(0xFF5C6678),
    outline = Color(0xFFCAD3E1),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFA9C7FF),
    onPrimary = Color(0xFF0B2E5E),
    primaryContainer = Color(0xFF23477F),
    onPrimaryContainer = Color(0xFFDCEAFF),
    secondary = Color(0xFFFFB95C),
    onSecondary = Color(0xFF462A00),
    secondaryContainer = Color(0xFF643F00),
    onSecondaryContainer = Color(0xFFFFE8C2),
    tertiary = Color(0xFF7FD6CB),
    onTertiary = Color(0xFF003732),
    tertiaryContainer = Color(0xFF0F4F49),
    onTertiaryContainer = Color(0xFFD8F3EF),
    background = Color(0xFF10141C),
    surface = Color(0xFF1A202B),
    surfaceVariant = Color(0xFF2A3240),
    onSurface = Color(0xFFE4E8F0),
    onSurfaceVariant = Color(0xFFB4BDCC),
    outline = Color(0xFF4A5568),
)

@Composable
fun RollDiceTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        content = content,
    )
}
