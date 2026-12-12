# Primer Compose

![License](https://img.shields.io/badge/license-MPL--2.0-blue)
![Kotlin](https://img.shields.io/badge/Kotlin-2.2.21-blue?logo=kotlin)
![Compose Multiplatform](https://img.shields.io/badge/Compose%20Multiplatform-1.12.0-4285F4)
![Status](https://img.shields.io/badge/status-unofficial-lightgrey)

## About

Primer Compose is an unofficial, from-scratch implementation of GitHub's Primer design tokens and component patterns for Kotlin Compose Multiplatform, built on `androidx.compose.foundation` without any dependency on Material or Material3. It is meant for people building Compose Multiplatform UIs who want Primer's look and token system. This project is not affiliated with, endorsed by, or supported by GitHub, Inc.; "Primer" is a trademark of GitHub, Inc., used here only to describe compatibility with and inspiration from that design system.

## Dependencies

- JDK 21 or newer
- Android SDK with platform 37
- Android Gradle Plugin 9.5.3
- Kotlin 2.2.21
- Compose Multiplatform 1.12.0 (`org.jetbrains.compose.foundation`, `org.jetbrains.compose.ui`)
- Gradle, via the included wrapper

## Build

```
./gradlew :primer-compose:build
./gradlew :sample-desktop:run
```

## Token layer

`primer-compose` mirrors the functional token layer of `primer/primitives`: color (`bgColor`/`fgColor`/`borderColor`/`control`, light and dark), typography (`display`/`title`/`subtitle`/`body`/`caption`), spacing (`space`/`stack`/`controlStack`), control sizing, motion (duration/easing, plus a `reducedMotion` flag threaded through the theme), corner radius, border width, and an elevation-ordering enum standing in for CSS `z-index`. Values were read from `github.com/primer/primitives` on 2026-09-14; treat that repository, not this one, as the source of truth for exact figures going forward.

The token set covers the roles the current component set needs, not the full upstream vocabulary. Primer defines many more semantic color roles (`severe`, `open`, `closed`, `draft`, `done`, `upsell`, `sponsors`, and more) that aren't mapped here yet.

## Components

- `PrimerButton`: `Default`, `Primary`, and `Danger` variants, each with rest/hover/pressed/focus/disabled states driven by `InteractionSource`.

- `PrimerCard`: bordered container.
- `PrimerTextField`: single-line text input with focus and disabled states.
- `PrimerSpinner`: indeterminate progress indicator.
- `PrimerAvatar`: circular image with a placeholder.
- `PrimerLabel`: outlined pill for short metadata.
- `PrimerIcon` and `Octicons`: a subset of GitHub's Octicons.
- `PrimerUnderlineNav`: tab navigation with an underline on the selected item.
- `PrimerBox`, `PrimerDivider`, `PrimerActionRow`: bordered list with clickable and selectable rows.
- `PrimerIconButton`: borderless button with an icon.
- `PrimerNavListItem`: vertical navigation item.
- `PrimerCounter`: count badge for navigation items.
- `PrimerToggleSwitch`: on and off switch.

More components (checkbox, radio, tooltip, dialog) are planned. See [CONTRIBUTING.md](CONTRIBUTING.md).

## Platform scope

This release ships a `commonMain` token/theme/component layer with Android and JVM desktop targets, plus a desktop sample app. iOS and Wasm targets aren't wired up in the Gradle build yet.

## Trademark and disclaimer

This project is an independent, unofficial reimplementation of the publicly documented Primer design tokens and component patterns. It is not a fork of `@primer/primitives`, `@primer/react`, or `@primer/css`, and copies no source code from those projects, only token names, semantics, and values, which are design-system data rather than copyrightable code. It is not affiliated with, endorsed by, or supported by GitHub, Inc. "Primer" is a trademark of GitHub, Inc.; this project uses the name descriptively, to identify compatibility with and inspiration from that design system, and claims no rights to it.

## Acknowledgments

Design tokens, naming, and semantics are derived from [primer/primitives](https://github.com/primer/primitives) (MIT licensed), GitHub's open-source Primer design system.

Icon paths are from [primer/octicons](https://github.com/primer/octicons), MIT licensed. See [OCTICONS_LICENSE](primer-compose/OCTICONS_LICENSE).

## Documentation

See [CONTRIBUTING.md](CONTRIBUTING.md) for contribution guidelines.

## License

MPL-2.0. See [LICENSE](LICENSE).
