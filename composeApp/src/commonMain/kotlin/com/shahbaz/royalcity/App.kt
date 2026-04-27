package com.shahbaz.royalcity

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.shahbaz.royalcity.ui.screens.home.HomeScreen
import com.shahbaz.royalcity.ui.theme.DarkColors
import com.shahbaz.royalcity.ui.theme.LightColors
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
@Preview
fun App() {
    var isDarkMode by remember { mutableStateOf(true) }

    CompositionLocalProvider(
        LocalDarkMode provides isDarkMode,
        LocalAppColors provides if (isDarkMode) DarkColors else LightColors
    ) {
        RoyalCityTheme(darkTheme = isDarkMode) {
            HomeScreen()
        }
    }
}