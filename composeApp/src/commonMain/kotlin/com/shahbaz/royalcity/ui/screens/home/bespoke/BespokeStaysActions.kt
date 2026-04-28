package com.shahbaz.royalcity.ui.screens.home.bespoke

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable fun BespokeStaysActions(
    onExploreVillas: () -> Unit,
    onTalkToUs: () -> Unit
) {

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Box(
            modifier = Modifier.weight(1f).clickable {
                onExploreVillas()
            }.background(Color.White)
                .padding(vertical = 14.dp), contentAlignment = Alignment.Center
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Explore Villas  ")
                    withStyle(SpanStyle(fontFamily = faSolid())) {
                        append(FaIcons.ArrowRight)
                    }
                },
                style = MaterialTheme.typography.labelLarge,
                color = Color.Black,
                fontWeight = FontWeight.Medium
            )
        }

        Box(
            modifier = Modifier.clickable {
                onTalkToUs()
            }.background(Color.Black).weight(1f)
                .padding(vertical = 14.dp), contentAlignment = Alignment.Center
        ) {
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontFamily = faSolid())) {
                        append(FaIcons.Phone)
                    }
                    append("  Talk to us")
                },
                fontFamily = faSolid(),
                style = MaterialTheme.typography.labelLarge,
                color = Color.White
            )
        }
    }
}