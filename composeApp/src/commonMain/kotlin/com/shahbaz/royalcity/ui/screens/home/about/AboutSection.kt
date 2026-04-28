package com.shahbaz.royalcity.ui.screens.home.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun AboutSection(
    modifier: Modifier = Modifier,
    onLearnMore: () -> Unit,
) {
    val colors = LocalAppColors.current

    val isDarkMode = LocalDarkMode.current

    val ambientColor = if (isDarkMode) Color(0x4D000000) else Color(0x1A000000)
    val spotColor = if (isDarkMode) Color(0x66000000) else Color(0x33000000)

    Column(
        modifier = modifier.shadow(
            elevation = if (!isDarkMode) 16.dp else 0.dp,
            ambientColor = ambientColor,
            spotColor = spotColor
        ).background(colors.surface).padding(vertical = 24.dp),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        AboutSectionText(modifier = Modifier.padding(horizontal = 16.dp))
        Spacer(modifier = Modifier.height(24.dp))
        AboutSectionImages()
    }
}

@Composable
@Preview
fun AboutSectionPreview() {
    RoyalCityTheme {
        AboutSection(
            modifier = Modifier, onLearnMore = {})
    }
}