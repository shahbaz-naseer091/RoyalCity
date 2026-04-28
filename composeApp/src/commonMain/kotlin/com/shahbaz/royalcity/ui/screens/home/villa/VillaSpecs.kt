package com.shahbaz.royalcity.ui.screens.home.villa

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.domain.model.Villa
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable
fun VillaSpecs(
    villa: Villa,
    modifier: Modifier = Modifier
) {
    val solidFont = faSolid()

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            VillaSpecItem(
                icon = FaIcons.Guests,
                label = "${villa.guests} Guests",
                fontFamily = solidFont,
                modifier = Modifier.weight(1f)
            )
            VillaSpecItem(
                icon = FaIcons.Bedroom,
                label = "${villa.bedrooms} Bedrooms",
                fontFamily = solidFont,
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            VillaSpecItem(
                icon = FaIcons.Area,
                label = "${villa.areaSqm} m2",
                fontFamily = solidFont,
                modifier = Modifier.weight(1f)
            )
            VillaSpecItem(
                icon = FaIcons.Bathroom,
                label = "${villa.bathrooms} Bathrooms",
                fontFamily = solidFont,
                modifier = Modifier.weight(1f)
            )
        }
    }
}