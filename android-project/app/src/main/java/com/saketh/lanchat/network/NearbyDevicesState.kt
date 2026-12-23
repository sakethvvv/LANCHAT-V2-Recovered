package com.saketh.lanchat.network

data class NearbyDeviceState(
    val deviceId: String,
    val displayName: String,
    val hostAddress: String,
    val port: Int,
    val isOnline: Boolean,
    val lastSeenMillis: Long,
    val connection: PeerConnectionState
)

data class NearbyDevicesState(
    val isInitializing: Boolean = true,
    val localDeviceId: String? = null,
    val localDisplayName: String? = null,
    val isAdvertising: Boolean = false,
    val isDiscovering: Boolean = false,
    val advertisingError: String? = null,
    val startupError: String? = null,
    val discoveryError: String? = null,
    val serverError: String? = null,
    val environmentWarning: String? = null,
    val devices: List<NearbyDeviceState> = emptyList()
)
