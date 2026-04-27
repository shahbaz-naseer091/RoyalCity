package com.shahbaz.royalcity.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable
fun TopBar(
    modifier: Modifier,
    onToggleDarkMode: () -> Unit,
    onMenuClick: () -> Unit
) {
    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current
    val solidFont = faSolid()

    Row(
        modifier = modifier.background(colors.navBar).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "PROPERTY RENTALS",
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            letterSpacing = 1.sp,
            color = colors.textPrimary
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TopBarIconButton(
                icon = if (isDarkMode) FaIcons.Sun else FaIcons.Moon,
                fontFamily = solidFont,
                onClick = onToggleDarkMode
            )

            Spacer(modifier= Modifier.width(2.dp))

            TopBarIconButton(
                icon = FaIcons.Menu,
                fontFamily = solidFont,
                onClick = onMenuClick
            )
        }
    }
}


@Composable
@Preview
fun TopAppBarPreview() {
    RoyalCityTheme {
        TopBar(modifier = Modifier, onToggleDarkMode = {}, onMenuClick = {})
    }
}
