package com.shahbaz.royalcity.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.shahbaz.royalcity.ui.theme.LocalAppColors

@Composable
fun NavDrawer(
    isOpen: Boolean,
    onDismiss: () -> Unit,
    onAboutUs: () -> Unit,
    onVillas: () -> Unit,
    onContact: () -> Unit,
    onNotes: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalAppColors.current

    AnimatedVisibility(
        visible = isOpen,
        enter = fadeIn() + slideInVertically(initialOffsetY = { -it / 8 }),
        exit = fadeOut() + slideOutVertically(targetOffsetY = { -it / 8 })
    ) {
        Box(modifier = Modifier.fillMaxSize()) {

            // Backdrop
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0x40000000))
                    .clickable { onDismiss() }
            )

            // Drawer panel
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .shadow(8.dp, RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                    .clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp))
                    .background(colors.surface)
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                NavDrawerItem(label = "About Us", onClick = { onAboutUs(); onDismiss() })
                NavDrawerItem(label = "Villas", onClick = { onVillas(); onDismiss() })
                NavDrawerItem(label = "Contact", onClick = { onContact(); onDismiss() })
                NavDrawerItem(label = "Notes", onClick = { onNotes(); onDismiss() })
            }
        }
    }
}

@Composable
private fun NavDrawerItem(
    label: String,
    onClick: () -> Unit
) {
    val colors = LocalAppColors.current

    Text(
        text = label,
        style = MaterialTheme.typography.headlineMedium,
        color = colors.textPrimary,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .padding(vertical = 12.dp)
    )
}