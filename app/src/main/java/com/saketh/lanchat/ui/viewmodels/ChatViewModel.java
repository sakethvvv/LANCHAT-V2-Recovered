package com.saketh.lanchat.ui.viewmodels;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.domain.model.VoiceCallState;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: ViewModels.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010,\u001a\u00020-J\u000e\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0005J\u000e\u00100\u001a\u00020-2\u0006\u00101\u001a\u000202J\u000e\u00103\u001a\u00020-2\u0006\u00104\u001a\u00020\u0005J\u000e\u00105\u001a\u00020-2\u0006\u00104\u001a\u00020\u0005J\u000e\u00106\u001a\u00020-2\u0006\u00104\u001a\u00020\u0005J\u001a\u00107\u001a\u00020-2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-09J\u001a\u0010:\u001a\u00020-2\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020-09J\u0006\u0010;\u001a\u00020-J\u0006\u0010<\u001a\u00020-J\u0006\u0010=\u001a\u00020-J\u0006\u0010>\u001a\u00020-J\u000e\u0010?\u001a\u00020-2\u0006\u0010@\u001a\u00020\u0005J\u000e\u0010A\u001a\u00020-2\u0006\u0010@\u001a\u00020\u0005J\u000e\u0010B\u001a\u00020-2\u0006\u0010C\u001a\u00020#R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001d\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0019\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0011\u0010$\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u000eR\u0011\u0010&\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u000eR\u0014\u0010(\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006D"}, d2 = {"Lcom/saketh/lanchat/ui/viewmodels/ChatViewModel;", "Landroidx/lifecycle/ViewModel;", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "peerDeviceId", "", "peerDisplayName", "peerIp", "peerPort", "", "peerPublicKey", "<init>", "(Lcom/saketh/lanchat/data/repository/LanChatRepository;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getPeerDeviceId", "()Ljava/lang/String;", "getPeerDisplayName", "getPeerIp", "getPeerPort", "()I", "getPeerPublicKey", "messages", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/saketh/lanchat/domain/model/Message;", "getMessages", "()Lkotlinx/coroutines/flow/Flow;", "contact", "Lcom/saketh/lanchat/data/local/entity/ConversationEntity;", "getContact", "voiceCallState", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/saketh/lanchat/domain/model/VoiceCallState;", "getVoiceCallState", "()Lkotlinx/coroutines/flow/StateFlow;", "isPeerConnected", "", "myFingerprint", "getMyFingerprint", "peerFingerprint", "getPeerFingerprint", "peerObj", "Lcom/saketh/lanchat/domain/model/Peer;", "getPeerObj", "()Lcom/saketh/lanchat/domain/model/Peer;", "markRead", "", "sendMessage", "text", "sendFile", "uri", "Landroid/net/Uri;", "retryMessage", "messageId", "deleteMessageForMe", "deleteMessageForEveryone", "startVoiceCall", "onResult", "Lkotlin/Function1;", "acceptVoiceCall", "declineVoiceCall", "endVoiceCall", "toggleVoiceCallMute", "toggleVoiceCallSpeaker", "acceptFile", "transferId", "declineFile", "setPeerVerified", "verified", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ChatViewModel extends ViewModel {
    public static final int $stable = 8;
    private final Flow<ConversationEntity> contact;
    private final StateFlow<Boolean> isPeerConnected;
    private final Flow<List<Message>> messages;
    private final String myFingerprint;
    private final String peerDeviceId;
    private final String peerDisplayName;
    private final String peerFingerprint;
    private final String peerIp;
    private final int peerPort;
    private final String peerPublicKey;
    private final LanChatRepository repository;
    private final StateFlow<VoiceCallState> voiceCallState;

    public final String getPeerDeviceId() {
        return this.peerDeviceId;
    }

    public final String getPeerDisplayName() {
        return this.peerDisplayName;
    }

    public final String getPeerIp() {
        return this.peerIp;
    }

    public final int getPeerPort() {
        return this.peerPort;
    }

    public final String getPeerPublicKey() {
        return this.peerPublicKey;
    }

    public ChatViewModel(LanChatRepository repository, String peerDeviceId, String peerDisplayName, String peerIp, int peerPort, String peerPublicKey) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(peerIp, "peerIp");
        Intrinsics.checkNotNullParameter(peerPublicKey, "peerPublicKey");
        this.repository = repository;
        this.peerDeviceId = peerDeviceId;
        this.peerDisplayName = peerDisplayName;
        this.peerIp = peerIp;
        this.peerPort = peerPort;
        this.peerPublicKey = peerPublicKey;
        this.messages = this.repository.getMessages(this.peerDeviceId);
        this.contact = this.repository.getConversation(this.peerDeviceId);
        this.voiceCallState = this.repository.getVoiceCallState();
        this.isPeerConnected = FlowKt.stateIn(FlowKt.flowCombine(this.repository.getConnectionManager().getPeerConnectionStates(), StateFlowKt.MutableStateFlow(this.peerDeviceId), new C07641(null)), ViewModelKt.getViewModelScope(this), SharingStarted.Companion.WhileSubscribed$default(SharingStarted.INSTANCE, 5000L, 0L, 2, null), false);
        this.myFingerprint = this.repository.getMyFingerprint();
        this.peerFingerprint = this.repository.getCryptoManager().computeFingerprint(this.peerPublicKey);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final Flow<List<Message>> getMessages() {
        return this.messages;
    }

    public final Flow<ConversationEntity> getContact() {
        return this.contact;
    }

    public final StateFlow<VoiceCallState> getVoiceCallState() {
        return this.voiceCallState;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$isPeerConnected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlin/jvm/JvmSuppressWildcards;", "map", "", "", "id"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$isPeerConnected$1", f = "ViewModels.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C07641 extends SuspendLambda implements Function3<Map<String, ? extends Boolean>, String, Continuation<Boolean>, Object> {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        C07641(Continuation<? super C07641> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Map<String, ? extends Boolean> map, String str, Continuation<Boolean> continuation) {
            return invoke2((Map<String, Boolean>) map, str, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Map<String, Boolean> map, String str, Continuation<Boolean> continuation) {
            C07641 c07641 = new C07641(continuation);
            c07641.L$0 = map;
            c07641.L$1 = str;
            return c07641.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    Map map = (Map) this.L$0;
                    String id = (String) this.L$1;
                    Boolean bool = (Boolean) map.get(id);
                    return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final StateFlow<Boolean> isPeerConnected() {
        return this.isPeerConnected;
    }

    public final String getMyFingerprint() {
        return this.myFingerprint;
    }

    public final String getPeerFingerprint() {
        return this.peerFingerprint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Peer getPeerObj() {
        return new Peer(this.peerDeviceId, this.peerDisplayName, this.peerIp, this.peerPort, this.peerPublicKey, false, false, 0L, 224, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$1", f = "ViewModels.kt", i = {}, l = {116, 118}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0051 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.resetUnread(ChatViewModel.this.getPeerDeviceId(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.label = 2;
                    if (ChatViewModel.this.repository.getConnectionManager().connectToPeer(ChatViewModel.this.getPeerObj(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    this.label = 2;
                    if (ChatViewModel.this.repository.getConnectionManager().connectToPeer(ChatViewModel.this.getPeerObj(), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$markRead$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$markRead$1", f = "ViewModels.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class C07651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07651(Continuation<? super C07651> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07651(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.resetUnread(ChatViewModel.this.getPeerDeviceId(), this) == coroutine_suspended) {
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

    public final void markRead() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07651(null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$sendMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$sendMessage$1", f = "ViewModels.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
    static final class C07681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $text;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07681(String str, Continuation<? super C07681> continuation) {
            super(2, continuation);
            this.$text = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07681(this.$text, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.sendMessage(ChatViewModel.this.getPeerObj(), StringsKt.trim((CharSequence) this.$text).toString(), this) == coroutine_suspended) {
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

    public final void sendMessage(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07681(text, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$sendFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$sendFile$1", f = "ViewModels.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
    static final class C07671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07671(Uri uri, Continuation<? super C07671> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07671(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.sendFile(ChatViewModel.this.getPeerObj(), this.$uri, this) == coroutine_suspended) {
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

    public final void sendFile(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07671(uri, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$retryMessage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$retryMessage$1", f = "ViewModels.kt", i = {}, l = {143}, m = "invokeSuspend", n = {}, s = {})
    static final class C07661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07661(String str, Continuation<? super C07661> continuation) {
            super(2, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07661(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.retryMessage(this.$messageId, ChatViewModel.this.getPeerObj(), this) == coroutine_suspended) {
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

    public final void retryMessage(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07661(messageId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$deleteMessageForMe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$deleteMessageForMe$1", f = "ViewModels.kt", i = {}, l = {149}, m = "invokeSuspend", n = {}, s = {})
    static final class C07621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07621(String str, Continuation<? super C07621> continuation) {
            super(2, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07621(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.deleteMessageForMe(ChatViewModel.this.getPeerDeviceId(), this.$messageId, this) == coroutine_suspended) {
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

    public final void deleteMessageForMe(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07621(messageId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$deleteMessageForEveryone$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$deleteMessageForEveryone$1", f = "ViewModels.kt", i = {}, l = {155}, m = "invokeSuspend", n = {}, s = {})
    static final class C07611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $messageId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07611(String str, Continuation<? super C07611> continuation) {
            super(2, continuation);
            this.$messageId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07611(this.$messageId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07611) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.deleteMessageForEveryone(ChatViewModel.this.getPeerDeviceId(), this.$messageId, this) == coroutine_suspended) {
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

    public final void deleteMessageForEveryone(String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07611(messageId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$startVoiceCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$startVoiceCall$1", f = "ViewModels.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
    static final class C07701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $onResult;
        Object L$0;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07701(Function1<? super Boolean, Unit> function1, ChatViewModel chatViewModel, Continuation<? super C07701> continuation) {
            super(2, continuation);
            this.$onResult = function1;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C07701(this.$onResult, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    function1 = this.$onResult;
                    this.L$0 = function1;
                    this.label = 1;
                    Object objStartVoiceCall = this.this$0.repository.startVoiceCall(this.this$0.getPeerObj(), this);
                    if (objStartVoiceCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objStartVoiceCall;
                    break;
                case 1:
                    Function1 function2 = (Function1) this.L$0;
                    ResultKt.throwOnFailure($result);
                    function1 = function2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1.invoke($result);
            return Unit.INSTANCE;
        }
    }

    public final void startVoiceCall(Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07701(onResult, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$acceptVoiceCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$acceptVoiceCall$1", f = "ViewModels.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    static final class C07581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<Boolean, Unit> $onResult;
        Object L$0;
        int label;
        final /* synthetic */ ChatViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C07581(Function1<? super Boolean, Unit> function1, ChatViewModel chatViewModel, Continuation<? super C07581> continuation) {
            super(2, continuation);
            this.$onResult = function1;
            this.this$0 = chatViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C07581(this.$onResult, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07581) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Function1 function1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    function1 = this.$onResult;
                    this.L$0 = function1;
                    this.label = 1;
                    Object objAcceptVoiceCall = this.this$0.repository.acceptVoiceCall(this);
                    if (objAcceptVoiceCall == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objAcceptVoiceCall;
                    break;
                case 1:
                    Function1 function2 = (Function1) this.L$0;
                    ResultKt.throwOnFailure($result);
                    function1 = function2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1.invoke($result);
            return Unit.INSTANCE;
        }
    }

    public final void acceptVoiceCall(Function1<? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07581(onResult, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$declineVoiceCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$declineVoiceCall$1", f = "ViewModels.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, s = {})
    static final class C07601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07601(Continuation<? super C07601> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07601(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07601) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.declineVoiceCall(this) == coroutine_suspended) {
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

    public final void declineVoiceCall() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07601(null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$endVoiceCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$endVoiceCall$1", f = "ViewModels.kt", i = {}, l = {174}, m = "invokeSuspend", n = {}, s = {})
    static final class C07631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C07631(Continuation<? super C07631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.endVoiceCall(this) == coroutine_suspended) {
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

    public final void endVoiceCall() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07631(null), 3, null);
    }

    public final void toggleVoiceCallMute() {
        this.repository.toggleVoiceCallMute();
    }

    public final void toggleVoiceCallSpeaker() {
        this.repository.toggleVoiceCallSpeaker();
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$acceptFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$acceptFile$1", f = "ViewModels.kt", i = {}, l = {183}, m = "invokeSuspend", n = {}, s = {})
    static final class C07571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $transferId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07571(String str, Continuation<? super C07571> continuation) {
            super(2, continuation);
            this.$transferId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07571(this.$transferId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07571) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.acceptIncomingFile(ChatViewModel.this.getPeerDeviceId(), this.$transferId, this) == coroutine_suspended) {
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

    public final void acceptFile(String transferId) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07571(transferId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$declineFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$declineFile$1", f = "ViewModels.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
    static final class C07591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $transferId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07591(String str, Continuation<? super C07591> continuation) {
            super(2, continuation);
            this.$transferId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07591(this.$transferId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07591) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.getFileTransferManager().rejectIncomingTransfer(ChatViewModel.this.getPeerDeviceId(), this.$transferId, this) == coroutine_suspended) {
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

    public final void declineFile(String transferId) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07591(transferId, null), 3, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.viewmodels.ChatViewModel$setPeerVerified$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ViewModels.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.ChatViewModel$setPeerVerified$1", f = "ViewModels.kt", i = {}, l = {195}, m = "invokeSuspend", n = {}, s = {})
    static final class C07691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $verified;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07691(boolean z, Continuation<? super C07691> continuation) {
            super(2, continuation);
            this.$verified = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatViewModel.this.new C07691(this.$verified, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ChatViewModel.this.repository.setPeerVerified(ChatViewModel.this.getPeerDeviceId(), this.$verified, this) == coroutine_suspended) {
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

    public final void setPeerVerified(boolean verified) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C07691(verified, null), 3, null);
    }
}
