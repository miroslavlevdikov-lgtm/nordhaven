package com.nordhaven.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = NRDHPrimary,
    onPrimary = NRDHOnPrimary,
    primaryContainer = NRDHPrimaryContainer,
    onPrimaryContainer = NRDHOnPrimaryContainer,
    secondary = NRDHSecondary,
    onSecondary = NRDHOnSecondary,
    secondaryContainer = NRDHSecondaryContainer,
    onSecondaryContainer = NRDHOnSecondaryContainer,
    tertiary = NRDHTertiary,
    onTertiary = NRDHOnTertiary,
    tertiaryContainer = NRDHTertiaryContainer,
    onTertiaryContainer = NRDHOnTertiaryContainer,
    background = NRDHBackground,
    onBackground = NRDHOnBackground,
    surface = NRDHSurface,
    onSurface = NRDHOnSurface,
    surfaceVariant = NRDHSurfaceVariant,
    onSurfaceVariant = NRDHOnSurfaceVariant,
    error = NRDHError,
    onError = NRDHOnError,
    errorContainer = NRDHErrorContainer,
    onErrorContainer = NRDHOnErrorContainer,
    outline = NRDHOutline,
    outlineVariant = NRDHOutlineVariant,
)

@Composable
fun ProductAppNRDHTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
