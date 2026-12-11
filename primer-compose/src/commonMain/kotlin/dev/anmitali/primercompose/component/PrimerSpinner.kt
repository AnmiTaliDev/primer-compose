package dev.anmitali.primercompose.component

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import dev.anmitali.primercompose.PrimerTheme

@Composable
fun PrimerSpinner(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
) {
    val color = PrimerTheme.colorScheme.fgColorMuted
    val strokeWidth = PrimerTheme.borderWidth.thick
    val reducedMotion = PrimerTheme.reducedMotion
    val transition = rememberInfiniteTransition()
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1000, easing = LinearEasing), RepeatMode.Restart),
    )

    Canvas(modifier = modifier.size(size)) {
        drawArc(
            color = color,
            startAngle = if (reducedMotion) 0f else angle,
            sweepAngle = 270f,
            useCenter = false,
            style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round),
        )
    }
}
