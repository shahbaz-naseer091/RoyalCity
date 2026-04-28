package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable fun FooterNavLinks(
    onHomeClick: () -> Unit,
    onTermsClick: () -> Unit,
    onContactClick: () -> Unit,
    onNotesClick: () -> Unit
) {
    val linkColor = Color(0xFF6B7FCC)

    Row(
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FooterNavItem(label = "Home", color = linkColor, onClick = onHomeClick)
        FooterDot()
        FooterNavItem(label = "Terms and Conditions", color = linkColor, onClick = onTermsClick)
        FooterDot()
        FooterNavItem(label = "Contact", color = linkColor, onClick = onContactClick)
        FooterDot()
        FooterNavItem(label = "Notes", color = linkColor, onClick = onNotesClick)
    }
}