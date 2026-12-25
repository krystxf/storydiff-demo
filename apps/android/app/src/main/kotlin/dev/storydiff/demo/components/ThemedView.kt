package dev.storydiff.demo.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.storydiff.demo.ThemeColor
import dev.storydiff.demo.theme

/** A container filled with one of the theme's background colours. */
@Composable
fun ThemedView(
    modifier: Modifier = Modifier,
    type: ThemeColor = ThemeColor.Background,
    cornerRadius: Dp = 0.dp,
    content: @Composable () -> Unit,
) {
    Box(modifier.background(theme()[type], RoundedCornerShape(cornerRadius))) {
        content()
    }
}
