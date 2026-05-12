package com.example.fittrackpro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Scheme = darkColorScheme(
    primary = Color(0xFF7CFFB2),
    secondary = Color(0xFF9AD7FF),
    background = Color(0xFF101318),
    surface = Color(0xFF171B22),
    onPrimary = Color(0xFF082112),
    onBackground = Color(0xFFECEFF4),
    onSurface = Color(0xFFECEFF4)
)

@Composable
fun FitTrackTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}
