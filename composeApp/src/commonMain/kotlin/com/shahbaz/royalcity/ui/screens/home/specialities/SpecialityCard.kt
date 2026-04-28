package com.shahbaz.royalcity.ui.screens.home.specialities

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.domain.model.Speciality
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.faSolid

@Composable
fun SpecialityCard(
    modifier: Modifier = Modifier,
    speciality: Speciality,
    onClick: () -> Unit,
) {
    val colors = LocalAppColors.current
    val solidFont = faSolid()

    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(colors.specialityCardBg)
            .padding(20.dp)
    ) {

        Column(
            modifier = modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Icon box
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .background(colors.specialityIconBg)
                    .clickable {
                        onClick()
                    },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = speciality.icon,
                    fontFamily = solidFont,
                    fontSize = 18.sp,
                    color = colors.specialityIcon
                )
            }

            Text(
                text = speciality.title,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 18.sp,
                color = colors.textPrimary
            )

            Text(
                text = buildAnnotatedString {
                    append(speciality.description + " ")
                    withStyle(SpanStyle(fontFamily = faSolid())) {
                        append(FaIcons.ArrowRight)
                    }
                },
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 14.sp,
                color = colors.textPrimary
            )

        }
    }
}

@Composable
@Preview
fun SpecialityCardPreview() {
    RoyalCityTheme {
        SpecialityCard(
            modifier = Modifier,
            speciality = Speciality(
                id = "2",
                icon = FaIcons.PetFriendly,
                title = "Pet Friendly",
                description = "Pets are welcome"
            ),
            onClick = {}
        )
    }
}