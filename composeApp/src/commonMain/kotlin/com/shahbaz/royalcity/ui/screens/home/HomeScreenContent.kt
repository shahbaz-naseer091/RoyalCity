package com.shahbaz.royalcity.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.shahbaz.royalcity.ui.components.StatCard
import com.shahbaz.royalcity.ui.components.TopBar
import com.shahbaz.royalcity.ui.theme.FaIcons
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme
import com.shahbaz.royalcity.ui.theme.faSolid
import com.shahbaz.royalcity.ui.theme.mainBackground

@Composable
fun HomeScreenContent(
    onToggleDarkMode: () -> Unit,
    onExploreVillas: () -> Unit,
    onTalkToUs: () -> Unit
) {

    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current
    val mainBackgroundColor = if (isDarkMode) colors.background else mainBackground

    Box(
        modifier = Modifier.fillMaxSize().background(mainBackgroundColor).statusBarsPadding()
    ) {

        Box(modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp).background(colors.navBar))

        Column(
            modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        ) {

            TopBar(
                modifier = Modifier.fillMaxWidth().height(80.dp),
                onToggleDarkMode = onToggleDarkMode,
                onMenuClick = { })

            Box(Modifier.height(24.dp).fillMaxWidth().background(Color.Transparent))

            Box(
                modifier = Modifier.fillMaxWidth()
            ) {

                AsyncImage(
                    model = "https://images.unsplash.com/photo-1489515217757-5fd1be406fef?w=2000&q=80",
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.matchParentSize()
                )

                Box(
                    modifier = Modifier.matchParentSize().background(Color(0xCC0F0D0C))
                )

                Column(
                    modifier = Modifier.fillMaxSize().padding(vertical = 24.dp, horizontal = 16.dp)
                ) {

                    Spacer(modifier = Modifier.height(36.dp))

                    Box(
                        modifier = Modifier.background(colors.tagBg)
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "BESPOKE STAYS",
                            style = MaterialTheme.typography.labelSmall,
                            letterSpacing = 2.sp,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "Be Our Guest",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Live like royalty in our handpicked villas. Discover peaceful escapes, premium amenities, and stays crafted for unforgettable moments.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(32.dp))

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

                    Spacer(modifier = Modifier.height(40.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(
                                value = "240+",
                                label = "ELITE VILLAS",
                                modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                value = "4.9/5",
                                label = "GUEST RATING",
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            StatCard(
                                value = "38", label = "DESTINATIONS", modifier = Modifier.weight(1f)
                            )
                            StatCard(
                                value = "24/7", label = "CONCIERGE", modifier = Modifier.weight(1f)
                            )
                        }
                    }


                }

            }


            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "SIGNATURE STAYS",
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 2.sp,
                color = colors.textMuted
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}


@Composable
@Preview
fun HomeScreenContentPreview() {
    RoyalCityTheme {
        HomeScreenContent(
            onToggleDarkMode = {},
            onExploreVillas = {},
            onTalkToUs = {}
        )
    }
}