package dev.storydiff.demo.components.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import dev.storydiff.demo.Spacing
import dev.storydiff.demo.ThemeColor
import dev.storydiff.demo.components.TextKind
import dev.storydiff.demo.components.ThemedText
import dev.storydiff.demo.components.ThemedView
import dev.storydiff.demo.theme

/** A heading with a chevron that shows or hides its content when tapped. */
@Composable
fun Collapsible(title: String, modifier: Modifier = Modifier, initiallyOpen: Boolean = false, content: @Composable () -> Unit) {
    var isOpen by rememberSaveable { mutableStateOf(initiallyOpen) }
    val rotation by animateFloatAsState(if (isOpen) -90f else 90f, tween(200), label = "chevron")
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val colors = theme()

    Column(modifier.background(colors.background)) {
        Row(
            Modifier
                .alpha(if (pressed) 0.7f else 1f)
                .clickable(interaction, indication = null) { isOpen = !isOpen },
            horizontalArrangement = Arrangement.spacedBy(Spacing.two),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            ThemedView(type = ThemeColor.BackgroundElement, cornerRadius = 12.dp) {
                Box(Modifier.size(Spacing.four), contentAlignment = Alignment.Center) {
                    Chevron(Modifier.size(10.dp).rotate(rotation))
                }
            }
            ThemedText(title, type = TextKind.Small)
        }
        AnimatedVisibility(isOpen, enter = fadeIn(tween(200)), exit = fadeOut(tween(200))) {
            ThemedView(
                Modifier.padding(top = Spacing.three, start = Spacing.four).fillMaxWidth(),
                type = ThemeColor.BackgroundElement,
                cornerRadius = Spacing.three,
            ) {
                Box(Modifier.padding(Spacing.four)) { content() }
            }
        }
    }
}

/** A right-pointing chevron, like SF Symbols' chevron.right. */
@Composable
private fun Chevron(modifier: Modifier = Modifier) {
    val color = theme().text
    Canvas(modifier) {
        val stroke = 2.dp.toPx()
        val left = size.width * 0.3f
        val right = size.width * 0.7f
        drawLine(color, Offset(left, 0f), Offset(right, size.height / 2), stroke, StrokeCap.Round)
        drawLine(color, Offset(right, size.height / 2), Offset(left, size.height), stroke, StrokeCap.Round)
    }
}
