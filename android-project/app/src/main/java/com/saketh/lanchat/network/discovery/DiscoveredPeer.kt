package com.saketh.lanchat.network.discovery

data class DiscoveredPeer(
    val deviceId: String,
    val displayName: String,
    val hostAddress: String,
    val port: Int,
    val publicKeyBase64: String,
    val isOnline: Boolean,
    val lastSeenMillis: Long,
    val serviceName: String
)
