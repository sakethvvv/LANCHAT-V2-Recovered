package com.saketh.lanchat.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.theme.LanChatColors
import com.saketh.lanchat.R

@Composable
fun AboutScreen(darkTheme: Boolean, onBack: () -> Unit) {
    val context = LocalContext.current
    val background = if (darkTheme) {
        listOf(LanChatColors.DarkBackground, LanChatColors.DarkBackgroundGlow)
    } else {
        listOf(LanChatColors.LightBackground, LanChatColors.LightBackgroundGlow)
    }
    Scaffold(containerColor = Color.Transparent) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(background))
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassTopBar(
                title = "About",
                leadingContent = {
                    GlassIconButton(contentDescription = "Back", onClick = onBack) {
                        Text("‹", style = MaterialTheme.typography.headlineMedium)
                    }
                }
            )
            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(R.drawable.lanchat_logo),
                        contentDescription = "LANCHAT V2 logo",
                        modifier = Modifier.fillMaxWidth().height(170.dp).padding(horizontal = 16.dp),
                        contentScale = androidx.compose.ui.layout.ContentScale.Fit
                    )
                    Text("LANCHAT V2", style = MaterialTheme.typography.headlineLarge)
                    Text(
                        text = "Designed and developed by Saketh Vedullapalli",
                        modifier = Modifier.padding(top = 10.dp),
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "Offline same-Wi-Fi messaging",
                        modifier = Modifier.padding(top = 14.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                    Text(
                        text = "Version 1.0.0  Â·  Build 1",
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    androidx.compose.material3.TextButton(onClick = {
                        runCatching {
                            context.startActivity(android.content.Intent(android.content.Intent.ACTION_SENDTO).apply {
                                data = android.net.Uri.parse("mailto:sakethvedullapalli@gmail.com")
                            })
                        }
                    }) { Text("sakethvedullapalli@gmail.com") }
                }
            }
        }
    }
}
