package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun PriceBadge(
    modifier: Modifier = Modifier,
    price: String,
) {
    val colors = LocalAppColors.current

    Box(
        modifier = modifier
            .background(colors.background)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = "From $price / Day",
            style = MaterialTheme.typography.labelSmall,
            color = colors.accent,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
@Preview
fun PriceBadgePreview() {
    RoyalCityTheme {
        PriceBadge(
            modifier = Modifier,
            price = ""
        )
    }
}