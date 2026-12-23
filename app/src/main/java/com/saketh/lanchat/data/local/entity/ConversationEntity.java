package com.saketh.lanchat.data.local.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\nHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\nHÆ\u0003J\u0081\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\n2\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\nHÆ\u0001J\u0013\u0010/\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0007HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u001bR\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\u0011\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001b¨\u00063"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/ConversationEntity;", "", "peerDeviceId", "", "peerDisplayName", "peerIp", "peerPort", "", "peerPublicKey", "isVerified", "", "lastMessageText", "lastMessageTimestamp", "", "unreadCount", "isOnline", "contactStatus", "autoAcceptFiles", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;JIZLjava/lang/String;Z)V", "getPeerDeviceId", "()Ljava/lang/String;", "getPeerDisplayName", "getPeerIp", "getPeerPort", "()I", "getPeerPublicKey", "()Z", "getLastMessageText", "getLastMessageTimestamp", "()J", "getUnreadCount", "getContactStatus", "getAutoAcceptFiles", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConversationEntity {
    public static final int $stable = 0;
    private final boolean autoAcceptFiles;
    private final String contactStatus;
    private final boolean isOnline;
    private final boolean isVerified;
    private final String lastMessageText;
    private final long lastMessageTimestamp;
    private final String peerDeviceId;
    private final String peerDisplayName;
    private final String peerIp;
    private final int peerPort;
    private final String peerPublicKey;
    private final int unreadCount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPeerDeviceId() {
        return this.peerDeviceId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getIsOnline() {
        return this.isOnline;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getContactStatus() {
        return this.contactStatus;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getAutoAcceptFiles() {
        return this.autoAcceptFiles;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPeerDisplayName() {
        return this.peerDisplayName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPeerIp() {
        return this.peerIp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getPeerPort() {
        return this.peerPort;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPeerPublicKey() {
        return this.peerPublicKey;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsVerified() {
        return this.isVerified;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastMessageText() {
        return this.lastMessageText;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastMessageTimestamp() {
        return this.lastMessageTimestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public final ConversationEntity copy(String peerDeviceId, String peerDisplayName, String peerIp, int peerPort, String peerPublicKey, boolean isVerified, String lastMessageText, long lastMessageTimestamp, int unreadCount, boolean isOnline, String contactStatus, boolean autoAcceptFiles) {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(peerIp, "peerIp");
        Intrinsics.checkNotNullParameter(peerPublicKey, "peerPublicKey");
        Intrinsics.checkNotNullParameter(lastMessageText, "lastMessageText");
        Intrinsics.checkNotNullParameter(contactStatus, "contactStatus");
        return new ConversationEntity(peerDeviceId, peerDisplayName, peerIp, peerPort, peerPublicKey, isVerified, lastMessageText, lastMessageTimestamp, unreadCount, isOnline, contactStatus, autoAcceptFiles);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationEntity)) {
            return false;
        }
        ConversationEntity conversationEntity = (ConversationEntity) other;
        return Intrinsics.areEqual(this.peerDeviceId, conversationEntity.peerDeviceId) && Intrinsics.areEqual(this.peerDisplayName, conversationEntity.peerDisplayName) && Intrinsics.areEqual(this.peerIp, conversationEntity.peerIp) && this.peerPort == conversationEntity.peerPort && Intrinsics.areEqual(this.peerPublicKey, conversationEntity.peerPublicKey) && this.isVerified == conversationEntity.isVerified && Intrinsics.areEqual(this.lastMessageText, conversationEntity.lastMessageText) && this.lastMessageTimestamp == conversationEntity.lastMessageTimestamp && this.unreadCount == conversationEntity.unreadCount && this.isOnline == conversationEntity.isOnline && Intrinsics.areEqual(this.contactStatus, conversationEntity.contactStatus) && this.autoAcceptFiles == conversationEntity.autoAcceptFiles;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.peerDeviceId.hashCode() * 31) + this.peerDisplayName.hashCode()) * 31) + this.peerIp.hashCode()) * 31) + Integer.hashCode(this.peerPort)) * 31) + this.peerPublicKey.hashCode()) * 31) + Boolean.hashCode(this.isVerified)) * 31) + this.lastMessageText.hashCode()) * 31) + Long.hashCode(this.lastMessageTimestamp)) * 31) + Integer.hashCode(this.unreadCount)) * 31) + Boolean.hashCode(this.isOnline)) * 31) + this.contactStatus.hashCode()) * 31) + Boolean.hashCode(this.autoAcceptFiles);
    }

    public String toString() {
        return "ConversationEntity(peerDeviceId=" + this.peerDeviceId + ", peerDisplayName=" + this.peerDisplayName + ", peerIp=" + this.peerIp + ", peerPort=" + this.peerPort + ", peerPublicKey=" + this.peerPublicKey + ", isVerified=" + this.isVerified + ", lastMessageText=" + this.lastMessageText + ", lastMessageTimestamp=" + this.lastMessageTimestamp + ", unreadCount=" + this.unreadCount + ", isOnline=" + this.isOnline + ", contactStatus=" + this.contactStatus + ", autoAcceptFiles=" + this.autoAcceptFiles + ")";
    }

    public ConversationEntity(String peerDeviceId, String peerDisplayName, String peerIp, int peerPort, String peerPublicKey, boolean isVerified, String lastMessageText, long lastMessageTimestamp, int unreadCount, boolean isOnline, String contactStatus, boolean autoAcceptFiles) {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
        Intrinsics.checkNotNullParameter(peerIp, "peerIp");
        Intrinsics.checkNotNullParameter(peerPublicKey, "peerPublicKey");
        Intrinsics.checkNotNullParameter(lastMessageText, "lastMessageText");
        Intrinsics.checkNotNullParameter(contactStatus, "contactStatus");
        this.peerDeviceId = peerDeviceId;
        this.peerDisplayName = peerDisplayName;
        this.peerIp = peerIp;
        this.peerPort = peerPort;
        this.peerPublicKey = peerPublicKey;
        this.isVerified = isVerified;
        this.lastMessageText = lastMessageText;
        this.lastMessageTimestamp = lastMessageTimestamp;
        this.unreadCount = unreadCount;
        this.isOnline = isOnline;
        this.contactStatus = contactStatus;
        this.autoAcceptFiles = autoAcceptFiles;
    }

    public /* synthetic */ ConversationEntity(String str, String str2, String str3, int i, String str4, boolean z, String str5, long j, int i2, boolean z2, String str6, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, str4, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? "" : str5, (i3 & 128) != 0 ? System.currentTimeMillis() : j, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? true : z2, (i3 & 1024) != 0 ? "ACCEPTED" : str6, (i3 & 2048) != 0 ? false : z3);
    }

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

    public final boolean isVerified() {
        return this.isVerified;
    }

    public final String getLastMessageText() {
        return this.lastMessageText;
    }

    public final long getLastMessageTimestamp() {
        return this.lastMessageTimestamp;
    }

    public final int getUnreadCount() {
        return this.unreadCount;
    }

    public final boolean isOnline() {
        return this.isOnline;
    }

    public final String getContactStatus() {
        return this.contactStatus;
    }

    public final boolean getAutoAcceptFiles() {
        return this.autoAcceptFiles;
    }
}
