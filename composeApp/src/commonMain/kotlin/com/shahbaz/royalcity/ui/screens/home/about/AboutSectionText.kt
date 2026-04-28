package com.shahbaz.royalcity.ui.screens.home.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable fun AboutSectionText(modifier: Modifier = Modifier) {
    val colors = LocalAppColors.current

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "ABOUT US",
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 2.sp,
            color = colors.textMuted
        )

        Text(
            text = "Curating exceptional homes for every season",
            style = MaterialTheme.typography.displayLarge,
            lineHeight = 44.sp,
            color = colors.textPrimary
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Each property is hand-verified to ensure design quality, safety, and comfort.",
            style = MaterialTheme.typography.bodyLarge,
            color = colors.textSecondary
        )

        Text(
            text = "From weekend retreats to long seasonal stays, we match guests with spaces that fit their rhythm.",
            style = MaterialTheme.typography.bodyLarge,
            color = colors.textSecondary
        )

        Text(
            text = "Our operations team supports hosts and guests with rapid responses and local insights.",
            style = MaterialTheme.typography.bodyLarge,
            color = colors.textSecondary
        )

        Spacer(modifier = Modifier.height(4.dp))

        AboutQuoteBadge()
    }
}

@Composable
@Preview
fun AboutSectionText() {
    RoyalCityTheme {
        AboutSectionText(modifier = Modifier)
    }
}