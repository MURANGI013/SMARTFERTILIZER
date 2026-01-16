package com.example.smartfertilizersystem.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF7E57C2),
    secondary = Color(0xFF9575CD),
    background = Color(0xFF121212),
    surface = Color(0xFF1E1E1E)
)

@Composable
fun SmartFertilizerTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = Typography,
        content = content
    )
}
