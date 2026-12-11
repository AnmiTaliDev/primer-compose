package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerNavListItem(
    title: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    count: Int? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    val shape = RoundedCornerShape(PrimerTheme.radius.default)
    val background = if (selected || isHovered) PrimerTheme.colorScheme.bgColorNeutralMuted else Color.Transparent
    val focusColor = if (isFocused) PrimerTheme.colorScheme.borderColorAccentEmphasis else Color.Transparent

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .background(background)
            .border(PrimerTheme.borderWidth.thick, focusColor, shape)
            .selectable(
                selected = selected,
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick,
            )
            .padding(horizontal = PrimerTheme.spacing.space.md, vertical = PrimerTheme.spacing.space.sm),
        horizontalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.space.sm),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        PrimerIcon(icon, contentDescription = null)
        BasicText(
            text = title,
            modifier = Modifier.weight(1f),
            style = PrimerTheme.typography.body.medium.copy(
                color = PrimerTheme.colorScheme.fgColorDefault,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
            ),
        )
        if (count != null) PrimerCounter(count)
    }
}
