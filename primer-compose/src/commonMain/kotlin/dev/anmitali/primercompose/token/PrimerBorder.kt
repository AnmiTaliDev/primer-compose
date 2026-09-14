package dev.anmitali.primercompose.token

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

data class PrimerBorderWidth(
    val thin: Dp,
    val thick: Dp,
    val thicker: Dp,
) {
    val default: Dp get() = thin
}

val PrimerDefaultBorderWidth: PrimerBorderWidth = PrimerBorderWidth(
    thin = 1.dp,
    thick = 2.dp,
    thicker = 4.dp,
)
