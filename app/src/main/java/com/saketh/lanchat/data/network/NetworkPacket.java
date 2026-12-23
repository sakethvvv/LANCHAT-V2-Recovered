package com.saketh.lanchat.data.network;

import androidx.core.app.NotificationCompat;
import androidx.core.os.EnvironmentCompat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkPacket.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u001f2\u00020\u0001:\u0016\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001fB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH&R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0014 !\"#$%&'()*+,-./0123¨\u00064"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket;", "", "type", "Lcom/saketh/lanchat/data/network/PacketType;", "<init>", "(Lcom/saketh/lanchat/data/network/PacketType;)V", "getType", "()Lcom/saketh/lanchat/data/network/PacketType;", "toJson", "Lorg/json/JSONObject;", "Handshake", "HandshakeAck", "Ping", "Pong", "ChatMessage", "MessageAck", "DeleteMessage", "MessageDeleteAck", "VoiceCallSignal", "VoiceAudioFrame", "FileOffer", "FileResponse", "FileChunk", "FileComplete", "Disconnect", "GroupMemberPayload", "ContactRequest", "ContactDecision", "GroupInvite", "GroupMessage", "GroupAck", "Companion", "Lcom/saketh/lanchat/data/network/NetworkPacket$ChatMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactDecision;", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactRequest;", "Lcom/saketh/lanchat/data/network/NetworkPacket$DeleteMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket$Disconnect;", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk;", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete;", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileOffer;", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileResponse;", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupInvite;", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket$Handshake;", "Lcom/saketh/lanchat/data/network/NetworkPacket$HandshakeAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket$MessageAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket$MessageDeleteAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket$Ping;", "Lcom/saketh/lanchat/data/network/NetworkPacket$Pong;", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceAudioFrame;", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceCallSignal;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NetworkPacket {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final long MAX_FILE_SIZE_BYTES = 2147483648L;
    private final PacketType type;

    public /* synthetic */ NetworkPacket(PacketType packetType, DefaultConstructorMarker defaultConstructorMarker) {
        this(packetType);
    }

    public abstract JSONObject toJson();

    private NetworkPacket(PacketType type) {
        this.type = type;
    }

    public final PacketType getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001 B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006!"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Handshake;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "deviceId", "", "displayName", "publicKey", "port", "", "protocolVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getDeviceId", "()Ljava/lang/String;", "getDisplayName", "getPublicKey", "getPort", "()I", "getProtocolVersion", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Handshake extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String deviceId;
        private final String displayName;
        private final int port;
        private final int protocolVersion;
        private final String publicKey;

        public static /* synthetic */ Handshake copy$default(Handshake handshake, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = handshake.deviceId;
            }
            if ((i3 & 2) != 0) {
                str2 = handshake.displayName;
            }
            String str4 = str2;
            if ((i3 & 4) != 0) {
                str3 = handshake.publicKey;
            }
            String str5 = str3;
            if ((i3 & 8) != 0) {
                i = handshake.port;
            }
            int i4 = i;
            if ((i3 & 16) != 0) {
                i2 = handshake.protocolVersion;
            }
            return handshake.copy(str, str4, str5, i4, i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPublicKey() {
            return this.publicKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPort() {
            return this.port;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getProtocolVersion() {
            return this.protocolVersion;
        }

        public final Handshake copy(String deviceId, String displayName, String publicKey, int port, int protocolVersion) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            return new Handshake(deviceId, displayName, publicKey, port, protocolVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Handshake)) {
                return false;
            }
            Handshake handshake = (Handshake) other;
            return Intrinsics.areEqual(this.deviceId, handshake.deviceId) && Intrinsics.areEqual(this.displayName, handshake.displayName) && Intrinsics.areEqual(this.publicKey, handshake.publicKey) && this.port == handshake.port && this.protocolVersion == handshake.protocolVersion;
        }

        public int hashCode() {
            return (((((((this.deviceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.publicKey.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + Integer.hashCode(this.protocolVersion);
        }

        public String toString() {
            return "Handshake(deviceId=" + this.deviceId + ", displayName=" + this.displayName + ", publicKey=" + this.publicKey + ", port=" + this.port + ", protocolVersion=" + this.protocolVersion + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Handshake(String str, String str2, String str3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            int i4;
            if ((i3 & 16) == 0) {
                i4 = i2;
            } else {
                i4 = 1;
            }
            this(str, str2, str3, i, i4);
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getPublicKey() {
            return this.publicKey;
        }

        public final int getPort() {
            return this.port;
        }

        public final int getProtocolVersion() {
            return this.protocolVersion;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Handshake(String deviceId, String displayName, String publicKey, int port, int protocolVersion) {
            super(PacketType.HANDSHAKE, null);
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            this.deviceId = deviceId;
            this.displayName = displayName;
            this.publicKey = publicKey;
            this.port = port;
            this.protocolVersion = protocolVersion;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("deviceId", this.deviceId);
            $this$toJson_u24lambda_u240.put("displayName", this.displayName);
            $this$toJson_u24lambda_u240.put("publicKey", this.publicKey);
            $this$toJson_u24lambda_u240.put("port", this.port);
            $this$toJson_u24lambda_u240.put("protocolVersion", this.protocolVersion);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Handshake$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$Handshake;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Handshake fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("deviceId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("displayName");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("publicKey");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new Handshake(string, string2, string3, json.optInt("port", 8888), json.optInt("protocolVersion", 1));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$HandshakeAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "deviceId", "", "displayName", "publicKey", "accepted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDeviceId", "()Ljava/lang/String;", "getDisplayName", "getPublicKey", "getAccepted", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class HandshakeAck extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean accepted;
        private final String deviceId;
        private final String displayName;
        private final String publicKey;

        public static /* synthetic */ HandshakeAck copy$default(HandshakeAck handshakeAck, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = handshakeAck.deviceId;
            }
            if ((i & 2) != 0) {
                str2 = handshakeAck.displayName;
            }
            if ((i & 4) != 0) {
                str3 = handshakeAck.publicKey;
            }
            if ((i & 8) != 0) {
                z = handshakeAck.accepted;
            }
            return handshakeAck.copy(str, str2, str3, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getDeviceId() {
            return this.deviceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPublicKey() {
            return this.publicKey;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final HandshakeAck copy(String deviceId, String displayName, String publicKey, boolean accepted) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            return new HandshakeAck(deviceId, displayName, publicKey, accepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HandshakeAck)) {
                return false;
            }
            HandshakeAck handshakeAck = (HandshakeAck) other;
            return Intrinsics.areEqual(this.deviceId, handshakeAck.deviceId) && Intrinsics.areEqual(this.displayName, handshakeAck.displayName) && Intrinsics.areEqual(this.publicKey, handshakeAck.publicKey) && this.accepted == handshakeAck.accepted;
        }

        public int hashCode() {
            return (((((this.deviceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.publicKey.hashCode()) * 31) + Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "HandshakeAck(deviceId=" + this.deviceId + ", displayName=" + this.displayName + ", publicKey=" + this.publicKey + ", accepted=" + this.accepted + ")";
        }

        public final String getDeviceId() {
            return this.deviceId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getPublicKey() {
            return this.publicKey;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public HandshakeAck(String deviceId, String displayName, String publicKey, boolean accepted) {
            super(PacketType.HANDSHAKE_ACK, null);
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            this.deviceId = deviceId;
            this.displayName = displayName;
            this.publicKey = publicKey;
            this.accepted = accepted;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("deviceId", this.deviceId);
            $this$toJson_u24lambda_u240.put("displayName", this.displayName);
            $this$toJson_u24lambda_u240.put("publicKey", this.publicKey);
            $this$toJson_u24lambda_u240.put("accepted", this.accepted);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$HandshakeAck$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$HandshakeAck;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final HandshakeAck fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("deviceId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("displayName");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("publicKey");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new HandshakeAck(string, string2, string3, json.getBoolean("accepted"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Ping;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Ping extends NetworkPacket {
        public static final int $stable = 0;
        public static final Ping INSTANCE = new Ping();

        private Ping() {
            super(PacketType.PING, null);
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", INSTANCE.getType().getCode());
            return $this$toJson_u24lambda_u240;
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Pong;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "<init>", "()V", "toJson", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Pong extends NetworkPacket {
        public static final int $stable = 0;
        public static final Pong INSTANCE = new Pong();

        private Pong() {
            super(PacketType.PONG, null);
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", INSTANCE.getType().getCode());
            return $this$toJson_u24lambda_u240;
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ChatMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "messageId", "", "conversationId", "senderDeviceId", "text", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getMessageId", "()Ljava/lang/String;", "getConversationId", "getSenderDeviceId", "getText", "getTimestamp", "()J", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ChatMessage extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String conversationId;
        private final String messageId;
        private final String senderDeviceId;
        private final String text;
        private final long timestamp;

        public static /* synthetic */ ChatMessage copy$default(ChatMessage chatMessage, String str, String str2, String str3, String str4, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = chatMessage.messageId;
            }
            if ((i & 2) != 0) {
                str2 = chatMessage.conversationId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = chatMessage.senderDeviceId;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = chatMessage.text;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                j = chatMessage.timestamp;
            }
            return chatMessage.copy(str, str5, str6, str7, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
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
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final ChatMessage copy(String messageId, String conversationId, String senderDeviceId, String text, long timestamp) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new ChatMessage(messageId, conversationId, senderDeviceId, text, timestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ChatMessage)) {
                return false;
            }
            ChatMessage chatMessage = (ChatMessage) other;
            return Intrinsics.areEqual(this.messageId, chatMessage.messageId) && Intrinsics.areEqual(this.conversationId, chatMessage.conversationId) && Intrinsics.areEqual(this.senderDeviceId, chatMessage.senderDeviceId) && Intrinsics.areEqual(this.text, chatMessage.text) && this.timestamp == chatMessage.timestamp;
        }

        public int hashCode() {
            return (((((((this.messageId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "ChatMessage(messageId=" + this.messageId + ", conversationId=" + this.conversationId + ", senderDeviceId=" + this.senderDeviceId + ", text=" + this.text + ", timestamp=" + this.timestamp + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getText() {
            return this.text;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChatMessage(String messageId, String conversationId, String senderDeviceId, String text, long timestamp) {
            super(PacketType.CHAT_MESSAGE, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.conversationId = conversationId;
            this.senderDeviceId = senderDeviceId;
            this.text = text;
            this.timestamp = timestamp;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("conversationId", this.conversationId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("text", this.text);
            $this$toJson_u24lambda_u240.put("timestamp", this.timestamp);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ChatMessage$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$ChatMessage;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ChatMessage fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("conversationId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = json.getString("text");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return new ChatMessage(string, string2, string3, string4, json.getLong("timestamp"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$MessageAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "messageId", "", "conversationId", NotificationCompat.CATEGORY_STATUS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getConversationId", "getStatus", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MessageAck extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String conversationId;
        private final String messageId;
        private final String status;

        public static /* synthetic */ MessageAck copy$default(MessageAck messageAck, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messageAck.messageId;
            }
            if ((i & 2) != 0) {
                str2 = messageAck.conversationId;
            }
            if ((i & 4) != 0) {
                str3 = messageAck.status;
            }
            return messageAck.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getStatus() {
            return this.status;
        }

        public final MessageAck copy(String messageId, String conversationId, String status) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(status, "status");
            return new MessageAck(messageId, conversationId, status);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageAck)) {
                return false;
            }
            MessageAck messageAck = (MessageAck) other;
            return Intrinsics.areEqual(this.messageId, messageAck.messageId) && Intrinsics.areEqual(this.conversationId, messageAck.conversationId) && Intrinsics.areEqual(this.status, messageAck.status);
        }

        public int hashCode() {
            return (((this.messageId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.status.hashCode();
        }

        public String toString() {
            return "MessageAck(messageId=" + this.messageId + ", conversationId=" + this.conversationId + ", status=" + this.status + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getStatus() {
            return this.status;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageAck(String messageId, String conversationId, String status) {
            super(PacketType.MESSAGE_ACK, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(status, "status");
            this.messageId = messageId;
            this.conversationId = conversationId;
            this.status = status;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("conversationId", this.conversationId);
            $this$toJson_u24lambda_u240.put(NotificationCompat.CATEGORY_STATUS, this.status);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$MessageAck$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$MessageAck;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final MessageAck fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("conversationId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString(NotificationCompat.CATEGORY_STATUS);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new MessageAck(string, string2, string3);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0001$B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JG\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006%"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$DeleteMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "messageId", "", "requestId", "senderDeviceId", "conversationId", "groupId", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getMessageId", "()Ljava/lang/String;", "getRequestId", "getSenderDeviceId", "getConversationId", "getGroupId", "getTimestamp", "()J", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class DeleteMessage extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String conversationId;
        private final String groupId;
        private final String messageId;
        private final String requestId;
        private final String senderDeviceId;
        private final long timestamp;

        public static /* synthetic */ DeleteMessage copy$default(DeleteMessage deleteMessage, String str, String str2, String str3, String str4, String str5, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = deleteMessage.messageId;
            }
            if ((i & 2) != 0) {
                str2 = deleteMessage.requestId;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = deleteMessage.senderDeviceId;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                str4 = deleteMessage.conversationId;
            }
            String str8 = str4;
            if ((i & 16) != 0) {
                str5 = deleteMessage.groupId;
            }
            String str9 = str5;
            if ((i & 32) != 0) {
                j = deleteMessage.timestamp;
            }
            return deleteMessage.copy(str, str6, str7, str8, str9, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final DeleteMessage copy(String messageId, String requestId, String senderDeviceId, String conversationId, String groupId, long timestamp) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            return new DeleteMessage(messageId, requestId, senderDeviceId, conversationId, groupId, timestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeleteMessage)) {
                return false;
            }
            DeleteMessage deleteMessage = (DeleteMessage) other;
            return Intrinsics.areEqual(this.messageId, deleteMessage.messageId) && Intrinsics.areEqual(this.requestId, deleteMessage.requestId) && Intrinsics.areEqual(this.senderDeviceId, deleteMessage.senderDeviceId) && Intrinsics.areEqual(this.conversationId, deleteMessage.conversationId) && Intrinsics.areEqual(this.groupId, deleteMessage.groupId) && this.timestamp == deleteMessage.timestamp;
        }

        public int hashCode() {
            return (((((((((this.messageId.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + (this.groupId == null ? 0 : this.groupId.hashCode())) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "DeleteMessage(messageId=" + this.messageId + ", requestId=" + this.requestId + ", senderDeviceId=" + this.senderDeviceId + ", conversationId=" + this.conversationId + ", groupId=" + this.groupId + ", timestamp=" + this.timestamp + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DeleteMessage(String messageId, String requestId, String senderDeviceId, String conversationId, String groupId, long timestamp) {
            super(PacketType.DELETE_MESSAGE, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.messageId = messageId;
            this.requestId = requestId;
            this.senderDeviceId = senderDeviceId;
            this.conversationId = conversationId;
            this.groupId = groupId;
            this.timestamp = timestamp;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("requestId", this.requestId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("conversationId", this.conversationId);
            Object obj = this.groupId;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            $this$toJson_u24lambda_u240.put("groupId", obj);
            $this$toJson_u24lambda_u240.put("timestamp", this.timestamp);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$DeleteMessage$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$DeleteMessage;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final DeleteMessage fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("requestId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = json.getString("conversationId");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                String it = json.optString("groupId");
                Intrinsics.checkNotNull(it);
                if (!((StringsKt.isBlank(it) ^ true) && !Intrinsics.areEqual(it, "null"))) {
                    it = null;
                }
                return new DeleteMessage(string, string2, string3, string4, it, json.getLong("timestamp"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$MessageDeleteAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "messageId", "", "requestId", "senderDeviceId", "groupId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMessageId", "()Ljava/lang/String;", "getRequestId", "getSenderDeviceId", "getGroupId", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class MessageDeleteAck extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String groupId;
        private final String messageId;
        private final String requestId;
        private final String senderDeviceId;

        public static /* synthetic */ MessageDeleteAck copy$default(MessageDeleteAck messageDeleteAck, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = messageDeleteAck.messageId;
            }
            if ((i & 2) != 0) {
                str2 = messageDeleteAck.requestId;
            }
            if ((i & 4) != 0) {
                str3 = messageDeleteAck.senderDeviceId;
            }
            if ((i & 8) != 0) {
                str4 = messageDeleteAck.groupId;
            }
            return messageDeleteAck.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getRequestId() {
            return this.requestId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        public final MessageDeleteAck copy(String messageId, String requestId, String senderDeviceId, String groupId) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            return new MessageDeleteAck(messageId, requestId, senderDeviceId, groupId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MessageDeleteAck)) {
                return false;
            }
            MessageDeleteAck messageDeleteAck = (MessageDeleteAck) other;
            return Intrinsics.areEqual(this.messageId, messageDeleteAck.messageId) && Intrinsics.areEqual(this.requestId, messageDeleteAck.requestId) && Intrinsics.areEqual(this.senderDeviceId, messageDeleteAck.senderDeviceId) && Intrinsics.areEqual(this.groupId, messageDeleteAck.groupId);
        }

        public int hashCode() {
            return (((((this.messageId.hashCode() * 31) + this.requestId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + (this.groupId == null ? 0 : this.groupId.hashCode());
        }

        public String toString() {
            return "MessageDeleteAck(messageId=" + this.messageId + ", requestId=" + this.requestId + ", senderDeviceId=" + this.senderDeviceId + ", groupId=" + this.groupId + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MessageDeleteAck(String messageId, String requestId, String senderDeviceId, String groupId) {
            super(PacketType.MESSAGE_DELETE_ACK, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(requestId, "requestId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            this.messageId = messageId;
            this.requestId = requestId;
            this.senderDeviceId = senderDeviceId;
            this.groupId = groupId;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("requestId", this.requestId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            Object obj = this.groupId;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            $this$toJson_u24lambda_u240.put("groupId", obj);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$MessageDeleteAck$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$MessageDeleteAck;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final MessageDeleteAck fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("requestId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String it = json.optString("groupId");
                Intrinsics.checkNotNull(it);
                if (!((StringsKt.isBlank(it) ^ true) && !Intrinsics.areEqual(it, "null"))) {
                    it = null;
                }
                return new MessageDeleteAck(string, string2, string3, it);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceCallSignal;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "callId", "", "senderDeviceId", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCallId", "()Ljava/lang/String;", "getSenderDeviceId", "getAction", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class VoiceCallSignal extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String action;
        private final String callId;
        private final String senderDeviceId;

        public static /* synthetic */ VoiceCallSignal copy$default(VoiceCallSignal voiceCallSignal, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = voiceCallSignal.callId;
            }
            if ((i & 2) != 0) {
                str2 = voiceCallSignal.senderDeviceId;
            }
            if ((i & 4) != 0) {
                str3 = voiceCallSignal.action;
            }
            return voiceCallSignal.copy(str, str2, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        public final VoiceCallSignal copy(String callId, String senderDeviceId, String action) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(action, "action");
            return new VoiceCallSignal(callId, senderDeviceId, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceCallSignal)) {
                return false;
            }
            VoiceCallSignal voiceCallSignal = (VoiceCallSignal) other;
            return Intrinsics.areEqual(this.callId, voiceCallSignal.callId) && Intrinsics.areEqual(this.senderDeviceId, voiceCallSignal.senderDeviceId) && Intrinsics.areEqual(this.action, voiceCallSignal.action);
        }

        public int hashCode() {
            return (((this.callId.hashCode() * 31) + this.senderDeviceId.hashCode()) * 31) + this.action.hashCode();
        }

        public String toString() {
            return "VoiceCallSignal(callId=" + this.callId + ", senderDeviceId=" + this.senderDeviceId + ", action=" + this.action + ")";
        }

        public final String getCallId() {
            return this.callId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getAction() {
            return this.action;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VoiceCallSignal(String callId, String senderDeviceId, String action) {
            super(PacketType.VOICE_CALL_SIGNAL, null);
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(action, "action");
            this.callId = callId;
            this.senderDeviceId = senderDeviceId;
            this.action = action;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("callId", this.callId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("action", this.action);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceCallSignal$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceCallSignal;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final VoiceCallSignal fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("callId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("action");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new VoiceCallSignal(string, string2, string3);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceAudioFrame;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "callId", "", "senderDeviceId", "sequence", "", "pcmBase64", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "getCallId", "()Ljava/lang/String;", "getSenderDeviceId", "getSequence", "()I", "getPcmBase64", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class VoiceAudioFrame extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String callId;
        private final String pcmBase64;
        private final String senderDeviceId;
        private final int sequence;

        public static /* synthetic */ VoiceAudioFrame copy$default(VoiceAudioFrame voiceAudioFrame, String str, String str2, int i, String str3, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = voiceAudioFrame.callId;
            }
            if ((i2 & 2) != 0) {
                str2 = voiceAudioFrame.senderDeviceId;
            }
            if ((i2 & 4) != 0) {
                i = voiceAudioFrame.sequence;
            }
            if ((i2 & 8) != 0) {
                str3 = voiceAudioFrame.pcmBase64;
            }
            return voiceAudioFrame.copy(str, str2, i, str3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCallId() {
            return this.callId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSequence() {
            return this.sequence;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPcmBase64() {
            return this.pcmBase64;
        }

        public final VoiceAudioFrame copy(String callId, String senderDeviceId, int sequence, String pcmBase64) {
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(pcmBase64, "pcmBase64");
            return new VoiceAudioFrame(callId, senderDeviceId, sequence, pcmBase64);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VoiceAudioFrame)) {
                return false;
            }
            VoiceAudioFrame voiceAudioFrame = (VoiceAudioFrame) other;
            return Intrinsics.areEqual(this.callId, voiceAudioFrame.callId) && Intrinsics.areEqual(this.senderDeviceId, voiceAudioFrame.senderDeviceId) && this.sequence == voiceAudioFrame.sequence && Intrinsics.areEqual(this.pcmBase64, voiceAudioFrame.pcmBase64);
        }

        public int hashCode() {
            return (((((this.callId.hashCode() * 31) + this.senderDeviceId.hashCode()) * 31) + Integer.hashCode(this.sequence)) * 31) + this.pcmBase64.hashCode();
        }

        public String toString() {
            return "VoiceAudioFrame(callId=" + this.callId + ", senderDeviceId=" + this.senderDeviceId + ", sequence=" + this.sequence + ", pcmBase64=" + this.pcmBase64 + ")";
        }

        public final String getCallId() {
            return this.callId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final int getSequence() {
            return this.sequence;
        }

        public final String getPcmBase64() {
            return this.pcmBase64;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VoiceAudioFrame(String callId, String senderDeviceId, int sequence, String pcmBase64) {
            super(PacketType.VOICE_AUDIO_FRAME, null);
            Intrinsics.checkNotNullParameter(callId, "callId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(pcmBase64, "pcmBase64");
            this.callId = callId;
            this.senderDeviceId = senderDeviceId;
            this.sequence = sequence;
            this.pcmBase64 = pcmBase64;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("callId", this.callId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("sequence", this.sequence);
            $this$toJson_u24lambda_u240.put("pcmBase64", this.pcmBase64);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceAudioFrame$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceAudioFrame;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final VoiceAudioFrame fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("callId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                int iOptInt = json.optInt("sequence", 0);
                String string3 = json.getString("pcmBase64");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new VoiceAudioFrame(string, string2, iOptInt, string3);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0001'B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0016\u001a\u00020\u0017H\u0016J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006("}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileOffer;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "transferId", "", "conversationId", "senderDeviceId", "fileName", "fileSize", "", "mimeType", "sha256", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "getTransferId", "()Ljava/lang/String;", "getConversationId", "getSenderDeviceId", "getFileName", "getFileSize", "()J", "getMimeType", "getSha256", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FileOffer extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String conversationId;
        private final String fileName;
        private final long fileSize;
        private final String mimeType;
        private final String senderDeviceId;
        private final String sha256;
        private final String transferId;

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTransferId() {
            return this.transferId;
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
        public final String getFileName() {
            return this.fileName;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getFileSize() {
            return this.fileSize;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        public final FileOffer copy(String transferId, String conversationId, String senderDeviceId, String fileName, long fileSize, String mimeType, String sha256) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new FileOffer(transferId, conversationId, senderDeviceId, fileName, fileSize, mimeType, sha256);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileOffer)) {
                return false;
            }
            FileOffer fileOffer = (FileOffer) other;
            return Intrinsics.areEqual(this.transferId, fileOffer.transferId) && Intrinsics.areEqual(this.conversationId, fileOffer.conversationId) && Intrinsics.areEqual(this.senderDeviceId, fileOffer.senderDeviceId) && Intrinsics.areEqual(this.fileName, fileOffer.fileName) && this.fileSize == fileOffer.fileSize && Intrinsics.areEqual(this.mimeType, fileOffer.mimeType) && Intrinsics.areEqual(this.sha256, fileOffer.sha256);
        }

        public int hashCode() {
            return (((((((((((this.transferId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + this.fileName.hashCode()) * 31) + Long.hashCode(this.fileSize)) * 31) + this.mimeType.hashCode()) * 31) + this.sha256.hashCode();
        }

        public String toString() {
            return "FileOffer(transferId=" + this.transferId + ", conversationId=" + this.conversationId + ", senderDeviceId=" + this.senderDeviceId + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", mimeType=" + this.mimeType + ", sha256=" + this.sha256 + ")";
        }

        public final String getTransferId() {
            return this.transferId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getFileName() {
            return this.fileName;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getSha256() {
            return this.sha256;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileOffer(String transferId, String conversationId, String senderDeviceId, String fileName, long fileSize, String mimeType, String sha256) {
            super(PacketType.FILE_OFFER, null);
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.transferId = transferId;
            this.conversationId = conversationId;
            this.senderDeviceId = senderDeviceId;
            this.fileName = fileName;
            this.fileSize = fileSize;
            this.mimeType = mimeType;
            this.sha256 = sha256;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("transferId", this.transferId);
            $this$toJson_u24lambda_u240.put("conversationId", this.conversationId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("fileName", this.fileName);
            $this$toJson_u24lambda_u240.put("fileSize", this.fileSize);
            $this$toJson_u24lambda_u240.put("mimeType", this.mimeType);
            $this$toJson_u24lambda_u240.put("sha256", this.sha256);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileOffer$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileOffer;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FileOffer fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("transferId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("conversationId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = json.getString("fileName");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                long j = json.getLong("fileSize");
                String strOptString = json.optString("mimeType", "application/octet-stream");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string5 = json.getString("sha256");
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                return new FileOffer(string, string2, string3, string4, j, strOptString, string5);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileResponse;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "transferId", "", "conversationId", "accepted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTransferId", "()Ljava/lang/String;", "getConversationId", "getAccepted", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FileResponse extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean accepted;
        private final String conversationId;
        private final String transferId;

        public static /* synthetic */ FileResponse copy$default(FileResponse fileResponse, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileResponse.transferId;
            }
            if ((i & 2) != 0) {
                str2 = fileResponse.conversationId;
            }
            if ((i & 4) != 0) {
                z = fileResponse.accepted;
            }
            return fileResponse.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTransferId() {
            return this.transferId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final FileResponse copy(String transferId, String conversationId, boolean accepted) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            return new FileResponse(transferId, conversationId, accepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileResponse)) {
                return false;
            }
            FileResponse fileResponse = (FileResponse) other;
            return Intrinsics.areEqual(this.transferId, fileResponse.transferId) && Intrinsics.areEqual(this.conversationId, fileResponse.conversationId) && this.accepted == fileResponse.accepted;
        }

        public int hashCode() {
            return (((this.transferId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "FileResponse(transferId=" + this.transferId + ", conversationId=" + this.conversationId + ", accepted=" + this.accepted + ")";
        }

        public final String getTransferId() {
            return this.transferId;
        }

        public final String getConversationId() {
            return this.conversationId;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileResponse(String transferId, String conversationId, boolean accepted) {
            super(PacketType.FILE_RESPONSE, null);
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            this.transferId = transferId;
            this.conversationId = conversationId;
            this.accepted = accepted;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("transferId", this.transferId);
            $this$toJson_u24lambda_u240.put("conversationId", this.conversationId);
            $this$toJson_u24lambda_u240.put("accepted", this.accepted);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileResponse$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileResponse;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FileResponse fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("transferId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("conversationId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new FileResponse(string, string2, json.getBoolean("accepted"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0011\u001a\u00020\u0012H\u0016J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "transferId", "", "chunkIndex", "", "isLastChunk", "", "chunkBase64", "<init>", "(Ljava/lang/String;JZLjava/lang/String;)V", "getTransferId", "()Ljava/lang/String;", "getChunkIndex", "()J", "()Z", "getChunkBase64", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FileChunk extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String chunkBase64;
        private final long chunkIndex;
        private final boolean isLastChunk;
        private final String transferId;

        public static /* synthetic */ FileChunk copy$default(FileChunk fileChunk, String str, long j, boolean z, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileChunk.transferId;
            }
            if ((i & 2) != 0) {
                j = fileChunk.chunkIndex;
            }
            long j2 = j;
            if ((i & 4) != 0) {
                z = fileChunk.isLastChunk;
            }
            boolean z2 = z;
            if ((i & 8) != 0) {
                str2 = fileChunk.chunkBase64;
            }
            return fileChunk.copy(str, j2, z2, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTransferId() {
            return this.transferId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getChunkIndex() {
            return this.chunkIndex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getIsLastChunk() {
            return this.isLastChunk;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getChunkBase64() {
            return this.chunkBase64;
        }

        public final FileChunk copy(String transferId, long chunkIndex, boolean isLastChunk, String chunkBase64) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(chunkBase64, "chunkBase64");
            return new FileChunk(transferId, chunkIndex, isLastChunk, chunkBase64);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileChunk)) {
                return false;
            }
            FileChunk fileChunk = (FileChunk) other;
            return Intrinsics.areEqual(this.transferId, fileChunk.transferId) && this.chunkIndex == fileChunk.chunkIndex && this.isLastChunk == fileChunk.isLastChunk && Intrinsics.areEqual(this.chunkBase64, fileChunk.chunkBase64);
        }

        public int hashCode() {
            return (((((this.transferId.hashCode() * 31) + Long.hashCode(this.chunkIndex)) * 31) + Boolean.hashCode(this.isLastChunk)) * 31) + this.chunkBase64.hashCode();
        }

        public String toString() {
            return "FileChunk(transferId=" + this.transferId + ", chunkIndex=" + this.chunkIndex + ", isLastChunk=" + this.isLastChunk + ", chunkBase64=" + this.chunkBase64 + ")";
        }

        public final String getTransferId() {
            return this.transferId;
        }

        public final long getChunkIndex() {
            return this.chunkIndex;
        }

        public final boolean isLastChunk() {
            return this.isLastChunk;
        }

        public final String getChunkBase64() {
            return this.chunkBase64;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileChunk(String transferId, long chunkIndex, boolean isLastChunk, String chunkBase64) {
            super(PacketType.FILE_CHUNK, null);
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(chunkBase64, "chunkBase64");
            this.transferId = transferId;
            this.chunkIndex = chunkIndex;
            this.isLastChunk = isLastChunk;
            this.chunkBase64 = chunkBase64;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("transferId", this.transferId);
            $this$toJson_u24lambda_u240.put("chunkIndex", this.chunkIndex);
            $this$toJson_u24lambda_u240.put("isLastChunk", this.isLastChunk);
            $this$toJson_u24lambda_u240.put("chunkBase64", this.chunkBase64);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FileChunk fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("transferId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                long j = json.getLong("chunkIndex");
                boolean z = json.getBoolean("isLastChunk");
                String string2 = json.getString("chunkBase64");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new FileChunk(string, j, z, string2);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "transferId", "", "sha256", "success", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getTransferId", "()Ljava/lang/String;", "getSha256", "getSuccess", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class FileComplete extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String sha256;
        private final boolean success;
        private final String transferId;

        public static /* synthetic */ FileComplete copy$default(FileComplete fileComplete, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fileComplete.transferId;
            }
            if ((i & 2) != 0) {
                str2 = fileComplete.sha256;
            }
            if ((i & 4) != 0) {
                z = fileComplete.success;
            }
            return fileComplete.copy(str, str2, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTransferId() {
            return this.transferId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSha256() {
            return this.sha256;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        public final FileComplete copy(String transferId, String sha256, boolean success) {
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            return new FileComplete(transferId, sha256, success);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileComplete)) {
                return false;
            }
            FileComplete fileComplete = (FileComplete) other;
            return Intrinsics.areEqual(this.transferId, fileComplete.transferId) && Intrinsics.areEqual(this.sha256, fileComplete.sha256) && this.success == fileComplete.success;
        }

        public int hashCode() {
            return (((this.transferId.hashCode() * 31) + this.sha256.hashCode()) * 31) + Boolean.hashCode(this.success);
        }

        public String toString() {
            return "FileComplete(transferId=" + this.transferId + ", sha256=" + this.sha256 + ", success=" + this.success + ")";
        }

        public final String getTransferId() {
            return this.transferId;
        }

        public final String getSha256() {
            return this.sha256;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileComplete(String transferId, String sha256, boolean success) {
            super(PacketType.FILE_COMPLETE, null);
            Intrinsics.checkNotNullParameter(transferId, "transferId");
            Intrinsics.checkNotNullParameter(sha256, "sha256");
            this.transferId = transferId;
            this.sha256 = sha256;
            this.success = success;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("transferId", this.transferId);
            $this$toJson_u24lambda_u240.put("sha256", this.sha256);
            $this$toJson_u24lambda_u240.put("success", this.success);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final FileComplete fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("transferId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("sha256");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return new FileComplete(string, string2, json.getBoolean("success"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Disconnect;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "reason", "", "<init>", "(Ljava/lang/String;)V", "getReason", "()Ljava/lang/String;", "toJson", "Lorg/json/JSONObject;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Disconnect extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String reason;

        public static /* synthetic */ Disconnect copy$default(Disconnect disconnect, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = disconnect.reason;
            }
            return disconnect.copy(str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getReason() {
            return this.reason;
        }

        public final Disconnect copy(String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new Disconnect(reason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disconnect) && Intrinsics.areEqual(this.reason, ((Disconnect) other).reason);
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "Disconnect(reason=" + this.reason + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Disconnect(String reason) {
            super(PacketType.DISCONNECT, null);
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.reason = reason;
        }

        public final String getReason() {
            return this.reason;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("reason", this.reason);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Disconnect$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$Disconnect;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final Disconnect fromJson(JSONObject json) {
                Intrinsics.checkNotNullParameter(json, "json");
                String strOptString = json.optString("reason", EnvironmentCompat.MEDIA_UNKNOWN);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                return new Disconnect(strOptString);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMemberPayload;", "", "deviceId", "", "displayName", "ipAddress", "port", "", "publicKey", "role", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDeviceId", "()Ljava/lang/String;", "getDisplayName", "getIpAddress", "getPort", "()I", "getPublicKey", "getRole", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GroupMemberPayload {
        public static final int $stable = 0;
        private final String deviceId;
        private final String displayName;
        private final String ipAddress;
        private final int port;
        private final String publicKey;
        private final String role;

        public static /* synthetic */ GroupMemberPayload copy$default(GroupMemberPayload groupMemberPayload, String str, String str2, String str3, int i, String str4, String str5, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = groupMemberPayload.deviceId;
            }
            if ((i2 & 2) != 0) {
                str2 = groupMemberPayload.displayName;
            }
            String str6 = str2;
            if ((i2 & 4) != 0) {
                str3 = groupMemberPayload.ipAddress;
            }
            String str7 = str3;
            if ((i2 & 8) != 0) {
                i = groupMemberPayload.port;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                str4 = groupMemberPayload.publicKey;
            }
            String str8 = str4;
            if ((i2 & 32) != 0) {
                str5 = groupMemberPayload.role;
            }
            return groupMemberPayload.copy(str, str6, str7, i3, str8, str5);
        }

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
        public final String getRole() {
            return this.role;
        }

        public final GroupMemberPayload copy(String deviceId, String displayName, String ipAddress, int port, String publicKey, String role) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            Intrinsics.checkNotNullParameter(role, "role");
            return new GroupMemberPayload(deviceId, displayName, ipAddress, port, publicKey, role);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupMemberPayload)) {
                return false;
            }
            GroupMemberPayload groupMemberPayload = (GroupMemberPayload) other;
            return Intrinsics.areEqual(this.deviceId, groupMemberPayload.deviceId) && Intrinsics.areEqual(this.displayName, groupMemberPayload.displayName) && Intrinsics.areEqual(this.ipAddress, groupMemberPayload.ipAddress) && this.port == groupMemberPayload.port && Intrinsics.areEqual(this.publicKey, groupMemberPayload.publicKey) && Intrinsics.areEqual(this.role, groupMemberPayload.role);
        }

        public int hashCode() {
            return (((((((((this.deviceId.hashCode() * 31) + this.displayName.hashCode()) * 31) + this.ipAddress.hashCode()) * 31) + Integer.hashCode(this.port)) * 31) + this.publicKey.hashCode()) * 31) + this.role.hashCode();
        }

        public String toString() {
            return "GroupMemberPayload(deviceId=" + this.deviceId + ", displayName=" + this.displayName + ", ipAddress=" + this.ipAddress + ", port=" + this.port + ", publicKey=" + this.publicKey + ", role=" + this.role + ")";
        }

        public GroupMemberPayload(String deviceId, String displayName, String ipAddress, int port, String publicKey, String role) {
            Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(ipAddress, "ipAddress");
            Intrinsics.checkNotNullParameter(publicKey, "publicKey");
            Intrinsics.checkNotNullParameter(role, "role");
            this.deviceId = deviceId;
            this.displayName = displayName;
            this.ipAddress = ipAddress;
            this.port = port;
            this.publicKey = publicKey;
            this.role = role;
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

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ContactRequest;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "messageId", "", "senderDeviceId", "displayName", "text", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getMessageId", "()Ljava/lang/String;", "getSenderDeviceId", "getDisplayName", "getText", "getTimestamp", "()J", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ContactRequest extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String displayName;
        private final String messageId;
        private final String senderDeviceId;
        private final String text;
        private final long timestamp;

        public static /* synthetic */ ContactRequest copy$default(ContactRequest contactRequest, String str, String str2, String str3, String str4, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contactRequest.messageId;
            }
            if ((i & 2) != 0) {
                str2 = contactRequest.senderDeviceId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = contactRequest.displayName;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = contactRequest.text;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                j = contactRequest.timestamp;
            }
            return contactRequest.copy(str, str5, str6, str7, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final ContactRequest copy(String messageId, String senderDeviceId, String displayName, String text, long timestamp) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(text, "text");
            return new ContactRequest(messageId, senderDeviceId, displayName, text, timestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactRequest)) {
                return false;
            }
            ContactRequest contactRequest = (ContactRequest) other;
            return Intrinsics.areEqual(this.messageId, contactRequest.messageId) && Intrinsics.areEqual(this.senderDeviceId, contactRequest.senderDeviceId) && Intrinsics.areEqual(this.displayName, contactRequest.displayName) && Intrinsics.areEqual(this.text, contactRequest.text) && this.timestamp == contactRequest.timestamp;
        }

        public int hashCode() {
            return (((((((this.messageId.hashCode() * 31) + this.senderDeviceId.hashCode()) * 31) + this.displayName.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "ContactRequest(messageId=" + this.messageId + ", senderDeviceId=" + this.senderDeviceId + ", displayName=" + this.displayName + ", text=" + this.text + ", timestamp=" + this.timestamp + ")";
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getDisplayName() {
            return this.displayName;
        }

        public final String getText() {
            return this.text;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactRequest(String messageId, String senderDeviceId, String displayName, String text, long timestamp) {
            super(PacketType.CONTACT_REQUEST, null);
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(displayName, "displayName");
            Intrinsics.checkNotNullParameter(text, "text");
            this.messageId = messageId;
            this.senderDeviceId = senderDeviceId;
            this.displayName = displayName;
            this.text = text;
            this.timestamp = timestamp;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("displayName", this.displayName);
            $this$toJson_u24lambda_u240.put("text", this.text);
            $this$toJson_u24lambda_u240.put("timestamp", this.timestamp);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ContactRequest$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactRequest;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ContactRequest fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String strOptString = json.optString("displayName", "Peer");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                String string3 = json.getString("text");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new ContactRequest(string, string2, strOptString, string3, json.getLong("timestamp"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ContactDecision;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "senderDeviceId", "", "accepted", "", "<init>", "(Ljava/lang/String;Z)V", "getSenderDeviceId", "()Ljava/lang/String;", "getAccepted", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class ContactDecision extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean accepted;
        private final String senderDeviceId;

        public static /* synthetic */ ContactDecision copy$default(ContactDecision contactDecision, String str, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = contactDecision.senderDeviceId;
            }
            if ((i & 2) != 0) {
                z = contactDecision.accepted;
            }
            return contactDecision.copy(str, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final ContactDecision copy(String senderDeviceId, boolean accepted) {
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            return new ContactDecision(senderDeviceId, accepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactDecision)) {
                return false;
            }
            ContactDecision contactDecision = (ContactDecision) other;
            return Intrinsics.areEqual(this.senderDeviceId, contactDecision.senderDeviceId) && this.accepted == contactDecision.accepted;
        }

        public int hashCode() {
            return (this.senderDeviceId.hashCode() * 31) + Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "ContactDecision(senderDeviceId=" + this.senderDeviceId + ", accepted=" + this.accepted + ")";
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContactDecision(String senderDeviceId, boolean accepted) {
            super(PacketType.CONTACT_DECISION, null);
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            this.senderDeviceId = senderDeviceId;
            this.accepted = accepted;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("accepted", this.accepted);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$ContactDecision$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactDecision;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final ContactDecision fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return new ContactDecision(string, json.getBoolean("accepted"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0001)BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003JU\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020\u00072\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020'HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006*"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupInvite;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "groupId", "", "groupName", "adminDeviceId", "onlyAdminsCanSend", "", "members", "", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMemberPayload;", "createdByDeviceId", "invitationId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getGroupId", "()Ljava/lang/String;", "getGroupName", "getAdminDeviceId", "getOnlyAdminsCanSend", "()Z", "getMembers", "()Ljava/util/List;", "getCreatedByDeviceId", "getInvitationId", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GroupInvite extends NetworkPacket {
        private final String adminDeviceId;
        private final String createdByDeviceId;
        private final String groupId;
        private final String groupName;
        private final String invitationId;
        private final List<GroupMemberPayload> members;
        private final boolean onlyAdminsCanSend;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GroupInvite copy$default(GroupInvite groupInvite, String str, String str2, String str3, boolean z, List list, String str4, String str5, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupInvite.groupId;
            }
            if ((i & 2) != 0) {
                str2 = groupInvite.groupName;
            }
            String str6 = str2;
            if ((i & 4) != 0) {
                str3 = groupInvite.adminDeviceId;
            }
            String str7 = str3;
            if ((i & 8) != 0) {
                z = groupInvite.onlyAdminsCanSend;
            }
            boolean z2 = z;
            if ((i & 16) != 0) {
                list = groupInvite.members;
            }
            List list2 = list;
            if ((i & 32) != 0) {
                str4 = groupInvite.createdByDeviceId;
            }
            String str8 = str4;
            if ((i & 64) != 0) {
                str5 = groupInvite.invitationId;
            }
            return groupInvite.copy(str, str6, str7, z2, list2, str8, str5);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getGroupName() {
            return this.groupName;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getAdminDeviceId() {
            return this.adminDeviceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getOnlyAdminsCanSend() {
            return this.onlyAdminsCanSend;
        }

        public final List<GroupMemberPayload> component5() {
            return this.members;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getCreatedByDeviceId() {
            return this.createdByDeviceId;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getInvitationId() {
            return this.invitationId;
        }

        public final GroupInvite copy(String groupId, String groupName, String adminDeviceId, boolean onlyAdminsCanSend, List<GroupMemberPayload> members, String createdByDeviceId, String invitationId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(adminDeviceId, "adminDeviceId");
            Intrinsics.checkNotNullParameter(members, "members");
            Intrinsics.checkNotNullParameter(createdByDeviceId, "createdByDeviceId");
            Intrinsics.checkNotNullParameter(invitationId, "invitationId");
            return new GroupInvite(groupId, groupName, adminDeviceId, onlyAdminsCanSend, members, createdByDeviceId, invitationId);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupInvite)) {
                return false;
            }
            GroupInvite groupInvite = (GroupInvite) other;
            return Intrinsics.areEqual(this.groupId, groupInvite.groupId) && Intrinsics.areEqual(this.groupName, groupInvite.groupName) && Intrinsics.areEqual(this.adminDeviceId, groupInvite.adminDeviceId) && this.onlyAdminsCanSend == groupInvite.onlyAdminsCanSend && Intrinsics.areEqual(this.members, groupInvite.members) && Intrinsics.areEqual(this.createdByDeviceId, groupInvite.createdByDeviceId) && Intrinsics.areEqual(this.invitationId, groupInvite.invitationId);
        }

        public int hashCode() {
            return (((((((((((this.groupId.hashCode() * 31) + this.groupName.hashCode()) * 31) + this.adminDeviceId.hashCode()) * 31) + Boolean.hashCode(this.onlyAdminsCanSend)) * 31) + this.members.hashCode()) * 31) + this.createdByDeviceId.hashCode()) * 31) + this.invitationId.hashCode();
        }

        public String toString() {
            return "GroupInvite(groupId=" + this.groupId + ", groupName=" + this.groupName + ", adminDeviceId=" + this.adminDeviceId + ", onlyAdminsCanSend=" + this.onlyAdminsCanSend + ", members=" + this.members + ", createdByDeviceId=" + this.createdByDeviceId + ", invitationId=" + this.invitationId + ")";
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ GroupInvite(String str, String str2, String str3, boolean z, List list, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str6;
            String str7;
            if ((i & 32) == 0) {
                str6 = str4;
            } else {
                str6 = str3;
            }
            if ((i & 64) == 0) {
                str7 = str5;
            } else {
                str7 = "";
            }
            this(str, str2, str3, z, list, str6, str7);
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getGroupName() {
            return this.groupName;
        }

        public final String getAdminDeviceId() {
            return this.adminDeviceId;
        }

        public final boolean getOnlyAdminsCanSend() {
            return this.onlyAdminsCanSend;
        }

        public final List<GroupMemberPayload> getMembers() {
            return this.members;
        }

        public final String getCreatedByDeviceId() {
            return this.createdByDeviceId;
        }

        public final String getInvitationId() {
            return this.invitationId;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupInvite(String groupId, String groupName, String adminDeviceId, boolean onlyAdminsCanSend, List<GroupMemberPayload> members, String createdByDeviceId, String invitationId) {
            super(PacketType.GROUP_INVITE, null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(groupName, "groupName");
            Intrinsics.checkNotNullParameter(adminDeviceId, "adminDeviceId");
            Intrinsics.checkNotNullParameter(members, "members");
            Intrinsics.checkNotNullParameter(createdByDeviceId, "createdByDeviceId");
            Intrinsics.checkNotNullParameter(invitationId, "invitationId");
            this.groupId = groupId;
            this.groupName = groupName;
            this.adminDeviceId = adminDeviceId;
            this.onlyAdminsCanSend = onlyAdminsCanSend;
            this.members = members;
            this.createdByDeviceId = createdByDeviceId;
            this.invitationId = invitationId;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject jSONObject = new JSONObject();
            int i = 0;
            jSONObject.put("type", getType().getCode());
            jSONObject.put("groupId", this.groupId);
            jSONObject.put("groupName", this.groupName);
            jSONObject.put("adminDeviceId", this.adminDeviceId);
            jSONObject.put("createdByDeviceId", this.createdByDeviceId);
            jSONObject.put("invitationId", this.invitationId);
            jSONObject.put("onlyAdminsCanSend", this.onlyAdminsCanSend);
            JSONArray $this$toJson_u24lambda_u243_u24lambda_u242 = new JSONArray();
            Iterable $this$forEach$iv = this.members;
            for (Object element$iv : $this$forEach$iv) {
                GroupMemberPayload member = (GroupMemberPayload) element$iv;
                JSONObject $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240 = new JSONObject();
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("deviceId", member.getDeviceId());
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("displayName", member.getDisplayName());
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("ipAddress", member.getIpAddress());
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("port", member.getPort());
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("publicKey", member.getPublicKey());
                $this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240.put("role", member.getRole());
                $this$toJson_u24lambda_u243_u24lambda_u242.put($this$toJson_u24lambda_u243_u24lambda_u242_u24lambda_u241_u24lambda_u240);
                i = i;
            }
            Unit unit = Unit.INSTANCE;
            jSONObject.put("members", $this$toJson_u24lambda_u243_u24lambda_u242);
            return jSONObject;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupInvite$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupInvite;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final GroupInvite fromJson(JSONObject json) throws JSONException {
                JSONArray membersJson;
                Iterable $this$mapNotNull$iv;
                int $i$f$mapNotNull;
                Iterable $this$mapNotNullTo$iv$iv;
                int $i$f$mapNotNullTo;
                Iterable $this$forEach$iv$iv$iv;
                Intrinsics.checkNotNullParameter(json, "json");
                JSONArray membersJson2 = json.optJSONArray("members");
                if (membersJson2 == null) {
                    membersJson2 = new JSONArray();
                }
                Iterable $this$mapNotNull$iv2 = RangesKt.until(0, membersJson2.length());
                int $i$f$mapNotNull2 = 0;
                Collection destination$iv$iv = new ArrayList();
                Iterable $this$mapNotNullTo$iv$iv2 = $this$mapNotNull$iv2;
                int $i$f$mapNotNullTo2 = 0;
                Iterable $this$forEach$iv$iv$iv2 = $this$mapNotNullTo$iv$iv2;
                Iterator<Integer> it = $this$forEach$iv$iv$iv2.iterator();
                while (it.hasNext()) {
                    int element$iv$iv$iv = ((IntIterator) it).nextInt();
                    JSONObject member = membersJson2.optJSONObject(element$iv$iv$iv);
                    GroupMemberPayload groupMemberPayload = null;
                    if (member == null) {
                        membersJson = membersJson2;
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                        $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                    } else {
                        membersJson = membersJson2;
                        String strOptString = member.optString("deviceId");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        $this$mapNotNull$iv = $this$mapNotNull$iv2;
                        $i$f$mapNotNull = $i$f$mapNotNull2;
                        String strOptString2 = member.optString("displayName", "Peer");
                        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                        String strOptString3 = member.optString("ipAddress");
                        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
                        $this$mapNotNullTo$iv$iv = $this$mapNotNullTo$iv$iv2;
                        $i$f$mapNotNullTo = $i$f$mapNotNullTo2;
                        int iOptInt = member.optInt("port", 8888);
                        String strOptString4 = member.optString("publicKey");
                        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
                        $this$forEach$iv$iv$iv = $this$forEach$iv$iv$iv2;
                        String strOptString5 = member.optString("role", "STUDENT");
                        Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(...)");
                        GroupMemberPayload it2 = new GroupMemberPayload(strOptString, strOptString2, strOptString3, iOptInt, strOptString4, strOptString5);
                        if (!StringsKt.isBlank(it2.getDeviceId())) {
                            groupMemberPayload = it2;
                        }
                    }
                    if (groupMemberPayload != null) {
                        destination$iv$iv.add(groupMemberPayload);
                    }
                    $this$mapNotNull$iv2 = $this$mapNotNull$iv;
                    membersJson2 = membersJson;
                    $i$f$mapNotNull2 = $i$f$mapNotNull;
                    $this$mapNotNullTo$iv$iv2 = $this$mapNotNullTo$iv$iv;
                    $i$f$mapNotNullTo2 = $i$f$mapNotNullTo;
                    $this$forEach$iv$iv$iv2 = $this$forEach$iv$iv$iv;
                }
                List members = (List) destination$iv$iv;
                String string = json.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strOptString6 = json.optString("groupName", "Class group");
                Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
                String string2 = json.getString("adminDeviceId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                boolean zOptBoolean = json.optBoolean("onlyAdminsCanSend", true);
                String strOptString7 = json.optString("createdByDeviceId", json.getString("adminDeviceId"));
                Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
                String strOptString8 = json.optString("invitationId", "");
                Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
                return new GroupInvite(string, strOptString6, string2, zOptBoolean, members, strOptString7, strOptString8);
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0001!B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0012\u001a\u00020\u0013H\u0016J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMessage;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "groupId", "", "messageId", "senderDeviceId", "text", "timestamp", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getGroupId", "()Ljava/lang/String;", "getMessageId", "getSenderDeviceId", "getText", "getTimestamp", "()J", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GroupMessage extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final String groupId;
        private final String messageId;
        private final String senderDeviceId;
        private final String text;
        private final long timestamp;

        public static /* synthetic */ GroupMessage copy$default(GroupMessage groupMessage, String str, String str2, String str3, String str4, long j, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupMessage.groupId;
            }
            if ((i & 2) != 0) {
                str2 = groupMessage.messageId;
            }
            String str5 = str2;
            if ((i & 4) != 0) {
                str3 = groupMessage.senderDeviceId;
            }
            String str6 = str3;
            if ((i & 8) != 0) {
                str4 = groupMessage.text;
            }
            String str7 = str4;
            if ((i & 16) != 0) {
                j = groupMessage.timestamp;
            }
            return groupMessage.copy(str, str5, str6, str7, j);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final long getTimestamp() {
            return this.timestamp;
        }

        public final GroupMessage copy(String groupId, String messageId, String senderDeviceId, String text, long timestamp) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(text, "text");
            return new GroupMessage(groupId, messageId, senderDeviceId, text, timestamp);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupMessage)) {
                return false;
            }
            GroupMessage groupMessage = (GroupMessage) other;
            return Intrinsics.areEqual(this.groupId, groupMessage.groupId) && Intrinsics.areEqual(this.messageId, groupMessage.messageId) && Intrinsics.areEqual(this.senderDeviceId, groupMessage.senderDeviceId) && Intrinsics.areEqual(this.text, groupMessage.text) && this.timestamp == groupMessage.timestamp;
        }

        public int hashCode() {
            return (((((((this.groupId.hashCode() * 31) + this.messageId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + this.text.hashCode()) * 31) + Long.hashCode(this.timestamp);
        }

        public String toString() {
            return "GroupMessage(groupId=" + this.groupId + ", messageId=" + this.messageId + ", senderDeviceId=" + this.senderDeviceId + ", text=" + this.text + ", timestamp=" + this.timestamp + ")";
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final String getText() {
            return this.text;
        }

        public final long getTimestamp() {
            return this.timestamp;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupMessage(String groupId, String messageId, String senderDeviceId, String text, long timestamp) {
            super(PacketType.GROUP_MESSAGE, null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.groupId = groupId;
            this.messageId = messageId;
            this.senderDeviceId = senderDeviceId;
            this.text = text;
            this.timestamp = timestamp;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("groupId", this.groupId);
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("text", this.text);
            $this$toJson_u24lambda_u240.put("timestamp", this.timestamp);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMessage$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMessage;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final GroupMessage fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = json.getString("text");
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                return new GroupMessage(string, string2, string3, string4, json.getLong("timestamp"));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0010\u001a\u00020\u0011H\u0016J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupAck;", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "groupId", "", "messageId", "senderDeviceId", "accepted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getGroupId", "()Ljava/lang/String;", "getMessageId", "getSenderDeviceId", "getAccepted", "()Z", "toJson", "Lorg/json/JSONObject;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class GroupAck extends NetworkPacket {
        public static final int $stable = 0;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final boolean accepted;
        private final String groupId;
        private final String messageId;
        private final String senderDeviceId;

        public static /* synthetic */ GroupAck copy$default(GroupAck groupAck, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = groupAck.groupId;
            }
            if ((i & 2) != 0) {
                str2 = groupAck.messageId;
            }
            if ((i & 4) != 0) {
                str3 = groupAck.senderDeviceId;
            }
            if ((i & 8) != 0) {
                z = groupAck.accepted;
            }
            return groupAck.copy(str, str2, str3, z);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getAccepted() {
            return this.accepted;
        }

        public final GroupAck copy(String groupId, String messageId, String senderDeviceId, boolean accepted) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            return new GroupAck(groupId, messageId, senderDeviceId, accepted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GroupAck)) {
                return false;
            }
            GroupAck groupAck = (GroupAck) other;
            return Intrinsics.areEqual(this.groupId, groupAck.groupId) && Intrinsics.areEqual(this.messageId, groupAck.messageId) && Intrinsics.areEqual(this.senderDeviceId, groupAck.senderDeviceId) && this.accepted == groupAck.accepted;
        }

        public int hashCode() {
            return (((((this.groupId.hashCode() * 31) + this.messageId.hashCode()) * 31) + this.senderDeviceId.hashCode()) * 31) + Boolean.hashCode(this.accepted);
        }

        public String toString() {
            return "GroupAck(groupId=" + this.groupId + ", messageId=" + this.messageId + ", senderDeviceId=" + this.senderDeviceId + ", accepted=" + this.accepted + ")";
        }

        public /* synthetic */ GroupAck(String str, String str2, String str3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, (i & 8) != 0 ? true : z);
        }

        public final String getGroupId() {
            return this.groupId;
        }

        public final String getMessageId() {
            return this.messageId;
        }

        public final String getSenderDeviceId() {
            return this.senderDeviceId;
        }

        public final boolean getAccepted() {
            return this.accepted;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GroupAck(String groupId, String messageId, String senderDeviceId, boolean accepted) {
            super(PacketType.GROUP_ACK, null);
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(senderDeviceId, "senderDeviceId");
            this.groupId = groupId;
            this.messageId = messageId;
            this.senderDeviceId = senderDeviceId;
            this.accepted = accepted;
        }

        @Override // com.saketh.lanchat.data.network.NetworkPacket
        public JSONObject toJson() throws JSONException {
            JSONObject $this$toJson_u24lambda_u240 = new JSONObject();
            $this$toJson_u24lambda_u240.put("type", getType().getCode());
            $this$toJson_u24lambda_u240.put("groupId", this.groupId);
            $this$toJson_u24lambda_u240.put("messageId", this.messageId);
            $this$toJson_u24lambda_u240.put("senderDeviceId", this.senderDeviceId);
            $this$toJson_u24lambda_u240.put("accepted", this.accepted);
            return $this$toJson_u24lambda_u240;
        }

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$GroupAck$Companion;", "", "<init>", "()V", "fromJson", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupAck;", "json", "Lorg/json/JSONObject;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final GroupAck fromJson(JSONObject json) throws JSONException {
                Intrinsics.checkNotNullParameter(json, "json");
                String string = json.getString("groupId");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = json.getString("messageId");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = json.getString("senderDeviceId");
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return new GroupAck(string, string2, string3, json.optBoolean("accepted", true));
            }
        }
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/saketh/lanchat/data/network/NetworkPacket$Companion;", "", "<init>", "()V", "MAX_FILE_SIZE_BYTES", "", "parse", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "jsonString", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: compiled from: NetworkPacket.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PacketType.values().length];
                try {
                    iArr[PacketType.HANDSHAKE.ordinal()] = 1;
                } catch (NoSuchFieldError e) {
                }
                try {
                    iArr[PacketType.HANDSHAKE_ACK.ordinal()] = 2;
                } catch (NoSuchFieldError e2) {
                }
                try {
                    iArr[PacketType.PING.ordinal()] = 3;
                } catch (NoSuchFieldError e3) {
                }
                try {
                    iArr[PacketType.PONG.ordinal()] = 4;
                } catch (NoSuchFieldError e4) {
                }
                try {
                    iArr[PacketType.CHAT_MESSAGE.ordinal()] = 5;
                } catch (NoSuchFieldError e5) {
                }
                try {
                    iArr[PacketType.MESSAGE_ACK.ordinal()] = 6;
                } catch (NoSuchFieldError e6) {
                }
                try {
                    iArr[PacketType.FILE_OFFER.ordinal()] = 7;
                } catch (NoSuchFieldError e7) {
                }
                try {
                    iArr[PacketType.FILE_RESPONSE.ordinal()] = 8;
                } catch (NoSuchFieldError e8) {
                }
                try {
                    iArr[PacketType.FILE_CHUNK.ordinal()] = 9;
                } catch (NoSuchFieldError e9) {
                }
                try {
                    iArr[PacketType.FILE_COMPLETE.ordinal()] = 10;
                } catch (NoSuchFieldError e10) {
                }
                try {
                    iArr[PacketType.DISCONNECT.ordinal()] = 11;
                } catch (NoSuchFieldError e11) {
                }
                try {
                    iArr[PacketType.GROUP_INVITE.ordinal()] = 12;
                } catch (NoSuchFieldError e12) {
                }
                try {
                    iArr[PacketType.GROUP_MESSAGE.ordinal()] = 13;
                } catch (NoSuchFieldError e13) {
                }
                try {
                    iArr[PacketType.GROUP_ACK.ordinal()] = 14;
                } catch (NoSuchFieldError e14) {
                }
                try {
                    iArr[PacketType.CONTACT_REQUEST.ordinal()] = 15;
                } catch (NoSuchFieldError e15) {
                }
                try {
                    iArr[PacketType.CONTACT_DECISION.ordinal()] = 16;
                } catch (NoSuchFieldError e16) {
                }
                try {
                    iArr[PacketType.DELETE_MESSAGE.ordinal()] = 17;
                } catch (NoSuchFieldError e17) {
                }
                try {
                    iArr[PacketType.MESSAGE_DELETE_ACK.ordinal()] = 18;
                } catch (NoSuchFieldError e18) {
                }
                try {
                    iArr[PacketType.VOICE_CALL_SIGNAL.ordinal()] = 19;
                } catch (NoSuchFieldError e19) {
                }
                try {
                    iArr[PacketType.VOICE_AUDIO_FRAME.ordinal()] = 20;
                } catch (NoSuchFieldError e20) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NetworkPacket parse(String jsonString) {
            Handshake handshakeFromJson;
            Intrinsics.checkNotNullParameter(jsonString, "jsonString");
            try {
                JSONObject json = new JSONObject(jsonString);
                int typeCode = json.getInt("type");
                switch (WhenMappings.$EnumSwitchMapping$0[PacketType.INSTANCE.fromCode(typeCode).ordinal()]) {
                    case 1:
                        handshakeFromJson = Handshake.INSTANCE.fromJson(json);
                        break;
                    case 2:
                        handshakeFromJson = HandshakeAck.INSTANCE.fromJson(json);
                        break;
                    case 3:
                        handshakeFromJson = Ping.INSTANCE;
                        break;
                    case 4:
                        handshakeFromJson = Pong.INSTANCE;
                        break;
                    case 5:
                        handshakeFromJson = ChatMessage.INSTANCE.fromJson(json);
                        break;
                    case 6:
                        handshakeFromJson = MessageAck.INSTANCE.fromJson(json);
                        break;
                    case 7:
                        handshakeFromJson = FileOffer.INSTANCE.fromJson(json);
                        break;
                    case 8:
                        handshakeFromJson = FileResponse.INSTANCE.fromJson(json);
                        break;
                    case 9:
                        handshakeFromJson = FileChunk.INSTANCE.fromJson(json);
                        break;
                    case 10:
                        handshakeFromJson = FileComplete.INSTANCE.fromJson(json);
                        break;
                    case 11:
                        handshakeFromJson = Disconnect.INSTANCE.fromJson(json);
                        break;
                    case 12:
                        handshakeFromJson = GroupInvite.INSTANCE.fromJson(json);
                        break;
                    case 13:
                        handshakeFromJson = GroupMessage.INSTANCE.fromJson(json);
                        break;
                    case 14:
                        handshakeFromJson = GroupAck.INSTANCE.fromJson(json);
                        break;
                    case 15:
                        handshakeFromJson = ContactRequest.INSTANCE.fromJson(json);
                        break;
                    case 16:
                        handshakeFromJson = ContactDecision.INSTANCE.fromJson(json);
                        break;
                    case 17:
                        handshakeFromJson = DeleteMessage.INSTANCE.fromJson(json);
                        break;
                    case 18:
                        handshakeFromJson = MessageDeleteAck.INSTANCE.fromJson(json);
                        break;
                    case 19:
                        handshakeFromJson = VoiceCallSignal.INSTANCE.fromJson(json);
                        break;
                    case 20:
                        handshakeFromJson = VoiceAudioFrame.INSTANCE.fromJson(json);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                return handshakeFromJson;
            } catch (Exception e) {
                return null;
            }
        }
    }
}
