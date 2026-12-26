package dev.storydiff.demo.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import dev.storydiff.demo.Spacing
import dev.storydiff.demo.ThemeColor

/** A label with a hint in a highlighted snippet on the right. */
@Composable
fun HintRow(modifier: Modifier = Modifier, title: String = "Try editing", hint: @Composable () -> Unit) {
    Row(modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.two), verticalAlignment = Alignment.Top) {
        ThemedText(title, Modifier.weight(1f), type = TextKind.Small)
        ThemedView(type = ThemeColor.BackgroundSelected, cornerRadius = Spacing.two) {
            Box(Modifier.padding(vertical = Spacing.half, horizontal = Spacing.three)) {
                hint()
            }
        }
    }
}

@Composable
fun HintRow(modifier: Modifier = Modifier, title: String = "Try editing", hint: String = "app/index.tsx") {
    HintRow(modifier, title) { ThemedText(hint, themeColor = ThemeColor.TextSecondary) }
}
