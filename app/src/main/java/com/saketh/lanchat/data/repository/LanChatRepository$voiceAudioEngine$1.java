package com.saketh.lanchat.data.repository;

import android.util.Base64;
import androidx.core.location.LocationRequestCompat;
import com.saketh.lanchat.data.network.ConnectionManager;
import com.saketh.lanchat.data.network.NetworkPacket;
import com.saketh.lanchat.domain.model.VoiceCallPhase;
import com.saketh.lanchat.domain.model.VoiceCallState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanChatRepository.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "callId", "", "sequence", "", "pcm", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.data.repository.LanChatRepository$voiceAudioEngine$1", f = "LanChatRepository.kt", i = {0, 0}, l = {LocationRequestCompat.QUALITY_BALANCED_POWER_ACCURACY, 98}, m = "invokeSuspend", n = {"pcm", "sequence"}, s = {"L$0", "I$0"})
final class LanChatRepository$voiceAudioEngine$1 extends SuspendLambda implements Function4<String, Integer, byte[], Continuation<? super Boolean>, Object> {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ LanChatRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanChatRepository$voiceAudioEngine$1(LanChatRepository lanChatRepository, Continuation<? super LanChatRepository$voiceAudioEngine$1> continuation) {
        super(4, continuation);
        this.this$0 = lanChatRepository;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(String str, Integer num, byte[] bArr, Continuation<? super Boolean> continuation) {
        return invoke(str, num.intValue(), bArr, continuation);
    }

    public final Object invoke(String str, int i, byte[] bArr, Continuation<? super Boolean> continuation) {
        LanChatRepository$voiceAudioEngine$1 lanChatRepository$voiceAudioEngine$1 = new LanChatRepository$voiceAudioEngine$1(this.this$0, continuation);
        lanChatRepository$voiceAudioEngine$1.L$0 = str;
        lanChatRepository$voiceAudioEngine$1.I$0 = i;
        lanChatRepository$voiceAudioEngine$1.L$1 = bArr;
        return lanChatRepository$voiceAudioEngine$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00bc A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        boolean zBooleanValue;
        byte[] pcm;
        ConnectionManager connectionManager;
        String str;
        String str2;
        int sequence;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String callId = (String) this.L$0;
                int sequence2 = this.I$0;
                byte[] pcm2 = (byte[]) this.L$1;
                VoiceCallState call = (VoiceCallState) this.this$0._voiceCallState.getValue();
                if (call != null && Intrinsics.areEqual(call.getCallId(), callId) && call.getPhase() == VoiceCallPhase.ACTIVE) {
                    ConnectionManager connectionManager2 = this.this$0.getConnectionManager();
                    String peerDeviceId = call.getPeerDeviceId();
                    this.L$0 = pcm2;
                    this.L$1 = connectionManager2;
                    this.L$2 = peerDeviceId;
                    this.L$3 = callId;
                    this.I$0 = sequence2;
                    this.label = 1;
                    Object orCreateDeviceId = this.this$0.getUserPreferences().getOrCreateDeviceId(this);
                    if (orCreateDeviceId == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = orCreateDeviceId;
                    pcm = pcm2;
                    connectionManager = connectionManager2;
                    str = peerDeviceId;
                    str2 = callId;
                    sequence = sequence2;
                    String strEncodeToString = Base64.encodeToString(pcm, 2);
                    Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 2;
                    $result = connectionManager.sendPacket(str, new NetworkPacket.VoiceAudioFrame(str2, (String) $result, sequence, strEncodeToString), this);
                    if ($result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    zBooleanValue = ((Boolean) $result).booleanValue();
                } else {
                    zBooleanValue = false;
                }
                return Boxing.boxBoolean(zBooleanValue);
            case 1:
                int sequence3 = this.I$0;
                String str3 = (String) this.L$3;
                String str4 = (String) this.L$2;
                ConnectionManager connectionManager3 = (ConnectionManager) this.L$1;
                byte[] pcm3 = (byte[]) this.L$0;
                ResultKt.throwOnFailure($result);
                pcm = pcm3;
                connectionManager = connectionManager3;
                str = str4;
                str2 = str3;
                sequence = sequence3;
                String strEncodeToString2 = Base64.encodeToString(pcm, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString2, "encodeToString(...)");
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 2;
                $result = connectionManager.sendPacket(str, new NetworkPacket.VoiceAudioFrame(str2, (String) $result, sequence, strEncodeToString2), this);
                if ($result == coroutine_suspended) {
                    return coroutine_suspended;
                }
                zBooleanValue = ((Boolean) $result).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            case 2:
                ResultKt.throwOnFailure($result);
                zBooleanValue = ((Boolean) $result).booleanValue();
                return Boxing.boxBoolean(zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
