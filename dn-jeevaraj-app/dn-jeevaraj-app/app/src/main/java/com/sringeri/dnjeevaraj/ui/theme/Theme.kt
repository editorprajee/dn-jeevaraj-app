package com.sringeri.dnjeevaraj.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

val SaffronLight = Color(0xFFFF9A3C)
val SaffronPrimary = Color(0xFFFF6B00)
val SaffronDeep = Color(0xFFD63E00)
val SaffronDark = Color(0xFFB83200)
val SaffronContainer = Color(0xFFFFE7D1)
val OnSaffronContainer = Color(0xFF4A1900)

val BjpGreen = Color(0xFF138808)
val BjpGreenContainer = Color(0xFFDDF5DD)
val OnBjpGreenContainer = Color(0xFF0A4304)

val SurfaceBg = Color(0xFFFFF7F0)
val CardSurface = Color(0xFFFFFFFF)
val TextPrimary = Color(0xFF1C1917)
val TextSecondary = Color(0xFF57534E)
val DividerSubtle = Color(0xFFF2DFCE)

val DarkBg = Color(0xFF14110F)
val DarkSurface = Color(0xFF211B17)
val DarkTextPrimary = Color(0xFFF5ECE6)
val DarkTextSecondary = Color(0xFFBFA99B)
val DarkOutline = Color(0xFF3A2E27)

val OrangeHeaderBrush = Brush.linearGradient(
    colors = listOf(SaffronLight, SaffronPrimary, SaffronDeep)
)

val OrangeScreenBgBrush = Brush.verticalGradient(
    colors = listOf(
        Color(0xFFFFF0E0),
        Color(0xFFFFF8F2),
        Color(0xFFFFFFFF)
    )
)

val DarkScreenBgBrush = Brush.verticalGradient(
    colors = listOf(
        Color(0xFF24160E),
        Color(0xFF161210),
        Color(0xFF0F0D0C)
    )
)

private val LightColorScheme = lightColorScheme(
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
    surfaceVariant = Color(0xFFFFEFE0),
    onSurfaceVariant = TextSecondary,
    outline = DividerSubtle
)

private val DarkColorScheme = darkColorScheme(
    primary = SaffronLight,
    onPrimary = Color(0xFF2B0E00),
    primaryContainer = Color(0xFF5C2200),
    onPrimaryContainer = Color(0xFFFFDCC2),
    secondary = Color(0xFF5BD74F),
    onSecondary = Color(0xFF072E03),
    secondaryContainer = Color(0xFF164212),
    onSecondaryContainer = Color(0xFFB8F5B1),
    background = DarkBg,
    onBackground = DarkTextPrimary,
    surface = DarkSurface,
    onSurface = DarkTextPrimary,
    surfaceVariant = Color(0xFF2D231E),
    onSurfaceVariant = DarkTextSecondary,
    outline = DarkOutline
)

@Composable
fun DNJeevarajTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        content = content
    )
}
