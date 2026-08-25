package com.example.nearbyfilesharing.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = Green40,
    onPrimary = Color.White,
    primaryContainer = GreenContainer40,
    onPrimaryContainer = Color(0xFF002111),

    secondary = Teal40,
    onSecondary = Color.White,
    secondaryContainer = TealContainer40,
    onSecondaryContainer = Color(0xFF0C1F14),

    tertiary = Blue40,
    onTertiary = Color.White,
    tertiaryContainer = BlueContainer40,
    onTertiaryContainer = Color(0xFF001F28),

    error = Error40,
    onError = Color.White,
    errorContainer = ErrorContainer40,
    onErrorContainer = Color(0xFF410002),

    background = LightBackground,
    onBackground = LightOnBackground,

    surface = LightSurface,
    onSurface = LightOnSurface,

    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,

    outline = LightOutline
)

private val DarkColorScheme = darkColorScheme(
    primary = Green80,
    onPrimary = Color(0xFF003920),
    primaryContainer = GreenContainer80,
    onPrimaryContainer = Color(0xFF86FBBA),

    secondary = Teal80,
    onSecondary = Color(0xFF213528),
    secondaryContainer = TealContainer80,
    onSecondaryContainer = Color(0xFFD1E8D5),

    tertiary = Blue80,
    onTertiary = Color(0xFF053542),
    tertiaryContainer = BlueContainer80,
    onTertiaryContainer = Color(0xFFC0E9FA),

    error = Error80,
    onError = Color(0xFF690005),
    errorContainer = ErrorContainer80,
    onErrorContainer = Error80,

    background = DarkBackground,
    onBackground = DarkOnBackground,

    surface = DarkSurface,
    onSurface = DarkOnSurface,

    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,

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