package com.openjarvis.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/** Dark "VOID" palette used across the Compose screens. */
object VoidColor {
    val Void950 = Color(0xFF05050A)
    val Void900 = Color(0xFF0B0B14)
    val Void800 = Color(0xFF13131F)
    val Void700 = Color(0xFF1C1C2B)
    val Void600 = Color(0xFF282839)

    val Violet = Color(0xFF8B5CF6)
    val VioletDim = Color(0xFF5B3BA8)
    val Cyan = Color(0xFF22D3EE)
    val Green = Color(0xFF22C55E)
    val Red = Color(0xFFEF4444)
    val Amber = Color(0xFFF59E0B)

    val TextPrimary = Color(0xFFF2F2F7)
    val TextSecondary = Color(0xFFA1A1B5)
    val TextDisabled = Color(0xFF5F5F73)

    val BorderSubtle = Color(0xFF2A2A3C)
    val BorderGlow = Color(0xFF8B5CF6)
}

private val VoidColorScheme = darkColorScheme(
    primary = VoidColor.Violet,
    onPrimary = VoidColor.TextPrimary,
    secondary = VoidColor.Cyan,
    onSecondary = VoidColor.Void950,
    background = VoidColor.Void950,
    onBackground = VoidColor.TextPrimary,
    surface = VoidColor.Void900,
    onSurface = VoidColor.TextPrimary,
    surfaceVariant = VoidColor.Void800,
    onSurfaceVariant = VoidColor.TextSecondary,
    error = VoidColor.Red,
    onError = VoidColor.TextPrimary,
    outline = VoidColor.BorderSubtle
)

@Composable
fun OpenJarvisTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = VoidColorScheme, content = content)
}
