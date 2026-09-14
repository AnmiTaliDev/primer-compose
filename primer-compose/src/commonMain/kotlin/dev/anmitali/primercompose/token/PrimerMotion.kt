package dev.anmitali.primercompose.token

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.LinearEasing

data class PrimerDuration(
    val micro: Int,
    val short: Int,
    val medium: Int,
    val long: Int,
)

data class PrimerEasing(
    val hover: Easing,
    val enter: Easing,
    val exit: Easing,
    val move: Easing,
    val linear: Easing,
)

data class PrimerMotion(
    val duration: PrimerDuration,
    val easing: PrimerEasing,
)

val PrimerDefaultMotion: PrimerMotion = PrimerMotion(
    duration = PrimerDuration(
        micro = 100,
        short = 200,
        medium = 300,
        long = 500,
    ),
    easing = PrimerEasing(
        hover = CubicBezierEasing(0.25f, 0.1f, 0.25f, 1f),
        enter = CubicBezierEasing(0.3f, 0.8f, 0.6f, 1f),
        exit = CubicBezierEasing(0.7f, 0.1f, 0.75f, 0.9f),
        move = CubicBezierEasing(0.6f, 0f, 0.2f, 1f),
        linear = LinearEasing,
    ),
)

fun primerAnimationDuration(millis: Int, reducedMotion: Boolean): Int =
    if (reducedMotion) 0 else millis
