package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun FooterSection(
    modifier: Modifier = Modifier,
    onHomeClick: () -> Unit,
    onTermsClick: () -> Unit,
    onContactClick: () -> Unit,
    onNotesClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color(0xFF111827))
            .padding(vertical = 36.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(32.dp)
    ) {
        FooterBrand()
        FooterConnect()
    }
}

@Composable
@Preview
fun FooterSectionPreview() {
    RoyalCityTheme {
        FooterSection(
            modifier = Modifier,
            onHomeClick = {},
            onTermsClick = {},
            onContactClick = {},
            onNotesClick = {}
        )
    }
}