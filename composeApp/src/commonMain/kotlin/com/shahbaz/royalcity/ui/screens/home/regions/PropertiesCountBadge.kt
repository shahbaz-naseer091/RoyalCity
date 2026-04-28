package com.shahbaz.royalcity.ui.screens.home.regions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable fun PropertiesCountBadge(count: Int) {

    val colors = LocalAppColors.current

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(4.dp))
            .background(colors.tagBg)
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$count PROPERTIES",
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            letterSpacing = 1.5.sp
        )
    }
}