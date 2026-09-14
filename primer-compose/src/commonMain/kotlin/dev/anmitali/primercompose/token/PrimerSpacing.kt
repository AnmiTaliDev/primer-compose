package dev.anmitali.primercompose.token

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class PrimerSpaceScale(
    val xxs: Dp,
    val xs: Dp,
    val sm: Dp,
    val md: Dp,
    val lg: Dp,
    val xl: Dp,
)

data class PrimerDensity(
    val condensed: Dp,
    val normal: Dp,
    val spacious: Dp,
)

data class PrimerStack(
    val gap: PrimerDensity,
    val padding: PrimerDensity,
)

data class PrimerControlStackGap(
    val auto: Dp,
    val condensed: Dp,
    val spacious: Dp,
)

data class PrimerControlStack(
    val small: PrimerControlStackGap,
    val medium: PrimerControlStackGap,
    val large: PrimerControlStackGap,
)

data class PrimerSpacing(
    val space: PrimerSpaceScale,
    val stack: PrimerStack,
    val controlStack: PrimerControlStack,
)

val PrimerDefaultSpacing: PrimerSpacing = PrimerSpacing(
    space = PrimerSpaceScale(
        xxs = 2.dp,
        xs = 4.dp,
        sm = 8.dp,
        md = 12.dp,
        lg = 16.dp,
        xl = 24.dp,
    ),
    stack = PrimerStack(
        gap = PrimerDensity(condensed = 8.dp, normal = 16.dp, spacious = 24.dp),
        padding = PrimerDensity(condensed = 8.dp, normal = 16.dp, spacious = 24.dp),
    ),
    controlStack = PrimerControlStack(
        small = PrimerControlStackGap(auto = 8.dp, condensed = 8.dp, spacious = 16.dp),
        medium = PrimerControlStackGap(auto = 8.dp, condensed = 8.dp, spacious = 12.dp),
        large = PrimerControlStackGap(auto = 8.dp, condensed = 8.dp, spacious = 12.dp),
    ),
)
