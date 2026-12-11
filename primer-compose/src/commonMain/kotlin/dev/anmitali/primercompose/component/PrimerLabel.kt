package dev.anmitali.primercompose.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerLabel(
    text: String,
    modifier: Modifier = Modifier,
) {
    BasicText(
        text = text,
        modifier = modifier
            .border(
                PrimerTheme.borderWidth.thin,
                PrimerTheme.colorScheme.borderColorDefault,
                RoundedCornerShape(PrimerTheme.radius.full),
            )
            .padding(horizontal = PrimerTheme.spacing.space.sm, vertical = PrimerTheme.spacing.space.xxs),
        style = PrimerTheme.typography.caption.copy(color = PrimerTheme.colorScheme.fgColorMuted),
    )
}
