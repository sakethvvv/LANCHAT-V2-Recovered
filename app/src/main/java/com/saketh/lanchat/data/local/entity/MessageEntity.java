package com.saketh.lanchat.data.local.entity;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u008f\u0001\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0016\u0010\u000f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0018R\u0016\u0010\u0010\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u00066"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/MessageEntity;", "", "id", "", "conversationId", "senderDeviceId", "isOutgoing", "", "text", "timestamp", "", NotificationCompat.CATEGORY_STATUS, "type", "fileTransferId", "deletedForEveryone", "hiddenForMe", "deletePending", "deletionRequestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getConversationId", "getSenderDeviceId", "()Z", "getText", "getTimestamp", "()J", "getStatus", "getType", "getFileTransferId", "getDeletedForEveryone", "getHiddenForMe", "getDeletePending", "getDeletionRequestId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MessageEntity {
    public static final int $stable = 0;
    private final String conversationId;
    private final boolean deletePending;
    private final boolean deletedForEveryone;
    private final String deletionRequestId;
    private final String fileTransferId;
    private final boolean hiddenForMe;
    private final String id;
    private final boolean isOutgoing;
    private final String senderDeviceId;
    private final String status;
    private final String text;
    private final long timestamp;
    private final String type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getDeletedForEveryone() {
        return this.deletedForEveryone;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getHiddenForMe() {
        return this.hiddenForMe;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getDeletePending() {
        return this.deletePending;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getDeletionRequestId() {
        return this.deletionRequestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSenderDeviceId() {
        return this.senderDeviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsOutgoing() {
        return this.isOutgoing;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFileTransferId() {
        return this.fileTransferId;
    }

    public final MessageEntity copy(String id, String conversationId, String senderDeviceId, boolean isOutgoing, String text, long timestamp, String status, String type, String fileTransferId, boolean deletedForEveryone, boolean hiddenForMe, boolean deletePending, String deletionRequestId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        return new MessageEntity(id, conversationId, senderDeviceId, isOutgoing, text, timestamp, status, type, fileTransferId, deletedForEveryone, hiddenForMe, deletePending, deletionRequestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageEntity)) {
            return false;
        }
        MessageEntity messageEntity = (MessageEntity) other;
        return Intrinsics.areEqual(this.id, messageEntity.id) && Intrinsics.areEqual(this.conversationId, messageEntity.conversationId) && Intrinsics.areEqual(this.senderDeviceId, messageEntity.senderDeviceId) && this.isOutgoing == messageEntity.isOutgoing && Intrinsics.areEqual(this.text, messageEntity.text) && this.timestamp == messageEntity.timestamp && Intrinsics.areEqual(this.status, messageEntity.status) && Intrinsics.areEqual(this.type, messageEntity.type) && Intrinsics.areEqual(this.fileTransferId, messageEntity.fileTransferId) && this.deletedForEveryone == messageEntity.deletedForEveryone && this.hiddenForMe == messageEntity.hiddenForMe && this.deletePending == messageEntity.deletePending && Intrinsics.areEqual(this.deletionRequestId, messageEntity.deletionRequestId);
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + Boolean.hashCode(this.isOutgoing)) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + (this.fileTransferId == null ? 0 : this.fileTransferId.hashCode())) * 31) + Boolean.hashCode(this.deletedForEveryone)) * 31) + Boolean.hashCode(this.hiddenForMe)) * 31) + Boolean.hashCode(this.deletePending)) * 31) + (this.deletionRequestId != null ? this.deletionRequestId.hashCode() : 0);
    }

    public String toString() {
        return "MessageEntity(id=" + this.id + ", conversationId=" + this.conversationId + ", senderDeviceId=" + this.senderDeviceId + ", isOutgoing=" + this.isOutgoing + ", text=" + this.text + ", timestamp=" + this.timestamp + ", status=" + this.status + ", type=" + this.type + ", fileTransferId=" + this.fileTransferId + ", deletedForEveryone=" + this.deletedForEveryone + ", hiddenForMe=" + this.hiddenForMe + ", deletePending=" + this.deletePending + ", deletionRequestId=" + this.deletionRequestId + ")";
    }

    public MessageEntity(String id, String conversationId, String senderDeviceId, boolean isOutgoing, String text, long timestamp, String status, String type, String fileTransferId, boolean deletedForEveryone, boolean hiddenForMe, boolean deletePending, String deletionRequestId) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        this.id = id;
        this.conversationId = conversationId;
        this.senderDeviceId = senderDeviceId;
        this.isOutgoing = isOutgoing;
        this.text = text;
        this.timestamp = timestamp;
        this.status = status;
        this.type = type;
        this.fileTransferId = fileTransferId;
        this.deletedForEveryone = deletedForEveryone;
        this.hiddenForMe = hiddenForMe;
        this.deletePending = deletePending;
        this.deletionRequestId = deletionRequestId;
    }

    public /* synthetic */ MessageEntity(String str, String str2, String str3, boolean z, String str4, long j, String str5, String str6, String str7, boolean z2, boolean z3, boolean z4, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, j, str5, str6, (i & 256) != 0 ? null : str7, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? false : z3, (i & 2048) != 0 ? false : z4, (i & 4096) != 0 ? null : str8);
    }

    public final String getId() {
        return this.id;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getSenderDeviceId() {
        return this.senderDeviceId;
    }

    public final boolean isOutgoing() {
        return this.isOutgoing;
    }

    public final String getText() {
        return this.text;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getType() {
        return this.type;
    }

    public final String getFileTransferId() {
        return this.fileTransferId;
    }

    public final boolean getDeletedForEveryone() {
        return this.deletedForEveryone;
    }

    public final boolean getHiddenForMe() {
        return this.hiddenForMe;
    }

    public final boolean getDeletePending() {
        return this.deletePending;
    }

    public final String getDeletionRequestId() {
        return this.deletionRequestId;
    }
}
