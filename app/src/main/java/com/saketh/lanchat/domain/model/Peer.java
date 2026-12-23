package com.saketh.lanchat.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\nHÆ\u0003J\t\u0010!\u001a\u00020\rHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006'"}, d2 = {"Lcom/saketh/lanchat/domain/model/Peer;", "", "deviceId", "", "displayName", "ipAddress", "port", "", "publicKey", "isOnline", "", "isVerified", "lastSeen", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZJ)V", "getDeviceId", "()Ljava/lang/String;", "getDisplayName", "getIpAddress", "getPort", "()I", "getPublicKey", "()Z", "getLastSeen", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Peer {
    public static final int $stable = 0;
    private final String deviceId;
    private final String displayName;
    private final String ipAddress;
    private final boolean isOnline;
    private final boolean isVerified;
    private final long lastSeen;
    private final int port;
    private final String publicKey;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsOnline() {
        return this.isOnline;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastSeen() {
        return this.lastSeen;
    }

    public final Peer copy(String deviceId, String displayName, String ipAddress, int port, String publicKey, boolean isOnline, boolean isVerified, long lastSeen) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        return new Peer(deviceId, displayName, ipAddress, port, publicKey, isOnline, isVerified, lastSeen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Peer)) {
            return false;
        }
        Peer peer = (Peer) other;
        return Intrinsics.areEqual(this.deviceId, peer.deviceId) && Intrinsics.areEqual(this.displayName, peer.displayName) && Intrinsics.areEqual(this.ipAddress, peer.ipAddress) && this.port == peer.port && Intrinsics.areEqual(this.publicKey, peer.publicKey) && this.isOnline == peer.isOnline && this.isVerified == peer.isVerified && this.lastSeen == peer.lastSeen;
    }

    public int hashCode() {
        return (((((((((((((this.deviceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.ipAddress.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.publicKey.hashCode()) * 31) + Boolean.hashCode(this.isOnline)) * 31) + Boolean.hashCode(this.isVerified)) * 31) + Long.hashCode(this.lastSeen);
    }

    public String toString() {
        return "Peer(deviceId=" + this.deviceId + ", displayName=" + this.displayName + ", ipAddress=" + this.ipAddress + ", port=" + this.port + ", publicKey=" + this.publicKey + ", isOnline=" + this.isOnline + ", isVerified=" + this.isVerified + ", lastSeen=" + this.lastSeen + ")";
    }

    public Peer(String deviceId, String displayName, String ipAddress, int port, String publicKey, boolean isOnline, boolean isVerified, long lastSeen) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        this.deviceId = deviceId;
        this.displayName = displayName;
        this.ipAddress = ipAddress;
        this.port = port;
        this.publicKey = publicKey;
        this.isOnline = isOnline;
        this.isVerified = isVerified;
        this.lastSeen = lastSeen;
    }

    public /* synthetic */ Peer(String str, String str2, String str3, int i, String str4, boolean z, boolean z2, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, (i2 & 16) != 0 ? "" : str4, (i2 & 32) != 0 ? true : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? System.currentTimeMillis() : j);
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    public final int getPort() {
        return this.port;
    }

    public final String getPublicKey() {
        return this.publicKey;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final boolean isVerified() {
        return this.isVerified;
    }

    public final long getLastSeen() {
        return this.lastSeen;
    }
}
