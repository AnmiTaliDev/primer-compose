package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerCounter(count: Int, modifier: Modifier = Modifier) {
    BasicText(
        text = count.toString(),
        modifier = modifier
            .background(PrimerTheme.colorScheme.bgColorNeutralMuted, RoundedCornerShape(PrimerTheme.radius.full))
            .padding(horizontal = PrimerTheme.spacing.space.sm),
        style = PrimerTheme.typography.body.small.copy(color = PrimerTheme.colorScheme.fgColorDefault),
    )
}
