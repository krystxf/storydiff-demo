package dev.storydiff.demo.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.storydiff.Story
import dev.storydiff.StoryCollection
import dev.storydiff.demo.Spacing
import dev.storydiff.demo.ThemeColor

object ThemedViewStories : StoryCollection("Components/ThemedView") {
    override val stories = listOf(
        Story("Background") { Box(ThemeColor.Background, label = "background") },
        Story("Background element") { Box(ThemeColor.BackgroundElement, label = "backgroundElement") },
        Story("Background selected") { Box(ThemeColor.BackgroundSelected, label = "backgroundSelected") },
    )

    @Composable
    private fun Box(type: ThemeColor, label: String) {
        ThemedView(Modifier.fillMaxWidth(), type = type, cornerRadius = Spacing.three) {
            Box(Modifier.padding(Spacing.four)) { ThemedText(label) }
        }
    }
}
