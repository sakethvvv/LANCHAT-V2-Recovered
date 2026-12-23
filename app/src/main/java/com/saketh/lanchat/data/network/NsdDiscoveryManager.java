package com.saketh.lanchat.data.network;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.saketh.lanchat.domain.model.Peer;
import java.net.InetAddress;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: NsdDiscoveryManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u00162\u0006\u00100\u001a\u00020*2\u0006\u00101\u001a\u00020\u0016J\u0006\u00102\u001a\u00020-J\u0006\u00103\u001a\u00020-J\u0010\u00104\u001a\u00020-2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020-2\u0006\u00108\u001a\u000206H\u0002J\u0010\u00109\u001a\u00020-2\u0006\u0010:\u001a\u00020\u0016H\u0002J \u0010;\u001a\u00020\u00172\u0006\u0010<\u001a\u00020\u00162\u0006\u00100\u001a\u00020*2\b\b\u0002\u0010=\u001a\u00020\u0016J\u0006\u0010>\u001a\u00020-J\u0006\u0010?\u001a\u00020-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u0004\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u001a0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001c¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001c¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0016\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u001c¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u000e\u0010'\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006A"}, d2 = {"Lcom/saketh/lanchat/data/network/NsdDiscoveryManager;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;)V", "nsdManager", "Landroid/net/nsd/NsdManager;", "getNsdManager", "()Landroid/net/nsd/NsdManager;", "nsdManager$delegate", "Lkotlin/Lazy;", "resolveMutex", "Lkotlinx/coroutines/sync/Mutex;", "registrationListener", "Landroid/net/nsd/NsdManager$RegistrationListener;", "discoveryListener", "Landroid/net/nsd/NsdManager$DiscoveryListener;", "peersMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/saketh/lanchat/domain/model/Peer;", "_discoveredPeers", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "discoveredPeers", "Lkotlinx/coroutines/flow/StateFlow;", "getDiscoveredPeers", "()Lkotlinx/coroutines/flow/StateFlow;", "_isAdvertising", "", "isAdvertising", "_isDiscovering", "isDiscovering", "_discoveryError", "discoveryError", "getDiscoveryError", "currentDeviceId", "currentDisplayName", "currentPort", "", "currentPublicKey", "startAdvertising", "", "deviceId", "displayName", "port", "publicKey", "stopAdvertising", "startDiscovery", "resolveService", "serviceInfo", "Landroid/net/nsd/NsdServiceInfo;", "handleResolvedService", "info", "removePeerByName", "serviceName", "addManualPeer", "ip", HintConstants.AUTOFILL_HINT_NAME, "stopDiscovery", "cleanup", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NsdDiscoveryManager {
    public static final String SERVICE_PREFIX = "LANCHAT-";
    public static final String SERVICE_TYPE = "_lanchat._tcp.";
    private static final String TAG = "NsdDiscoveryManager";
    private final MutableStateFlow<List<Peer>> _discoveredPeers;
    private final MutableStateFlow<String> _discoveryError;
    private final MutableStateFlow<Boolean> _isAdvertising;
    private final MutableStateFlow<Boolean> _isDiscovering;
    private final Context context;
    private String currentDeviceId;
    private String currentDisplayName;
    private int currentPort;
    private String currentPublicKey;
    private final StateFlow<List<Peer>> discoveredPeers;
    private final StateFlow<String> discoveryError;
    private NsdManager.DiscoveryListener discoveryListener;
    private final StateFlow<Boolean> isAdvertising;
    private final StateFlow<Boolean> isDiscovering;

    /* JADX INFO: renamed from: nsdManager$delegate, reason: from kotlin metadata */
    private final Lazy nsdManager;
    private final ConcurrentHashMap<String, Peer> peersMap;
    private NsdManager.RegistrationListener registrationListener;
    private final Mutex resolveMutex;
    private final CoroutineScope scope;
    public static final int $stable = 8;

    public NsdDiscoveryManager(Context context, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.scope = scope;
        this.nsdManager = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.data.network.NsdDiscoveryManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NsdDiscoveryManager.nsdManager_delegate$lambda$0(this.f$0);
            }
        });
        this.resolveMutex = MutexKt.Mutex$default(false, 1, null);
        this.peersMap = new ConcurrentHashMap<>();
        this._discoveredPeers = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.discoveredPeers = FlowKt.asStateFlow(this._discoveredPeers);
        this._isAdvertising = StateFlowKt.MutableStateFlow(false);
        this.isAdvertising = FlowKt.asStateFlow(this._isAdvertising);
        this._isDiscovering = StateFlowKt.MutableStateFlow(false);
        this.isDiscovering = FlowKt.asStateFlow(this._isDiscovering);
        this._discoveryError = StateFlowKt.MutableStateFlow(null);
        this.discoveryError = FlowKt.asStateFlow(this._discoveryError);
        this.currentDeviceId = "";
        this.currentDisplayName = "";
        this.currentPort = 8888;
        this.currentPublicKey = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NsdManager getNsdManager() {
        return (NsdManager) this.nsdManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NsdManager nsdManager_delegate$lambda$0(NsdDiscoveryManager this$0) {
        Object systemService = this$0.context.getSystemService("servicediscovery");
        if (systemService instanceof NsdManager) {
            return (NsdManager) systemService;
        }
        return null;
    }

    public final StateFlow<List<Peer>> getDiscoveredPeers() {
        return this.discoveredPeers;
    }

    public final StateFlow<Boolean> isAdvertising() {
        return this.isAdvertising;
    }

    public final StateFlow<Boolean> isDiscovering() {
        return this.isDiscovering;
    }

    public final StateFlow<String> getDiscoveryError() {
        return this.discoveryError;
    }

    public final synchronized void startAdvertising(String deviceId, String displayName, int port, String publicKey) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        if (this.registrationListener != null && Intrinsics.areEqual(this.currentDeviceId, deviceId) && Intrinsics.areEqual(this.currentDisplayName, displayName) && this.currentPort == port && Intrinsics.areEqual(this.currentPublicKey, publicKey)) {
            return;
        }
        this.currentDeviceId = deviceId;
        this.currentDisplayName = displayName;
        this.currentPort = port;
        this.currentPublicKey = publicKey;
        if (this._isAdvertising.getValue().booleanValue()) {
            stopAdvertising();
        }
        NsdServiceInfo serviceInfo = new NsdServiceInfo();
        serviceInfo.setServiceName(SERVICE_PREFIX + displayName + "-" + deviceId);
        serviceInfo.setServiceType(SERVICE_TYPE);
        serviceInfo.setPort(port);
        serviceInfo.setAttribute("deviceId", deviceId);
        serviceInfo.setAttribute("displayName", displayName);
        serviceInfo.setAttribute("publicKey", publicKey);
        this.registrationListener = new NsdManager.RegistrationListener() { // from class: com.saketh.lanchat.data.network.NsdDiscoveryManager.startAdvertising.1
            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onServiceRegistered(NsdServiceInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                Log.i(NsdDiscoveryManager.TAG, "Service registered successfully: " + info.getServiceName());
                NsdDiscoveryManager.this._isAdvertising.setValue(true);
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onRegistrationFailed(NsdServiceInfo info, int errorCode) {
                Intrinsics.checkNotNullParameter(info, "info");
                Log.e(NsdDiscoveryManager.TAG, "Service registration failed: " + errorCode);
                NsdDiscoveryManager.this.registrationListener = null;
                NsdDiscoveryManager.this._isAdvertising.setValue(false);
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onServiceUnregistered(NsdServiceInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                Log.i(NsdDiscoveryManager.TAG, "Service unregistered: " + info.getServiceName());
                NsdDiscoveryManager.this._isAdvertising.setValue(false);
            }

            @Override // android.net.nsd.NsdManager.RegistrationListener
            public void onUnregistrationFailed(NsdServiceInfo info, int errorCode) {
                Intrinsics.checkNotNullParameter(info, "info");
                Log.e(NsdDiscoveryManager.TAG, "Service unregistration failed: " + errorCode);
                NsdDiscoveryManager.this.registrationListener = null;
                NsdDiscoveryManager.this._isAdvertising.setValue(false);
            }
        };
        try {
            NsdManager nsdManager = getNsdManager();
            if (nsdManager != null) {
                nsdManager.registerService(serviceInfo, 1, this.registrationListener);
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to call registerService: " + e.getMessage());
            this._isAdvertising.setValue(false);
        }
    }

    public final void stopAdvertising() {
        NsdManager nsdManager;
        try {
            try {
                NsdManager.RegistrationListener it = this.registrationListener;
                if (it != null && (nsdManager = getNsdManager()) != null) {
                    nsdManager.unregisterService(it);
                }
            } catch (Exception e) {
                Log.e(TAG, "Error unregistering service: " + e.getMessage());
            }
        } finally {
            this.registrationListener = null;
            this._isAdvertising.setValue(false);
        }
    }

    public final void startDiscovery() {
        if (this._isDiscovering.getValue().booleanValue() || this.discoveryListener != null) {
            return;
        }
        this._discoveryError.setValue(null);
        this.discoveryListener = new NsdManager.DiscoveryListener() { // from class: com.saketh.lanchat.data.network.NsdDiscoveryManager.startDiscovery.1
            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStarted(String regType) {
                Intrinsics.checkNotNullParameter(regType, "regType");
                Log.i(NsdDiscoveryManager.TAG, "Service discovery started for type: " + regType);
                NsdDiscoveryManager.this._isDiscovering.setValue(true);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceFound(NsdServiceInfo serviceInfo) {
                Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                Log.i(NsdDiscoveryManager.TAG, "Service found: " + serviceInfo.getServiceName());
                String serviceType = serviceInfo.getServiceType();
                Intrinsics.checkNotNullExpressionValue(serviceType, "getServiceType(...)");
                if (!StringsKt.contains((CharSequence) serviceType, (CharSequence) "lanchat", true)) {
                    String serviceName = serviceInfo.getServiceName();
                    Intrinsics.checkNotNullExpressionValue(serviceName, "getServiceName(...)");
                    if (!StringsKt.startsWith$default(serviceName, NsdDiscoveryManager.SERVICE_PREFIX, false, 2, (Object) null)) {
                        return;
                    }
                }
                NsdDiscoveryManager.this.resolveService(serviceInfo);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onServiceLost(NsdServiceInfo serviceInfo) {
                Intrinsics.checkNotNullParameter(serviceInfo, "serviceInfo");
                Log.i(NsdDiscoveryManager.TAG, "Service lost: " + serviceInfo.getServiceName());
                NsdDiscoveryManager nsdDiscoveryManager = NsdDiscoveryManager.this;
                String serviceName = serviceInfo.getServiceName();
                Intrinsics.checkNotNullExpressionValue(serviceName, "getServiceName(...)");
                nsdDiscoveryManager.removePeerByName(serviceName);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onDiscoveryStopped(String serviceType) {
                Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                Log.i(NsdDiscoveryManager.TAG, "Service discovery stopped: " + serviceType);
                NsdDiscoveryManager.this._isDiscovering.setValue(false);
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStartDiscoveryFailed(String serviceType, int errorCode) {
                Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                Log.e(NsdDiscoveryManager.TAG, "Start discovery failed: " + errorCode);
                NsdDiscoveryManager.this.discoveryListener = null;
                NsdDiscoveryManager.this._isDiscovering.setValue(false);
                NsdDiscoveryManager.this._discoveryError.setValue("Discovery start failed (code " + errorCode + ")");
            }

            @Override // android.net.nsd.NsdManager.DiscoveryListener
            public void onStopDiscoveryFailed(String serviceType, int errorCode) {
                Intrinsics.checkNotNullParameter(serviceType, "serviceType");
                Log.e(NsdDiscoveryManager.TAG, "Stop discovery failed: " + errorCode);
                NsdDiscoveryManager.this._isDiscovering.setValue(false);
            }
        };
        try {
            NsdManager nsdManager = getNsdManager();
            if (nsdManager != null) {
                nsdManager.discoverServices(SERVICE_TYPE, 1, this.discoveryListener);
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to start discovery: " + e.getMessage());
            this._discoveryError.setValue(e.getMessage());
            this._isDiscovering.setValue(false);
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.NsdDiscoveryManager$resolveService$1, reason: invalid class name */
    /* JADX INFO: compiled from: NsdDiscoveryManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.NsdDiscoveryManager$resolveService$1", f = "NsdDiscoveryManager.kt", i = {0}, l = {298}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NsdServiceInfo $serviceInfo;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(NsdServiceInfo nsdServiceInfo, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$serviceInfo = nsdServiceInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NsdDiscoveryManager.this.new AnonymousClass1(this.$serviceInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Mutex $this$withLock_u24default$iv;
            final NsdDiscoveryManager nsdDiscoveryManager;
            NsdServiceInfo nsdServiceInfo;
            Object owner$iv;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    $this$withLock_u24default$iv = NsdDiscoveryManager.this.resolveMutex;
                    nsdDiscoveryManager = NsdDiscoveryManager.this;
                    nsdServiceInfo = this.$serviceInfo;
                    owner$iv = null;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = nsdDiscoveryManager;
                    this.L$2 = nsdServiceInfo;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    nsdServiceInfo = (NsdServiceInfo) this.L$2;
                    nsdDiscoveryManager = (NsdDiscoveryManager) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                NsdManager.ResolveListener resolveListener = new NsdManager.ResolveListener() { // from class: com.saketh.lanchat.data.network.NsdDiscoveryManager$resolveService$1$1$resolveListener$1
                    @Override // android.net.nsd.NsdManager.ResolveListener
                    public void onResolveFailed(NsdServiceInfo info, int errorCode) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        Log.w("NsdDiscoveryManager", "Resolve failed for " + info.getServiceName() + ": " + errorCode);
                    }

                    @Override // android.net.nsd.NsdManager.ResolveListener
                    public void onServiceResolved(NsdServiceInfo info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        nsdDiscoveryManager.handleResolvedService(info);
                    }
                };
                try {
                    NsdManager nsdManager = nsdDiscoveryManager.getNsdManager();
                    if (nsdManager != null) {
                        nsdManager.resolveService(nsdServiceInfo, resolveListener);
                    }
                } catch (Exception e) {
                    Log.e(NsdDiscoveryManager.TAG, "Exception calling resolveService: " + e.getMessage());
                }
                Unit unit = Unit.INSTANCE;
                $this$withLock_u24default$iv.unlock(owner$iv);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resolveService(NsdServiceInfo serviceInfo) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(serviceInfo, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResolvedService(NsdServiceInfo info) {
        String ipAddress;
        String deviceId;
        String displayName;
        InetAddress host = info.getHost();
        if (host == null || (ipAddress = host.getHostAddress()) == null) {
            return;
        }
        int port = info.getPort();
        byte[] it = info.getAttributes().get("deviceId");
        String deviceId2 = it != null ? new String(it, Charsets.UTF_8) : "";
        byte[] it2 = info.getAttributes().get("displayName");
        String displayName2 = it2 != null ? new String(it2, Charsets.UTF_8) : "";
        byte[] it3 = info.getAttributes().get("publicKey");
        String pubKey = it3 != null ? new String(it3, Charsets.UTF_8) : "";
        if (StringsKt.isBlank(deviceId2)) {
            String serviceName = info.getServiceName();
            Intrinsics.checkNotNullExpressionValue(serviceName, "getServiceName(...)");
            if (StringsKt.startsWith$default(serviceName, SERVICE_PREFIX, false, 2, (Object) null)) {
                String serviceName2 = info.getServiceName();
                Intrinsics.checkNotNullExpressionValue(serviceName2, "getServiceName(...)");
                String suffix = StringsKt.removePrefix(serviceName2, (CharSequence) SERVICE_PREFIX);
                List parts = StringsKt.split$default((CharSequence) suffix, new String[]{"-"}, false, 0, 6, (Object) null);
                if (parts.size() >= 2) {
                    displayName2 = (String) parts.get(0);
                    deviceId2 = CollectionsKt.joinToString$default(CollectionsKt.drop(parts, 1), "-", null, null, 0, null, null, 62, null);
                } else {
                    displayName2 = suffix;
                    deviceId2 = suffix;
                }
            }
        }
        if (Intrinsics.areEqual(deviceId2, this.currentDeviceId) && (!StringsKt.isBlank(this.currentDeviceId))) {
            return;
        }
        if (!StringsKt.isBlank(deviceId2)) {
            deviceId = deviceId2;
        } else {
            deviceId = "peer-" + ipAddress + "-" + port;
        }
        if (!StringsKt.isBlank(displayName2)) {
            displayName = displayName2;
        } else {
            displayName = "Peer (" + ipAddress + ")";
        }
        Peer peer = new Peer(deviceId, displayName, ipAddress, port, pubKey, true, false, System.currentTimeMillis(), 64, null);
        this.peersMap.put(deviceId, peer);
        MutableStateFlow<List<Peer>> mutableStateFlow = this._discoveredPeers;
        Collection<Peer> collectionValues = this.peersMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mutableStateFlow.setValue(CollectionsKt.toList(collectionValues));
        Log.i(TAG, "Discovered active peer: " + displayName + " at " + ipAddress + ":" + port);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removePeerByName(String serviceName) {
        Iterator<Map.Entry<String, Peer>> it = this.peersMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Peer> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<String, Peer> entry = next;
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            if (StringsKt.contains$default((CharSequence) serviceName, (CharSequence) key, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) serviceName, (CharSequence) entry.getValue().getDisplayName(), false, 2, (Object) null)) {
                it.remove();
            }
        }
        MutableStateFlow<List<Peer>> mutableStateFlow = this._discoveredPeers;
        Collection<Peer> collectionValues = this.peersMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mutableStateFlow.setValue(CollectionsKt.toList(collectionValues));
    }

    public static /* synthetic */ Peer addManualPeer$default(NsdDiscoveryManager nsdDiscoveryManager, String str, int i, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "Manual Peer";
        }
        return nsdDiscoveryManager.addManualPeer(str, i, str2);
    }

    public final Peer addManualPeer(String ip, int port, String name) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(name, "name");
        String deviceId = "manual-" + ip + "-" + port;
        Peer peer = new Peer(deviceId, name, ip, port, null, true, false, System.currentTimeMillis(), 80, null);
        this.peersMap.put(deviceId, peer);
        MutableStateFlow<List<Peer>> mutableStateFlow = this._discoveredPeers;
        Collection<Peer> collectionValues = this.peersMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        mutableStateFlow.setValue(CollectionsKt.toList(collectionValues));
        return peer;
    }

    public final void stopDiscovery() {
        NsdManager nsdManager;
        try {
            try {
                NsdManager.DiscoveryListener it = this.discoveryListener;
                if (it != null && (nsdManager = getNsdManager()) != null) {
                    nsdManager.stopServiceDiscovery(it);
                }
            } catch (Exception e) {
                Log.e(TAG, "Error stopping discovery: " + e.getMessage());
            }
        } finally {
            this.discoveryListener = null;
            this._isDiscovering.setValue(false);
        }
    }

    public final void cleanup() {
        stopDiscovery();
        stopAdvertising();
        this.peersMap.clear();
        this._discoveredPeers.setValue(CollectionsKt.emptyList());
    }
}
