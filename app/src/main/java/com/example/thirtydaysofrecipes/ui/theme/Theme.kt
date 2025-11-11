package com.example.thirtydaysofrecipes.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Bảng màu cho Dark Mode (Giao diện tối)
private val DarkColorPalette = darkColorScheme(
    primary = LightBlue,
    secondary = OnLightBlue,
    background = MidnightBlue,
    surface = DarkVariant,
    onPrimary = OnLightBlue,
    onSecondary = Color.White,
    onBackground = OnMidnightBlue,
    onSurface = OnMidnightBlue
)

// Bảng màu cho Light Mode (Giao diện sáng)
private val LightColorPalette = lightColorScheme(
    primary = LightBlue,
    secondary = OnLightBlue,
    background = Color.White,
    surface = Color(0xFFF0F8FF),
    onPrimary = OnLightBlue,
    onSecondary = Color.Black,
    onBackground = Color.Black,
    onSurface = Color.Black
)

@Composable
fun ThirtyDaysOfRecipesTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) { // SỬA: Đổi tên biến cho rõ nghĩa
        DarkColorPalette
    } else {
        LightColorPalette
    }

    MaterialTheme(
        colorScheme = colorScheme, // SỬA: Dùng colorScheme thay cho colors
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}
