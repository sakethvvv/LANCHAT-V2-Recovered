package com.saketh.lanchat.domain.model;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003Jy\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u0007HÆ\u0001J\u0013\u00101\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0019R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019¨\u00066"}, d2 = {"Lcom/saketh/lanchat/domain/model/Message;", "", "id", "", "conversationId", "senderDeviceId", "isOutgoing", "", "text", "timestamp", "", NotificationCompat.CATEGORY_STATUS, "Lcom/saketh/lanchat/domain/model/MessageStatus;", "type", "Lcom/saketh/lanchat/domain/model/MessageType;", "fileTransfer", "Lcom/saketh/lanchat/domain/model/FileTransfer;", "deletedForEveryone", "deletePending", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;JLcom/saketh/lanchat/domain/model/MessageStatus;Lcom/saketh/lanchat/domain/model/MessageType;Lcom/saketh/lanchat/domain/model/FileTransfer;ZZ)V", "getId", "()Ljava/lang/String;", "getConversationId", "getSenderDeviceId", "()Z", "getText", "getTimestamp", "()J", "getStatus", "()Lcom/saketh/lanchat/domain/model/MessageStatus;", "getType", "()Lcom/saketh/lanchat/domain/model/MessageType;", "getFileTransfer", "()Lcom/saketh/lanchat/domain/model/FileTransfer;", "getDeletedForEveryone", "getDeletePending", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Message {
    public static final int $stable = 0;
    private final String conversationId;
    private final boolean deletePending;
    private final boolean deletedForEveryone;
    private final FileTransfer fileTransfer;
    private final String id;
    private final boolean isOutgoing;
    private final String senderDeviceId;
    private final MessageStatus status;
    private final String text;
    private final long timestamp;
    private final MessageType type;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final boolean getDeletedForEveryone() {
        return this.deletedForEveryone;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getDeletePending() {
        return this.deletePending;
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
    public final MessageStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final MessageType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final FileTransfer getFileTransfer() {
        return this.fileTransfer;
    }

    public final Message copy(String id, String conversationId, String senderDeviceId, boolean isOutgoing, String text, long timestamp, MessageStatus status, MessageType type, FileTransfer fileTransfer, boolean deletedForEveryone, boolean deletePending) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(type, "type");
        return new Message(id, conversationId, senderDeviceId, isOutgoing, text, timestamp, status, type, fileTransfer, deletedForEveryone, deletePending);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.areEqual(this.id, message.id) && Intrinsics.areEqual(this.conversationId, message.conversationId) && Intrinsics.areEqual(this.senderDeviceId, message.senderDeviceId) && this.isOutgoing == message.isOutgoing && Intrinsics.areEqual(this.text, message.text) && this.timestamp == message.timestamp && this.status == message.status && this.type == message.type && Intrinsics.areEqual(this.fileTransfer, message.fileTransfer) && this.deletedForEveryone == message.deletedForEveryone && this.deletePending == message.deletePending;
    }

    public int hashCode() {
        return (((((((((((((((((((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + Boolean.hashCode(this.isOutgoing)) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestamp)) * 31) + this.status.hashCode()) * 31) + this.type.hashCode()) * 31) + (this.fileTransfer == null ? 0 : this.fileTransfer.hashCode())) * 31) + Boolean.hashCode(this.deletedForEveryone)) * 31) + Boolean.hashCode(this.deletePending);
    }

    public String toString() {
        return "Message(id=" + this.id + ", conversationId=" + this.conversationId + ", senderDeviceId=" + this.senderDeviceId + ", isOutgoing=" + this.isOutgoing + ", text=" + this.text + ", timestamp=" + this.timestamp + ", status=" + this.status + ", type=" + this.type + ", fileTransfer=" + this.fileTransfer + ", deletedForEveryone=" + this.deletedForEveryone + ", deletePending=" + this.deletePending + ")";
    }

    public Message(String id, String conversationId, String senderDeviceId, boolean isOutgoing, String text, long timestamp, MessageStatus status, MessageType type, FileTransfer fileTransfer, boolean deletedForEveryone, boolean deletePending) {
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
        this.fileTransfer = fileTransfer;
        this.deletedForEveryone = deletedForEveryone;
        this.deletePending = deletePending;
    }

    public /* synthetic */ Message(String str, String str2, String str3, boolean z, String str4, long j, MessageStatus messageStatus, MessageType messageType, FileTransfer fileTransfer, boolean z2, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, str4, j, (i & 64) != 0 ? MessageStatus.QUEUED : messageStatus, (i & 128) != 0 ? MessageType.TEXT : messageType, (i & 256) != 0 ? null : fileTransfer, (i & 512) != 0 ? false : z2, (i & 1024) != 0 ? false : z3);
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

    public final MessageStatus getStatus() {
        return this.status;
    }

    public final MessageType getType() {
        return this.type;
    }

    public final FileTransfer getFileTransfer() {
        return this.fileTransfer;
    }

    public final boolean getDeletedForEveryone() {
        return this.deletedForEveryone;
    }

    public final boolean getDeletePending() {
        return this.deletePending;
    }
}
