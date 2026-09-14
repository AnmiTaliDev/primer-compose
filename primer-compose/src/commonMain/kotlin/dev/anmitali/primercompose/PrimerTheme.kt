package dev.anmitali.primercompose

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ProvidableCompositionLocal
import androidx.compose.runtime.staticCompositionLocalOf
import dev.anmitali.primercompose.token.PrimerBorderWidth
import dev.anmitali.primercompose.token.PrimerColorScheme
import dev.anmitali.primercompose.token.PrimerControlSizes
import dev.anmitali.primercompose.token.PrimerDarkColorScheme
import dev.anmitali.primercompose.token.PrimerDefaultBorderWidth
import dev.anmitali.primercompose.token.PrimerDefaultControlSizes
import dev.anmitali.primercompose.token.PrimerDefaultMotion
import dev.anmitali.primercompose.token.PrimerDefaultRadius
import dev.anmitali.primercompose.token.PrimerDefaultSpacing
import dev.anmitali.primercompose.token.PrimerDefaultTypography
import dev.anmitali.primercompose.token.PrimerLightColorScheme
import dev.anmitali.primercompose.token.PrimerMotion
import dev.anmitali.primercompose.token.PrimerRadius
import dev.anmitali.primercompose.token.PrimerSpacing
import dev.anmitali.primercompose.token.PrimerTypography

sealed interface PrimerAppearance {
    val colorScheme: PrimerColorScheme
    val isDark: Boolean

    data object Light : PrimerAppearance {
        override val colorScheme: PrimerColorScheme = PrimerLightColorScheme
        override val isDark: Boolean = false
    }

    data object Dark : PrimerAppearance {
        override val colorScheme: PrimerColorScheme = PrimerDarkColorScheme
        override val isDark: Boolean = true
    }
}

val LocalPrimerColorScheme: ProvidableCompositionLocal<PrimerColorScheme> =
    staticCompositionLocalOf { PrimerLightColorScheme }

val LocalPrimerTypography: ProvidableCompositionLocal<PrimerTypography> =
    staticCompositionLocalOf { PrimerDefaultTypography }

val LocalPrimerSpacing: ProvidableCompositionLocal<PrimerSpacing> =
    staticCompositionLocalOf { PrimerDefaultSpacing }

val LocalPrimerControlSizes: ProvidableCompositionLocal<PrimerControlSizes> =
    staticCompositionLocalOf { PrimerDefaultControlSizes }

val LocalPrimerMotion: ProvidableCompositionLocal<PrimerMotion> =
    staticCompositionLocalOf { PrimerDefaultMotion }

val LocalPrimerRadius: ProvidableCompositionLocal<PrimerRadius> =
    staticCompositionLocalOf { PrimerDefaultRadius }

val LocalPrimerBorderWidth: ProvidableCompositionLocal<PrimerBorderWidth> =
    staticCompositionLocalOf { PrimerDefaultBorderWidth }

val LocalPrimerReducedMotion: ProvidableCompositionLocal<Boolean> =
    staticCompositionLocalOf { false }

val LocalPrimerIsDark: ProvidableCompositionLocal<Boolean> =
    staticCompositionLocalOf { false }

object PrimerTheme {
    val colorScheme: PrimerColorScheme
        @Composable get() = LocalPrimerColorScheme.current

    val typography: PrimerTypography
        @Composable get() = LocalPrimerTypography.current

    val spacing: PrimerSpacing
        @Composable get() = LocalPrimerSpacing.current

    val controlSizes: PrimerControlSizes
        @Composable get() = LocalPrimerControlSizes.current

    val motion: PrimerMotion
        @Composable get() = LocalPrimerMotion.current

    val radius: PrimerRadius
        @Composable get() = LocalPrimerRadius.current

    val borderWidth: PrimerBorderWidth
        @Composable get() = LocalPrimerBorderWidth.current

    val reducedMotion: Boolean
        @Composable get() = LocalPrimerReducedMotion.current

    val isDark: Boolean
        @Composable get() = LocalPrimerIsDark.current
}

@Composable
fun PrimerTheme(
    appearance: PrimerAppearance = if (isSystemInDarkTheme()) PrimerAppearance.Dark else PrimerAppearance.Light,
    typography: PrimerTypography = PrimerDefaultTypography,
    spacing: PrimerSpacing = PrimerDefaultSpacing,
    controlSizes: PrimerControlSizes = PrimerDefaultControlSizes,
    motion: PrimerMotion = PrimerDefaultMotion,
    radius: PrimerRadius = PrimerDefaultRadius,
    borderWidth: PrimerBorderWidth = PrimerDefaultBorderWidth,
    reducedMotion: Boolean = false,
    content: @Composable () -> Unit,
) {
    CompositionLocalProvider(
        LocalPrimerColorScheme provides appearance.colorScheme,
        LocalPrimerTypography provides typography,
        LocalPrimerSpacing provides spacing,
        LocalPrimerControlSizes provides controlSizes,
        LocalPrimerMotion provides motion,
        LocalPrimerRadius provides radius,
        LocalPrimerBorderWidth provides borderWidth,
        LocalPrimerReducedMotion provides reducedMotion,
        LocalPrimerIsDark provides appearance.isDark,
        content = content,
    )
}
