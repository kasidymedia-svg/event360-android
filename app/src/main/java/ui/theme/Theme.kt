package com.event360.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = BluePrimary,
    secondary = OrangeAccent,
    background = GrayBackground,
    surface = GrayBackground,
    onPrimary = Color.White,
    onSecondary = Color.White
)

@Composable
fun Event360Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        content = content
    )
}
