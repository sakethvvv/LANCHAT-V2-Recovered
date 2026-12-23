package com.saketh.lanchat.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.saketh.lanchat.network.NearbyDeviceState
import com.saketh.lanchat.network.NearbyDevicesState
import com.saketh.lanchat.network.PeerConnectionStatus
import com.saketh.lanchat.ui.components.GlassButton
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassConnectionStatus
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassStatusIndicator
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.theme.LanChatColors
import com.saketh.lanchat.ui.theme.LocalLanChatGlassPalette
import com.saketh.lanchat.viewmodel.NearbyDevicesViewModel

@Composable
fun NearbyDevicesScreen(
    viewModel: NearbyDevicesViewModel,
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onOpenChat: (String) -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val conversations by viewModel.conversations.collectAsStateWithLifecycle()
    val localDeviceId = state.localDeviceId
    val localDisplayName = state.localDisplayName
    val backgroundColors = if (darkTheme) {
        listOf(
            LanChatColors.DarkBackground,
            LanChatColors.DarkBackgroundGlow,
            LanChatColors.DarkBackground
        )
    } else {
        listOf(
            LanChatColors.LightBackground,
            LanChatColors.LightBackgroundGlow,
            LanChatColors.LightBackground
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.Transparent
    ) { contentPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(backgroundColors))
                .padding(contentPadding)
        ) {
            LazyColumn(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .widthIn(max = 640.dp)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    GlassTopBar(
                        title = "Nearby devices",
                        actions = {
                            GlassIconButton(
                                contentDescription = "Restart nearby device discovery",
                                onClick = viewModel::restartDiscovery
                            ) {
                                Text("↻", style = MaterialTheme.typography.titleLarge)
                            }
                        }
                    )
                }
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "Your local network",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Find LANCHAT devices on the same reachable Wi-Fi network.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                if (state.isInitializing) {
                    item { LoadingCard("Preparing LAN discovery…") }
                }
                state.startupError?.let { error ->
                    item {
                        ErrorCard(
                            title = "LAN setup failed",
                            message = error,
                            actionLabel = "Retry setup",
                            onAction = viewModel::retryInitialization
                        )
                    }
                }
                state.serverError?.let { error ->
                    item {
                        ErrorCard(
                            title = "Connection listener stopped",
                            message = error,
                            actionLabel = "Retry setup",
                            onAction = viewModel::retryInitialization
                        )
                    }
                }
                state.advertisingError?.let { error ->
                    item {
                        ErrorCard(
                            title = "LAN visibility issue",
                            message = error,
                            actionLabel = "Try again",
                            onAction = viewModel::restartDiscovery
                        )
                    }
                }
                state.environmentWarning?.let { warning ->
                    item {
                        GlassCard(modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = "Network monitoring warning",
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = warning,
                                modifier = Modifier.padding(top = 6.dp),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                if (localDeviceId != null && localDisplayName != null) {
                    item {
                        LocalDeviceCard(
                            displayName = localDisplayName,
                            deviceId = localDeviceId,
                            isAdvertising = state.isAdvertising
                        )
                    }
                }
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Devices",
                            modifier = Modifier.weight(1f),
                            style = MaterialTheme.typography.titleLarge
                        )
                        GlassStatusIndicator(
                            label = if (state.isDiscovering) "Scanning" else "Paused",
                            status = if (state.isDiscovering) {
                                GlassConnectionStatus.CONNECTING
                            } else {
                                GlassConnectionStatus.OFFLINE
                            }
                        )
                    }
                }
                state.discoveryError?.let { error ->
                    item {
                        ErrorCard(
                            title = "Discovery issue",
                            message = error,
                            actionLabel = "Scan again",
                            onAction = viewModel::restartDiscovery
                        )
                    }
                }
                if (
                    !state.isInitializing &&
                    state.devices.isEmpty() &&
                    state.startupError == null &&
                    state.serverError == null &&
                    state.discoveryError == null
                ) {
                    item {
                        if (state.isDiscovering) {
                            LoadingCard("Searching for LANCHAT devices…")
                        } else {
                            ErrorCard(
                                title = "Discovery is not active",
                                message = "Start a fresh scan to look for nearby LANCHAT devices.",
                                actionLabel = "Scan again",
                                onAction = viewModel::restartDiscovery
                            )
                        }
                    }
                }
                items(state.devices, key = NearbyDeviceState::deviceId) { device ->
                    NearbyDeviceCard(
                        device = device,
                        contactStatus = conversations[device.deviceId]?.contactStatus ?: "NONE",
                        onConnect = { viewModel.connect(device.deviceId) },
                        onRequestContact = { viewModel.requestContact(device.deviceId) },
                        onOpenChat = { onOpenChat(device.deviceId) }
                    )
                }
                item {
                    Text(
                        text = "LANCHAT 1.x encrypts the connection after key exchange, but does not authenticate a peer's identity.",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun LocalDeviceCard(
    displayName: String,
    deviceId: String,
    isAdvertising: Boolean
) {
    GlassCard(modifier = Modifier.fillMaxWidth(), contentPadding = 18.dp) {
        Text(
            text = "THIS DEVICE",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = displayName,
            modifier = Modifier.padding(top = 5.dp),
            style = MaterialTheme.typography.titleLarge
        )
        Text(
            text = deviceId,
            modifier = Modifier.padding(top = 3.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(12.dp))
        GlassStatusIndicator(
            label = if (isAdvertising) "Visible to LANCHAT peers" else "Not advertising",
            status = if (isAdvertising) {
                GlassConnectionStatus.ONLINE
            } else {
                GlassConnectionStatus.OFFLINE
            }
        )
    }
}

@Composable
private fun NearbyDeviceCard(
    device: NearbyDeviceState,
    contactStatus: String,
    onConnect: () -> Unit,
    onRequestContact: () -> Unit,
    onOpenChat: () -> Unit
) {
    val glass = LocalLanChatGlassPalette.current
    GlassCard(modifier = Modifier.fillMaxWidth(), contentPadding = 18.dp) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            val initials = device.displayName.trim()
                .split(Regex("\\s+"))
                .filter(String::isNotBlank)
                .take(2)
                .joinToString("") { it.take(1).uppercase() }
                .ifBlank { "\u2022" }
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(glass.highlight)
                    .border(1.dp, glass.border, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = initials,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 14.dp)
            ) {
                Text(
                    text = device.displayName,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = device.deviceId,
                    modifier = Modifier.padding(top = 2.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = "${device.hostAddress}:${device.port}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(10.dp))
        val status = when (device.connection.status) {
            PeerConnectionStatus.CONNECTED ->
                "Connected · encrypted; identity unverified" to GlassConnectionStatus.ONLINE
            PeerConnectionStatus.CONNECTING ->
                "Connecting" to GlassConnectionStatus.CONNECTING
            PeerConnectionStatus.ERROR ->
                "Connection failed" to GlassConnectionStatus.OFFLINE
            PeerConnectionStatus.DISCONNECTED -> if (device.isOnline) {
                "Available on LAN" to GlassConnectionStatus.ONLINE
            } else {
                "Offline" to GlassConnectionStatus.OFFLINE
            }
        }
        GlassStatusIndicator(label = status.first, status = status.second)
        device.connection.error?.let { error ->
            Text(
                text = error,
                modifier = Modifier.padding(top = 7.dp),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.End),
        ) {
            val connecting = device.connection.status == PeerConnectionStatus.CONNECTING
            val connected = device.connection.status == PeerConnectionStatus.CONNECTED
            GlassButton(
                onClick = if (contactStatus == "ACCEPTED") onOpenChat else onRequestContact,
                enabled = !connecting && contactStatus !in setOf("PENDING_INCOMING", "PENDING_OUTGOING")
            ) {
                Text(
                    when (contactStatus) {
                        "ACCEPTED" -> "Message"
                        "PENDING_INCOMING", "PENDING_OUTGOING" -> "Request pending"
                        else -> "Request friendship"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }
            GlassButton(
                onClick = onConnect,
                enabled = !connecting && !connected
            ) {
                Text(
                    text = when {
                        connected -> "Connected"
                        connecting -> "Connecting…"
                        device.connection.status == PeerConnectionStatus.ERROR -> "Retry"
                        else -> "Connect"
                    },
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

@Composable
private fun LoadingCard(message: String) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            CircularProgressIndicator(
                modifier = Modifier.size(22.dp),
                strokeWidth = 2.dp
            )
            Text(message, style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
private fun ErrorCard(
    title: String,
    message: String,
    actionLabel: String,
    onAction: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth()) {
        Text(title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = message,
            modifier = Modifier.padding(top = 6.dp, bottom = 14.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        GlassButton(onClick = onAction) {
            Text(actionLabel, style = MaterialTheme.typography.labelLarge)
        }
    }
}
