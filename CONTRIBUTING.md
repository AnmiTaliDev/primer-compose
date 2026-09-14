# Contributing

## Scope

`primer-compose` is a component and token library. Components must be built on `androidx.compose.foundation` and `androidx.compose.ui` only. Do not add a dependency on `androidx.compose.material` or `androidx.compose.material3`, and do not wrap a Material/M3 component internally.

## Token changes

Token values (colors, spacing, typography, motion, radius, border width, z-index) must come from `github.com/primer/primitives`, not be invented. When adding or changing a token:

1. Point to the exact file and token path in `primer/primitives` (e.g. `src/tokens/functional/color/bgColor.json5`, `bgColor.danger.muted`).
2. If the upstream value is a reference (e.g. `{base.color.red.4}`), resolve it against the same file rather than guessing.
3. If you can't confirm a value, mark it clearly as approximate in the PR description and don't present it as final.

We don't have the right to redefine Primer's public token values or break compatibility with them on our own judgment. This library exists to mirror that system.
## Components

Every interactive component needs rest, hover (where applicable to the target platform), focus (via `focusable`/`FocusRequester`, not just pointer focus), pressed, and disabled states, each driven by `InteractionSource` rather than ad hoc boolean flags. Disabled state must use dedicated `fgColor-disabled`/`bgColor-disabled`-derived tokens, not `alpha`/opacity applied to the enabled color.

## Adding a platform target

The Gradle setup currently only builds a JVM desktop target. Adding Android, iOS, or Wasm targets is welcome as long as it doesn't require any Android-only or platform-only API in `commonMain`.

## Pull requests

Keep unrelated changes in separate PRs. If a PR touches token values, component behavior, and documentation, consider splitting it up.
