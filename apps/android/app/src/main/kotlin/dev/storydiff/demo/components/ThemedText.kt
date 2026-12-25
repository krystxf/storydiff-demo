package dev.storydiff.demo.components

import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.PlatformTextStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import dev.storydiff.demo.Colors
import dev.storydiff.demo.ThemeColor
import dev.storydiff.demo.theme

/** The demo's text styles. */
enum class TextKind { Default, Title, Small, SmallBold, Subtitle, Link, LinkPrimary, Code }

/** Text in one of the demo's text styles, coloured from the theme. */
@Composable
fun ThemedText(
    text: String,
    modifier: Modifier = Modifier,
    type: TextKind = TextKind.Default,
    themeColor: ThemeColor? = null,
    textAlign: TextAlign = TextAlign.Start,
) {
    val color = if (type == TextKind.LinkPrimary) Colors.accent else theme()[themeColor ?: ThemeColor.Text]
    BasicText(text, modifier, style = textStyle(type).copy(color = color, textAlign = textAlign))
}

private fun textStyle(kind: TextKind): TextStyle = when (kind) {
    TextKind.Small -> style(14, 20, FontWeight.Medium)
    TextKind.SmallBold -> style(14, 20, FontWeight.Bold)
    TextKind.Default -> style(16, 24, FontWeight.Medium)
    TextKind.Title -> style(48, 52, FontWeight.SemiBold)
    TextKind.Subtitle -> style(32, 44, FontWeight.SemiBold)
    TextKind.Link, TextKind.LinkPrimary -> style(14, 30, FontWeight.Normal)
    TextKind.Code -> style(12, null, FontWeight.Medium, FontFamily.Monospace)
}

private fun style(size: Int, lineHeight: Int?, weight: FontWeight, family: FontFamily = FontFamily.Default) = TextStyle(
    fontSize = size.sp,
    // React Native's lineHeight: each line is `lineHeight` tall, the text centred in it.
    lineHeight = lineHeight?.sp ?: TextUnit.Unspecified,
    lineHeightStyle = LineHeightStyle(LineHeightStyle.Alignment.Center, LineHeightStyle.Trim.None),
    platformStyle = PlatformTextStyle(includeFontPadding = false),
    fontWeight = weight,
    fontFamily = family,
)
