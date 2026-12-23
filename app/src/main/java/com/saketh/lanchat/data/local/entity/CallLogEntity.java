package com.saketh.lanchat.data.local.entity;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b%\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0019J\u0010\u0010&\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\bHÆ\u0003J\u0080\u0001\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010,J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00063"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/CallLogEntity;", "", "callId", "", "peerDeviceId", "peerDisplayName", "direction", "startedAt", "", "answeredAt", "endedAt", "durationMillis", NotificationCompat.CATEGORY_STATUS, "bytesSent", "bytesReceived", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;JLjava/lang/String;JJ)V", "getCallId", "()Ljava/lang/String;", "getPeerDeviceId", "getPeerDisplayName", "getDirection", "getStartedAt", "()J", "getAnsweredAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEndedAt", "getDurationMillis", "getStatus", "getBytesSent", "getBytesReceived", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/Long;Ljava/lang/Long;JLjava/lang/String;JJ)Lcom/saketh/lanchat/data/local/entity/CallLogEntity;", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CallLogEntity {
    public static final int $stable = 0;
    private final Long answeredAt;
    private final long bytesReceived;
    private final long bytesSent;
    private final String callId;
    private final String direction;
    private final long durationMillis;
    private final Long endedAt;
    private final String peerDeviceId;
    private final String peerDisplayName;
    private final long startedAt;
    private final String status;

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

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPeerDeviceId() {
        return this.peerDeviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPeerDisplayName() {
        return this.peerDisplayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getStartedAt() {
        return this.startedAt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Long getAnsweredAt() {
        return this.answeredAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getEndedAt() {
        return this.endedAt;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getDurationMillis() {
        return this.durationMillis;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    public final CallLogEntity copy(String callId, String peerDeviceId, String peerDisplayName, String direction, long startedAt, Long answeredAt, Long endedAt, long durationMillis, String status, long bytesSent, long bytesReceived) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(status, "status");
        return new CallLogEntity(callId, peerDeviceId, peerDisplayName, direction, startedAt, answeredAt, endedAt, durationMillis, status, bytesSent, bytesReceived);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CallLogEntity)) {
            return false;
        }
        CallLogEntity callLogEntity = (CallLogEntity) other;
        return Intrinsics.areEqual(this.callId, callLogEntity.callId) && Intrinsics.areEqual(this.peerDeviceId, callLogEntity.peerDeviceId) && Intrinsics.areEqual(this.peerDisplayName, callLogEntity.peerDisplayName) && Intrinsics.areEqual(this.direction, callLogEntity.direction) && this.startedAt == callLogEntity.startedAt && Intrinsics.areEqual(this.answeredAt, callLogEntity.answeredAt) && Intrinsics.areEqual(this.endedAt, callLogEntity.endedAt) && this.durationMillis == callLogEntity.durationMillis && Intrinsics.areEqual(this.status, callLogEntity.status) && this.bytesSent == callLogEntity.bytesSent && this.bytesReceived == callLogEntity.bytesReceived;
    }

    public int hashCode() {
        return (((((((((((((((((((this.callId.hashCode() * 31) + this.peerDeviceId.hashCode()) * 31) + this.peerDisplayName.hashCode()) * 31) + this.direction.hashCode()) * 31) + Long.hashCode(this.startedAt)) * 31) + (this.answeredAt == null ? 0 : this.answeredAt.hashCode())) * 31) + (this.endedAt != null ? this.endedAt.hashCode() : 0)) * 31) + Long.hashCode(this.durationMillis)) * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.bytesSent)) * 31) + Long.hashCode(this.bytesReceived);
    }

    public String toString() {
        return "CallLogEntity(callId=" + this.callId + ", peerDeviceId=" + this.peerDeviceId + ", peerDisplayName=" + this.peerDisplayName + ", direction=" + this.direction + ", startedAt=" + this.startedAt + ", answeredAt=" + this.answeredAt + ", endedAt=" + this.endedAt + ", durationMillis=" + this.durationMillis + ", status=" + this.status + ", bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ")";
    }

    public CallLogEntity(String callId, String peerDeviceId, String peerDisplayName, String direction, long startedAt, Long answeredAt, Long endedAt, long durationMillis, String status, long bytesSent, long bytesReceived) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(status, "status");
        this.callId = callId;
        this.peerDeviceId = peerDeviceId;
        this.peerDisplayName = peerDisplayName;
        this.direction = direction;
        this.startedAt = startedAt;
        this.answeredAt = answeredAt;
        this.endedAt = endedAt;
        this.durationMillis = durationMillis;
        this.status = status;
        this.bytesSent = bytesSent;
        this.bytesReceived = bytesReceived;
    }

    public /* synthetic */ CallLogEntity(String str, String str2, String str3, String str4, long j, Long l, Long l2, long j2, String str5, long j3, long j4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, (i & 32) != 0 ? null : l, (i & 64) != 0 ? null : l2, (i & 128) != 0 ? 0L : j2, str5, (i & 512) != 0 ? 0L : j3, (i & 1024) != 0 ? 0L : j4);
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

    public final String getDirection() {
        return this.direction;
    }

    public final long getStartedAt() {
        return this.startedAt;
    }

    public final Long getAnsweredAt() {
        return this.answeredAt;
    }

    public final Long getEndedAt() {
        return this.endedAt;
    }

    public final long getDurationMillis() {
        return this.durationMillis;
    }

    public final String getStatus() {
        return this.status;
    }

    public final long getBytesSent() {
        return this.bytesSent;
    }

    public final long getBytesReceived() {
        return this.bytesReceived;
    }
}
