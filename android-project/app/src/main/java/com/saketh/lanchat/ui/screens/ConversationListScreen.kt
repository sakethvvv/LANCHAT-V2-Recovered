package com.saketh.lanchat.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassSearchBar
import com.saketh.lanchat.ui.components.GlassBottomNavigation
import com.saketh.lanchat.ui.components.GlassNavigationItem
import com.saketh.lanchat.ui.theme.LanChatColors
import com.saketh.lanchat.viewmodel.ConversationListViewModel
import java.text.DateFormat
import java.util.Date

@Composable
fun ConversationListScreen(
    viewModel: ConversationListViewModel,
    darkTheme: Boolean,
    onOpenNearby: () -> Unit,
    onOpenCalls: () -> Unit,
    onOpenGroups: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenConversation: (String) -> Unit
) {
    val conversations by viewModel.conversations.collectAsStateWithLifecycle()
    var query by remember { mutableStateOf("") }
    val visible = remember(conversations, query) {
        if (query.isBlank()) conversations
        else conversations.filter {
            viewModel.displayName(it).contains(query, ignoreCase = true) ||
                it.peerDisplayName.contains(query, ignoreCase = true) ||
                it.lastMessageText.contains(query, ignoreCase = true)
        }
    }
    val background = if (darkTheme) {
        listOf(LanChatColors.DarkBackground, LanChatColors.DarkBackgroundGlow)
    } else {
        listOf(LanChatColors.LightBackground, LanChatColors.LightBackgroundGlow)
    }

    Scaffold(
        containerColor = Color.Transparent,
        bottomBar = {
            GlassBottomNavigation(
                items = listOf(
                    GlassNavigationItem("chats", "Chats") { Text("\u25CF", style = MaterialTheme.typography.titleLarge) },
                    GlassNavigationItem("nearby", "Nearby") { Text("\u2316", style = MaterialTheme.typography.titleLarge) },
                    GlassNavigationItem("groups", "Groups") { Text("\u25C9", style = MaterialTheme.typography.titleLarge) },
                    GlassNavigationItem("calls", "Calls") { Text("\u260E", style = MaterialTheme.typography.titleLarge) },
                    GlassNavigationItem("settings", "Settings") { Text("\u2699", style = MaterialTheme.typography.titleLarge) }
                ),
                selectedRoute = "chats",
                onDestinationSelected = { route ->
                    when (route) {
                        "nearby" -> onOpenNearby()
                        "groups" -> onOpenGroups()
                        "calls" -> onOpenCalls()
                        "settings" -> onOpenSettings()
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(background))
                .padding(padding)
                .widthIn(max = 720.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassCard(contentPadding = 14.dp) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("LANCHAT  V2", style = MaterialTheme.typography.titleLarge)
                        Text(
                            "Private messages over local Wi-Fi",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    androidx.compose.material3.Surface(
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)
                    ) {
                        Text(
                            "LOCAL / PRIVATE",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
            Text(text = "Your conversations", style = MaterialTheme.typography.headlineSmall)
            GlassSearchBar(
                value = query,
                onValueChange = { query = it },
                placeholder = "Search conversations..."
            )
            if (conversations.isEmpty()) {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("No conversations yet", style = MaterialTheme.typography.titleMedium)
                    Text(
                        text = "Discover a LANCHAT peer or open a conversation from Nearby devices.",
                        modifier = Modifier.padding(top = 6.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    items(visible, key = ConversationEntity::peerDeviceId) { conversation ->
                        androidx.compose.animation.AnimatedVisibility(
                            visible = true,
                            enter = androidx.compose.animation.fadeIn() + androidx.compose.animation.slideInVertically { it / 8 }
                        ) {
                            ConversationRow(
                                conversation = conversation,
                                displayName = viewModel.displayName(conversation),
                                onClick = { onOpenConversation(conversation.peerDeviceId) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ConversationRow(
    conversation: ConversationEntity,
    displayName: String,
    onClick: () -> Unit
) {
    androidx.compose.material3.Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.72f),
        border = androidx.compose.foundation.BorderStroke(
            1.dp,
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.38f)
        )
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .background(
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                        androidx.compose.foundation.shape.CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = displayName.take(1).uppercase(),
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Column(
                modifier = Modifier.weight(1f).padding(start = 12.dp)
            ) {
                Text(
                    text = displayName,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = conversation.lastMessageText.ifBlank { "No messages yet" },
                    modifier = Modifier.padding(top = 2.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                if (conversation.contactStatus == "PENDING_INCOMING" ||
                    conversation.contactStatus == "PENDING_OUTGOING") {
                    Text(
                        text = if (conversation.contactStatus == "PENDING_INCOMING")
                            "Friend request Â· tap to review" else "Friend request sent",
                        modifier = Modifier.padding(top = 3.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            if (conversation.lastMessageTimestamp > 0L) {
                Text(
                    text = DateFormat.getDateInstance(DateFormat.SHORT)
                        .format(Date(conversation.lastMessageTimestamp)),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (conversation.unreadCount > 0) {
                Spacer(Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .background(
                            MaterialTheme.colorScheme.primary,
                            androidx.compose.foundation.shape.CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = conversation.unreadCount.coerceAtMost(99).toString(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }
    }
}
