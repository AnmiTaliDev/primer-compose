package dev.anmitali.primercompose.token

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class PrimerRadius(
    val small: Dp,
    val medium: Dp,
    val large: Dp,
    val full: Dp,
) {
    val default: Dp get() = medium
}

val PrimerDefaultRadius: PrimerRadius = PrimerRadius(
    small = 3.dp,
    medium = 6.dp,
    large = 12.dp,
    full = 9999.dp,
)
