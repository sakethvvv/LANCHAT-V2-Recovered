package com.saketh.lanchat.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.saketh.lanchat.LanChatApplication
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.database.entities.MessageEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.util.UUID

class GroupsViewModel(application: Application) : AndroidViewModel(application) {
    private val app = application as LanChatApplication
    private val mutableGroups = MutableStateFlow<List<GroupEntity>>(emptyList())
    val groups: StateFlow<List<GroupEntity>> = mutableGroups
    private val mutableContacts = MutableStateFlow<List<ConversationEntity>>(emptyList())
    val contacts: StateFlow<List<ConversationEntity>> = mutableContacts
    private val mutableError = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = mutableError

    init {
        viewModelScope.launch {
            app.database.groupDao().observeGroups().collect { mutableGroups.value = it }
        }
        viewModelScope.launch {
            app.database.conversationDao().observeConversations().collect {
                mutableContacts.value = it.filter { peer -> peer.contactStatus == "ACCEPTED" }
            }
        }
    }

    fun observeMembers(groupId: String): Flow<List<GroupMemberEntity>> = app.database.groupDao().observeMembers(groupId)
    fun observeMessages(groupId: String): Flow<List<MessageEntity>> = app.database.messageDao().observeMessages(groupId)

    suspend fun members(groupId: String): List<GroupMemberEntity> = app.database.groupDao().getMembers(groupId)

    fun addMember(groupId: String, peer: ConversationEntity) {
        viewModelScope.launch {
            val group = app.database.groupDao().getGroup(groupId) ?: return@launch
            if (!group.isAdmin) return@launch
            app.database.groupDao().upsertMember(
                GroupMemberEntity(groupId, peer.peerDeviceId, peer.peerDisplayName, peer.peerIp,
                    peer.peerPort, peer.peerPublicKey, "MEMBER")
            )
            app.networkRuntime.syncGroup(groupId)
        }
    }

    fun removeMember(groupId: String, deviceId: String) {
        viewModelScope.launch {
            val group = app.database.groupDao().getGroup(groupId) ?: return@launch
            if (group.isAdmin && deviceId != group.createdByDeviceId) {
                app.networkRuntime.removeGroupMember(groupId, deviceId)
            }
        }
    }

    fun sendMessage(groupId: String, text: String) {
        val messageText = text.trim()
        if (messageText.isEmpty()) return
        viewModelScope.launch {
            runCatching { app.networkRuntime.sendGroupMessage(groupId, messageText) }
                .onSuccess { mutableError.value = null }
                .onFailure { mutableError.value = it.message ?: "Group message could not be sent" }
        }
    }

    fun sendFile(groupId: String, uri: android.net.Uri) {
        viewModelScope.launch {
            runCatching { app.networkRuntime.sendGroupFile(groupId, uri) }
                .onSuccess {
                    mutableError.value = null
                    app.networkRuntime.sendGroupMessage(groupId, "A file was shared with this group")
                }
                .onFailure { mutableError.value = it.message ?: "Group file could not be shared" }
        }
    }

    fun setAdminsOnly(groupId: String, enabled: Boolean) {
        viewModelScope.launch {
            val group = app.database.groupDao().getGroup(groupId) ?: return@launch
            if (group.isAdmin) {
                app.database.groupDao().upsertGroup(group.copy(onlyAdminsCanSend = enabled))
                app.networkRuntime.syncGroup(groupId)
            }
        }
    }

    fun createGroup(name: String, selectedMembers: List<ConversationEntity> = emptyList()) {
        val cleanName = name.trim()
        if (cleanName.isBlank()) return
        viewModelScope.launch {
            val localId = app.networkRuntime.state.value.localDeviceId ?: "local-device"
            val groupId = UUID.randomUUID().toString()
            val group = GroupEntity(
                    groupId = groupId,
                    name = cleanName,
                    createdByDeviceId = localId,
                    isAdmin = true,
                    onlyAdminsCanSend = false
                )
            val members = buildList {
                add(GroupMemberEntity(groupId, localId, app.networkRuntime.state.value.localDisplayName ?: "You", "", 0, "", "ADMIN"))
                selectedMembers.forEach { peer -> add(GroupMemberEntity(groupId, peer.peerDeviceId, peer.peerDisplayName,
                    peer.peerIp, peer.peerPort, peer.peerPublicKey, "MEMBER")) }
            }
            runCatching { app.networkRuntime.createGroup(group, members) }
        }
    }

    fun deleteGroup(groupId: String) {
        viewModelScope.launch {
            app.database.groupDao().deleteGroup(groupId)
        }
    }
}
