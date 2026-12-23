package com.saketh.lanchat.ui.screens

import android.content.Intent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.ui.components.GlassButton
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassMessageBubble
import com.saketh.lanchat.ui.components.GlassTextField
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.theme.LanChatColors
import com.saketh.lanchat.viewmodel.GroupsViewModel

@Composable
fun GroupsScreen(darkTheme: Boolean, onBack: () -> Unit) {
    val context = LocalContext.current
    val viewModel: GroupsViewModel = viewModel()
    val groups by viewModel.groups.collectAsStateWithLifecycle()
    val contacts by viewModel.contacts.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    var selectedGroupId by remember { mutableStateOf<String?>(null) }
    var creating by remember { mutableStateOf(false) }
    var managing by remember { mutableStateOf(false) }
    var groupName by remember { mutableStateOf("") }
    var creatingMembers by remember { mutableStateOf<Set<String>>(emptySet()) }
    val filePicker = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        if (uri != null && selectedGroupId != null) {
            runCatching { context.contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            viewModel.sendFile(selectedGroupId!!, uri)
        }
    }
    var draft by remember(selectedGroupId) { mutableStateOf("") }
    val background = if (darkTheme) listOf(LanChatColors.DarkBackground, LanChatColors.DarkBackgroundGlow)
        else listOf(LanChatColors.LightBackground, LanChatColors.LightBackgroundGlow)
    val group = groups.firstOrNull { it.groupId == selectedGroupId }
    val members by remember(selectedGroupId) {
        selectedGroupId?.let(viewModel::observeMembers) ?: rememberEmptyMembers()
    }.collectAsStateWithLifecycle(initialValue = emptyList())
    val messages by remember(selectedGroupId) {
        selectedGroupId?.let(viewModel::observeMessages) ?: rememberEmptyMessages()
    }.collectAsStateWithLifecycle(initialValue = emptyList())

    Scaffold(containerColor = Color.Transparent) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().background(Brush.linearGradient(background))
                .padding(padding).padding(horizontal = 16.dp, vertical = 12.dp).imePadding(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (group == null) {
                GlassTopBar(
                    title = "Groups",
                    leadingContent = { GlassIconButton("Back", onBack) { Text("<", style = MaterialTheme.typography.titleLarge) } },
                    actions = { GlassIconButton("Create group", { creating = true }) { Text("+", style = MaterialTheme.typography.titleLarge) } }
                )
                Text("Offline groups on this Wi-Fi", style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                if (creating) {
                    GlassCard(Modifier.fillMaxWidth()) {
                        Text("Create group", style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        GlassTextField(groupName, { groupName = it.take(48) }, placeholder = "Group name")
                        Text("Add contacts", modifier = Modifier.padding(top = 12.dp), style = MaterialTheme.typography.titleSmall)
                        contacts.forEach { peer ->
                            val checked = peer.peerDeviceId in creatingMembers
                            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(checked, onCheckedChange = { checkedNow ->
                                    creatingMembers = if (checkedNow) creatingMembers + peer.peerDeviceId else creatingMembers - peer.peerDeviceId
                                })
                                Text(peer.peerDisplayName, style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                        if (contacts.isEmpty()) Text("Accept a friend request first to add group members.",
                            style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            TextButton(onClick = { creating = false; groupName = ""; creatingMembers = emptySet() }) { Text("Cancel") }
                            GlassButton(onClick = {
                                viewModel.createGroup(groupName, contacts.filter { it.peerDeviceId in creatingMembers })
                                creating = false; groupName = ""; creatingMembers = emptySet()
                            }, enabled = groupName.isNotBlank() && creatingMembers.isNotEmpty()) { Text("Create") }
                        }
                    }
                }
                if (groups.isEmpty()) {
                    GlassCard(Modifier.fillMaxWidth()) {
                        Text("No groups yet", style = MaterialTheme.typography.titleMedium)
                        Text("Create a group and add contacts from your accepted LANCHAT friends.",
                            modifier = Modifier.padding(top = 5.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                } else {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(groups, key = GroupEntity::groupId) { item ->
                            androidx.compose.material3.Surface(
                                onClick = { selectedGroupId = item.groupId }, modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.surface,
                                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    GroupAvatar(item.name)
                                    Column(Modifier.weight(1f).padding(start = 14.dp)) {
                                        Text(item.name, style = MaterialTheme.typography.titleMedium)
                                        Text("${if (item.isAdmin) "Admin" else "Member"} group  ·  ${item.lastMessageText.ifBlank { "Open group chat" }}",
                                            color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall, maxLines = 1)
                                    }
                                    Text("›", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.headlineSmall)
                                }
                            }
                        }
                    }
                }
            } else {
                GlassTopBar(
                    title = group.name,
                    leadingContent = { GlassIconButton("Back to groups", { selectedGroupId = null }) { Text("<", style = MaterialTheme.typography.titleLarge) } },
                    actions = if (group.isAdmin) ({ GlassIconButton("Manage members", { managing = true }) { Text("+", style = MaterialTheme.typography.titleLarge) } }) else null
                )
                GlassCard(Modifier.fillMaxWidth(), contentPadding = 12.dp) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        GroupAvatar(group.name)
                        Column(Modifier.padding(start = 12.dp)) {
                            Text("${members.size} members  ·  ${if (group.isAdmin) "Admin" else "Member"}", style = MaterialTheme.typography.bodyMedium)
                            Text(if (group.onlyAdminsCanSend) "Admins can send messages" else "All members can send messages",
                                style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                LazyColumn(Modifier.weight(1f).fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    if (error != null) item {
                        GlassCard(Modifier.fillMaxWidth(), contentPadding = 12.dp) {
                            Text(error.orEmpty(), color = MaterialTheme.colorScheme.error)
                        }
                    }
                    if (messages.isEmpty()) item {
                        GlassCard(Modifier.fillMaxWidth()) { Text("No messages yet", color = MaterialTheme.colorScheme.onSurfaceVariant) }
                    }
                    items(messages, key = MessageEntity::id) { message ->
                        Column {
                            if (!message.isOutgoing) Text(message.senderDeviceId, style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary, modifier = Modifier.padding(start = 8.dp, bottom = 2.dp))
                            GlassMessageBubble(message.text, message.isOutgoing)
                        }
                    }
                }
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    GlassIconButton("Share file with group", { filePicker.launch(arrayOf("*/*")) }) { Text("+") }
                    GlassTextField(draft, { draft = it }, modifier = Modifier.weight(1f), placeholder = "Message the group", singleLine = false)
                    GlassButton(onClick = { viewModel.sendMessage(group.groupId, draft); draft = "" }, enabled = draft.isNotBlank()) { Text("Send") }
                }
            }
        }
    }

    if (managing && group != null) {
        androidx.compose.material3.AlertDialog(
            onDismissRequest = { managing = false },
            title = { Text("Group members") },
            text = {
                Column {
                    members.forEach { member ->
                        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                            Text(member.displayName + if (member.deviceId == group.createdByDeviceId) "  ·  Admin" else "",
                                Modifier.weight(1f), maxLines = 1)
                            if (member.deviceId != group.createdByDeviceId) TextButton(onClick = { viewModel.removeMember(group.groupId, member.deviceId) }) { Text("Remove") }
                        }
                    }
                    Text("Add friend", modifier = Modifier.padding(top = 8.dp), style = MaterialTheme.typography.titleSmall)
                    contacts.filterNot { peer -> members.any { it.deviceId == peer.peerDeviceId } }.forEach { peer ->
                        TextButton(onClick = { viewModel.addMember(group.groupId, peer) }) { Text("+  ${peer.peerDisplayName}") }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(group.onlyAdminsCanSend, onCheckedChange = { viewModel.setAdminsOnly(group.groupId, it) })
                        Text("Admins only", style = MaterialTheme.typography.bodyMedium)
                    }
                }
            },
            confirmButton = { TextButton(onClick = { managing = false }) { Text("Done") } }
        )
    }
}

@Composable
private fun GroupAvatar(name: String) {
    androidx.compose.material3.Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.size(52.dp), contentColor = MaterialTheme.colorScheme.onPrimary) {
        androidx.compose.foundation.layout.Box(contentAlignment = Alignment.Center) {
            Text(name.trim().split(Regex("\\s+")).take(2).joinToString("") { it.take(1).uppercase() },
                style = MaterialTheme.typography.titleMedium)
        }
    }
}

private fun rememberEmptyMembers() = kotlinx.coroutines.flow.flowOf(emptyList<GroupMemberEntity>())
private fun rememberEmptyMessages() = kotlinx.coroutines.flow.flowOf(emptyList<MessageEntity>())
