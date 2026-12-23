package com.saketh.lanchat.domain.model;

import androidx.core.app.FrameMetricsAggregator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003Jg\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\"\u001a\u00020\u00032\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\bHÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0010R\u0011\u0010\f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012¨\u0006&"}, d2 = {"Lcom/saketh/lanchat/domain/model/NetworkDiagnostics;", "", "isWifiConnected", "", "ssid", "", "localIp", "serverPort", "", "isServerRunning", "isNsdDiscovering", "isNsdAdvertising", "connectedPeersCount", "details", "<init>", "(ZLjava/lang/String;Ljava/lang/String;IZZZILjava/lang/String;)V", "()Z", "getSsid", "()Ljava/lang/String;", "getLocalIp", "getServerPort", "()I", "getConnectedPeersCount", "getDetails", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class NetworkDiagnostics {
    public static final int $stable = 0;
    private final int connectedPeersCount;
    private final String details;
    private final boolean isNsdAdvertising;
    private final boolean isNsdDiscovering;
    private final boolean isServerRunning;
    private final boolean isWifiConnected;
    private final String localIp;
    private final int serverPort;
    private final String ssid;

    public NetworkDiagnostics() {
        this(false, null, null, 0, false, false, false, 0, null, FrameMetricsAggregator.EVERY_DURATION, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsWifiConnected() {
        return this.isWifiConnected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSsid() {
        return this.ssid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalIp() {
        return this.localIp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getServerPort() {
        return this.serverPort;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsServerRunning() {
        return this.isServerRunning;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsNsdDiscovering() {
        return this.isNsdDiscovering;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsNsdAdvertising() {
        return this.isNsdAdvertising;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getConnectedPeersCount() {
        return this.connectedPeersCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDetails() {
        return this.details;
    }

    public final NetworkDiagnostics copy(boolean isWifiConnected, String ssid, String localIp, int serverPort, boolean isServerRunning, boolean isNsdDiscovering, boolean isNsdAdvertising, int connectedPeersCount, String details) {
        Intrinsics.checkNotNullParameter(details, "details");
        return new NetworkDiagnostics(isWifiConnected, ssid, localIp, serverPort, isServerRunning, isNsdDiscovering, isNsdAdvertising, connectedPeersCount, details);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkDiagnostics)) {
            return false;
        }
        NetworkDiagnostics networkDiagnostics = (NetworkDiagnostics) other;
        return this.isWifiConnected == networkDiagnostics.isWifiConnected && Intrinsics.areEqual(this.ssid, networkDiagnostics.ssid) && Intrinsics.areEqual(this.localIp, networkDiagnostics.localIp) && this.serverPort == networkDiagnostics.serverPort && this.isServerRunning == networkDiagnostics.isServerRunning && this.isNsdDiscovering == networkDiagnostics.isNsdDiscovering && this.isNsdAdvertising == networkDiagnostics.isNsdAdvertising && this.connectedPeersCount == networkDiagnostics.connectedPeersCount && Intrinsics.areEqual(this.details, networkDiagnostics.details);
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.isWifiConnected) * 31) + (this.ssid == null ? 0 : this.ssid.hashCode())) * 31) + (this.localIp != null ? this.localIp.hashCode() : 0)) * 31) + Integer.hashCode(this.serverPort)) * 31) + Boolean.hashCode(this.isServerRunning)) * 31) + Boolean.hashCode(this.isNsdDiscovering)) * 31) + Boolean.hashCode(this.isNsdAdvertising)) * 31) + Integer.hashCode(this.connectedPeersCount)) * 31) + this.details.hashCode();
    }

    public String toString() {
        return "NetworkDiagnostics(isWifiConnected=" + this.isWifiConnected + ", ssid=" + this.ssid + ", localIp=" + this.localIp + ", serverPort=" + this.serverPort + ", isServerRunning=" + this.isServerRunning + ", isNsdDiscovering=" + this.isNsdDiscovering + ", isNsdAdvertising=" + this.isNsdAdvertising + ", connectedPeersCount=" + this.connectedPeersCount + ", details=" + this.details + ")";
    }

    public NetworkDiagnostics(boolean isWifiConnected, String ssid, String localIp, int serverPort, boolean isServerRunning, boolean isNsdDiscovering, boolean isNsdAdvertising, int connectedPeersCount, String details) {
        Intrinsics.checkNotNullParameter(details, "details");
        this.isWifiConnected = isWifiConnected;
        this.ssid = ssid;
        this.localIp = localIp;
        this.serverPort = serverPort;
        this.isServerRunning = isServerRunning;
        this.isNsdDiscovering = isNsdDiscovering;
        this.isNsdAdvertising = isNsdAdvertising;
        this.connectedPeersCount = connectedPeersCount;
        this.details = details;
    }

    public /* synthetic */ NetworkDiagnostics(boolean z, String str, String str2, int i, boolean z2, boolean z3, boolean z4, int i2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? null : str, (i3 & 4) == 0 ? str2 : null, (i3 & 8) != 0 ? 8888 : i, (i3 & 16) != 0 ? false : z2, (i3 & 32) != 0 ? false : z3, (i3 & 64) != 0 ? false : z4, (i3 & 128) == 0 ? i2 : 0, (i3 & 256) != 0 ? "" : str3);
    }

    public final boolean isWifiConnected() {
        return this.isWifiConnected;
    }

    public final String getSsid() {
        return this.ssid;
    }

    public final String getLocalIp() {
        return this.localIp;
    }

    public final int getServerPort() {
        return this.serverPort;
    }

    public final boolean isServerRunning() {
        return this.isServerRunning;
    }

    public final boolean isNsdDiscovering() {
        return this.isNsdDiscovering;
    }

    public final boolean isNsdAdvertising() {
        return this.isNsdAdvertising;
    }

    public final int getConnectedPeersCount() {
        return this.connectedPeersCount;
    }

    public final String getDetails() {
        return this.details;
    }
}
