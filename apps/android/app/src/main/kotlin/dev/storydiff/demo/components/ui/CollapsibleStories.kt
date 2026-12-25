package dev.storydiff.demo.components.ui

import androidx.compose.runtime.Composable
import dev.storydiff.Story
import dev.storydiff.StoryCollection
import dev.storydiff.demo.components.TextKind
import dev.storydiff.demo.components.ThemedText

object CollapsibleStories : StoryCollection("Components/UI/Collapsible") {
    override val stories = listOf(
        Story("Default") { Collapsible("Tap to expand") },
        Story("Long title") { Collapsible("A much longer heading that shows how the title wraps next to the chevron") },
    )

    @Composable
    private fun Collapsible(title: String) {
        Collapsible(title) {
            ThemedText("This content is hidden until the heading is pressed.", type = TextKind.Small)
        }
    }
}
