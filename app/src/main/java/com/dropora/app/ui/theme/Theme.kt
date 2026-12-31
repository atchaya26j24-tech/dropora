package com.dropora.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Brand palette: Blue, White, and Orange
val DroporaBlue = Color(0xFF1565C0)
val DroporaBlueDark = Color(0xFF0D47A1)
val DroporaBlueLight = Color(0xFFE3F2FD)
val DroporaBlueSoft = Color(0xFFBBDEFB)

val DroporaOrange = Color(0xFFF97316)
val DroporaOrangeDark = Color(0xFFEA580C)
val DroporaOrangeLight = Color(0xFFFFF3E0)

val DroporaWhite = Color(0xFFFFFFFF)
val DroporaBackground = Color(0xFFF4F7FC)
val DroporaTextPrimary = Color(0xFF0F172A)
val DroporaTextSecondary = Color(0xFF475569)

private val LightColorScheme = lightColorScheme(
    primary = DroporaBlue,
    onPrimary = DroporaWhite,
    primaryContainer = DroporaBlueLight,
    onPrimaryContainer = DroporaBlueDark,
    secondary = DroporaOrange,
    onSecondary = DroporaWhite,
    secondaryContainer = DroporaOrangeLight,
    onSecondaryContainer = DroporaOrangeDark,
    tertiary = DroporaOrangeDark,
    onTertiary = DroporaWhite,
    background = DroporaBackground,
    onBackground = DroporaTextPrimary,
    surface = DroporaWhite,
    onSurface = DroporaTextPrimary,
    surfaceVariant = DroporaBlueLight,
    onSurfaceVariant = DroporaTextSecondary,
    outline = Color(0xFFCBD5E1)
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF60A5FA),
    onPrimary = Color(0xFF0B2545),
    primaryContainer = DroporaBlueDark,
    onPrimaryContainer = DroporaBlueLight,
    secondary = Color(0xFFFB923C),
    onSecondary = Color(0xFF431407),
    secondaryContainer = Color(0xFF7C2D12),
    onSecondaryContainer = DroporaOrangeLight,
    background = Color(0xFF0B1220),
    onBackground = Color(0xFFF1F5F9),
    surface = Color(0xFF131D31),
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFFCBD5E1)
)

@Composable
fun DroporaTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
