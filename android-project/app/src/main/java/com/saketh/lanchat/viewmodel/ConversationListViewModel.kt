package com.saketh.lanchat.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import com.saketh.lanchat.LanChatApplication
import com.saketh.lanchat.database.entities.ConversationEntity
import kotlinx.coroutines.flow.StateFlow

class ConversationListViewModel(application: Application) : AndroidViewModel(application) {
    private val runtime = (application as LanChatApplication).networkRuntime

    fun displayName(conversation: ConversationEntity): String =
        runtime.nicknameFor(conversation.peerDeviceId, conversation.peerDisplayName)

    val conversations = runtime.observeConversations().let { flow ->
        kotlinx.coroutines.flow.MutableStateFlow<List<ConversationEntity>>(emptyList()).also { state ->
            viewModelScope.launch { flow.collect { state.value = it } }
        }
    }
}
