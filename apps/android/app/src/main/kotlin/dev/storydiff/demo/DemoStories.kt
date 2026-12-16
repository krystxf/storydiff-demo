package dev.storydiff.demo

import dev.storydiff.StoryCatalog
import dev.storydiff.demo.components.HintRowStories
import dev.storydiff.demo.components.ThemedTextStories
import dev.storydiff.demo.components.ThemedViewStories
import dev.storydiff.demo.components.ui.CollapsibleStories

/** Every story of the app: captured by StorydiffTest, browsed in StoryBrowser. */
val DemoStories = StoryCatalog(
    HintRowStories,
    ThemedTextStories,
    ThemedViewStories,
    CollapsibleStories,
    HomeScreenStories,
)
