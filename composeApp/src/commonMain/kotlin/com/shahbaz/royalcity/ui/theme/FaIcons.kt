package com.shahbaz.royalcity.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import org.jetbrains.compose.resources.Font
import royalcity.composeapp.generated.resources.Res
import royalcity.composeapp.generated.resources.fa_regular_400
import royalcity.composeapp.generated.resources.fa_solid_900

object FaIcons {
    const val Sun = "\uf185"
    const val Moon = "\uf186"
    const val Menu = "\uf0c9"
    const val Close = "\uf00d"
    const val ArrowRight = "\uf061"
    const val Phone = "\uf879"
}

@Composable
fun faRegular() = FontFamily(Font(Res.font.fa_regular_400))

@Composable
fun faSolid() = FontFamily(Font(Res.font.fa_solid_900))