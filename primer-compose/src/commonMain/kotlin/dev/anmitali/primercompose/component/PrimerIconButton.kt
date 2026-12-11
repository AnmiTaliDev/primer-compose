package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.Role
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerIconButton(
    icon: ImageVector,
    contentDescription: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()
    val shape = RoundedCornerShape(PrimerTheme.radius.default)
    val background = when {
        isPressed -> PrimerTheme.colorScheme.controlBgColorActive
        isHovered -> PrimerTheme.colorScheme.bgColorNeutralMuted
        else -> Color.Transparent
    }
    val focusColor = if (isFocused) PrimerTheme.colorScheme.borderColorAccentEmphasis else Color.Transparent

    Box(
        modifier = modifier
            .size(PrimerTheme.controlSizes.large.size)
            .clip(shape)
            .background(background)
            .border(PrimerTheme.borderWidth.thick, focusColor, shape)
            .clickable(interactionSource = interactionSource, indication = null, role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        PrimerIcon(icon, contentDescription = contentDescription)
    }
}
