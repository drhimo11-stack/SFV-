package com.shield.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ShieldColors = lightColorScheme(
    primary = Navy,
    secondary = Gold,
    background = Bg,
    surface = Surface,
    error = ErrorRed
)

@Composable
fun ShieldTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ShieldColors,
        typography = ShieldTypography,
        content = content
    )
}
