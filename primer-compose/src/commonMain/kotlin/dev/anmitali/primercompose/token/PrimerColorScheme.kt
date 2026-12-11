package dev.anmitali.primercompose.token

import androidx.compose.ui.graphics.Color

data class PrimerColorScheme(
    val bgColorDefault: Color,
    val bgColorMuted: Color,
    val bgColorEmphasis: Color,
    val bgColorDisabled: Color,
    val bgColorAccentMuted: Color,
    val bgColorAccentEmphasis: Color,
    val bgColorDangerMuted: Color,
    val bgColorDangerEmphasis: Color,
    val bgColorSuccessMuted: Color,
    val bgColorSuccessEmphasis: Color,
    val bgColorAttentionMuted: Color,
    val bgColorAttentionEmphasis: Color,
    val fgColorDefault: Color,
    val fgColorMuted: Color,
    val fgColorOnEmphasis: Color,
    val fgColorDisabled: Color,
    val fgColorAccent: Color,
    val fgColorDanger: Color,
    val fgColorSuccess: Color,
    val borderColorDefault: Color,
    val borderColorMuted: Color,
    val borderColorEmphasis: Color,
    val borderColorDisabled: Color,
    val borderColorAccentEmphasis: Color,
    val controlBgColorRest: Color,
    val controlBgColorHover: Color,
    val controlBgColorActive: Color,
    val controlBgColorDisabled: Color,
    val controlFgColorRest: Color,
    val controlFgColorDisabled: Color,
    val controlBorderColorRest: Color,
    val controlBorderColorDisabled: Color,
    val bgColorInset: Color,
    val bgColorNeutralMuted: Color,
    val underlineNavBorderColorActive: Color,
)

val PrimerLightColorScheme: PrimerColorScheme = run {
    val neutral = PrimerBaseColorLight.Neutral
    val blue = PrimerBaseColorLight.Blue
    val red = PrimerBaseColorLight.Red
    val green = PrimerBaseColorLight.Green
    val yellow = PrimerBaseColorLight.Yellow
    PrimerColorScheme(
        bgColorDefault = neutral.c0,
        bgColorMuted = neutral.c1,
        bgColorEmphasis = neutral.c12,
        bgColorDisabled = neutral.c2,
        bgColorAccentMuted = blue.c0,
        bgColorAccentEmphasis = blue.c5,
        bgColorDangerMuted = red.c0,
        bgColorDangerEmphasis = red.c5,
        bgColorSuccessMuted = green.c0,
        bgColorSuccessEmphasis = Color(0xFF1F883D),
        bgColorAttentionMuted = yellow.c0,
        bgColorAttentionEmphasis = yellow.c5,
        fgColorDefault = neutral.c13,
        fgColorMuted = neutral.c9,
        fgColorOnEmphasis = neutral.c0,
        fgColorDisabled = neutral.c8,
        fgColorAccent = blue.c5,
        fgColorDanger = Color(0xFFD1242F),
        fgColorSuccess = green.c5,
        borderColorDefault = neutral.c6,
        borderColorMuted = neutral.c6.copy(alpha = 0.7f),
        borderColorEmphasis = neutral.c8,
        borderColorDisabled = neutral.c8.copy(alpha = 0.1f),
        borderColorAccentEmphasis = blue.c5,
        controlBgColorRest = neutral.c1,
        controlBgColorHover = neutral.c2,
        controlBgColorActive = neutral.c3,
        controlBgColorDisabled = neutral.c2,
        controlFgColorRest = neutral.c12,
        controlFgColorDisabled = neutral.c8,
        controlBorderColorRest = neutral.c6,
        controlBorderColorDisabled = neutral.c8.copy(alpha = 0.1f),
        bgColorInset = neutral.c1,
        bgColorNeutralMuted = Color(0x1F818B98),
        underlineNavBorderColorActive = Color(0xFFFD8C73),
    )
}

val PrimerDarkColorScheme: PrimerColorScheme = run {
    val neutral = PrimerBaseColorDark.Neutral
    val blue = PrimerBaseColorDark.Blue
    val red = PrimerBaseColorDark.Red
    val green = PrimerBaseColorDark.Green
    val yellow = PrimerBaseColorDark.Yellow
    PrimerColorScheme(
        bgColorDefault = neutral.c1,
        bgColorMuted = neutral.c2,
        bgColorEmphasis = neutral.c7,
        bgColorDisabled = neutral.c3,
        bgColorAccentMuted = blue.c4.copy(alpha = 0.1f),
        bgColorAccentEmphasis = blue.c5,
        bgColorDangerMuted = red.c4.copy(alpha = 0.1f),
        bgColorDangerEmphasis = red.c5,
        bgColorSuccessMuted = green.c4.copy(alpha = 0.15f),
        bgColorSuccessEmphasis = green.c5,
        bgColorAttentionMuted = yellow.c4.copy(alpha = 0.15f),
        bgColorAttentionEmphasis = yellow.c5,
        fgColorDefault = neutral.c12,
        fgColorMuted = neutral.c9,
        fgColorOnEmphasis = neutral.c13,
        fgColorDisabled = neutral.c8,
        fgColorAccent = Color(0xFF4493F8),
        fgColorDanger = red.c4,
        fgColorSuccess = green.c3,
        borderColorDefault = neutral.c7,
        borderColorMuted = neutral.c7.copy(alpha = 0.7f),
        borderColorEmphasis = neutral.c8,
        borderColorDisabled = neutral.c8.copy(alpha = 0.1f),
        borderColorAccentEmphasis = blue.c5,
        controlBgColorRest = neutral.c3,
        controlBgColorHover = neutral.c4,
        controlBgColorActive = neutral.c5,
        controlBgColorDisabled = neutral.c3,
        controlFgColorRest = neutral.c12,
        controlFgColorDisabled = neutral.c8,
        controlBorderColorRest = neutral.c7,
        controlBorderColorDisabled = neutral.c8.copy(alpha = 0.1f),
        bgColorInset = neutral.c0,
        bgColorNeutralMuted = Color(0x33656C76),
        underlineNavBorderColorActive = Color(0xFFF78166),
    )
}
