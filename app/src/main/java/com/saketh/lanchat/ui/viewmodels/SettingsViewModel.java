package com.saketh.lanchat.ui.viewmodels;

import androidx.autofill.HintConstants;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.ThemeMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ViewModels.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\bJ\u000e\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\fJ\u0006\u0010\u001d\u001a\u00020\u0019R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0011\u0010\u0015\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Lcom/saketh/lanchat/ui/viewmodels/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "<init>", "(Lcom/saketh/lanchat/data/repository/LanChatRepository;)V", "themeMode", "Lkotlinx/coroutines/flow/Flow;", "Lcom/saketh/lanchat/domain/model/ThemeMode;", "getThemeMode", "()Lkotlinx/coroutines/flow/Flow;", "displayName", "", "getDisplayName", "deviceId", "getDeviceId", "totalMessages", "", "getTotalMessages", "totalTransfers", "getTotalTransfers", "myFingerprint", "getMyFingerprint", "()Ljava/lang/String;", "setThemeMode", "", "mode", "setDisplayName", HintConstants.AUTOFILL_HINT_NAME, "clearAllHistory", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SettingsViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Flow<String> deviceId;
    private final Flow<String> displayName;
    private final String myFingerprint;
    private final LanChatRepository repository;
    private final Flow<ThemeMode> themeMode;
    private final Flow<Integer> totalMessages;
    private final Flow<Integer> totalTransfers;

    public SettingsViewModel(LanChatRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
        this.themeMode = this.repository.getThemeMode();
        this.displayName = this.repository.getDisplayName();
        this.deviceId = this.repository.getDeviceId();
        this.totalMessages = this.repository.getTotalMessagesCount();
        this.totalTransfers = this.repository.getTotalTransfersCount();
        this.myFingerprint = this.repository.getMyFingerprint();
    }

    public final Flow<ThemeMode> getThemeMode() {
        return this.themeMode;
    }

    public final Flow<String> getDisplayName() {
        return this.displayName;
    }

    public final Flow<String> getDeviceId() {
        return this.deviceId;
    }

    public final Flow<Integer> getTotalMessages() {
        return this.totalMessages;
    }

    public final Flow<Integer> getTotalTransfers() {
        return this.totalTransfers;
    }

    public final String getMyFingerprint() {
        return this.myFingerprint;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.SettingsViewModel$setThemeMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.SettingsViewModel$setThemeMode$1", f = "ViewModels.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
    static final class C07721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ThemeMode $mode;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07721(ThemeMode themeMode, Continuation<? super C07721> continuation) {
            super(2, continuation);
            this.$mode = themeMode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C07721(this.$mode, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07721) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.repository.getUserPreferences().setThemeMode(this.$mode, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void setThemeMode(ThemeMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07721(mode, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.SettingsViewModel$setDisplayName$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.SettingsViewModel$setDisplayName$1", f = "ViewModels.kt", i = {}, l = {217, 219}, m = "invokeSuspend", n = {}, s = {})
    static final class C07711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07711(String str, Continuation<? super C07711> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C07711(this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07711) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x004c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x004d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object objFirst;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.repository.getUserPreferences().setDisplayName(this.$name, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    objFirst = FlowKt.first(SettingsViewModel.this.repository.getDeviceId(), this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objFirst;
                    String id = (String) $result;
                    SettingsViewModel.this.repository.getDiscoveryManager().startAdvertising(id, this.$name, 8888, SettingsViewModel.this.repository.getCryptoManager().getMyPublicKeyBase64());
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    objFirst = FlowKt.first(SettingsViewModel.this.repository.getDeviceId(), this);
                    if (objFirst == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objFirst;
                    String id2 = (String) $result;
                    SettingsViewModel.this.repository.getDiscoveryManager().startAdvertising(id2, this.$name, 8888, SettingsViewModel.this.repository.getCryptoManager().getMyPublicKeyBase64());
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    String id3 = (String) $result;
                    SettingsViewModel.this.repository.getDiscoveryManager().startAdvertising(id3, this.$name, 8888, SettingsViewModel.this.repository.getCryptoManager().getMyPublicKeyBase64());
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final void setDisplayName(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07711(name, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.SettingsViewModel$clearAllHistory$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.SettingsViewModel$clearAllHistory$1", f = "ViewModels.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (SettingsViewModel.this.repository.clearAllData(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearAllHistory() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }
}
