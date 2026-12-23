# Phase C - Database Recovery and Mapping

## Recovered database

- **Database file name:** `lanchat_database.db`
- **Room schema version:** 6
- **Database class:** `com.saketh.lanchat.data.local.LanChatDatabase`
- **Generated schema authority:** `LanChatDatabase_Impl` (Room-generated)
- **DAOs:** `ConversationDao`, `MessageDao`, `FileTransferDao`, `GroupDao`,
  `CallLogDao`
- **Tables:** seven; no SQL foreign keys are declared in the generated v6 schema.

The DAO source provides reactive `Flow` reads and suspend writes. The `_Impl`
files are generated adapters, not handwritten persistence logic. The schema
below is grounded in entity metadata, migration SQL, DAO interfaces, and the
generated implementation.

## Version 6 tables

| Table | Primary key | Principal columns / purpose | Indexes and relationships |
| --- | --- | --- | --- |
| `conversations` | `peerDeviceId` | Peer name/IP/port/public key, verified and online flags, last-message preview/time, unread count, contact status, `autoAcceptFiles`. | No foreign keys. Peer-to-messages/transfer relationship is application-level. |
| `messages` | `id` | `conversationId`, `senderDeviceId`, `isOutgoing`, `text`, `timestamp`, status/type, optional `fileTransferId`, deletion/hide/pending flags and optional deletion request ID. | Index on `(conversationId, timestamp)`; no declared FK to conversations or transfers. |
| `file_transfers` | `transferId` | Conversation, file name/size/MIME/hash, optional local URI, outgoing flag, transferred bytes, status, optional error. | Index on `conversationId`; no declared FK. |
| `chat_groups` | `groupId` | Name, creator, admin/send-policy flags, last-message preview/time, unread count, invitation pending/by/ID/declined fields. | No declared foreign keys. |
| `group_members` | `(groupId, deviceId)` | Group/device IDs, member display name/IP/port/public key and role. | Index on `groupId`; no declared FK to group or conversations. |
| `group_message_deliveries` | `(messageId, recipientDeviceId)` | Group ID, recipient, delivery status, last attempt. | Index on `(groupId, status)`; message/group/member relations are application-level. |
| `call_logs` | `callId` | Peer ID/name, direction, started/answered/ended times, duration, status, bytes sent/received. | Indexes on `startedAt` and `peerDeviceId`; no declared FK. |

Boolean values are stored as SQLite integers; timestamps, ports, counters and
durations are integer values; identifiers, enums/statuses and text values are
stored as text. Nullable values are indicated above where the entity/schema
allows them. Exact null/default behavior should be preserved by matching the
generated Room schema, not by hand-transcribing this summary.

## DAO responsibilities recovered

| DAO | Read/query behavior | Write/update behavior |
| --- | --- | --- |
| `ConversationDao` | All conversations, contact requests, peer-specific Flow and synchronous peer lookup. | Upsert, online/verified update, reset unread, delete one, clear. |
| `MessageDao` | Conversation message Flow, latest visible message, message lookup, unconfirmed outgoing, pending deletions, unacknowledged incoming, search, total count. | Insert/idempotent insert, delivery status changes, deletion state, hide/delete per conversation or peer, fail unconfirmed outgoing. |
| `FileTransferDao` | Transfer Flow/by ID, transfers by conversation, total count. | Upsert, progress, status/local URI/error, clear. |
| `GroupDao` | Groups, one group, members, queued deliveries, delivery counts. | Group/member upserts/deletes, unread reset, delivery insert/update, queue deletion deliveries, clear previews. |
| `CallLogDao` | Call history Flow. | Upsert, delete by call ID, mark interrupted calls ended. |

These interfaces do not declare Room foreign-key relationships. Referential
integrity, cascade behavior, and stale child cleanup therefore appear to be
implemented by repository/DAO operations rather than enforced by SQLite.

## Migration chain

| Migration | Recovered operation |
| --- | --- |
| 1 → 2 | Creates `chat_groups`, `group_members`, `group_message_deliveries`; adds member-group and group/status delivery indexes. |
| 2 → 3 | Adds conversation `contactStatus` (default `ACCEPTED`), and group invitation pending/by/ID/declined fields. |
| 3 → 4 | Adds message `deletedForEveryone`, `hiddenForMe`, `deletePending`, and `deletionRequestId`. |
| 4 → 5 | Adds conversation `autoAcceptFiles` (default false). |
| 5 → 6 | Creates `call_logs` and indexes on `startedAt` and `peerDeviceId`. |

The builder registers the explicit 1→2 through 5→6 migrations. No destructive
fallback is visible in the builder. The generated v6 schema is the target for
the new database; actual migration tests should cover each supported source
version.

## Current Kotlin project mapping

The buildable project is under `android-project/`, using Room 2.6.1, KSP,
Kotlin and Compose. The project currently has Room schema version 8 with seven
entities and five DAO interfaces. The old APK's recovered database remains
schema version 6; these are separate applications and databases.

| Recovered responsibility | Current project location |
| --- | --- |
| Room database, entities, DAOs and migrations | `android-project/app/src/main/java/com/saketh/lanchat/database/` |
| Repository orchestration and persistence | `android-project/app/src/main/java/com/saketh/lanchat/data/repository/` |
| NSD discovery and TCP peer sessions | `android-project/app/src/main/java/com/saketh/lanchat/network/` |
| Packet framing, handshake, message, contact, group and file codecs | `android-project/app/src/main/java/com/saketh/lanchat/network/protocol/` |
| Identity and legacy cryptography | `android-project/app/src/main/java/com/saketh/lanchat/security/` |
| Direct messaging, group messaging and file transfer | `android-project/app/src/main/java/com/saketh/lanchat/messaging/` |
| Screens, ViewModels, theme and navigation | `android-project/app/src/main/java/com/saketh/lanchat/ui/` and `viewmodel/` |

The project exports Room schemas and has migration tests. Its JVM tests do not
establish real-device Wi-Fi, group delivery, or file-transfer compatibility.

## Compatibility, data, and test cautions

- The Kotlin project's app ID is `com.saketh.lanchat.rebuilt`; the original is
  `com.saketh.lanchat.debug`. Android gives them separate sandboxes and
  databases. Matching the database filename/schema does not make one app read
  the other app's private database. A data migration requires an
  explicit user-authorized export/import path.
- The original APK's database schema is version 6. The Kotlin project's schema
  is version 8 and has additional fields. Do not treat its local database as a
  drop-in replacement for the original app database.
- Keep table names, column names, nullability, defaults, primary keys, and
  indices exact only if reproducing the original schema is desired. New fields
  require new migrations; do not edit the original APK or its recovered files.
- Room schema export and migration tests are present. Two JVM migration tests
  pass; physical database transfer between the separate apps is not provided.
- Add transaction boundaries for operations that must atomically update a
  message, conversation preview/unread count, and transfer/group-delivery state.
  The original transaction boundaries are not fully clear from the damaged
  repository state machines; this is a new implementation decision to document.
- Do not store private keys, derived session keys, or message plaintext in
  diagnostics. Key persistence is separate from this Room schema.
