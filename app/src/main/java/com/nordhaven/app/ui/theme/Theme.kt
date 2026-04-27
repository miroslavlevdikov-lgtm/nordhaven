package com.nordhaven.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = NRDHPrimary,
    onPrimary = NRDHOnPrimary,
    secondary = NRDHAccent,
    onSecondary = NRDHOnPrimary,
    tertiary = NRDHAccent,
    background = NRDHBackground,
    onBackground = NRDHOnSurface,
    surface = NRDHSurface,
    onSurface = NRDHOnSurface,
    onSurfaceVariant = NRDHMuted,
    outline = NRDHBorder,
    surfaceVariant = NRDHBackground,
)

@Composable
fun ProductAppNRDHTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
