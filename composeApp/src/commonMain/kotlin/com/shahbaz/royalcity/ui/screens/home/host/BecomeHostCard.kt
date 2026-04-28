package com.shahbaz.royalcity.ui.screens.home.host

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable fun BecomeHostCard(
    modifier: Modifier = Modifier,
    onJoinToday: () -> Unit
) {

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Tag
        Text(
            text = "BECOME A HOST",
            style = MaterialTheme.typography.labelSmall,
            letterSpacing = 2.sp,
            color = Color.Black
        )

        // Heading
        Text(
            text = "Share your villa\nwith premium\nguests",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 32.sp,
            lineHeight = 36.sp,
            color = Color.Black,
        )

        // Description
        Text(
            text = "List your home in minutes and access verified travelers, dynamic pricing guidance, and dedicated support from our team.",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Black
        )

        // Join Today button
        Box(
            modifier = Modifier
                .background(Color.Black)
                .clickable { onJoinToday() }
                .padding(horizontal = 24.dp, vertical = 14.dp)
        ) {
            Text(
                text = "Join Today",
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }
    }
}

@Composable
@Preview
fun BecomeHostCardPreview() {
    RoyalCityTheme {
        BecomeHostCard(
            modifier = Modifier,
            onJoinToday = {}
        )
    }
}