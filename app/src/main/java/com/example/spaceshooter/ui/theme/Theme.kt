package com.example.spaceshooter.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Colores con buen contraste sobre el fondo oscuro (HU-10 / T08).
val SpaceBackground = Color(0xFF05051A)
val PanelColor = Color(0xFF16163A)
val Cyan = Color(0xFF4DD0E1)
val Orange = Color(0xFFFF7043)
val Gold = Color(0xFFFFD54F)
val Danger = Color(0xFFFF5252)
val TextPrimary = Color(0xFFFFFFFF)
val TextSecondary = Color(0xFFB0BEC5)

@Composable
fun SpaceShooterTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Cyan,
            onPrimary = Color.Black,
            secondary = Orange,
            onSecondary = Color.Black,
            background = SpaceBackground,
            surface = PanelColor,
            onSurface = TextPrimary,
            error = Danger,
        ),
        content = content,
    )
}
