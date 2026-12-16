package dev.storydiff.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import dev.storydiff.StoryBrowser

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var showsStories by rememberSaveable { mutableStateOf(false) }
            if (showsStories) {
                StoryBrowser(DemoStories, onClose = { showsStories = false })
            } else {
                HomeScreen(onOpenStories = { showsStories = true })
            }
        }
    }
}
