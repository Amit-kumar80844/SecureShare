package com.example.nearbyfilesharing.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(

    // Primary — #2962FF
    primary = BluePrimary40,
    onPrimary = Color.White,
    primaryContainer = BluePrimaryContainer40,
    onPrimaryContainer = Color(0xFF00134A),

    // Secondary — #47526E
    secondary = Slate40,
    onSecondary = Color.White,
    secondaryContainer = SlateContainer40,
    onSecondaryContainer = Color(0xFF101A33),

    // Tertiary — #2E7D32
    tertiary = Green40,
    onTertiary = Color.White,
    tertiaryContainer = GreenContainer40,
    onTertiaryContainer = Color(0xFF002204),

    // Error
    error = Error40,
    onError = Color.White,
    errorContainer = ErrorContainer40,
    onErrorContainer = Color(0xFF410002),

    // Background
    background = LightBackground,
    onBackground = LightOnBackground,

    // Surface
    surface = LightSurface,
    onSurface = LightOnSurface,

    // Surface Variant
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,

    // Outline
    outline = LightOutline
)


// ============================================================
// Dark Color Scheme
// ============================================================

private val DarkColorScheme = darkColorScheme(

    // Primary — Blue
    primary = BluePrimary80,
    onPrimary = Color(0xFF002A75),
    primaryContainer = BluePrimaryContainer80,
    onPrimaryContainer = Color(0xFFDCE1FF),

    // Secondary — Slate
    secondary = Slate80,
    onSecondary = Color(0xFF27314B),
    secondaryContainer = SlateContainer80,
    onSecondaryContainer = Color(0xFFD9E2FF),

    // Tertiary — Green
    tertiary = Green80,
    onTertiary = Color(0xFF003A05),
    tertiaryContainer = GreenContainer80,
    onTertiaryContainer = Color(0xFFC8FFBF),

    // Error
    error = Error80,
    onError = Color(0xFF690005),
    errorContainer = ErrorContainer80,
    onErrorContainer = Color(0xFFFFDAD6),

    // Background
    background = DarkBackground,
    onBackground = DarkOnBackground,

    // Surface
    surface = DarkSurface,
    onSurface = DarkOnSurface,

    // Surface Variant
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,

    // Outline
    outline = DarkOutline
)


@Composable
fun NearbyFileSharingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        },
        typography = Typography,
        content = content
    )
}