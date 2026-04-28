package com.shahbaz.royalcity.ui.screens.home.regions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.data.sample.sampleRegions
import com.shahbaz.royalcity.domain.model.Region
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun OurRegionsSection(
    modifier: Modifier = Modifier,
    regions: List<Region>,
    onRegionClick: (Region) -> Unit,
) {
    val colors = LocalAppColors.current

    Box(modifier = modifier.background(colors.regionsBackground)){

    Column (modifier = Modifier.padding(vertical = 16.dp)){

        OurRegionsHeader(modifier = modifier)

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            regions.forEach { region ->
                RegionCard(
                    region = region,
                    onClick = { onRegionClick(region) }
                )
            }
        }
    }
    }
}

@Composable
@Preview
fun OurRegionsSectionPreview() {
    RoyalCityTheme {
        OurRegionsSection(
            modifier = Modifier,
            regions = sampleRegions,
            onRegionClick = {}
        )
    }
}