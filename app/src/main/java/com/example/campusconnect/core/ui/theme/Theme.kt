package com.example.campusconnect.core.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

private val LightColors = lightColorScheme(
    primary = Color(0xFF5B4DFF),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFE6E1FF),
    onPrimaryContainer = Color(0xFF1A0061),
    secondary = Color(0xFF00AFA3),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFCFF7F3),
    onSecondaryContainer = Color(0xFF00201D),
    tertiary = Color(0xFFFF7A59),
    background = Color(0xFFFBFBFF),
    surface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFFE7E5F0),
    error = Color(0xFFBA1A1A)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFC9BFFF),
    onPrimary = Color(0xFF2A2070),
    primaryContainer = Color(0xFF4436D6),
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF7EE0D8),
    onSecondary = Color(0xFF003733),
    tertiary = Color(0xFFFFB59F),
    background = Color(0xFF101116),
    surface = Color(0xFF181A20),
    surfaceVariant = Color(0xFF46464F),
    error = Color(0xFFFFB4AB)
)

@Composable
fun CampusConnectTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CampusTypography,
        shapes = CampusShapes,
        content = content
    )
}
