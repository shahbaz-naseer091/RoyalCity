package com.shahbaz.royalcity.ui.screens.home.signature

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun SignatureStaysHeader(
    modifier: Modifier = Modifier,
    onSeeAllClick: () -> Unit,
) {
    val colors = LocalAppColors.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "SIGNATURE STAYS",
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 2.sp,
            color = colors.textMuted
        )

        Text(
            text = "Top Pick Villas",
            style = MaterialTheme.typography.displayLarge,
            color = colors.textPrimary
        )

        Text(
            text = "Curated properties with standout ratings, flexible living spaces, and premium amenities.",
            style = MaterialTheme.typography.labelSmall,
            color = colors.textSecondary
        )

        Text(
            text = "See all villas",
            style = MaterialTheme.typography.labelMedium,
            color = colors.textPrimary,
            modifier = Modifier
                .clickable { onSeeAllClick() }
                .padding(vertical = 8.dp)
        )
    }
}


@Composable
@Preview
fun SignatureStaysHeaderPreview() {
    RoyalCityTheme {
        SignatureStaysHeader(
            onSeeAllClick = {},
            modifier = Modifier
        )
    }
}