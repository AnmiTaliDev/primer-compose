package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerBox(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    val shape = RoundedCornerShape(PrimerTheme.radius.default)
    Column(
        modifier = modifier
            .border(PrimerTheme.borderWidth.thin, PrimerTheme.colorScheme.borderColorDefault, shape)
            .padding(PrimerTheme.borderWidth.thin)
            .clip(shape),
        content = content,
    )
}

@Composable
fun PrimerDivider(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(PrimerTheme.borderWidth.thin)
            .background(PrimerTheme.colorScheme.borderColorDefault),
    )
}

@Composable
fun PrimerActionRow(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    selected: Boolean = false,
    content: @Composable ColumnScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    val background = when {
        isPressed -> PrimerTheme.colorScheme.controlBgColorHover
        selected || isHovered -> PrimerTheme.colorScheme.bgColorMuted
        else -> Color.Transparent
    }
    val focusColor = if (isFocused) PrimerTheme.colorScheme.borderColorAccentEmphasis else Color.Transparent
    val markerColor = if (selected) PrimerTheme.colorScheme.borderColorAccentEmphasis else Color.Transparent
    val markerWidth = PrimerTheme.borderWidth.thicker

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(background)
            .drawBehind { drawRect(markerColor, size = Size(markerWidth.toPx(), size.height)) }
            .border(PrimerTheme.borderWidth.thick, focusColor)
            .clickable(interactionSource = interactionSource, indication = null, onClick = onClick)
            .padding(PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
        content = content,
    )
}
