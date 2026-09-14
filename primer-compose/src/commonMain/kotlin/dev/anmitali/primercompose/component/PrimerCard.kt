package dev.anmitali.primercompose.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Shape
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerCard(
    modifier: Modifier = Modifier,
    shape: Shape = RoundedCornerShape(PrimerTheme.radius.default),
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier
            .clip(shape)
            .background(PrimerTheme.colorScheme.bgColorDefault, shape)
            .border(PrimerTheme.borderWidth.thin, PrimerTheme.colorScheme.borderColorDefault, shape)
            .padding(PrimerTheme.spacing.stack.padding.normal),
        verticalArrangement = Arrangement.spacedBy(PrimerTheme.spacing.stack.gap.condensed),
        content = content,
    )
}
