package dev.storydiff.demo

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import dev.storydiff.demo.components.HintRow
import dev.storydiff.demo.components.TextKind
import dev.storydiff.demo.components.ThemedText
import dev.storydiff.demo.components.ThemedView

@Composable
fun HomeScreen(onOpenStories: () -> Unit = {}) {
    val colors = theme()
    Box(Modifier.fillMaxSize().background(colors.background), contentAlignment = Alignment.TopCenter) {
        Column(
            Modifier
                .widthIn(max = 800.dp)
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(start = Spacing.four, end = Spacing.four, bottom = Spacing.three),
            verticalArrangement = Arrangement.spacedBy(Spacing.three),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Column(
                Modifier.weight(1f).padding(horizontal = Spacing.four),
                verticalArrangement = Arrangement.spacedBy(Spacing.four, Alignment.CenterVertically),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Logo(Modifier.size(64.dp))
                ThemedText("Welcome to Storydiff", type = TextKind.Title, textAlign = TextAlign.Center)
            }

            ThemedText("GET STARTED", type = TextKind.Code)

            ThemedView(Modifier.fillMaxWidth(), type = ThemeColor.BackgroundElement, cornerRadius = Spacing.four) {
                Column(
                    Modifier.padding(horizontal = Spacing.three, vertical = Spacing.four),
                    verticalArrangement = Arrangement.spacedBy(Spacing.three),
                ) {
                    HintRow(title = "Try editing") { ThemedText("HomeScreen.kt", type = TextKind.Code) }
                    HintRow(title = "Add stories") { ThemedText("*Stories.kt", type = TextKind.Code) }
                    HintRow(title = "Capture") { ThemedText("am instrument", type = TextKind.Code) }
                }
            }

            ThemedText("Open stories", Modifier.clickable(onClick = onOpenStories), type = TextKind.LinkPrimary)
        }
    }
}

/** Three stacked layers, like SF Symbols' square.stack.3d.up.fill. */
@Composable
private fun Logo(modifier: Modifier = Modifier) {
    Canvas(modifier) {
        val layer = Size(size.width * 0.8f, size.height * 0.24f)
        val radius = CornerRadius(layer.height * 0.3f)
        val x = (size.width - layer.width) / 2
        for ((i, alpha) in listOf(0.45f, 0.7f, 1f).withIndex()) {
            val y = size.height * (0.12f + 0.26f * i)
            drawRoundRect(Colors.accent.copy(alpha = alpha), Offset(x, y), layer, radius)
        }
    }
}
