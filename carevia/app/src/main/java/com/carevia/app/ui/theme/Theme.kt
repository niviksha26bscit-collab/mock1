package com.carevia.app.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = CareviaPrimary,
    onPrimary = CareviaOnPrimary,
    primaryContainer = CareviaPrimaryContainer,
    onPrimaryContainer = CareviaOnPrimaryContainer,
    secondary = CareviaSecondary,
    onSecondary = CareviaOnSecondary,
    secondaryContainer = CareviaSecondaryContainer,
    onSecondaryContainer = CareviaOnSecondaryContainer,
    background = CareviaBackgroundLight,
    onBackground = CareviaOnBackgroundLight,
    surface = CareviaSurfaceLight,
    onSurface = CareviaOnBackgroundLight,
    surfaceVariant = CareviaSurfaceVariantLight,
    onSurfaceVariant = CareviaOnSurfaceVariantLight,
    outline = CareviaOutlineLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = CareviaPrimaryContainer,
    onPrimary = CareviaOnPrimaryContainer,
    secondary = CareviaSecondaryContainer,
    onSecondary = CareviaOnSecondaryContainer,
    background = CareviaBackgroundDark,
    onBackground = CareviaOnBackgroundDark,
    surface = CareviaSurfaceDark,
    onSurface = CareviaOnBackgroundDark,
    onSurfaceVariant = CareviaOnSurfaceVariantDark,
)

@Composable
fun CareviaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        shapes = CareviaShapes,
        content = content,
    )
}
