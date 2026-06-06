package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryYellow,
    secondary = SecondaryDark,
    tertiary = AccentYellow,
    background = BackgroundDark,
    surface = SurfaceDark,
    onPrimary = SecondaryDark,
    onSecondary = TextLight,
    onTertiary = SecondaryDark,
    onBackground = TextLight,
    onSurface = TextLight,
    error = ErrorRed,
    onError = TextLight
)

// Force dark mode for premium look
private val LightColorScheme = DarkColorScheme

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = true,
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = DarkColorScheme

    MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
