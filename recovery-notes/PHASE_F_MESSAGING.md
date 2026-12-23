# Phase F - One-to-One Text Messaging

## Scope

Phase F adds one-to-one text messaging to the rebuilt application. It reuses the Phase E TCP sessions, frame format, handshake, P-256 ECDH-derived session key, AES-GCM encryption, and Liquid Glass components. It does not implement contacts, group messages, file transfer, or voice calls.

The implementation is based on the recovered `NetworkPacket` and `ConnectionManager` code, not an assumed new protocol. The legacy connection remains encrypted but does not authenticate peer identity.

## Recovered wire contract

Application packets are UTF-8 JSON inside the existing encrypted frame. The outer framing and encryption are unchanged.

| Type | Packet | Fields |
| --- | --- | --- |
| 5 | `CHAT_MESSAGE` | `type`, `messageId`, `conversationId`, `senderDeviceId`, `text`, `timestamp` |
| 6 | `MESSAGE_ACK` | `type`, `messageId`, `conversationId`, `status` |

The recovered sender constructs both `conversationId` and `senderDeviceId` from its local device ID. On receive, LANCHAT uses the connected peer ID as the local conversation ID and sender ID. The rebuilt sender follows that behavior and rejects a type-5 packet whose claimed sender or conversation does not match the connected peer.

The recovered receiver sends `MessageAck(messageId, peerDeviceId, "DELIVERED")`. Consequently, the acknowledgement conversation ID is the original sender's device ID (the peer ID on the receiving device). The rebuilt implementation preserves this easily-misread field mapping and accepts the acknowledgement at the sender only when it refers to the sender's local device ID.

Implementation references:

- Packet fields and JSON conversion: [`NetworkPacket.java`](./decompiled/sources/com/saketh/lanchat/data/network/NetworkPacket.java)
- Incoming packet handling and acknowledgement construction: [`ConnectionManager.java`](./decompiled/sources/com/saketh/lanchat/data/network/ConnectionManager.java)
- Rebuilt codec: [`MessagePacketCodec.kt`](../source/app/src/main/java/com/saketh/lanchat/network/protocol/MessagePacketCodec.kt)
- Rebuilt encrypted TCP dispatch: [`PeerConnectionManager.kt`](../source/app/src/main/java/com/saketh/lanchat/network/PeerConnectionManager.kt)

## Message lifecycle

```mermaid
sequenceDiagram
    participant UI as Chat UI
    participant A as Sender Room / coordinator
    participant TCP as Encrypted TCP session
    participant B as Receiver coordinator / Room

    UI->>A: Send user-entered text
    A->>A: Insert UUID message as QUEUED
    alt Peer connected
        A->>A: Mark SENDING
        A->>TCP: Type 5 JSON with stable message ID
        TCP->>B: Existing frame and AES-GCM transport
        B->>B: Validate peer fields and persist once
        B->>TCP: Type 6 DELIVERED acknowledgement
        TCP->>A: Encrypted acknowledgement
        A->>A: Mark matching peer message DELIVERED
    else Peer offline
        A->>A: Keep message QUEUED
        Note over A,B: On a later connection, queued or unacknowledged messages are retried with the same IDs.
    end
```

The receiver sends its acknowledgement only after the Room transaction succeeds. Repeated packets with the same ID and identical peer, body, and timestamp do not create another row or increment unread count; they are acknowledged again. A reused ID with conflicting content is rejected and is not acknowledged.

## Persistence and status semantics

The new database is `lanchat_database.db`, Room schema version 2:

- `conversations` retains the recovered peer/conversation fields.
- `messages` retains the recovered message columns and primary key on `id`, with the recovered conversation and timestamp indices.
- The `1 -> 2` migration adds `messages` without rebuilding or deleting `conversations`.
- Conversation and message updates for a received message are transactional.
- Outgoing messages use UUID IDs and persist before transport is attempted.
- Messages are ordered by timestamp, with ID as a deterministic tie-breaker.

This is the rebuilt application's database, not an import or migration of the original APK's Room v6 data. The rebuilt app has a different application ID and therefore a separate Android data sandbox. Version 1 is the rebuilt schema's conversation-only baseline; a fresh install creates the complete version 2 schema directly.

| Stored status | Meaning in the rebuilt app |
| --- | --- |
| `QUEUED` | Persisted locally; no successful socket write is recorded yet. |
| `SENDING` | A connected session is currently attempting to write the packet. |
| `SENT` | The encrypted frame write completed; this is not proof of peer persistence. |
| `DELIVERED` | A matching type-6 `DELIVERED` acknowledgement was received, which the peer sends after persistence. |
| `FAILED` | The transport write failed. A retry retains the existing message ID. |

When a connection becomes available, queued, failed, and sent-but-unacknowledged messages are retried in timestamp order. Per-peer serialization prevents overlapping attempts, including manual retries which now acquire the per-peer delivery lock before updating status and skip messages that are already `DELIVERED` or actively `SENDING`. Interrupted `SENDING` records are returned to `QUEUED` during application initialization. Retries use the stored ID so duplicate receive handling remains effective. Incoming transport events pass through a bounded channel (capacity 64, suspending on overflow) so message bursts apply TCP backpressure rather than growing memory without bound.

## UI integration

- Added a `Message` action to each real nearby-device card.
- Added a navigation destination and a conversation screen using the existing Liquid Glass top bar, status indicator, text field, button, and message bubble.
- The conversation observes Room flows; it does not use sample messages or synthetic delivery state.
- The connect action reports the real Phase E connection state. Offline sends are persisted and queued.
- The UI labels `SENT` as awaiting a receipt and does not describe encrypted peers as authenticated.
- The composer is disabled if the peer cannot be resolved to a discovered or persisted conversation.

## Security and compatibility

- No handshake, framing, cipher, key derivation, or key-storage implementation was replaced.
- The existing AES-GCM session protects packet integrity in transit, but the recovered ECDH exchange does not cryptographically authenticate the advertised device identity. A malicious LAN peer could still impersonate a device; this phase does not claim otherwise.
- Private keys and message contents are not written to logs.
- Wire field names, packet codes, and acknowledgement status match the recovered implementation. Interoperability with the original APK still requires physical-device validation.
- Packet sizes are bounded below the existing 1 MiB frame ceiling to leave room for encryption overhead.

## Not implemented

- Contact request/accept/block policy, group messaging, attachments, transfer history, call history, and voice signaling remain outside this phase.
- There is no conversation-list destination yet; conversations are opened from the nearby-device screen.
- No original APK database is imported.
- Physical Android-device interoperability and Wi-Fi behavior have not been tested.

## Phase F source changes

- `source/gradle/libs.versions.toml`
- `source/app/build.gradle.kts`
- `source/app/schemas/com.saketh.lanchat.database.LanChatDatabase/2.json`
- `source/app/src/main/java/com/saketh/lanchat/LanChatApplication.kt`
- `source/app/src/main/java/com/saketh/lanchat/MainActivity.kt`
- `source/app/src/main/java/com/saketh/lanchat/data/repository/MessageRepository.kt`
- `source/app/src/main/java/com/saketh/lanchat/database/LanChatDatabase.kt`
- `source/app/src/main/java/com/saketh/lanchat/database/dao/ConversationDao.kt`
- `source/app/src/main/java/com/saketh/lanchat/database/dao/MessageDao.kt`
- `source/app/src/main/java/com/saketh/lanchat/database/entities/ConversationEntity.kt`
- `source/app/src/main/java/com/saketh/lanchat/database/entities/MessageEntity.kt`
- `source/app/src/main/java/com/saketh/lanchat/messaging/DirectMessagingCoordinator.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/LanChatNetworkRuntime.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/PeerConnectionManager.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/protocol/MessagePacketCodec.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/navigation/LanChatNavHost.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/screens/ChatScreen.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/screens/NearbyDevicesScreen.kt`
- `source/app/src/main/java/com/saketh/lanchat/viewmodel/ChatViewModel.kt`
- `source/app/src/test/java/com/saketh/lanchat/data/repository/MessageRepositoryTest.kt`
- `source/app/src/test/java/com/saketh/lanchat/database/LanChatDatabaseMigrationTest.kt`
- `source/app/src/test/java/com/saketh/lanchat/messaging/DirectMessagingCoordinatorTest.kt`
- `source/app/src/test/java/com/saketh/lanchat/network/protocol/MessagePacketCodecTest.kt`
