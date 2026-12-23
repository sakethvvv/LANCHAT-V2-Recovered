package com.saketh.lanchat.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.saketh.lanchat.LanChatApplication
import com.saketh.lanchat.network.LanChatNetworkRuntime
import com.saketh.lanchat.network.NearbyDevicesState
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import com.saketh.lanchat.database.entities.ConversationEntity
import kotlinx.coroutines.launch

class NearbyDevicesViewModel(application: Application) : AndroidViewModel(application) {
    private val networkRuntime: LanChatNetworkRuntime =
        (application as LanChatApplication).networkRuntime

    val state: StateFlow<NearbyDevicesState> = networkRuntime.state
    val conversations = MutableStateFlow<Map<String, ConversationEntity>>(emptyMap())

    init {
        viewModelScope.launch {
            networkRuntime.observeConversations().collect { rows ->
                conversations.value = rows.associateBy(ConversationEntity::peerDeviceId)
            }
        }
    }

    fun connect(deviceId: String) {
        viewModelScope.launch {
            networkRuntime.connect(deviceId)
        }
    }

    fun requestContact(deviceId: String) {
        viewModelScope.launch {
            networkRuntime.connect(deviceId)
            networkRuntime.sendContactRequest(deviceId)
        }
    }

    fun restartDiscovery() {
        networkRuntime.restartDiscovery()
    }

    fun retryInitialization() {
        networkRuntime.retryInitialization()
    }
}
