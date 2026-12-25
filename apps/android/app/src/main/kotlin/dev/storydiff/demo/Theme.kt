package dev.storydiff.demo

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * The demo's colours and spacing: the same values as the Expo demo's `src/constants/theme.ts`
 * and the SwiftUI demo's `Theme.swift`, so the demos look and diff alike.
 */
enum class ThemeColor { Text, Background, BackgroundElement, BackgroundSelected, TextSecondary }

class ThemeColors(
    val text: Color,
    val background: Color,
    val backgroundElement: Color,
    val backgroundSelected: Color,
    val textSecondary: Color,
) {
    operator fun get(color: ThemeColor): Color = when (color) {
        ThemeColor.Text -> text
        ThemeColor.Background -> background
        ThemeColor.BackgroundElement -> backgroundElement
        ThemeColor.BackgroundSelected -> backgroundSelected
        ThemeColor.TextSecondary -> textSecondary
    }
}

object Colors {
    val light = ThemeColors(
        text = Color(0xFF000000),
        background = Color(0xFFFFFFFF),
        backgroundElement = Color(0xFFF0F0F3),
        backgroundSelected = Color(0xFFE0E1E6),
        textSecondary = Color(0xFF60646C),
    )

    val dark = ThemeColors(
        text = Color(0xFFFFFFFF),
        background = Color(0xFF000000),
        backgroundElement = Color(0xFF212225),
        backgroundSelected = Color(0xFF2E3135),
        textSecondary = Color(0xFFB0B4BA),
    )

    val accent = Color(0xFF3C87F7)
}

object Spacing {
    val half = 2.dp
    val one = 4.dp
    val two = 8.dp
    val three = 16.dp
    val four = 24.dp
    val five = 32.dp
    val six = 64.dp
}

/** The current theme's colours, like the Expo demo's `useTheme()`. */
@Composable
fun theme(): ThemeColors = if (isSystemInDarkTheme()) Colors.dark else Colors.light
