package com.shahbaz.royalcity.ui.screens.home.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable fun AboutSectionImages() {
    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Top full width image
        AsyncImage(
            model = "https://plus.unsplash.com/premium_photo-1680300960730-53159ead37da?w=1000&q=80",
            contentDescription = "Couple at villa",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(240.dp)
        )

        // Bottom two images side by side
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            AsyncImage(
                model = "https://images.unsplash.com/photo-1529156069898-49953e39b3ac?w=400&q=80",
                contentDescription = "Friends at villa",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp)
            )
            AsyncImage(
                model = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=400&q=80",
                contentDescription = "Relaxing at pool",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .weight(1f)
                    .height(180.dp)
            )
        }
    }
}

@Composable
@Preview
fun AboutSectionImagesPreview() {
    RoyalCityTheme {
        AboutSectionImages()
    }
}