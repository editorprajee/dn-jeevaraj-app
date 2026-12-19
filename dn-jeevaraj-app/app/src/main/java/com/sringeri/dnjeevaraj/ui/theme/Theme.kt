package com.sringeri.dnjeevaraj.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val SaffronPrimary = Color(0xFFFF6B00)
val SaffronDark = Color(0xFFD95300)
val SaffronContainer = Color(0xFFFFE5D0)
val OnSaffronContainer = Color(0xFF4A1B00)

val BjpGreen = Color(0xFF138808)
val BjpGreenContainer = Color(0xFFDFF5DD)
val OnBjpGreenContainer = Color(0xFF0A4304)

val SurfaceBg = Color(0xFFF8F9FA)
val CardSurface = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF1F2328)
val TextSecondary = Color(0xFF57606A)
val DividerSubtle = Color(0xFFE5E7EB)

private val AppColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = Color.White,
    primaryContainer = SaffronContainer,
    onPrimaryContainer = OnSaffronContainer,
    secondary = BjpGreen,
    onSecondary = Color.White,
    secondaryContainer = BjpGreenContainer,
    onSecondaryContainer = OnBjpGreenContainer,
    background = SurfaceBg,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = Color(0xFFF1F3F5),
    onSurfaceVariant = TextSecondary,
    outline = DividerSubtle
)

@Composable
fun DNJeevarajTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        content = content
    )
}
