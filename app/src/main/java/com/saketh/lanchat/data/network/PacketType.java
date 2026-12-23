package com.saketh.lanchat.data.network;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NetworkPacket.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\u0081\u0002\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d"}, d2 = {"Lcom/saketh/lanchat/data/network/PacketType;", "", "code", "", "<init>", "(Ljava/lang/String;II)V", "getCode", "()I", "HANDSHAKE", "HANDSHAKE_ACK", "PING", "PONG", "CHAT_MESSAGE", "MESSAGE_ACK", "FILE_OFFER", "FILE_RESPONSE", "FILE_CHUNK", "FILE_COMPLETE", "DISCONNECT", "GROUP_INVITE", "GROUP_MESSAGE", "GROUP_ACK", "CONTACT_REQUEST", "CONTACT_DECISION", "DELETE_MESSAGE", "MESSAGE_DELETE_ACK", "VOICE_CALL_SIGNAL", "VOICE_AUDIO_FRAME", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum PacketType {
    HANDSHAKE(1),
    HANDSHAKE_ACK(2),
    PING(3),
    PONG(4),
    CHAT_MESSAGE(5),
    MESSAGE_ACK(6),
    FILE_OFFER(7),
    FILE_RESPONSE(8),
    FILE_CHUNK(9),
    FILE_COMPLETE(10),
    DISCONNECT(11),
    GROUP_INVITE(12),
    GROUP_MESSAGE(13),
    GROUP_ACK(14),
    CONTACT_REQUEST(15),
    CONTACT_DECISION(16),
    DELETE_MESSAGE(17),
    MESSAGE_DELETE_ACK(18),
    VOICE_CALL_SIGNAL(19),
    VOICE_AUDIO_FRAME(20);

    private final int code;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    PacketType(int code) {
        this.code = code;
    }

    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: compiled from: NetworkPacket.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/data/network/PacketType$Companion;", "", "<init>", "()V", "fromCode", "Lcom/saketh/lanchat/data/network/PacketType;", "code", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0020  */
        /* JADX WARN: Code duplicated, block: B:17:? A[RETURN, SYNTHETIC] */
        public final PacketType fromCode(int code) {
            for (PacketType packetType : PacketType.values()) {
                if (packetType.getCode() == code) {
                    if (packetType == null) {
                        return PacketType.PING;
                    }
                    return packetType;
                }
            }
            packetType = null;
            if (packetType == null) {
                return PacketType.PING;
            }
            return packetType;
        }
    }

    public static EnumEntries<PacketType> getEntries() {
        return $ENTRIES;
    }
}
