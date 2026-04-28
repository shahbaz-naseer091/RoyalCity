package com.shahbaz.royalcity.ui.screens.home.contact

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable fun ContactInfoCard() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
            .padding(24.dp)
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Let's connect",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContactInfoItem(
                    icon = FaIcons.Phone,
                    label = "+91 000 000 0000",
                )
                ContactInfoItem(
                    icon = FaIcons.Email,
                    label = "rs@gmail.com",
                )
            }

            ContactInfoItem(
                icon = FaIcons.LocationPin,
                label = "House No.123 Sector A-1",
            )
        }
    }
}

@Composable
@Preview
fun ContactInfoCardPreview() {
    RoyalCityTheme {
        ContactInfoCard()
    }
}