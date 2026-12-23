package com.saketh.lanchat.data.local.entity;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/GroupMessageDeliveryEntity;", "", "messageId", "", "groupId", "recipientDeviceId", NotificationCompat.CATEGORY_STATUS, "lastAttemptAt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getMessageId", "()Ljava/lang/String;", "getGroupId", "getRecipientDeviceId", "getStatus", "getLastAttemptAt", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupMessageDeliveryEntity {
    public static final int $stable = 0;
    private final String groupId;
    private final long lastAttemptAt;
    private final String messageId;
    private final String recipientDeviceId;
    private final String status;

    public static /* synthetic */ GroupMessageDeliveryEntity copy$default(GroupMessageDeliveryEntity groupMessageDeliveryEntity, String str, String str2, String str3, String str4, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            str = groupMessageDeliveryEntity.messageId;
        }
        if ((i & 2) != 0) {
            str2 = groupMessageDeliveryEntity.groupId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = groupMessageDeliveryEntity.recipientDeviceId;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = groupMessageDeliveryEntity.status;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            j = groupMessageDeliveryEntity.lastAttemptAt;
        }
        return groupMessageDeliveryEntity.copy(str, str5, str6, str7, j);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRecipientDeviceId() {
        return this.recipientDeviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getLastAttemptAt() {
        return this.lastAttemptAt;
    }

    public final GroupMessageDeliveryEntity copy(String messageId, String groupId, String recipientDeviceId, String status, long lastAttemptAt) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(recipientDeviceId, "recipientDeviceId");
        Intrinsics.checkNotNullParameter(status, "status");
        return new GroupMessageDeliveryEntity(messageId, groupId, recipientDeviceId, status, lastAttemptAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupMessageDeliveryEntity)) {
            return false;
        }
        GroupMessageDeliveryEntity groupMessageDeliveryEntity = (GroupMessageDeliveryEntity) other;
        return Intrinsics.areEqual(this.messageId, groupMessageDeliveryEntity.messageId) && Intrinsics.areEqual(this.groupId, groupMessageDeliveryEntity.groupId) && Intrinsics.areEqual(this.recipientDeviceId, groupMessageDeliveryEntity.recipientDeviceId) && Intrinsics.areEqual(this.status, groupMessageDeliveryEntity.status) && this.lastAttemptAt == groupMessageDeliveryEntity.lastAttemptAt;
    }

    public int hashCode() {
        return (((((((this.messageId.hashCode() * 31) + this.groupId.hashCode()) * 31) + this.recipientDeviceId.hashCode()) * 31) + this.status.hashCode()) * 31) + Long.hashCode(this.lastAttemptAt);
    }

    public String toString() {
        return "GroupMessageDeliveryEntity(messageId=" + this.messageId + ", groupId=" + this.groupId + ", recipientDeviceId=" + this.recipientDeviceId + ", status=" + this.status + ", lastAttemptAt=" + this.lastAttemptAt + ")";
    }

    public GroupMessageDeliveryEntity(String messageId, String groupId, String recipientDeviceId, String status, long lastAttemptAt) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(recipientDeviceId, "recipientDeviceId");
        Intrinsics.checkNotNullParameter(status, "status");
        this.messageId = messageId;
        this.groupId = groupId;
        this.recipientDeviceId = recipientDeviceId;
        this.status = status;
        this.lastAttemptAt = lastAttemptAt;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GroupMessageDeliveryEntity(String str, String str2, String str3, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        long j2;
        if ((i & 8) == 0) {
            str5 = str4;
        } else {
            str5 = "QUEUED";
        }
        if ((i & 16) == 0) {
            j2 = j;
        } else {
            j2 = 0;
        }
        this(str, str2, str3, str5, j2);
    }

    public final String getMessageId() {
        return this.messageId;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getRecipientDeviceId() {
        return this.recipientDeviceId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final long getLastAttemptAt() {
        return this.lastAttemptAt;
    }
}
