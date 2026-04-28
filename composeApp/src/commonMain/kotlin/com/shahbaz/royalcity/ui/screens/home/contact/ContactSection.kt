package com.shahbaz.royalcity.ui.screens.home.contact

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shahbaz.royalcity.ui.theme.LocalAppColors
import com.shahbaz.royalcity.ui.theme.LocalDarkMode
import com.shahbaz.royalcity.ui.theme.RoyalCityTheme

@Composable
fun ContactSection(
    modifier: Modifier = Modifier,
    onSend: (name: String, email: String, message: String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val colors = LocalAppColors.current
    val isDarkMode = LocalDarkMode.current

    val ambientColor = if (isDarkMode) Color(0x4D000000) else Color(0x1A000000)
    val spotColor = if (isDarkMode) Color(0x66000000) else Color(0x33000000)

    Column(
        modifier = modifier.shadow(
                elevation = if (!isDarkMode) 16.dp else 0.dp,
                ambientColor = ambientColor,
                spotColor = spotColor
            ).background(colors.surface)
            .padding(vertical = 24.dp, horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        ContactInfoCard()

        Text(
            text = "We'd love to hear from you",
            style = MaterialTheme.typography.displayLarge,
            fontSize = 28.sp,
            lineHeight = 36.sp,
            color = LocalAppColors.current.textPrimary
        )

        ContactForm(
            name = name,
            email = email,
            message = message,
            onNameChange = { name = it },
            onEmailChange = { email = it },
            onMessageChange = { message = it },
            onSend = { onSend(name, email, message) })
    }
}

@Composable
@Preview
fun ContactSectionPreview() {
    RoyalCityTheme {
        ContactSection(
            modifier = Modifier,
            onSend = { name, email, message ->

            }
        )
    }
}