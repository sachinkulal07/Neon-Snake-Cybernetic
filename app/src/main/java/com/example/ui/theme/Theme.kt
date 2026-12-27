package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val AetherDarkColorScheme =
  darkColorScheme(
    primary = AetherCyan,
    onPrimary = AetherDeepBg,
    secondary = AetherMagenta,
    onSecondary = AetherTextMain,
    tertiary = AetherPurple,
    background = AetherDeepBg,
    onBackground = AetherTextMain,
    surface = AetherSurface,
    onSurface = AetherTextMain,
    onSurfaceVariant = AetherTextMuted,
  )

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
  MaterialTheme(colorScheme = AetherDarkColorScheme, typography = Typography, content = content)
}
