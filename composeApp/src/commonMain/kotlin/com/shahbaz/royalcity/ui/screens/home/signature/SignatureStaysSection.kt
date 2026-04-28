package com.shahbaz.royalcity.ui.screens.home.signature

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.domain.model.Villa
import com.shahbaz.royalcity.ui.screens.home.villa.VillaCard
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun SignatureStaysSection(
    modifier: Modifier = Modifier,
    villas: List<Villa>,
    onSeeAllClick: () -> Unit,
) {

    Column(
        modifier = modifier.background(Color.Transparent),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        SignatureStaysHeader(
            modifier = modifier,
            onSeeAllClick = { onSeeAllClick() }
        )

        villas.forEach { villa ->
            VillaCard(villa = villa)
        }
    }
}

@Composable
@Preview
fun SignatureStaysSectionPreview() {
    RoyalCityTheme {
        SignatureStaysSection(
            modifier = Modifier,
            villas = listOf(),
            onSeeAllClick = {}
        )
    }
}