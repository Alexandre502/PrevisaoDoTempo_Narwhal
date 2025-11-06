package com.example.previsaonarwhal

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = Color(0xFF8E7BFF),
    secondary = Color(0xFFA29BFE),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1B2B),
    onPrimary = Color.White,
    onBackground = Color.White
)

@Composable
fun PrevisaoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DarkColors, typography = Typography(), content = content)
}
