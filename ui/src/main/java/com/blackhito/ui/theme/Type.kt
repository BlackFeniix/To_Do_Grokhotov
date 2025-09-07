package com.blackhito.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

object ToDoGrokhotovTheme {
    val typography: Typography
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTypography.current
    val colors: ColorScheme
        @Composable
        @ReadOnlyComposable
        get() = LocalAppColors.current
    val spacing: Spacing
        @Composable
        @ReadOnlyComposable
        get() = LocalAppSpacing.current
}

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    /* Other default text styles to override
    titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp,
        lineHeight = 28.sp,
        letterSpacing = 0.sp
    ),
    labelSmall = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 11.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.5.sp
    )
    */
)

data class Spacing(
    val default: Dp,
    val small: Dp,
    val medium: Dp,
    val large: Dp,
    val extraLarge: Dp,
)

val spacing =
    Spacing(
        default = 0.dp,
        small = 4.dp,
        medium = 8.dp,
        large = 12.dp,
        extraLarge = 16.dp,
    )

val LocalAppTypography =
    staticCompositionLocalOf<Typography> {
        error("No typography provided")
    }

val LocalAppColors =
    staticCompositionLocalOf<ColorScheme> {
        error("No colors provided")
    }

val LocalAppSpacing =
    staticCompositionLocalOf<Spacing> {
        error("No spacing provided")
    }