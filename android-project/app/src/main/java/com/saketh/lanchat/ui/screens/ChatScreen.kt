package com.saketh.lanchat.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.FileProvider
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.database.entities.FileTransferEntity
import com.saketh.lanchat.messaging.FileTransferCoordinator
import com.saketh.lanchat.network.PeerConnectionStatus
import com.saketh.lanchat.ui.components.GlassButton
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassConnectionStatus
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassMessageBubble
import com.saketh.lanchat.ui.components.GlassStatusIndicator
import com.saketh.lanchat.ui.components.GlassTextField
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.components.GlassDialog
import com.saketh.lanchat.ui.theme.LanChatColors
import com.saketh.lanchat.viewmodel.ChatViewModel
import com.saketh.lanchat.viewmodel.ChatUiState
import kotlinx.coroutines.launch
import java.io.File
import java.text.DateFormat
import java.util.Date

@Composable
fun ChatScreen(
    peerDeviceId: String,
    viewModel: ChatViewModel,
    darkTheme: Boolean,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    var draft by rememberSaveable(peerDeviceId) { mutableStateOf("") }
    var editingNickname by remember { mutableStateOf(false) }
    var nicknameDraft by rememberSaveable(peerDeviceId) { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.takePersistableUriPermission(
                    uri,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            }
            viewModel.sendFile(uri)
        }
    }
    val listState = rememberLazyListState()

    LaunchedEffect(peerDeviceId) {
        viewModel.openConversation(peerDeviceId)
    }
    LaunchedEffect(state.messages.lastOrNull()?.id) {
        if (state.messages.isNotEmpty()) {
            listState.animateScrollToItem(state.messages.lastIndex)
        }
    }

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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(backgroundColors))
                .padding(contentPadding)
                .imePadding()
                .widthIn(max = 720.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlassTopBar(
                title = state.peerDisplayName,
                leadingContent = {
                    GlassIconButton(
                        contentDescription = "Back to nearby devices",
                        onClick = onBack
                    ) {
                        Text("‹", style = MaterialTheme.typography.headlineMedium)
                    }
                },
                actions = {
                    GlassIconButton(
                        contentDescription = "Rename this contact",
                        onClick = {
                            nicknameDraft = if (state.peerDisplayName == state.peerDeviceId) "" else state.peerDisplayName
                            editingNickname = true
                        }
                    ) { Text("N", style = MaterialTheme.typography.titleMedium) }
                    GlassIconButton(
                        contentDescription = "Connect to ${state.peerDisplayName}",
                        enabled = state.connection.status != PeerConnectionStatus.CONNECTING &&
                            state.connection.status != PeerConnectionStatus.CONNECTED,
                        onClick = viewModel::connect
                    ) {
                        Text(">", style = MaterialTheme.typography.titleLarge)
                    }
                }
            )

            ConnectionStatus(state)

            if (state.contactStatus != "ACCEPTED") {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Friend request required", style = MaterialTheme.typography.titleMedium)
                    Text(
                        when (state.contactStatus) {
                            "PENDING_INCOMING" -> "This device asked to connect. Accept before exchanging messages."
                            "PENDING_OUTGOING" -> "Request sent. Messages stay blocked until the peer accepts."
                            "REJECTED" -> "This request was declined. You can send a new request if you choose."
                            else -> "Seeing a nearby device does not grant access to your messages."
                        },
                        modifier = Modifier.padding(top = 6.dp, bottom = 12.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    when (state.contactStatus) {
                        "PENDING_INCOMING" -> Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            GlassButton(onClick = { viewModel.decideContact(false) }) { Text("Decline") }
                            GlassButton(onClick = { viewModel.decideContact(true) }) { Text("Accept") }
                        }
                        "NONE", "REJECTED" -> GlassButton(onClick = viewModel::requestContact) {
                            Text("Send friend request")
                        }
                    }
                }
            }

            state.error?.let { error ->
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = 14.dp
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    GlassButton(
                        onClick = viewModel::clearError,
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Dismiss", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
            state.messagingError?.let { error ->
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = 14.dp
                ) {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    GlassButton(
                        onClick = viewModel::clearMessagingError,
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Dismiss", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            when {
                state.isLoading -> Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                state.messages.isEmpty() && state.fileTransfers.isEmpty() -> Box(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    GlassCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "No messages yet",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text(
                            text = "Messages are stored on this device and remain queued until a LAN connection is available.",
                            modifier = Modifier.padding(top = 6.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                else -> LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    state = listState,
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.messages, key = MessageEntity::id) { message ->
                        MessageItem(
                            message = message,
                            onRetry = { viewModel.retryMessage(message.id) }
                        )
                    }
                    items(state.fileTransfers, key = { "file-${it.transferId}" }) { transfer ->
                        FileTransferRow(
                            transfer = transfer,
                            onAccept = { viewModel.acceptFile(transfer.transferId) },
                            onDecline = { viewModel.declineFile(transfer.transferId) },
                            onOpen = {
                                val localUri = transfer.localUri
                                if (localUri != null) {
                                    val contentUri = if (transfer.isOutgoing && localUri.startsWith("content:")) {
                                        android.net.Uri.parse(localUri)
                                    } else {
                                        FileProvider.getUriForFile(context, "${context.packageName}.files", File(localUri))
                                    }
                                    val intent = Intent(Intent.ACTION_VIEW).apply {
                                        setDataAndType(contentUri, transfer.mimeType)
                                        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                                    }
                                    runCatching { context.startActivity(intent) }
                                }
                            }
                        )
                    }
                }
            }

            if (state.contactStatus == "ACCEPTED") Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                GlassIconButton(
                    contentDescription = "Choose a file to share",
                    onClick = { filePicker.launch(arrayOf("*/*")) }
                ) { Text("+", style = MaterialTheme.typography.titleLarge) }
                GlassTextField(
                    value = draft,
                    onValueChange = { draft = it },
                    modifier = Modifier.weight(1f),
                    placeholder = "Write a message",
                    singleLine = false
                )
                GlassButton(
                    onClick = {
                        coroutineScope.launch {
                            if (viewModel.sendMessage(draft)) {
                                draft = ""
                            }
                        }
                    },
                    enabled = state.conversationAvailable &&
                        draft.isNotBlank() &&
                        !state.isSending
                ) {
                    Text("Send", style = MaterialTheme.typography.labelLarge)
                }
            }
            if (editingNickname) {
                GlassDialog(onDismissRequest = { editingNickname = false }, title = "Contact nickname") {
                    Text("This name is saved only on your device.", style = MaterialTheme.typography.bodyMedium)
                    androidx.compose.foundation.layout.Spacer(Modifier.height(10.dp))
                    GlassTextField(
                        value = nicknameDraft,
                        onValueChange = { nicknameDraft = it.take(40) },
                        placeholder = "Nickname",
                        singleLine = true
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                        horizontalArrangement = Arrangement.End
                    ) {
                        androidx.compose.material3.TextButton(onClick = {
                            viewModel.setNickname(null)
                            editingNickname = false
                        }) { Text("Reset") }
                        GlassButton(onClick = {
                            viewModel.setNickname(nicknameDraft)
                            editingNickname = false
                        }, enabled = nicknameDraft.isNotBlank()) { Text("Save") }
                    }
                }
            }
        }
    }
}

@Composable
private fun FileTransferRow(
    transfer: FileTransferEntity,
    onAccept: () -> Unit,
    onDecline: () -> Unit,
    onOpen: () -> Unit
) {
    GlassCard(modifier = Modifier.fillMaxWidth(), contentPadding = 14.dp) {
        Text(transfer.fileName, style = MaterialTheme.typography.titleSmall)
        val status = when (transfer.status) {
            FileTransferCoordinator.STATUS_OFFERED -> "Incoming file Â· review before download"
            FileTransferCoordinator.STATUS_WAITING -> "Waiting for recipient"
            FileTransferCoordinator.STATUS_SENDING -> "Sending Â· ${transfer.bytesTransferred} / ${transfer.fileSize} bytes"
            FileTransferCoordinator.STATUS_RECEIVING -> "Receiving Â· ${transfer.bytesTransferred} / ${transfer.fileSize} bytes"
            FileTransferCoordinator.STATUS_PAUSED -> transfer.errorMessage ?: "Paused Â· will resume after reconnect"
            FileTransferCoordinator.STATUS_SENT -> "Sent Â· checking receipt"
            FileTransferCoordinator.STATUS_COMPLETE -> "Transfer complete"
            FileTransferCoordinator.STATUS_DECLINED -> "Declined"
            FileTransferCoordinator.STATUS_FAILED -> transfer.errorMessage ?: "Transfer failed"
            else -> transfer.status
        }
        Text(status, modifier = Modifier.padding(top = 4.dp), style = MaterialTheme.typography.bodySmall)
        if (transfer.status == FileTransferCoordinator.STATUS_SENDING ||
            transfer.status == FileTransferCoordinator.STATUS_RECEIVING) {
            val progress = if (transfer.fileSize == 0L) 0f
            else (transfer.bytesTransferred.toFloat() / transfer.fileSize).coerceIn(0f, 1f)
            LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth().padding(top = 9.dp))
        }
        if (transfer.status == FileTransferCoordinator.STATUS_OFFERED) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                horizontalArrangement = Arrangement.End
            ) {
                androidx.compose.material3.TextButton(onClick = onDecline) { Text("Decline") }
                GlassButton(onClick = onAccept) { Text("Accept") }
            }
        }
        if (transfer.status == FileTransferCoordinator.STATUS_COMPLETE && transfer.localUri != null) {
            GlassButton(onClick = onOpen, modifier = Modifier.padding(top = 8.dp)) { Text("Open file") }
        }
    }
}

@Composable
private fun ConnectionStatus(state: ChatUiState) {
    val label: String
    val status: GlassConnectionStatus
    when (state.connection.status) {
        PeerConnectionStatus.CONNECTED -> {
            label = "Connected Â· encrypted; identity unverified"
            status = GlassConnectionStatus.ONLINE
        }
        PeerConnectionStatus.CONNECTING -> {
            label = "Connecting"
            status = GlassConnectionStatus.CONNECTING
        }
        PeerConnectionStatus.ERROR -> {
            label = state.connection.error ?: "Connection failed"
            status = GlassConnectionStatus.OFFLINE
        }
        PeerConnectionStatus.DISCONNECTED -> {
            label = "Offline Â· messages will queue"
            status = GlassConnectionStatus.OFFLINE
        }
    }
    GlassStatusIndicator(label = label, status = status)
}

@Composable
private fun MessageItem(
    message: MessageEntity,
    onRetry: () -> Unit
) {
    val deliveryStatus = if (!message.isOutgoing) {
        null
    } else {
        when (message.status) {
            "QUEUED" -> "Queued"
            "SENDING" -> "Sending"
            "SENT" -> "Sent Â· awaiting receipt"
            "DELIVERED" -> "Delivered"
            "FAILED" -> "Failed"
            else -> message.status
        }
    }
    Column {
        GlassMessageBubble(
            message = message.text,
            outgoing = message.isOutgoing,
            timestamp = remember(message.timestamp) {
                DateFormat.getTimeInstance(DateFormat.SHORT)
                    .format(Date(message.timestamp))
            },
            deliveryStatus = deliveryStatus
        )
        if (
            message.isOutgoing &&
            message.status != "DELIVERED" &&
            message.status != "SENDING"
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                GlassButton(onClick = onRetry) {
                    Text("Retry", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
