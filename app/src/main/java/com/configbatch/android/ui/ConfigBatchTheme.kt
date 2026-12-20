package com.configbatch.android.ui

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val GeradorDarkColors = darkColorScheme(
    primary = Color(0xFF10B981),
    onPrimary = Color(0xFF042F2E),
    primaryContainer = Color(0xFF064E3B),
    onPrimaryContainer = Color(0xFFA7F3D0),
    secondary = Color(0xFF334155),
    onSecondary = Color(0xFFF1F5F9),
    background = Color(0xFF0B0D17),
    onBackground = Color(0xFFF8FAFC),
    surface = Color(0xFF131726),
    onSurface = Color(0xFFF8FAFC),
    surfaceVariant = Color(0xFF1B2136),
    onSurfaceVariant = Color(0xFF94A3B8),
    outline = Color(0xFF242B42),
    error = Color(0xFFEF4444),
    onError = Color.White
)

@Composable
fun ConfigBatchTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = GeradorDarkColors,
        content = content
    )
}
