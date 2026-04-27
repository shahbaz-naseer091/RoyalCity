package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.domain.model.Villa
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable
fun VillaCardDetails(
    villa: Villa,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current

    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        VillaLocation(
            country = villa.country,
            environment = villa.environment
        )
        Text(
            text = villa.name,
            style = MaterialTheme.typography.headlineMedium,
            color = colors.textPrimary
        )
        VillaSpecs(villa = villa)
    }
}