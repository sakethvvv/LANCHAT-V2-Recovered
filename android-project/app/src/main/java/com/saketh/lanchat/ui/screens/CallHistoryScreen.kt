package com.saketh.lanchat.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.theme.LanChatColors

@Composable
fun CallHistoryScreen(darkTheme: Boolean, onBack: () -> Unit) {
    val background = if (darkTheme) {
        listOf(LanChatColors.DarkBackground, LanChatColors.DarkBackgroundGlow)
    } else {
        listOf(LanChatColors.LightBackground, LanChatColors.LightBackgroundGlow)
    }
    Scaffold(containerColor = Color.Transparent) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(background))
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                GlassTopBar(
                    title = "Call history",
                    leadingContent = {
                        GlassIconButton(contentDescription = "Back", onClick = onBack) {
                            Text("‹")
                        }
                    }
                )
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Call diagnostics", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Voice signaling and call logging are not implemented as functional calling yet.",
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("No call history", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "No real calls have been recorded.",
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
