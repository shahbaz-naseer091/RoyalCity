package com.shahbaz.royalcity.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable fun TopBarIconButton(
    icon: String,
    fontFamily: FontFamily,
    onClick: () -> Unit
) {

    val colors = LocalAppColors.current

    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(40.dp)
            .clip(RoundedCornerShape(8.dp))
            .border(BorderStroke(1.dp, colors.border), RoundedCornerShape(8.dp))
            .background(colors.iconButtonBg)
    ) {
        Text(
            text = icon,
            fontFamily = fontFamily,
            fontSize = 16.sp,
            color = colors.textPrimary
        )
    }
}