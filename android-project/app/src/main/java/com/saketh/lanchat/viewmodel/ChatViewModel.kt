package com.saketh.lanchat.viewmodel

import android.app.Application
import android.database.sqlite.SQLiteException
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.saketh.lanchat.LanChatApplication
import com.saketh.lanchat.database.entities.FileTransferEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.network.LanChatNetworkRuntime
import com.saketh.lanchat.network.PeerConnectionState
import com.saketh.lanchat.network.PeerConnectionStatus
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import java.io.IOException

data class ChatUiState(
    val peerDeviceId: String? = null,
    val peerDisplayName: String = "LANCHAT peer",
    val isLoading: Boolean = true,
    val conversationAvailable: Boolean = false,
    val isSending: Boolean = false,
    val messages: List<MessageEntity> = emptyList(),
    val connection: PeerConnectionState =
        PeerConnectionState(PeerConnectionStatus.DISCONNECTED),
    val error: String? = null,
    val messagingError: String? = null,
    val contactStatus: String = "NONE",
    val fileTransfers: List<FileTransferEntity> = emptyList()
)

class ChatViewModel(application: Application) : AndroidViewModel(application) {
    private val runtime: LanChatNetworkRuntime =
        (application as LanChatApplication).networkRuntime
    private val mutableState = MutableStateFlow(ChatUiState())
    private var observeJob: Job? = null
    private var advertisedPeerName: String = "LANCHAT peer"

    val state: StateFlow<ChatUiState> = mutableState

    fun openConversation(peerDeviceId: String) {
        if (
            mutableState.value.peerDeviceId == peerDeviceId &&
            observeJob?.isActive == true
        ) {
            return
        }
        observeJob?.cancel()
        mutableState.value = ChatUiState(peerDeviceId = peerDeviceId)
        observeJob = viewModelScope.launch {
            try {
                if (runtime.prepareConversation(peerDeviceId) == null) {
                    mutableState.value = mutableState.value.copy(
                        isLoading = false,
                        error = "This peer is no longer available on the local network."
                    )
                    return@launch
                }
                advertisedPeerName = runtime.prepareConversation(peerDeviceId)?.peerDisplayName ?: "LANCHAT peer"
                var previousMessageCount = -1
                combine(
                    runtime.observeConversation(peerDeviceId),
                    runtime.observeMessages(peerDeviceId),
                    runtime.observeFileTransfers(peerDeviceId),
                    runtime.connectionStates,
                    runtime.messagingError
                ) { conversation, messages, fileTransfers, connections, messagingError ->
                    ChatUiState(
                        peerDeviceId = peerDeviceId,
                        peerDisplayName = conversation?.let {
                            runtime.nicknameFor(peerDeviceId, it.peerDisplayName)
                        } ?: "LANCHAT peer",
                        isLoading = false,
                        conversationAvailable = conversation != null,
                        messages = messages,
                        connection = connections[peerDeviceId]
                            ?: PeerConnectionState(PeerConnectionStatus.DISCONNECTED),
                        messagingError = messagingError,
                        contactStatus = conversation?.contactStatus ?: "NONE",
                        fileTransfers = fileTransfers
                    )
                }.collect { newState ->
                    mutableState.value = newState.copy(
                        isSending = mutableState.value.isSending,
                        error = mutableState.value.error
                    )
                    if (newState.messages.size != previousMessageCount) {
                        previousMessageCount = newState.messages.size
                        runtime.markConversationRead(peerDeviceId)
                    }
                }
            } catch (exception: SQLiteException) {
                mutableState.value = mutableState.value.copy(
                    isLoading = false,
                    error = "Conversation history could not be loaded."
                )
            }
        }
    }

    fun connect() {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        viewModelScope.launch { runtime.connect(peerDeviceId) }
    }

    fun requestContact() {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        viewModelScope.launch {
            try {
                runtime.connect(peerDeviceId)
                runtime.sendContactRequest(peerDeviceId)
                mutableState.value = mutableState.value.copy(contactStatus = "PENDING_OUTGOING", error = null)
            } catch (exception: Exception) {
                mutableState.value = mutableState.value.copy(error = exception.message ?: "Friend request could not be sent")
            }
        }
    }

    fun decideContact(accepted: Boolean) {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        viewModelScope.launch {
            try {
                runtime.decideContact(peerDeviceId, accepted)
                mutableState.value = mutableState.value.copy(
                    contactStatus = if (accepted) "ACCEPTED" else "REJECTED",
                    error = null
                )
            } catch (exception: Exception) {
                mutableState.value = mutableState.value.copy(error = exception.message ?: "Friend request could not be updated")
            }
        }
    }

    fun setNickname(nickname: String?) {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        runtime.setNickname(peerDeviceId, nickname)
        val fallback = advertisedPeerName
        mutableState.value = mutableState.value.copy(
            peerDisplayName = nickname?.trim()?.takeIf(String::isNotBlank) ?: fallback
        )
    }

    fun sendFile(uri: android.net.Uri) {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        viewModelScope.launch {
            try {
                runtime.sendFile(peerDeviceId, uri)
                mutableState.value = mutableState.value.copy(error = null)
            } catch (exception: Exception) {
                mutableState.value = mutableState.value.copy(
                    error = exception.message ?: "File transfer could not be started."
                )
            }
        }
    }

    fun acceptFile(transferId: String) {
        viewModelScope.launch {
            try { runtime.acceptFile(transferId) }
            catch (exception: Exception) {
                mutableState.value = mutableState.value.copy(error = exception.message ?: "File could not be accepted.")
            }
        }
    }

    fun declineFile(transferId: String) {
        viewModelScope.launch {
            try { runtime.declineFile(transferId) }
            catch (exception: Exception) {
                mutableState.value = mutableState.value.copy(error = exception.message ?: "File could not be declined.")
            }
        }
    }

    suspend fun sendMessage(text: String): Boolean {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return false
        if (text.isBlank() || mutableState.value.isSending) return false
        mutableState.value = mutableState.value.copy(isSending = true, error = null)
        return try {
            runtime.sendMessage(peerDeviceId, text)
            true
        } catch (exception: IOException) {
            mutableState.value = mutableState.value.copy(
                error = exception.message ?: "Message could not be sent."
            )
            false
        } catch (exception: SQLiteException) {
            mutableState.value = mutableState.value.copy(
                error = "Message could not be saved on this device."
            )
            false
        } catch (exception: IllegalArgumentException) {
            mutableState.value = mutableState.value.copy(
                error = exception.message ?: "This message cannot be sent."
            )
            false
        } finally {
            mutableState.value = mutableState.value.copy(isSending = false)
        }
    }

    fun retryMessage(messageId: String) {
        val peerDeviceId = mutableState.value.peerDeviceId ?: return
        viewModelScope.launch {
            try {
                runtime.retryMessage(peerDeviceId, messageId)
                mutableState.value = mutableState.value.copy(error = null)
            } catch (exception: IOException) {
                mutableState.value = mutableState.value.copy(
                    error = exception.message ?: "Message retry could not be started."
                )
            } catch (exception: SQLiteException) {
                mutableState.value = mutableState.value.copy(
                    error = "Message status could not be saved."
                )
            } catch (exception: IllegalArgumentException) {
                mutableState.value = mutableState.value.copy(
                    error = exception.message ?: "This message cannot be retried."
                )
            }
        }
    }

    fun clearError() {
        mutableState.value = mutableState.value.copy(error = null)
    }

    fun clearMessagingError() {
        runtime.clearMessagingError()
    }
}
