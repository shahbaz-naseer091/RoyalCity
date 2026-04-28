package com.shahbaz.royalcity.ui.screens.home.bespoke

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun BespokeStaysSection(
    modifier: Modifier = Modifier,
    onExploreVillas: () -> Unit,
    onTalkToUs: () -> Unit
) {

    Box(
        modifier = Modifier.fillMaxWidth()
    ) {

        AsyncImage(
            model = "https://images.unsplash.com/photo-1489515217757-5fd1be406fef?w=2000&q=80",
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        Box(
            modifier = Modifier.matchParentSize().background(Color(0xCC0F0D0C))
        )

        Column(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            BespokeStaysTag()

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Be Our Guest",
                style = MaterialTheme.typography.displayLarge,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Live like royalty in our handpicked villas. Discover peaceful escapes, premium amenities, and stays crafted for unforgettable moments.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            BespokeStaysActions(
                onExploreVillas = onExploreVillas,
                onTalkToUs = onTalkToUs
            )

            Spacer(modifier = Modifier.height(32.dp))

            StatsGrid()
        }

    }

}

@Composable
@Preview
fun BespokeStaysSectionPreview() {
    RoyalCityTheme {
        BespokeStaysSection(
            onExploreVillas = {},
            onTalkToUs = {}
        )
    }
}


