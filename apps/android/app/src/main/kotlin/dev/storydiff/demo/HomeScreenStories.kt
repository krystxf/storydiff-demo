package dev.storydiff.demo

import dev.storydiff.Story
import dev.storydiff.StoryCollection
import dev.storydiff.StoryLayout

object HomeScreenStories : StoryCollection("Screens/Home") {
    override val stories = listOf(
        Story("Default", layout = StoryLayout.Fullscreen) { HomeScreen() },
    )
}
