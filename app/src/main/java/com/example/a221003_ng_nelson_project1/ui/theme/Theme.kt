package com.example.a221003_ng_nelson_project1.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

val primaryLight = Color(0xFFE53935)
val onPrimaryLight = Color.White
val secondaryLight = Color(0xFF775653)
val onSecondaryLight = Color.White
val backgroundLight = Color(0xFFFFFBFF)
val onBackgroundLight = Color(0xFF201A19)
val surfaceLight = Color.White
val onSurfaceLight = Color.Black

val primaryDark = Color(0xFFFFB4AB)
val onPrimaryDark = Color.Black
val secondaryDark = Color(0xFFE7BDB8)
val onSecondaryDark = Color.Black
val backgroundDark = Color(0xFF201A19)
val onBackgroundDark = Color.White
val surfaceDark = Color(0xFF201A19)
val onSurfaceDark = Color.White

// ✅ Light Theme
val LightColors = lightColorScheme(
    primary = com.example.a221003_ng_nelson_project1.ui.theme.primaryLight,
    onPrimary = onPrimaryLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight
)

// ✅ Dark Theme
val DarkColors = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark
)

// ✅ Typography
val AppTypography = Typography()

// ✅ Theme Function
@Composable
fun A221003_Ng_Nelson_Project1Theme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colors,
        typography = AppTypography,
        content = content
    )
}