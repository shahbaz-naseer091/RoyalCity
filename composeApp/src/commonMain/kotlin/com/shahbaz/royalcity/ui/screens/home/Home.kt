package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.shahbaz.royalcity.ui.theme.DarkColors
import com.shahbaz.royalcity.ui.theme.LightColors
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun HomeScreen() {
    var isDarkMode by remember { mutableStateOf(false) }
    val colors = if (isDarkMode) DarkColors else LightColors

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalDarkMode provides isDarkMode
    ) {
        HomeScreenContent(
            onToggleDarkMode = { isDarkMode = !isDarkMode },
            onExploreVillas = {  },
            onTalkToUs = {  }
        )
    }
}



@Composable
@Preview
fun HomeScreenPreview() {
    RoyalCityTheme {
        HomeScreen()
    }
}



