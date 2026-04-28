package com.shahbaz.royalcity.ui.screens.home.villa

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.domain.model.Villa
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode

@Composable
fun VillaCard(
    villa: Villa,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current

    val ambientColor = if (isDarkMode) Color(0x4D000000) else Color(0x1A000000)
    val spotColor = if (isDarkMode) Color(0x66000000) else Color(0x33000000)

    Column(
        modifier = modifier
            .shadow(
                elevation = if (!isDarkMode) 16.dp else 0.dp,
                ambientColor = ambientColor,
                spotColor = spotColor
            )
            .background(colors.surface)
    ) {
        VillaCardImage(
            imageUrl = villa.imageUrl,
            pricePerDay = villa.pricePerDay
        )
        VillaCardDetails(villa = villa)
    }
}