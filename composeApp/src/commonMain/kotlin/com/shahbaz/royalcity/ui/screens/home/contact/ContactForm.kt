package com.shahbaz.royalcity.ui.screens.home.contact

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.components.ContactTextField
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable fun ContactForm(
    name: String,
    email: String,
    message: String,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSend: () -> Unit
) {
    val colors = LocalAppColors.current

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ContactTextField(
            value = name,
            onValueChange = onNameChange,
            placeholder = "Your Name"
        )

        ContactTextField(
            value = email,
            onValueChange = onEmailChange,
            placeholder = "Email",
            keyboardType = KeyboardType.Email
        )

        ContactTextField(
            value = message,
            onValueChange = onMessageChange,
            placeholder = "Your Message...",
            minLines = 5,
            maxLines = 8
        )

        Box(
            modifier = Modifier
                .background(colors.textPrimary)
                .clickable { onSend() }
                .padding(horizontal = 24.dp, vertical = 14.dp)
        ) {
            Text(
                text = "Send",
                style = MaterialTheme.typography.labelLarge,
                color = colors.surface,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}