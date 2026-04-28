package com.shahbaz.royalcity.ui.screens.home.villa

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable
fun VillaLocation(
    country: String,
    environment: String,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current
    val solidFont = faSolid()

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = FaIcons.LocationPin,
            fontFamily = solidFont,
            fontSize = 12.sp,
            color = colors.textSecondary
        )
        Text(
            text = country,
            style = MaterialTheme.typography.labelSmall,
            color = colors.textSecondary
        )
        Text(
            text = "•",
            style = MaterialTheme.typography.labelSmall,
            color = colors.textSecondary
        )
        Text(
            text = environment,
            style = MaterialTheme.typography.labelSmall,
            color = colors.textSecondary
        )
    }
}