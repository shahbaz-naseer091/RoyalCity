package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.foundation.clickable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable fun FooterNavItem(
    label: String,
    color: Color,
    onClick: () -> Unit
) {
    Text(
        text = label,
        style = MaterialTheme.typography.bodyLarge,
        fontSize = 13.sp,
        color = color,
        modifier = Modifier.clickable { onClick() }
    )
}