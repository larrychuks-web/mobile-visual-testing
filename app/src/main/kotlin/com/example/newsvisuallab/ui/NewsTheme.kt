package com.example.newsvisuallab.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val EditorialLight = lightColorScheme(
    primary = Color(0xFFB3261E),
    onPrimary = Color.White,
    secondary = Color(0xFF365C76),
    background = Color(0xFFF7F5F1),
    surface = Color(0xFFFFFEFC),
    onSurface = Color(0xFF1D242B),
    onSurfaceVariant = Color(0xFF5C6268),
    outlineVariant = Color(0xFFE2DED7),
)

private val EditorialDark = darkColorScheme(
    primary = Color(0xFFFF8A80),
    onPrimary = Color(0xFF3B0805),
    secondary = Color(0xFF9BC7E1),
    background = Color(0xFF12171D),
    surface = Color(0xFF1B222A),
    onSurface = Color(0xFFE8EDF1),
    onSurfaceVariant = Color(0xFFB2BBC3),
    outlineVariant = Color(0xFF39434D),
)

@Composable
fun NewsTheme(
    dark: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (dark) EditorialDark else EditorialLight,
        content = content,
    )
}
