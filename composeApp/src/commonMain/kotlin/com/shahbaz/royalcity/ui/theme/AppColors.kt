package com.shahbaz.royalcity.ui.theme

import androidx.compose.ui.graphics.Color

data class AppColors(
    val background: Color,
    val surface: Color,
    val navBar: Color,
    val border: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textMuted: Color,
    val iconButtonBg: Color,
    val accent: Color,
    val accentSurface: Color,
    val tagBorder: Color,
    val tagBg: Color,
    val regionsBackground: Color,
    val buttonPrimaryBg: Color,
    val buttonPrimaryText: Color,
    val buttonGhostBorder: Color,
    val specialityIcon: Color,
    val specialityIconBg : Color,
    val specialityCardBg : Color

)

val DarkColors = AppColors(
    background = BackgroundDark,
    surface = SurfaceDark,
    navBar = NavBarDark,
    border = BorderDark,
    textPrimary = TextPrimaryDark,
    textSecondary = TextSecondaryDark,
    textMuted = Color(0xFF6B5F57),
    iconButtonBg = IconButtonBgDark,
    accent = AccentDark,
    accentSurface = AccentSurfaceDark,
    tagBorder = BorderDark,
    tagBg = TagBgDark,
    regionsBackground = regionsBackgroundDark,
    buttonPrimaryBg = ButtonPrimaryBgDark,
    buttonPrimaryText = ButtonPrimaryTextDark,
    buttonGhostBorder = BorderDark,
    specialityIcon = SpecialityIconDark,
    specialityIconBg = SpecialityIconBgDark,
    specialityCardBg = SpecialityCardBgDark
)

val LightColors = AppColors(
    background = BackgroundLight,
    surface = SurfaceLight,
    navBar = NavBarLight,
    border = BorderLight,
    textPrimary = TextPrimaryLight,
    textSecondary = TextSecondaryLight,
    textMuted = Color(0xFF9C9189),
    iconButtonBg = IconButtonBgLight,
    accent = AccentLight,
    accentSurface = AccentSurfaceLight,
    tagBorder = BorderLight,
    tagBg = TagBgDark,
    regionsBackground = regionsBackgroundLight,
    buttonPrimaryBg = ButtonPrimaryBgLight,
    buttonPrimaryText = ButtonPrimaryTextLight,
    buttonGhostBorder = BorderLight,
    specialityIcon = SpecialityIconLight,
    specialityIconBg = SpecialityIconBgLight,
    specialityCardBg = SpecialityCardBgLight
)

