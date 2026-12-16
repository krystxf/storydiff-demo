package dev.storydiff.demo

import androidx.compose.ui.test.junit4.v2.createComposeRule
import dev.storydiff.StoryCapture
import org.junit.Rule
import org.junit.Test

/** Renders every story to PNGs. Run by the krystxf/storydiff/android action. */
class StorydiffTest {
    @get:Rule
    val compose = createComposeRule()

    @Test
    fun stories() = StoryCapture.run(compose, DemoStories)
}
