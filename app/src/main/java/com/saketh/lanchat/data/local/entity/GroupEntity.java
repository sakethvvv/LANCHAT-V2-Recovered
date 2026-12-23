package com.saketh.lanchat.data.local.entity;

import androidx.autofill.HintConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b'\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\u0085\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0007HÆ\u0001J\u0013\u00100\u001a\u00020\u00072\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00102\u001a\u00020\rHÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000e\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0018¨\u00064"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/GroupEntity;", "", "groupId", "", HintConstants.AUTOFILL_HINT_NAME, "createdByDeviceId", "isAdmin", "", "onlyAdminsCanSend", "lastMessageText", "lastMessageTimestamp", "", "unreadCount", "", "invitationPending", "invitedByDeviceId", "invitationId", "invitationDeclined", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;JIZLjava/lang/String;Ljava/lang/String;Z)V", "getGroupId", "()Ljava/lang/String;", "getName", "getCreatedByDeviceId", "()Z", "getOnlyAdminsCanSend", "getLastMessageText", "getLastMessageTimestamp", "()J", "getUnreadCount", "()I", "getInvitationPending", "getInvitedByDeviceId", "getInvitationId", "getInvitationDeclined", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupEntity {
    public static final int $stable = 0;
    private final String createdByDeviceId;
    private final String groupId;
    private final boolean invitationDeclined;
    private final String invitationId;
    private final boolean invitationPending;
    private final String invitedByDeviceId;
    private final boolean isAdmin;
    private final String lastMessageText;
    private final long lastMessageTimestamp;
    private final String name;
    private final boolean onlyAdminsCanSend;
    private final int unreadCount;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getInvitedByDeviceId() {
        return this.invitedByDeviceId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getInvitationId() {
        return this.invitationId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final boolean getInvitationDeclined() {
        return this.invitationDeclined;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreatedByDeviceId() {
        return this.createdByDeviceId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAdmin() {
        return this.isAdmin;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getOnlyAdminsCanSend() {
        return this.onlyAdminsCanSend;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLastMessageText() {
        return this.lastMessageText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getLastMessageTimestamp() {
        return this.lastMessageTimestamp;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUnreadCount() {
        return this.unreadCount;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getInvitationPending() {
        return this.invitationPending;
    }

    public final GroupEntity copy(String groupId, String name, String createdByDeviceId, boolean isAdmin, boolean onlyAdminsCanSend, String lastMessageText, long lastMessageTimestamp, int unreadCount, boolean invitationPending, String invitedByDeviceId, String invitationId, boolean invitationDeclined) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createdByDeviceId, "createdByDeviceId");
        Intrinsics.checkNotNullParameter(lastMessageText, "lastMessageText");
        return new GroupEntity(groupId, name, createdByDeviceId, isAdmin, onlyAdminsCanSend, lastMessageText, lastMessageTimestamp, unreadCount, invitationPending, invitedByDeviceId, invitationId, invitationDeclined);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupEntity)) {
            return false;
        }
        GroupEntity groupEntity = (GroupEntity) other;
        return Intrinsics.areEqual(this.groupId, groupEntity.groupId) && Intrinsics.areEqual(this.name, groupEntity.name) && Intrinsics.areEqual(this.createdByDeviceId, groupEntity.createdByDeviceId) && this.isAdmin == groupEntity.isAdmin && this.onlyAdminsCanSend == groupEntity.onlyAdminsCanSend && Intrinsics.areEqual(this.lastMessageText, groupEntity.lastMessageText) && this.lastMessageTimestamp == groupEntity.lastMessageTimestamp && this.unreadCount == groupEntity.unreadCount && this.invitationPending == groupEntity.invitationPending && Intrinsics.areEqual(this.invitedByDeviceId, groupEntity.invitedByDeviceId) && Intrinsics.areEqual(this.invitationId, groupEntity.invitationId) && this.invitationDeclined == groupEntity.invitationDeclined;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.groupId.hashCode() * 31) + this.name.hashCode()) * 31) + this.createdByDeviceId.hashCode()) * 31) + Boolean.hashCode(this.isAdmin)) * 31) + Boolean.hashCode(this.onlyAdminsCanSend)) * 31) + this.lastMessageText.hashCode()) * 31) + Long.hashCode(this.lastMessageTimestamp)) * 31) + Integer.hashCode(this.unreadCount)) * 31) + Boolean.hashCode(this.invitationPending)) * 31) + (this.invitedByDeviceId == null ? 0 : this.invitedByDeviceId.hashCode())) * 31) + (this.invitationId != null ? this.invitationId.hashCode() : 0)) * 31) + Boolean.hashCode(this.invitationDeclined);
    }

    public String toString() {
        return "GroupEntity(groupId=" + this.groupId + ", name=" + this.name + ", createdByDeviceId=" + this.createdByDeviceId + ", isAdmin=" + this.isAdmin + ", onlyAdminsCanSend=" + this.onlyAdminsCanSend + ", lastMessageText=" + this.lastMessageText + ", lastMessageTimestamp=" + this.lastMessageTimestamp + ", unreadCount=" + this.unreadCount + ", invitationPending=" + this.invitationPending + ", invitedByDeviceId=" + this.invitedByDeviceId + ", invitationId=" + this.invitationId + ", invitationDeclined=" + this.invitationDeclined + ")";
    }

    public GroupEntity(String groupId, String name, String createdByDeviceId, boolean isAdmin, boolean onlyAdminsCanSend, String lastMessageText, long lastMessageTimestamp, int unreadCount, boolean invitationPending, String invitedByDeviceId, String invitationId, boolean invitationDeclined) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(createdByDeviceId, "createdByDeviceId");
        Intrinsics.checkNotNullParameter(lastMessageText, "lastMessageText");
        this.groupId = groupId;
        this.name = name;
        this.createdByDeviceId = createdByDeviceId;
        this.isAdmin = isAdmin;
        this.onlyAdminsCanSend = onlyAdminsCanSend;
        this.lastMessageText = lastMessageText;
        this.lastMessageTimestamp = lastMessageTimestamp;
        this.unreadCount = unreadCount;
        this.invitationPending = invitationPending;
        this.invitedByDeviceId = invitedByDeviceId;
        this.invitationId = invitationId;
        this.invitationDeclined = invitationDeclined;
    }

    public /* synthetic */ GroupEntity(String str, String str2, String str3, boolean z, boolean z2, String str4, long j, int i, boolean z3, String str5, String str6, boolean z4, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, (i2 & 16) != 0 ? true : z2, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? System.currentTimeMillis() : j, (i2 & 128) != 0 ? 0 : i, (i2 & 256) != 0 ? false : z3, (i2 & 512) != 0 ? null : str5, (i2 & 1024) != 0 ? null : str6, (i2 & 2048) != 0 ? false : z4);
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getName() {
        return this.name;
    }

    public final String getCreatedByDeviceId() {
        return this.createdByDeviceId;
    }

    public final boolean isAdmin() {
        return this.isAdmin;
    }

    public final boolean getOnlyAdminsCanSend() {
        return this.onlyAdminsCanSend;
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

    public final boolean getInvitationPending() {
        return this.invitationPending;
    }

    public final String getInvitedByDeviceId() {
        return this.invitedByDeviceId;
    }

    public final String getInvitationId() {
        return this.invitationId;
    }

    public final boolean getInvitationDeclined() {
        return this.invitationDeclined;
    }
}
