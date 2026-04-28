package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable fun FooterBrand(
    onHomeClick: () -> Unit = {},
    onTermsClick: () -> Unit = {},
    onContactClick: () -> Unit = {},
    onNotesClick: () -> Unit = {}
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "PROPERTY RENTAL",
            fontFamily = FontFamily.Serif,
            fontStyle = FontStyle.Italic,
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            letterSpacing = 1.sp,
            color = Color.White
        )

        Text(
            text = "Premium stays designed for comfort, privacy, and memorable getaways. Explore curated villas with modern amenities and concierge-level support.",
            style = MaterialTheme.typography.bodyLarge,
            color = Color(0xFF9BA3B8),
            lineHeight = 24.sp
        )

        FooterNavLinks(
            onHomeClick = onHomeClick,
            onTermsClick = onTermsClick,
            onContactClick = onContactClick,
            onNotesClick = onNotesClick
        )
    }
}