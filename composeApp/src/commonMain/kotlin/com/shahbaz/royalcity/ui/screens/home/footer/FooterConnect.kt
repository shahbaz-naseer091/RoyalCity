package com.shahbaz.royalcity.ui.screens.home.footer

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable fun FooterConnect() {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Connect with us",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 28.sp,
            color = Color.White
        )

        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FooterConnectItem(text = "+91 000 000 0000")
            FooterConnectItem(text = "ozgur@gmail.com")
            FooterConnectItem(text = "All Rights Reserved by Ozgur")
        }
    }
}