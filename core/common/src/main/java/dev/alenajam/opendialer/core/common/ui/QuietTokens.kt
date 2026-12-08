package dev.alenajam.opendialer.core.common.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.ui.unit.dp

/** Shared Quiet Neumorphism v1.1 measurements, sourced from ui-tokens.json. */
object QuietSpacing {
    val x1 = 4.dp
    val x2 = 8.dp
    val x3 = 12.dp
    val x4 = 16.dp
    val x6 = 24.dp
    val x8 = 32.dp
    val x12 = 48.dp
    val x16 = 64.dp
}

object QuietRadii {
    val small = 8.dp
    val medium = 12.dp
    val large = 16.dp
    val extraLarge = 20.dp
    val dialog = 24.dp
}

object QuietComponentMetrics {
    val minimumTouchTarget = 48.dp
    val cardPadding = 16.dp
    val largePanelPadding = 24.dp
    val buttonMinHeight = 48.dp
    val buttonHorizontalPadding = 20.dp
    val inputMinHeight = 52.dp
    val inputHorizontalPadding = 16.dp
    val listRowMinHeight = 56.dp
    val listRowHorizontalPadding = 16.dp
    val listRowVerticalPadding = 12.dp
    val smallAvatar = 40.dp
    val standardAvatar = 48.dp
    val iconGlyph = 24.dp
    val callControlVisualDiameter = 64.dp
}

object QuietElevation {
    val flat = 0.dp
    val raised = 2.dp
    val raisedStrong = 4.dp
}

object QuietMotion {
    const val fastMillis = 120
    const val standardMillis = 180
    const val panelMillis = 240

    val standardEasing: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)
}
