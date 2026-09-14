package dev.anmitali.primercompose.token

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

data class PrimerTypography(
    val display: TextStyle,
    val title: PrimerTypeScale,
    val subtitle: TextStyle,
    val body: PrimerTypeScale,
    val caption: TextStyle,
)

data class PrimerTypeScale(
    val large: TextStyle,
    val medium: TextStyle,
    val small: TextStyle,
)

val PrimerDefaultTypography: PrimerTypography = PrimerTypography(
    display = TextStyle(
        fontSize = 40.sp,
        lineHeight = 40.sp * 1.375f,
        fontWeight = FontWeight.Medium,
    ),
    title = PrimerTypeScale(
        large = TextStyle(
            fontSize = 32.sp,
            lineHeight = 32.sp * 1.5f,
            fontWeight = FontWeight.SemiBold,
        ),
        medium = TextStyle(
            fontSize = 20.sp,
            lineHeight = 20.sp * 1.625f,
            fontWeight = FontWeight.SemiBold,
        ),
        small = TextStyle(
            fontSize = 16.sp,
            lineHeight = 16.sp * 1.5f,
            fontWeight = FontWeight.SemiBold,
        ),
    ),
    subtitle = TextStyle(
        fontSize = 20.sp,
        lineHeight = 20.sp * 1.625f,
        fontWeight = FontWeight.Normal,
    ),
    body = PrimerTypeScale(
        large = TextStyle(
            fontSize = 16.sp,
            lineHeight = 16.sp * 1.5f,
            fontWeight = FontWeight.Normal,
        ),
        medium = TextStyle(
            fontSize = 14.sp,
            lineHeight = 14.sp * 1.5f,
            fontWeight = FontWeight.Normal,
        ),
        small = TextStyle(
            fontSize = 12.sp,
            lineHeight = 12.sp * 1.625f,
            fontWeight = FontWeight.Normal,
        ),
    ),
    caption = TextStyle(
        fontSize = 12.sp,
        lineHeight = 12.sp * 1.25f,
        fontWeight = FontWeight.Normal,
    ),
)
