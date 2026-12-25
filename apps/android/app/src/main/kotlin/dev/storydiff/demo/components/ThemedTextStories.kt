package dev.storydiff.demo.components

import dev.storydiff.Story
import dev.storydiff.StoryCollection
import dev.storydiff.demo.ThemeColor

object ThemedTextStories : StoryCollection("Components/ThemedText") {
    private const val SENTENCE = "The quick brown fox jumps over the lazy dog"

    override val stories = listOf(
        Story("Default") { ThemedText(SENTENCE) },
        Story("Title") { ThemedText("Title", type = TextKind.Title) },
        Story("Subtitle") { ThemedText("Subtitle", type = TextKind.Subtitle) },
        Story("Small") { ThemedText(SENTENCE, type = TextKind.Small) },
        Story("Small bold") { ThemedText(SENTENCE, type = TextKind.SmallBold) },
        Story("Link") { ThemedText("Link", type = TextKind.Link) },
        Story("Link primary") { ThemedText("Primary link", type = TextKind.LinkPrimary) },
        Story("Code") { ThemedText("npx expo start", type = TextKind.Code) },
        Story("Secondary") { ThemedText(SENTENCE, themeColor = ThemeColor.TextSecondary) },
    )
}
