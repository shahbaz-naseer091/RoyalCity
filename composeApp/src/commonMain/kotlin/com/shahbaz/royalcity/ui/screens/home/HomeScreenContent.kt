package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.data.sample.sampleRegions
import com.shahbaz.royalcity.data.sample.sampleSpecialities
import com.shahbaz.royalcity.data.sample.sampleVillas
import com.shahbaz.royalcity.ui.components.TopBar
import com.shahbaz.royalcity.ui.screens.home.about.AboutSection
import com.shahbaz.royalcity.ui.screens.home.bespoke.BespokeStaysSection
import com.shahbaz.royalcity.ui.screens.home.contact.ContactSection
import com.shahbaz.royalcity.ui.screens.home.footer.FooterSection
import com.shahbaz.royalcity.ui.screens.home.host.BecomeHostSection
import com.shahbaz.royalcity.ui.screens.home.regions.OurRegionsSection
import com.shahbaz.royalcity.ui.screens.home.signature.SignatureStaysSection
import com.shahbaz.royalcity.ui.screens.home.specialities.PropertySpecialitiesSection
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.mainBackground

@Composable
fun HomeScreenContent(
    onToggleDarkMode: () -> Unit,
    onMenuClick: () -> Unit,
) {

    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current
    val mainBackgroundColor = if (isDarkMode) colors.background else mainBackground

    Box(
        modifier = Modifier.fillMaxSize().background(mainBackgroundColor).statusBarsPadding()
    ) {

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        ) {

            TopBar(
                modifier = Modifier.fillMaxWidth().height(80.dp),
                onToggleDarkMode = onToggleDarkMode,
                onMenuClick = onMenuClick
            )

            Box(Modifier.height(24.dp).fillMaxWidth().background(Color.Transparent))

            BespokeStaysSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                onExploreVillas = { /* TODO: navigate to villas listing screen */ },
                onTalkToUs = { /* TODO: open phone dialer or contact bottom sheet */ }
            )

            SignatureStaysSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                villas = sampleVillas,
                onSeeAllClick = { }
            )


            OurRegionsSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                regions = sampleRegions,
                onRegionClick = { region -> /* TODO: navigate to region villas screen */ },
            )


            PropertySpecialitiesSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                specialities = sampleSpecialities,
                onSpecialityClick = { speciality -> /* TODO: navigate to filtered villas by speciality */ },
            )

            BecomeHostSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                onJoinToday = { /* TODO: navigate to host registration screen */ }
            )

            AboutSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                onLearnMore = { /* TODO: navigate to about us screen */ }
            )

            ContactSection(
                modifier = Modifier.fillMaxSize().padding(vertical = 16.dp, horizontal = 16.dp),
                onSend = { name, email, message ->
                    /* TODO: handle form submission */
                },
            )

            FooterSection(
                modifier = Modifier.fillMaxSize().padding(top = 16.dp),
                onHomeClick = { /* TODO: scroll to top or navigate home */ },
                onTermsClick = { /* TODO: navigate to terms and conditions screen */ },
                onContactClick = { /* TODO: navigate to contact screen */ },
                onNotesClick = { /* TODO: navigate to notes screen */ }
            )
        }
    }
}


@Composable
@Preview
fun HomeScreenContentPreview() {
    RoyalCityTheme {
        HomeScreenContent(
            onToggleDarkMode = {},
            onMenuClick = {},
        )
    }
}