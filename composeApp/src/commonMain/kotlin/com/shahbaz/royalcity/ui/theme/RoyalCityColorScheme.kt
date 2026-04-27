package com.shahbaz.royalcity.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val RoyalCityDarkColorScheme = darkColorScheme(
    background = BackgroundDark,
    surface = SurfaceDark,
    onBackground = TextPrimaryDark,
    onSurface = TextPrimaryDark,
    primary = ButtonPrimaryBgDark,
    onPrimary = ButtonPrimaryTextDark,
    secondary = AccentDark,
    onSecondary = BackgroundDark,
    outline = BorderDark,
    surfaceVariant = SurfaceDark,
    onSurfaceVariant = TextSecondaryDark
)

private val RoyalCityLightColorScheme = lightColorScheme(
    background = BackgroundLight,
    surface = SurfaceLight,
    onBackground = TextPrimaryLight,
    onSurface = TextPrimaryLight,
    primary = ButtonPrimaryBgLight,
    onPrimary = ButtonPrimaryTextLight,
    secondary = AccentLight,
    onSecondary = BackgroundLight,
    outline = BorderLight,
    surfaceVariant = SurfaceLight,
    onSurfaceVariant = TextSecondaryLight
)

@Composable
fun RoyalCityTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) RoyalCityDarkColorScheme else RoyalCityLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = RoyalCityTypography,
        content = content
    )
}