package com.isp.customer.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = PrimaryRose,
    onPrimary = BackgroundWhite,
    primaryContainer = PrimaryRoseDark,
    onPrimaryContainer = BackgroundWhite,

    secondary = SecondaryTeal,
    onSecondary = BackgroundWhite,

    tertiary = GraphPurple,
    onTertiary = BackgroundWhite,

    background = BackgroundWhite,
    onBackground = TextPrimary,

    surface = SurfaceGray,
    onSurface = TextPrimary,

    surfaceVariant = CardWhite,
    onSurfaceVariant = TextSecondary,

    error = ErrorRed,
    onError = BackgroundWhite,

    outline = BorderLight,
    outlineVariant = BorderMedium
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryRose,
    onPrimary = BackgroundWhite,
    primaryContainer = PrimaryRoseDark,
    onPrimaryContainer = BackgroundWhite,

    secondary = SecondaryTeal,
    onSecondary = BackgroundWhite,

    tertiary = GraphPurple,
    onTertiary = BackgroundWhite,

    background = BackgroundDark,
    onBackground = BackgroundWhite,

    surface = SurfaceDark,
    onSurface = BackgroundWhite,

    surfaceVariant = CardDark,
    onSurfaceVariant = TextTertiary,

    error = ErrorRed,
    onError = BackgroundWhite,

    outline = BorderMedium,
    outlineVariant = BorderLight
)

@Composable
fun ISPCustomerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
