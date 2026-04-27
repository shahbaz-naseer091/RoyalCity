package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.shahbaz.royalcity.ui.components.NavDrawer
import com.shahbaz.royalcity.ui.theme.DarkColors
import com.shahbaz.royalcity.ui.theme.LightColors
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun HomeScreen() {
    var isDarkMode by remember { mutableStateOf(false) }
    var isNavOpen by remember { mutableStateOf(false) }
    val colors = if (isDarkMode) DarkColors else LightColors

    CompositionLocalProvider(
        LocalAppColors provides colors,
        LocalDarkMode provides isDarkMode
    ) {
        HomeScreenContent(
            onToggleDarkMode = { isDarkMode = !isDarkMode },
            onMenuClick = { isNavOpen = !isNavOpen },
        )

        NavDrawer(
            isOpen = isNavOpen,
            onDismiss = { isNavOpen = false },
            onAboutUs = { /* TODO: navigate to about us screen */ },
            onVillas = { /* TODO: navigate to villas screen */ },
            onContact = { /* TODO: navigate to contact screen */ },
            onNotes = { /* TODO: navigate to notes screen */ }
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



