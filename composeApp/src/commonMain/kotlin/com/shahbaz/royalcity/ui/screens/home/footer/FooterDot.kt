package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable fun FooterDot() {
    Text(
        text = "•",
        style = MaterialTheme.typography.bodyLarge,
        fontSize = 13.sp,
        color = Color(0xFF4A5568)
    )
}