package com.saketh.lanchat.network.discovery

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.net.wifi.WifiManager
import android.os.Build
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.InetAddress
import java.nio.charset.StandardCharsets
import java.util.ArrayDeque

class NsdDiscoveryManager(
    context: Context,
    private val scope: CoroutineScope,
    private val localDeviceId: String,
    private val localDisplayName: String,
    private val localPublicKey: String,
    private val localPort: Int
) {
    private val appContext = context.applicationContext
    private val nsdManager = appContext.getSystemService(Context.NSD_SERVICE) as? NsdManager
    private val peersById = LinkedHashMap<String, DiscoveredPeer>()
    private val servicesByDeviceId = HashMap<String, MutableMap<String, DiscoveredPeer>>()
    private val serviceToDeviceId = HashMap<String, String>()
    private val queuedServiceNames = HashSet<String>()
    private val lostServiceNames = HashSet<String>()
    private val rediscoveredServices = HashMap<String, PendingResolution>()
    private val resolveQueue = ArrayDeque<PendingResolution>()
    private val mutableDiscoveredPeers = MutableStateFlow<List<DiscoveredPeer>>(emptyList())
    private val mutableIsAdvertising = MutableStateFlow(false)
    private val mutableIsDiscovering = MutableStateFlow(false)
    private val mutableAdvertisingError = MutableStateFlow<String?>(null)
    private val mutableDiscoveryError = MutableStateFlow<String?>(null)
    private val wifiManager = appContext.getSystemService(Context.WIFI_SERVICE) as? WifiManager

    private var registrationListener: NsdManager.RegistrationListener? = null
    private var discoveryListener: NsdManager.DiscoveryListener? = null
    private var multicastLock: WifiManager.MulticastLock? = null
    private var resolutionInProgress: String? = null
    private var restartAfterStop = false
    private var networkAvailable = true
    @Volatile
    private var closed = false
    private var pruneJob: Job? = null

    val discoveredPeers: StateFlow<List<DiscoveredPeer>> = mutableDiscoveredPeers
    val isAdvertising: StateFlow<Boolean> = mutableIsAdvertising
    val isDiscovering: StateFlow<Boolean> = mutableIsDiscovering
    val advertisingError: StateFlow<String?> = mutableAdvertisingError
    val discoveryError: StateFlow<String?> = mutableDiscoveryError

    fun start() {
        closed = false
        startPruning()
        registerService()
        startDiscovery()
    }

    fun restartDiscovery() {
        if (closed) return
        networkAvailable = true
        mutableDiscoveryError.value = null
        if (registrationListener == null) registerService()
        val listener = discoveryListener
        if (listener == null) {
            startDiscovery()
            return
        }
        restartAfterStop = true
        try {
            nsdManager?.stopServiceDiscovery(listener)
                ?: throw IllegalStateException("Android NSD service is unavailable")
        } catch (exception: Exception) {
            restartAfterStop = false
            mutableDiscoveryError.value =
                exception.message ?: "Unable to restart LAN discovery"
        }
    }

    fun onNetworkLost() {
        networkAvailable = false
        restartAfterStop = false
        resolveQueue.clear()
        queuedServiceNames.clear()
        serviceToDeviceId.clear()
        lostServiceNames.clear()
        rediscoveredServices.clear()
        resolutionInProgress?.let { lostServiceNames += it }
        servicesByDeviceId.clear()
        peersById.replaceAll { _, peer ->
            peer.copy(isOnline = false, lastSeenMillis = System.currentTimeMillis())
        }
        publishPeers()
        stopDiscovery()
        stopAdvertising()
        releaseMulticastLock()
    }

    fun onNetworkAvailable() {
        if (closed) return
        networkAvailable = true
        if (registrationListener == null) registerService()
        restartDiscovery()
    }

    fun close() {
        closed = true
        restartAfterStop = false
        pruneJob?.cancel()
        pruneJob = null
        stopDiscovery()
        stopAdvertising()
        resolveQueue.clear()
        queuedServiceNames.clear()
        rediscoveredServices.clear()
        releaseMulticastLock()
    }

    private fun registerService() {
        if (registrationListener != null) return
        val manager = nsdManager
        if (manager == null) {
            mutableAdvertisingError.value = "Android service discovery is unavailable"
            return
        }
        val serviceInfo = NsdServiceInfo().apply {
            serviceName = "$SERVICE_PREFIX$localDisplayName-$localDeviceId"
            serviceType = SERVICE_TYPE
            port = localPort
            setAttribute(ATTRIBUTE_DEVICE_ID, localDeviceId)
            setAttribute(ATTRIBUTE_DISPLAY_NAME, localDisplayName)
            setAttribute(ATTRIBUTE_PUBLIC_KEY, localPublicKey)
        }
        val listener = object : NsdManager.RegistrationListener {
            override fun onServiceRegistered(info: NsdServiceInfo) {
                if (registrationListener !== this) return
                mutableIsAdvertising.value = true
                mutableAdvertisingError.value = null
            }

            override fun onRegistrationFailed(info: NsdServiceInfo, errorCode: Int) {
                if (registrationListener !== this) return
                registrationListener = null
                mutableIsAdvertising.value = false
                mutableAdvertisingError.value =
                    "LAN service registration failed (code $errorCode)"
            }

            override fun onServiceUnregistered(info: NsdServiceInfo) {
                if (registrationListener !== this) return
                mutableIsAdvertising.value = false
            }

            override fun onUnregistrationFailed(info: NsdServiceInfo, errorCode: Int) {
                if (registrationListener === this) {
                    registrationListener = null
                    mutableIsAdvertising.value = false
                }
                mutableAdvertisingError.value =
                    "LAN service unregistration failed (code $errorCode)"
            }
        }
        registrationListener = listener
        try {
            manager.registerService(serviceInfo, NsdManager.PROTOCOL_DNS_SD, listener)
        } catch (exception: Exception) {
            registrationListener = null
            mutableIsAdvertising.value = false
            mutableAdvertisingError.value =
                exception.message ?: "Unable to advertise this device on the LAN"
        }
    }

    private fun stopAdvertising() {
        val listener = registrationListener ?: return
        registrationListener = null
        try {
            nsdManager?.unregisterService(listener)
        } catch (exception: Exception) {
            mutableAdvertisingError.value =
                exception.message ?: "Unable to stop LAN service advertisement"
        } finally {
            mutableIsAdvertising.value = false
        }
    }

    private fun startDiscovery() {
        if (closed || discoveryListener != null) return
        val manager = nsdManager
        if (manager == null) {
            mutableDiscoveryError.value = "Android service discovery is unavailable"
            return
        }
        acquireMulticastLock()
        mutableDiscoveryError.value = null
        val listener = object : NsdManager.DiscoveryListener {
            override fun onDiscoveryStarted(serviceType: String) {
                mutableIsDiscovering.value = true
            }

            override fun onServiceFound(serviceInfo: NsdServiceInfo) {
                if (closed || !isLanChatService(serviceInfo)) return
                val name = serviceInfo.serviceName ?: return
                val pending = PendingResolution(serviceInfo, name)
                if (name in lostServiceNames) {
                    rediscoveredServices[name] = pending
                    return
                }
                if (
                    name in queuedServiceNames ||
                    serviceToDeviceId.containsKey(name)
                ) {
                    return
                }
                queuedServiceNames += name
                resolveQueue.addLast(pending)
                resolveNext()
            }

            override fun onServiceLost(serviceInfo: NsdServiceInfo) {
                serviceInfo.serviceName?.let(::markServiceLost)
            }

            override fun onDiscoveryStopped(serviceType: String) {
                if (discoveryListener === this) {
                    discoveryListener = null
                    mutableIsDiscovering.value = false
                }
                if (restartAfterStop && networkAvailable && !closed) {
                    restartAfterStop = false
                    startDiscovery()
                } else if (closed || !networkAvailable) {
                    releaseMulticastLock()
                }
            }

            override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
                if (discoveryListener === this) discoveryListener = null
                mutableIsDiscovering.value = false
                mutableDiscoveryError.value = "LAN discovery failed to start (code $errorCode)"
                releaseMulticastLock()
            }

            override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) {
                restartAfterStop = false
                mutableDiscoveryError.value = "LAN discovery failed to stop (code $errorCode)"
            }
        }
        discoveryListener = listener
        try {
            manager.discoverServices(SERVICE_TYPE, NsdManager.PROTOCOL_DNS_SD, listener)
        } catch (exception: Exception) {
            discoveryListener = null
            mutableIsDiscovering.value = false
            mutableDiscoveryError.value =
                exception.message ?: "Unable to start LAN discovery"
            releaseMulticastLock()
        }
    }

    private fun stopDiscovery() {
        val listener = discoveryListener ?: return
        restartAfterStop = false
        try {
            nsdManager?.stopServiceDiscovery(listener)
                ?: throw IllegalStateException("Android NSD service is unavailable")
        } catch (exception: Exception) {
            mutableDiscoveryError.value =
                exception.message ?: "Unable to stop LAN discovery"
            releaseMulticastLock()
        }
    }

    @Suppress("DEPRECATION")
    private fun resolveNext() {
        if (closed || !networkAvailable || resolutionInProgress != null) return
        val pending = resolveQueue.pollFirst() ?: return
        val manager = nsdManager
        if (manager == null) {
            queuedServiceNames.remove(pending.name)
            mutableDiscoveryError.value = "Android service discovery is unavailable"
            resolveNext()
            return
        }
        resolutionInProgress = pending.name
        try {
            manager.resolveService(
                pending.serviceInfo,
                object : NsdManager.ResolveListener {
                    override fun onResolveFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                        mutableDiscoveryError.value =
                            "Unable to resolve a nearby LAN device (code $errorCode)"
                        finishResolution(pending.name)
                    }

                    override fun onServiceResolved(serviceInfo: NsdServiceInfo) {
                        if (!closed) addResolvedService(serviceInfo, pending.name)
                        finishResolution(pending.name)
                    }
                }
            )
        } catch (exception: Exception) {
            mutableDiscoveryError.value =
                exception.message ?: "Unable to resolve a nearby LAN device"
            finishResolution(pending.name)
        }
    }

    private fun finishResolution(serviceName: String) {
        queuedServiceNames.remove(serviceName)
        lostServiceNames.remove(serviceName)
        resolutionInProgress = null
        val rediscovered = rediscoveredServices.remove(serviceName)
        if (rediscovered != null && networkAvailable && !closed) {
            queuedServiceNames += serviceName
            resolveQueue.addFirst(rediscovered)
        }
        resolveNext()
    }

    private fun addResolvedService(info: NsdServiceInfo, requestedName: String) {
        if (requestedName in lostServiceNames) return
        val host = resolvedHost(info) ?: return
        val ipAddress = host.hostAddress ?: return
        if (info.port !in 1..MAX_PORT) return
        val attributes = info.attributes
        val deviceId = attributes.readAttribute(ATTRIBUTE_DEVICE_ID)
            .ifBlank { fallbackDeviceId(info.serviceName ?: requestedName) }
        if (deviceId == localDeviceId) return
        val displayName = attributes.readAttribute(ATTRIBUTE_DISPLAY_NAME)
            .ifBlank { info.serviceName ?: requestedName }
        val peer = DiscoveredPeer(
            deviceId = deviceId,
            displayName = displayName,
            hostAddress = ipAddress,
            port = info.port,
            publicKeyBase64 = attributes.readAttribute(ATTRIBUTE_PUBLIC_KEY),
            isOnline = true,
            lastSeenMillis = System.currentTimeMillis(),
            serviceName = requestedName
        )
        serviceToDeviceId[requestedName] = deviceId
        val deviceServices = servicesByDeviceId.getOrPut(deviceId) { LinkedHashMap() }
        deviceServices[requestedName] = peer
        peersById[deviceId] = peer
        publishPeers()
    }

    @Suppress("DEPRECATION")
    private fun resolvedHost(info: NsdServiceInfo): InetAddress? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            info.hostAddresses.firstOrNull()
        } else {
            info.host
        }

    private fun markServiceLost(serviceName: String) {
        rediscoveredServices.remove(serviceName)
        if (resolutionInProgress == serviceName) {
            lostServiceNames += serviceName
        } else {
            resolveQueue.removeIf { it.name == serviceName }
            queuedServiceNames.remove(serviceName)
        }
        val deviceId = serviceToDeviceId.remove(serviceName) ?: return
        val alternatives = servicesByDeviceId[deviceId]
        alternatives?.remove(serviceName)
        if (!alternatives.isNullOrEmpty()) {
            val latest = alternatives.values.maxByOrNull(DiscoveredPeer::lastSeenMillis)
            if (latest != null) {
                peersById[deviceId] = latest
                publishPeers()
                return
            }
        }
        servicesByDeviceId.remove(deviceId)
        peersById[deviceId]?.let { old ->
            peersById[deviceId] = old.copy(
                isOnline = false,
                lastSeenMillis = System.currentTimeMillis()
            )
        }
        publishPeers()
    }

    private fun startPruning() {
        if (pruneJob?.isActive == true) return
        pruneJob = scope.launch(Dispatchers.IO) {
            while (isActive && !closed) {
                delay(PRUNE_INTERVAL_MS)
                withContext(Dispatchers.Main.immediate) {
                    val expiry = System.currentTimeMillis() - OFFLINE_RETENTION_MS
                    peersById.entries.removeAll { (_, peer) ->
                        !peer.isOnline && peer.lastSeenMillis < expiry
                    }
                    publishPeers()
                }
            }
        }
    }

    private fun publishPeers() {
        mutableDiscoveredPeers.value = peersById.values
            .sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) { it.displayName })
            .toList()
    }

    private fun acquireMulticastLock() {
        try {
            val lock = multicastLock ?: wifiManager?.createMulticastLock(MULTICAST_LOCK_TAG)
                ?.apply { setReferenceCounted(false) }
                ?.also { multicastLock = it }
            if (lock != null && !lock.isHeld) lock.acquire()
        } catch (exception: Exception) {
            mutableDiscoveryError.value =
                exception.message ?: "Unable to acquire the Wi-Fi multicast lock"
        }
    }

    private fun releaseMulticastLock() {
        val lock = multicastLock ?: return
        try {
            if (lock.isHeld) lock.release()
        } catch (exception: RuntimeException) {
            Log.w(TAG, "Could not release Wi-Fi multicast lock", exception)
        }
    }

    private fun isLanChatService(serviceInfo: NsdServiceInfo): Boolean {
        val type = serviceInfo.serviceType.orEmpty()
        val name = serviceInfo.serviceName.orEmpty()
        return type.contains("lanchat", ignoreCase = true) ||
            name.startsWith(SERVICE_PREFIX, ignoreCase = true)
    }

    private fun fallbackDeviceId(serviceName: String): String =
        serviceName.removePrefix(SERVICE_PREFIX).ifBlank { serviceName }

    private fun Map<String, ByteArray>.readAttribute(key: String): String =
        this[key]?.toString(StandardCharsets.UTF_8).orEmpty()

    private data class PendingResolution(
        val serviceInfo: NsdServiceInfo,
        val name: String
    )

    private companion object {
        const val ATTRIBUTE_DEVICE_ID = "deviceId"
        const val ATTRIBUTE_DISPLAY_NAME = "displayName"
        const val ATTRIBUTE_PUBLIC_KEY = "publicKey"
        const val MAX_PORT = 65_535
        const val MULTICAST_LOCK_TAG = "LANCHAT:discovery"
        const val OFFLINE_RETENTION_MS = 120_000L
        const val PRUNE_INTERVAL_MS = 15_000L
        const val SERVICE_PREFIX = "LANCHAT-"
        const val SERVICE_TYPE = "_lanchat._tcp."
        const val TAG = "LanChatNsd"
    }
}
