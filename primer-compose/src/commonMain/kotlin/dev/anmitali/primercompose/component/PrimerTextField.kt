package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    enabled: Boolean = true,
    leadingIcon: ImageVector? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    shape: Shape = RoundedCornerShape(PrimerTheme.radius.default),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val scheme = PrimerTheme.colorScheme
    val isFocused by interactionSource.collectIsFocusedAsState()
    val controlSize = PrimerTheme.controlSizes.medium
    val textStyle = PrimerTheme.typography.body.medium

    val background = if (enabled) scheme.bgColorDefault else scheme.controlBgColorDisabled
    val textColor = if (enabled) scheme.fgColorDefault else scheme.controlFgColorDisabled
    val borderColor = when {
        !enabled -> scheme.controlBorderColorDisabled
        isFocused -> scheme.borderColorAccentEmphasis
        else -> scheme.controlBorderColorRest
    }
    val borderWidth = if (isFocused) PrimerTheme.borderWidth.thick else PrimerTheme.borderWidth.thin

    BasicTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier,
        enabled = enabled,
        singleLine = true,
        textStyle = textStyle.copy(color = textColor),
        cursorBrush = SolidColor(scheme.fgColorDefault),
        keyboardOptions = keyboardOptions,
        keyboardActions = keyboardActions,
        interactionSource = interactionSource,
        decorationBox = { innerTextField ->
            Row(
                modifier = Modifier
                    .defaultMinSize(minHeight = controlSize.size)
                    .background(background, shape)
                    .border(borderWidth, borderColor, shape)
                    .padding(horizontal = controlSize.paddingInline.normal, vertical = controlSize.paddingBlock),
                horizontalArrangement = Arrangement.spacedBy(controlSize.gap),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                if (leadingIcon != null) {
                    PrimerIcon(leadingIcon, contentDescription = null, tint = scheme.fgColorMuted)
                }
                Box(modifier = Modifier.weight(1f)) {
                    if (value.isEmpty()) {
                        BasicText(text = placeholder, style = textStyle.copy(color = scheme.fgColorMuted))
                    }
                    innerTextField()
                }
            }
        },
    )
}
