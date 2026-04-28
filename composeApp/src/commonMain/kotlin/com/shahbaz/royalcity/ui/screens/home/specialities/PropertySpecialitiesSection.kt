package com.shahbaz.royalcity.ui.screens.home.specialities

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.data.sample.sampleSpecialities
import com.shahbaz.royalcity.domain.model.Speciality
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun PropertySpecialitiesSection(
    modifier: Modifier = Modifier,
    specialities: List<Speciality>,
    onSpecialityClick: (Speciality) -> Unit,
) {

    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current

    val ambientColor = if (isDarkMode) Color(0x4D000000) else Color(0x1A000000)
    val spotColor = if (isDarkMode) Color(0x66000000) else Color(0x33000000)

    Column(
        modifier = modifier
            .shadow(
                elevation = if (!isDarkMode) 16.dp else 0.dp,
                ambientColor = ambientColor,
                spotColor = spotColor
            )
            .background(colors.surface)
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            modifier = Modifier.padding(start = 16.dp),
            text = "Property Specialities",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 28.sp,
            color = colors.textPrimary
        )

        Column(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            specialities.forEach { speciality ->
                SpecialityCard(
                    speciality = speciality,
                    onClick = { onSpecialityClick(speciality) }
                )
            }
        }
    }
}

@Composable
@Preview
fun PropertySpecialitiesSectionPreview() {
    RoyalCityTheme {
        PropertySpecialitiesSection(
            modifier = Modifier,
            specialities = sampleSpecialities,
            onSpecialityClick = {}
        )
    }
}