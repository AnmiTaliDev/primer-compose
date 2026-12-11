package dev.anmitali.primercompose.component

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.AnimationVector4D
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextAlign
import dev.anmitali.primercompose.PrimerTheme
import dev.anmitali.primercompose.token.PrimerBaseColorLight
import dev.anmitali.primercompose.token.PrimerColorScheme
import dev.anmitali.primercompose.token.primerAnimationDuration

enum class PrimerButtonVariant {
    Default,
    Primary,
    Danger,
}

private data class PrimerButtonPalette(
    val bgRest: Color,
    val bgHover: Color,
    val bgPressed: Color,
    val bgDisabled: Color,
    val fgRest: Color,
    val fgActive: Color,
    val fgDisabled: Color,
    val border: Color,
    val borderDisabled: Color,
)

private fun defaultPalette(scheme: PrimerColorScheme): PrimerButtonPalette = PrimerButtonPalette(
    bgRest = scheme.controlBgColorRest,
    bgHover = scheme.controlBgColorHover,
    bgPressed = scheme.controlBgColorActive,
    bgDisabled = scheme.controlBgColorDisabled,
    fgRest = scheme.controlFgColorRest,
    fgActive = scheme.controlFgColorRest,
    fgDisabled = scheme.controlFgColorDisabled,
    border = scheme.controlBorderColorRest,
    borderDisabled = scheme.controlBorderColorDisabled,
)

private fun primaryPalette(scheme: PrimerColorScheme, isDark: Boolean): PrimerButtonPalette = if (isDark) {
    PrimerButtonPalette(
        bgRest = scheme.bgColorSuccessEmphasis,
        bgHover = Color(0xFF29903B),
        bgPressed = Color(0xFF2E9A40),
        bgDisabled = Color(0xFF105823),
        fgRest = scheme.fgColorOnEmphasis,
        fgActive = scheme.fgColorOnEmphasis,
        fgDisabled = scheme.fgColorOnEmphasis,
        border = Color.Transparent,
        borderDisabled = Color.Transparent,
    )
} else {
    PrimerButtonPalette(
        bgRest = scheme.bgColorSuccessEmphasis,
        bgHover = Color(0xFF1C8139),
        bgPressed = Color(0xFF197935),
        bgDisabled = Color(0xFF95D8A6),
        fgRest = scheme.fgColorOnEmphasis,
        fgActive = scheme.fgColorOnEmphasis,
        fgDisabled = scheme.fgColorOnEmphasis,
        border = Color.Transparent,
        borderDisabled = Color.Transparent,
    )
}

private fun dangerPalette(scheme: PrimerColorScheme, isDark: Boolean): PrimerButtonPalette = if (isDark) {
    PrimerButtonPalette(
        bgRest = scheme.controlBgColorRest,
        bgHover = scheme.bgColorDangerEmphasis,
        bgPressed = scheme.bgColorDangerEmphasis,
        bgDisabled = scheme.controlBgColorDisabled,
        fgRest = Color(0xFFFA5E55),
        fgActive = scheme.fgColorOnEmphasis,
        fgDisabled = scheme.controlFgColorDisabled,
        border = scheme.controlBorderColorRest,
        borderDisabled = scheme.controlBorderColorDisabled,
    )
} else {
    PrimerButtonPalette(
        bgRest = scheme.controlBgColorRest,
        bgHover = scheme.bgColorDangerEmphasis,
        bgPressed = PrimerBaseColorLight.Red.c6,
        bgDisabled = scheme.controlBgColorDisabled,
        fgRest = scheme.fgColorDanger,
        fgActive = scheme.fgColorOnEmphasis,
        fgDisabled = scheme.controlFgColorDisabled,
        border = scheme.controlBorderColorRest,
        borderDisabled = scheme.controlBorderColorDisabled,
    )
}

@Composable
private fun primerButtonPalette(variant: PrimerButtonVariant): PrimerButtonPalette {
    val scheme = PrimerTheme.colorScheme
    val isDark = PrimerTheme.isDark
    return when (variant) {
        PrimerButtonVariant.Default -> defaultPalette(scheme)
        PrimerButtonVariant.Primary -> primaryPalette(scheme, isDark)
        PrimerButtonVariant.Danger -> dangerPalette(scheme, isDark)
    }
}

private val ColorConverter = TwoWayConverter<Color, AnimationVector4D>(
    convertToVector = { color -> AnimationVector4D(color.red, color.green, color.blue, color.alpha) },
    convertFromVector = { vector -> Color(vector.v1, vector.v2, vector.v3, vector.v4) },
)

@Composable
private fun animatedColor(target: Color, durationMillis: Int): Color {
    val animatable = remember { Animatable(target, ColorConverter) }
    LaunchedEffect(target, durationMillis) {
        animatable.animateTo(target, tween(durationMillis))
    }
    return animatable.value
}

@Composable
fun PrimerButton(
    onClick: () -> Unit,
    text: String,
    modifier: Modifier = Modifier,
    variant: PrimerButtonVariant = PrimerButtonVariant.Default,
    enabled: Boolean = true,
    icon: ImageVector? = null,
    shape: Shape = RoundedCornerShape(PrimerTheme.radius.default),
    interactionSource: MutableInteractionSource = remember { MutableInteractionSource() },
) {
    val palette = primerButtonPalette(variant)

    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()
    val isFocused by interactionSource.collectIsFocusedAsState()

    val duration = primerAnimationDuration(PrimerTheme.motion.duration.micro, PrimerTheme.reducedMotion)

    val targetBg = when {
        !enabled -> palette.bgDisabled
        isPressed -> palette.bgPressed
        isHovered -> palette.bgHover
        else -> palette.bgRest
    }
    val targetFg = when {
        !enabled -> palette.fgDisabled
        isPressed || isHovered -> palette.fgActive
        else -> palette.fgRest
    }
    val targetBorder = when {
        !enabled -> palette.borderDisabled
        isFocused -> PrimerTheme.colorScheme.borderColorAccentEmphasis
        else -> palette.border
    }
    val borderWidth = if (isFocused) PrimerTheme.borderWidth.thick else PrimerTheme.borderWidth.thin

    val bgColor = animatedColor(targetBg, duration)
    val fgColor = animatedColor(targetFg, duration)
    val borderColor = animatedColor(targetBorder, duration)

    val controlSize = PrimerTheme.controlSizes.medium

    Row(
        modifier = modifier
            .defaultMinSize(minHeight = controlSize.size)
            .clip(shape)
            .background(bgColor, shape)
            .border(width = borderWidth, color = borderColor, shape = shape)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = enabled,
                onClick = onClick,
            )
            .padding(
                horizontal = controlSize.paddingInline.normal,
                vertical = controlSize.paddingBlock,
            ),
        horizontalArrangement = Arrangement.spacedBy(controlSize.gap, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (icon != null) PrimerIcon(icon, contentDescription = null, tint = fgColor)
        BasicText(
            text = text,
            style = PrimerTheme.typography.body.medium.copy(color = fgColor, textAlign = TextAlign.Center),
        )
    }
}
