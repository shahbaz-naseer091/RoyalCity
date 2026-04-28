package com.shahbaz.royalcity.ui.screens.home.contact

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable fun ContactInfoItem(
    icon: String,
    label: String,
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontFamily = faSolid(),
            fontSize = 13.sp,
            color = Color(0xFFB0BAD0)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 13.sp,
            color = Color(0xFFB0BAD0)
        )
    }
}

@Composable
@Preview
fun ContactInfoItemPreview() {
    RoyalCityTheme {
        ContactInfoItem(
            icon = "",
            label = "",
        )
    }
}