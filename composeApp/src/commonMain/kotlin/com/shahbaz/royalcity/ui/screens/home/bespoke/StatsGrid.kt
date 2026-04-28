package com.shahbaz.royalcity.ui.screens.home.bespoke

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.components.StatCard

@Composable fun StatsGrid(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(value = "240+", label = "ELITE VILLAS", modifier = Modifier.weight(1f))
            StatCard(value = "4.9/5", label = "GUEST RATING", modifier = Modifier.weight(1f))
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            StatCard(value = "38", label = "DESTINATIONS", modifier = Modifier.weight(1f))
            StatCard(value = "24/7", label = "CONCIERGE", modifier = Modifier.weight(1f))
        }
    }
}