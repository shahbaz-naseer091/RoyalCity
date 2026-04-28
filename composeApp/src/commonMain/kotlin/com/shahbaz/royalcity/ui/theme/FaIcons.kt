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
    const val ArrowRight = "\uf178"
    const val Phone = "\uf879"
    const val LocationPin = "\uf3c5"
    const val Guests = "\uf0c0"
    const val Bedroom = "\uf236"
    const val Bathroom = "\uf2cd"
    const val Area = "\uf545"
    const val Seafront = "\uf773"
    const val PetFriendly = "\uf1b0"
    const val ElectricCar = "\uf5e4"
    const val Fitness = "\uf44b"
    const val Email = "\uf0e0"
}

@Composable
fun faRegular() = FontFamily(Font(Res.font.fa_regular_400))

@Composable
fun faSolid() = FontFamily(Font(Res.font.fa_solid_900))