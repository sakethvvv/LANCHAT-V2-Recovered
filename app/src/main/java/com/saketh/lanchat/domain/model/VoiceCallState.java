package com.saketh.lanchat.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceCall.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\tHÆ\u0003J\t\u0010,\u001a\u00020\u000bHÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001fJ\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u000bHÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\u000bHÆ\u0003J\u0092\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u00072\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001dR\u0011\u0010\u0011\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0011\u0010\u0012\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001d¨\u0006;"}, d2 = {"Lcom/saketh/lanchat/domain/model/VoiceCallState;", "", "callId", "", "peerDeviceId", "peerDisplayName", "isIncoming", "", "phase", "Lcom/saketh/lanchat/domain/model/VoiceCallPhase;", "createdAt", "", "startedAt", "muted", "speakerOn", "bytesSent", "bytesReceived", "framesSent", "framesReceived", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/saketh/lanchat/domain/model/VoiceCallPhase;JLjava/lang/Long;ZZJJJJ)V", "getCallId", "()Ljava/lang/String;", "getPeerDeviceId", "getPeerDisplayName", "()Z", "getPhase", "()Lcom/saketh/lanchat/domain/model/VoiceCallPhase;", "getCreatedAt", "()J", "getStartedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getMuted", "getSpeakerOn", "getBytesSent", "getBytesReceived", "getFramesSent", "getFramesReceived", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/saketh/lanchat/domain/model/VoiceCallPhase;JLjava/lang/Long;ZZJJJJ)Lcom/saketh/lanchat/domain/model/VoiceCallState;", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VoiceCallState {
    public static final int $stable = 0;
    private final long bytesReceived;
    private final long bytesSent;
    private final String callId;
    private final long createdAt;
    private final long framesReceived;
    private final long framesSent;
    private final boolean isIncoming;
    private final boolean muted;
    private final String peerDeviceId;
    private final String peerDisplayName;
    private final VoiceCallPhase phase;
    private final boolean speakerOn;
    private final Long startedAt;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCallId() {
        return this.callId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final long getBytesSent() {
        return this.bytesSent;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final long getFramesSent() {
        return this.framesSent;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final long getFramesReceived() {
        return this.framesReceived;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPeerDeviceId() {
        return this.peerDeviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPeerDisplayName() {
        return this.peerDisplayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsIncoming() {
        return this.isIncoming;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final VoiceCallPhase getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCreatedAt() {
        return this.createdAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getStartedAt() {
        return this.startedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getMuted() {
        return this.muted;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getSpeakerOn() {
        return this.speakerOn;
    }

    public final VoiceCallState copy(String callId, String peerDeviceId, String peerDisplayName, boolean isIncoming, VoiceCallPhase phase, long createdAt, Long startedAt, boolean muted, boolean speakerOn, long bytesSent, long bytesReceived, long framesSent, long framesReceived) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(phase, "phase");
        return new VoiceCallState(callId, peerDeviceId, peerDisplayName, isIncoming, phase, createdAt, startedAt, muted, speakerOn, bytesSent, bytesReceived, framesSent, framesReceived);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoiceCallState)) {
            return false;
        }
        VoiceCallState voiceCallState = (VoiceCallState) other;
        return Intrinsics.areEqual(this.callId, voiceCallState.callId) && Intrinsics.areEqual(this.peerDeviceId, voiceCallState.peerDeviceId) && Intrinsics.areEqual(this.peerDisplayName, voiceCallState.peerDisplayName) && this.isIncoming == voiceCallState.isIncoming && this.phase == voiceCallState.phase && this.createdAt == voiceCallState.createdAt && Intrinsics.areEqual(this.startedAt, voiceCallState.startedAt) && this.muted == voiceCallState.muted && this.speakerOn == voiceCallState.speakerOn && this.bytesSent == voiceCallState.bytesSent && this.bytesReceived == voiceCallState.bytesReceived && this.framesSent == voiceCallState.framesSent && this.framesReceived == voiceCallState.framesReceived;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.callId.hashCode() * 31) + this.peerDeviceId.hashCode()) * 31) + this.peerDisplayName.hashCode()) * 31) + Boolean.hashCode(this.isIncoming)) * 31) + this.phase.hashCode()) * 31) + Long.hashCode(this.createdAt)) * 31) + (this.startedAt == null ? 0 : this.startedAt.hashCode())) * 31) + Boolean.hashCode(this.muted)) * 31) + Boolean.hashCode(this.speakerOn)) * 31) + Long.hashCode(this.bytesSent)) * 31) + Long.hashCode(this.bytesReceived)) * 31) + Long.hashCode(this.framesSent)) * 31) + Long.hashCode(this.framesReceived);
    }

    public String toString() {
        return "VoiceCallState(callId=" + this.callId + ", peerDeviceId=" + this.peerDeviceId + ", peerDisplayName=" + this.peerDisplayName + ", isIncoming=" + this.isIncoming + ", phase=" + this.phase + ", createdAt=" + this.createdAt + ", startedAt=" + this.startedAt + ", muted=" + this.muted + ", speakerOn=" + this.speakerOn + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", framesSent=" + this.framesSent + ", framesReceived=" + this.framesReceived + ")";
    }

    public VoiceCallState(String callId, String peerDeviceId, String peerDisplayName, boolean isIncoming, VoiceCallPhase phase, long createdAt, Long startedAt, boolean muted, boolean speakerOn, long bytesSent, long bytesReceived, long framesSent, long framesReceived) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(phase, "phase");
        this.callId = callId;
        this.peerDeviceId = peerDeviceId;
        this.peerDisplayName = peerDisplayName;
        this.isIncoming = isIncoming;
        this.phase = phase;
        this.createdAt = createdAt;
        this.startedAt = startedAt;
        this.muted = muted;
        this.speakerOn = speakerOn;
        this.bytesSent = bytesSent;
        this.bytesReceived = bytesReceived;
        this.framesSent = framesSent;
        this.framesReceived = framesReceived;
    }

    public /* synthetic */ VoiceCallState(String str, String str2, String str3, boolean z, VoiceCallPhase voiceCallPhase, long j, Long l, boolean z2, boolean z3, long j2, long j3, long j4, long j5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, voiceCallPhase, (i & 32) != 0 ? System.currentTimeMillis() : j, (i & 64) != 0 ? null : l, (i & 128) != 0 ? false : z2, (i & 256) != 0 ? true : z3, (i & 512) != 0 ? 0L : j2, (i & 1024) != 0 ? 0L : j3, (i & 2048) != 0 ? 0L : j4, (i & 4096) != 0 ? 0L : j5);
    }

    public final String getCallId() {
        return this.callId;
    }

    public final String getPeerDeviceId() {
        return this.peerDeviceId;
    }

    public final String getPeerDisplayName() {
        return this.peerDisplayName;
    }

    public final boolean isIncoming() {
        return this.isIncoming;
    }

    public final VoiceCallPhase getPhase() {
        return this.phase;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final Long getStartedAt() {
        return this.startedAt;
    }

    public final boolean getMuted() {
        return this.muted;
    }

    public final boolean getSpeakerOn() {
        return this.speakerOn;
    }

    public final long getBytesSent() {
        return this.bytesSent;
    }

    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    public final long getFramesSent() {
        return this.framesSent;
    }

    public final long getFramesReceived() {
        return this.framesReceived;
    }
}
