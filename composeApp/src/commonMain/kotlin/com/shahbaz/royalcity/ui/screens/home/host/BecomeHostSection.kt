package com.shahbaz.royalcity.ui.screens.home.host

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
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
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun BecomeHostSection(
    modifier: Modifier = Modifier,
    onJoinToday: () -> Unit,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(420.dp)
    ) {
        // Background image
        AsyncImage(
            model = "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=800&q=80",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        // Content card overlay
        BecomeHostCard(
            onJoinToday = onJoinToday,
            modifier = Modifier
                .padding(vertical = 32.dp, horizontal = 12.dp)
                .align(Alignment.Center)
        )
    }
}

@Composable
@Preview
fun BecomeHostSectionPreview() {
    RoyalCityTheme {
        BecomeHostSection(
            modifier = Modifier,
            onJoinToday = {}
        )
    }
}