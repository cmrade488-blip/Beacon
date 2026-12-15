package com.example.beacon.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = BeaconBlue,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    primaryContainer = BeaconBlueLight,
    error = BeaconError,
    onError = androidx.compose.ui.graphics.Color.White,
    errorContainer = BeaconErrorLight,
    surface = BeaconSurface,
    onSurface = BeaconOnSurface,
)

private val DarkColorScheme = darkColorScheme(
    primary = BeaconBlueLight,
    onPrimary = BeaconBlueDark,
    primaryContainer = BeaconBlueDark,
    error = BeaconErrorLight,
    onError = BeaconErrorDark,
    errorContainer = BeaconErrorDark,
    surface = BeaconSurfaceDark,
    onSurface = BeaconOnSurfaceDark,
)

@Composable
fun BeaconTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = BeaconTypography,
        content = content,
    )
}
