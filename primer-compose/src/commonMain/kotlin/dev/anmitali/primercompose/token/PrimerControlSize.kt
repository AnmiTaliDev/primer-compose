package dev.anmitali.primercompose.token

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class PrimerControlSizeSpec(
    val size: Dp,
    val paddingBlock: Dp,
    val paddingInline: PrimerDensity,
    val gap: Dp,
)

data class PrimerControlSizes(
    val xsmall: PrimerControlSizeSpec,
    val small: PrimerControlSizeSpec,
    val medium: PrimerControlSizeSpec,
    val large: PrimerControlSizeSpec,
    val xlarge: PrimerControlSizeSpec,
)

val PrimerDefaultControlSizes: PrimerControlSizes = PrimerControlSizes(
    xsmall = PrimerControlSizeSpec(
        size = 24.dp,
        paddingBlock = 2.dp,
        paddingInline = PrimerDensity(condensed = 4.dp, normal = 8.dp, spacious = 12.dp),
        gap = 4.dp,
    ),
    small = PrimerControlSizeSpec(
        size = 28.dp,
        paddingBlock = 4.dp,
        paddingInline = PrimerDensity(condensed = 8.dp, normal = 12.dp, spacious = 16.dp),
        gap = 4.dp,
    ),
    medium = PrimerControlSizeSpec(
        size = 32.dp,
        paddingBlock = 6.dp,
        paddingInline = PrimerDensity(condensed = 8.dp, normal = 12.dp, spacious = 16.dp),
        gap = 8.dp,
    ),
    large = PrimerControlSizeSpec(
        size = 40.dp,
        paddingBlock = 10.dp,
        paddingInline = PrimerDensity(condensed = 8.dp, normal = 12.dp, spacious = 16.dp),
        gap = 8.dp,
    ),
    xlarge = PrimerControlSizeSpec(
        size = 48.dp,
        paddingBlock = 14.dp,
        paddingInline = PrimerDensity(condensed = 8.dp, normal = 12.dp, spacious = 16.dp),
        gap = 8.dp,
    ),
)
