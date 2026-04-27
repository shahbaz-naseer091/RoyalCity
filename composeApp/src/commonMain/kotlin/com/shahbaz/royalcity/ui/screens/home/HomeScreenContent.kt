package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.data.sample.sampleVillas
import com.shahbaz.royalcity.ui.components.TopBar
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.mainBackground

@Composable
fun HomeScreenContent(
    onToggleDarkMode: () -> Unit,
    onMenuClick: () -> Unit,
) {

    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current
    val mainBackgroundColor = if (isDarkMode) colors.background else mainBackground

    Box(
        modifier = Modifier.fillMaxSize().background(mainBackgroundColor).statusBarsPadding()
    ) {

        Box(modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp).background(colors.navBar))

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        ) {

            TopBar(
                modifier = Modifier.fillMaxWidth().height(80.dp),
                onToggleDarkMode = onToggleDarkMode,
                onMenuClick = onMenuClick
            )

            Box(Modifier.height(24.dp).fillMaxWidth().background(Color.Transparent))

            BespokeStaysSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                onExploreVillas = { /* TODO: navigate to villas listing screen */ },
                onTalkToUs = { /* TODO: open phone dialer or contact bottom sheet */ }
            )

            SignatureStaysSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                villas = sampleVillas,
                onSeeAllClick = { }
            )


        }
    }
}


@Composable
@Preview
fun HomeScreenContentPreview() {
    RoyalCityTheme {
        HomeScreenContent(
            onToggleDarkMode = {},
            onMenuClick = {},
        )
    }
}