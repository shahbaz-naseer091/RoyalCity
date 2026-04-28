package com.shahbaz.royalcity.ui.screens.home.regions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable fun OurRegionsHeader(modifier: Modifier) {
    val colors = LocalAppColors.current

    Box(modifier = modifier){

        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Our Regions",
                style = MaterialTheme.typography.displayLarge,
                color = colors.textPrimary
            )
            Text(
                text = "Choose your preferred backdrop. From dramatic mountain retreats to calming coastal escapes, each listing is selected for quality and comfort.",
                style = MaterialTheme.typography.bodyLarge,
                color = colors.textSecondary
            )
        }

    }

}