package com.saketh.lanchat.data.network;

import kotlin.Metadata;

/* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/saketh/lanchat/data/network/LanVoiceAudioStats;", "", "bytesSent", "", "bytesReceived", "framesSent", "framesReceived", "<init>", "(JJJJ)V", "getBytesSent", "()J", "getBytesReceived", "getFramesSent", "getFramesReceived", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LanVoiceAudioStats {
    public static final int $stable = 0;
    private final long bytesReceived;
    private final long bytesSent;
    private final long framesReceived;
    private final long framesSent;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getBytesSent() {
        return this.bytesSent;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getFramesSent() {
        return this.framesSent;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getFramesReceived() {
        return this.framesReceived;
    }

    public final LanVoiceAudioStats copy(long bytesSent, long bytesReceived, long framesSent, long framesReceived) {
        return new LanVoiceAudioStats(bytesSent, bytesReceived, framesSent, framesReceived);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LanVoiceAudioStats)) {
            return false;
        }
        LanVoiceAudioStats lanVoiceAudioStats = (LanVoiceAudioStats) other;
        return this.bytesSent == lanVoiceAudioStats.bytesSent && this.bytesReceived == lanVoiceAudioStats.bytesReceived && this.framesSent == lanVoiceAudioStats.framesSent && this.framesReceived == lanVoiceAudioStats.framesReceived;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.bytesSent) * 31) + Long.hashCode(this.bytesReceived)) * 31) + Long.hashCode(this.framesSent)) * 31) + Long.hashCode(this.framesReceived);
    }

    public String toString() {
        return "LanVoiceAudioStats(bytesSent=" + this.bytesSent + ", bytesReceived=" + this.bytesReceived + ", framesSent=" + this.framesSent + ", framesReceived=" + this.framesReceived + ")";
    }

    public LanVoiceAudioStats(long bytesSent, long bytesReceived, long framesSent, long framesReceived) {
        this.bytesSent = bytesSent;
        this.bytesReceived = bytesReceived;
        this.framesSent = framesSent;
        this.framesReceived = framesReceived;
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
