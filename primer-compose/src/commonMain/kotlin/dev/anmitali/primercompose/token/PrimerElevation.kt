package dev.anmitali.primercompose.token

enum class PrimerElevationLayer(val order: Float) {
    Behind(-1f),
    Default(0f),
    Sticky(1f),
    Dropdown(2f),
    Overlay(3f),
    Modal(4f),
    Popover(5f),
    SkipLink(6f),
}
