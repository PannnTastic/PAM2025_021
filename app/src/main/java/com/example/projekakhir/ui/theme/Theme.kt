package com.example.projekakhir.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = Blue40,
    onPrimary = TextOnPrimary,
    primaryContainer = Blue80,
    onPrimaryContainer = Blue20,

    secondary = Orange40,
    onSecondary = TextOnPrimary,
    secondaryContainer = Orange80,
    onSecondaryContainer = Orange20,

    tertiary = Orange60,
    onTertiary = TextOnPrimary,

    background = White,
    onBackground = TextPrimary,

    surface = White,
    onSurface = TextPrimary,
    surfaceVariant = GrayLight,
    onSurfaceVariant = TextSecondary,

    error = Error,
    onError = TextOnPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = Blue60,
    onPrimary = BlueDark,
    primaryContainer = Blue20,
    onPrimaryContainer = Blue80,

    secondary = Orange60,
    onSecondary = OrangeDark,
    secondaryContainer = Orange20,
    onSecondaryContainer = Orange80,

    tertiary = Orange40,
    onTertiary = OrangeDark,

    background = SlateDark,
    onBackground = TextOnDark,

    surface = SlateLight,
    onSurface = TextOnDark,
    surfaceVariant = SlateMedium,
    onSurfaceVariant = TextOnDark,

    error = Error,
    onError = TextOnPrimary
)

@Composable
fun ProjekAkhirTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Set false untuk menggunakan custom colors
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
