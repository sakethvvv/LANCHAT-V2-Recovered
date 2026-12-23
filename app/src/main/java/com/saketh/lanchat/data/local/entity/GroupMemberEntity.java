package com.saketh.lanchat.data.local.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Entities.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\bHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/saketh/lanchat/data/local/entity/GroupMemberEntity;", "", "groupId", "", "deviceId", "displayName", "ipAddress", "port", "", "publicKey", "role", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getDeviceId", "getDisplayName", "getIpAddress", "getPort", "()I", "getPublicKey", "getRole", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class GroupMemberEntity {
    public static final int $stable = 0;
    private final String deviceId;
    private final String displayName;
    private final String groupId;
    private final String ipAddress;
    private final int port;
    private final String publicKey;
    private final String role;

    public static /* synthetic */ GroupMemberEntity copy$default(GroupMemberEntity groupMemberEntity, String str, String str2, String str3, String str4, int i, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = groupMemberEntity.groupId;
        }
        if ((i2 & 2) != 0) {
            str2 = groupMemberEntity.deviceId;
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            str3 = groupMemberEntity.displayName;
        }
        String str8 = str3;
        if ((i2 & 8) != 0) {
            str4 = groupMemberEntity.ipAddress;
        }
        String str9 = str4;
        if ((i2 & 16) != 0) {
            i = groupMemberEntity.port;
        }
        int i3 = i;
        if ((i2 & 32) != 0) {
            str5 = groupMemberEntity.publicKey;
        }
        String str10 = str5;
        if ((i2 & 64) != 0) {
            str6 = groupMemberEntity.role;
        }
        return groupMemberEntity.copy(str, str7, str8, str9, i3, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGroupId() {
        return this.groupId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPort() {
        return this.port;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPublicKey() {
        return this.publicKey;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getRole() {
        return this.role;
    }

    public final GroupMemberEntity copy(String groupId, String deviceId, String displayName, String ipAddress, int port, String publicKey, String role) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(role, "role");
        return new GroupMemberEntity(groupId, deviceId, displayName, ipAddress, port, publicKey, role);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GroupMemberEntity)) {
            return false;
        }
        GroupMemberEntity groupMemberEntity = (GroupMemberEntity) other;
        return Intrinsics.areEqual(this.groupId, groupMemberEntity.groupId) && Intrinsics.areEqual(this.deviceId, groupMemberEntity.deviceId) && Intrinsics.areEqual(this.displayName, groupMemberEntity.displayName) && Intrinsics.areEqual(this.ipAddress, groupMemberEntity.ipAddress) && this.port == groupMemberEntity.port && Intrinsics.areEqual(this.publicKey, groupMemberEntity.publicKey) && Intrinsics.areEqual(this.role, groupMemberEntity.role);
    }

    public int hashCode() {
        return (((((((((((this.groupId.hashCode() * 31) + this.deviceId.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.ipAddress.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.publicKey.hashCode()) * 31) + this.role.hashCode();
    }

    public String toString() {
        return "GroupMemberEntity(groupId=" + this.groupId + ", deviceId=" + this.deviceId + ", displayName=" + this.displayName + ", ipAddress=" + this.ipAddress + ", port=" + this.port + ", publicKey=" + this.publicKey + ", role=" + this.role + ")";
    }

    public GroupMemberEntity(String groupId, String deviceId, String displayName, String ipAddress, int port, String publicKey, String role) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        Intrinsics.checkNotNullParameter(role, "role");
        this.groupId = groupId;
        this.deviceId = deviceId;
        this.displayName = displayName;
        this.ipAddress = ipAddress;
        this.port = port;
        this.publicKey = publicKey;
        this.role = role;
    }

    public final String getGroupId() {
        return this.groupId;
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

    public final String getRole() {
        return this.role;
    }
}
