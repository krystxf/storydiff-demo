package dev.storydiff.demo.components

import dev.storydiff.Story
import dev.storydiff.StoryCollection

object HintRowStories : StoryCollection("Components/HintRow") {
    override val stories = listOf(
        Story("Default") { HintRow() },
        Story("Custom content") { HintRow(title = "Open Storybook", hint = "npm run storybook") },
    )
}
