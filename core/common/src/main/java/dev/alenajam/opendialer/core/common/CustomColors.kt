package dev.alenajam.opendialer.core.common

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/** Token-backed semantic roles outside Material 3's ColorScheme. */
@Immutable
data class CustomColors(
    val success: Color = Color.Unspecified,
    val onSuccess: Color = Color.Unspecified,
    val warning: Color = Color.Unspecified,
    val onWarning: Color = Color.Unspecified,
    val danger: Color = Color.Unspecified,
    val onDanger: Color = Color.Unspecified,
    val surfaceRaised: Color = Color.Unspecified,
    val surfaceSunken: Color = Color.Unspecified,
    val textPrimary: Color = Color.Unspecified,
    val textSecondary: Color = Color.Unspecified,
    val accentSoft: Color = Color.Unspecified,
    val border: Color = Color.Unspecified,
    val focus: Color = Color.Unspecified,
)

val LightSuccessColor = Color(0xFF526C5B)
val DarkSuccessColor = Color(0xFF91B99A)

val LightCustomColors = CustomColors(
    success = Color(0xFF526C5B),
    onSuccess = Color(0xFFFFFFFF),
    warning = Color(0xFF8B672F),
    onWarning = Color(0xFFFFFFFF),
    danger = Color(0xFF984E4E),
    onDanger = Color(0xFFFFFFFF),
    surfaceRaised = Color(0xFFFAF7F0),
    surfaceSunken = Color(0xFFE7E0D7),
    textPrimary = Color(0xFF343333),
    textSecondary = Color(0xFF6C625C),
    accentSoft = Color(0xFFA66A70),
    border = Color(0xFFD9D1C6),
    focus = Color(0xFF8C4550),
)

val DarkCustomColors = CustomColors(
    success = Color(0xFF91B99A),
    onSuccess = Color(0xFF1E3025),
    warning = Color(0xFFC6A16B),
    onWarning = Color(0xFF302719),
    danger = Color(0xFFD08A86),
    onDanger = Color(0xFF351D1D),
    surfaceRaised = Color(0xFF332E2F),
    surfaceSunken = Color(0xFF171516),
    textPrimary = Color(0xFFE9E1D9),
    textSecondary = Color(0xFFADA39F),
    accentSoft = Color(0xFFB77D83),
    border = Color(0xFF403A3A),
    focus = Color(0xFFD9A2A5),
)

val LocalCustomColorsScheme = staticCompositionLocalOf<CustomColors> {
    error("LocalCustomColorsScheme not provided")
}
