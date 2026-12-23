package com.saketh.lanchat.ui.viewmodels;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.saketh.lanchat.data.network.NsdDiscoveryManager;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.NetworkDiagnostics;
import com.saketh.lanchat.domain.model.Peer;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: ViewModels.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0015\u001a\u00020\u0016J0\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/saketh/lanchat/ui/viewmodels/NearbyDevicesViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "<init>", "(Lcom/saketh/lanchat/data/repository/LanChatRepository;)V", "discoveredPeers", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/saketh/lanchat/domain/model/Peer;", "getDiscoveredPeers", "()Lkotlinx/coroutines/flow/StateFlow;", "isDiscovering", "", "isAdvertising", "discoveryError", "", "getDiscoveryError", "networkDiagnostics", "Lcom/saketh/lanchat/domain/model/NetworkDiagnostics;", "getNetworkDiagnostics", "refreshDiscovery", "", "connectManualIp", "ip", "port", "", "onResult", "Lkotlin/Function2;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NearbyDevicesViewModel extends ViewModel {
    public static final int $stable = 8;
    private final StateFlow<List<Peer>> discoveredPeers;
    private final StateFlow<String> discoveryError;
    private final StateFlow<Boolean> isAdvertising;
    private final StateFlow<Boolean> isDiscovering;
    private final StateFlow<NetworkDiagnostics> networkDiagnostics;
    private final LanChatRepository repository;

    public NearbyDevicesViewModel(LanChatRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.discoveredPeers = this.repository.getNearbyPeers();
        this.isDiscovering = this.repository.getDiscoveryManager().isDiscovering();
        this.isAdvertising = this.repository.getDiscoveryManager().isAdvertising();
        this.discoveryError = this.repository.getDiscoveryManager().getDiscoveryError();
        this.networkDiagnostics = this.repository.getNetworkDiagnostics();
    }

    public final StateFlow<List<Peer>> getDiscoveredPeers() {
        return this.discoveredPeers;
    }

    public final StateFlow<Boolean> isDiscovering() {
        return this.isDiscovering;
    }

    public final StateFlow<Boolean> isAdvertising() {
        return this.isAdvertising;
    }

    public final StateFlow<String> getDiscoveryError() {
        return this.discoveryError;
    }

    public final StateFlow<NetworkDiagnostics> getNetworkDiagnostics() {
        return this.networkDiagnostics;
    }

    public final void refreshDiscovery() {
        this.repository.getDiscoveryManager().stopDiscovery();
        this.repository.getDiscoveryManager().startDiscovery();
        this.repository.updateNetworkDiagnostics();
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.NearbyDevicesViewModel$connectManualIp$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.NearbyDevicesViewModel$connectManualIp$1", f = "ViewModels.kt", i = {0}, l = {78}, m = "invokeSuspend", n = {"peer"}, s = {"L$0"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $ip;
        final /* synthetic */ Function2<Boolean, Peer, Unit> $onResult;
        final /* synthetic */ int $port;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(String str, int i, Function2<? super Boolean, ? super Peer, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ip = str;
            this.$port = i;
            this.$onResult = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NearbyDevicesViewModel.this.new AnonymousClass1(this.$ip, this.$port, this.$onResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Peer peer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    peer = NsdDiscoveryManager.addManualPeer$default(NearbyDevicesViewModel.this.repository.getDiscoveryManager(), this.$ip, this.$port, null, 4, null);
                    this.L$0 = peer;
                    this.label = 1;
                    Object objConnectToPeer = NearbyDevicesViewModel.this.repository.getConnectionManager().connectToPeer(peer, this);
                    if (objConnectToPeer == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objConnectToPeer;
                    break;
                case 1:
                    Peer peer2 = (Peer) this.L$0;
                    ResultKt.throwOnFailure($result);
                    peer = peer2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean success = ((Boolean) $result).booleanValue();
            this.$onResult.invoke(Boxing.boxBoolean(success), peer);
            return Unit.INSTANCE;
        }
    }

    public final void connectManualIp(String ip, int port, Function2<? super Boolean, ? super Peer, Unit> onResult) {
        Intrinsics.checkNotNullParameter(ip, "ip");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(ip, port, onResult, null), 3, null);
    }
}
