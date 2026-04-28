package com.shahbaz.royalcity.ui.screens.home.villa

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.shahbaz.royalcity.ui.screens.home.signature.PriceBadge
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun VillaCardImage(
    modifier: Modifier = Modifier,
    imageUrl: String,
    pricePerDay: String,
) {

    val colors = LocalAppColors.current

    Box(modifier = modifier.fillMaxWidth().background(colors.surface)) {
        AsyncImage(
            model = imageUrl,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
        )
        PriceBadge(
            price = pricePerDay,
            modifier = Modifier
                .padding(12.dp)
                .align(Alignment.TopStart)
        )
    }
}

@Composable
@Preview
fun VillaCardImagePreview() {
    RoyalCityTheme {
        VillaCardImage(
            modifier = Modifier,
            imageUrl = "https://plus.unsplash.com/premium_photo-1748499237751-608b1e787d76?w=800&q=80",
            pricePerDay = ""
        )
    }
}