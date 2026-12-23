# Phase C - Recovered Source Audit

## Scope and method

The audit covered all 130 Java-style files under
`decompiled/sources/com/saketh/lanchat/`. They are decompiled Kotlin, not original
Kotlin source. Evidence was cross-checked against APK metadata, manifest output,
the generated Room implementation, Kotlin metadata, packet serializers, and
related call sites. The JADX run reported 261 decompilation errors; synthetic
Compose closures, coroutine state machines, and Room-generated implementations
are not treated as independently authored components.

Confidence labels:

- **High**: corroborated by metadata, constants, schema, or several independent
  call sites.
- **Medium**: coherent implementation is visible, but some control flow or a
  caller is incomplete.
- **Low**: a decompilation error, suspicious condition, or missing implementation
  prevents a safe conclusion.

“Reuse” describes the value of the recovered evidence, not permission to copy
the decompiled Java verbatim. Rebuild in Kotlin and validate behavior.

## Application and orchestration

| Recovered class (package suffix) | Responsibility and important methods | Dependencies / related classes | Confidence | Reuse assessment |
| --- | --- | --- | --- | --- |
| `MainActivity` (`com.saketh.lanchat`) | Android entry; starts `LanChatService`, obtains the repository, collects theme/onboarding state, hosts the Compose UI. | `LanChatApp`, `LanChatService`, `NavigationKt`, Compose. | High | Reconstruct in Kotlin; lifecycle and startup behavior are clear. |
| `LanChatApp` (`com.saketh.lanchat`) | Application-scoped lazy construction of database, crypto, preferences, connection, discovery, transfer manager, repository, and coroutine scope. `onCreate` itself adds no feature behavior. | All app-wide services/managers. | High | Rebuild the ownership graph; do not copy generated lambdas. |
| `LanChatService` (`service`) | Foreground service; creates notification channel, starts repository initialization, remains sticky, cancels service scope on destroy. | `LanChatApp`, `LanChatRepository`, `MainActivity`, Android service/notification APIs. | High | Reconstruct with current Android foreground-service rules and permission checks. |
| `LanChatRepository` (`data.repository`) | Central orchestration and Flow/StateFlow facade for persistence, peers, messages, contacts, groups, transfers, diagnostics, and calls. Methods include `initialize`, `sendMessage`, `createGroup`, `sendGroupMessage`, contact operations, and voice-call operations. Constructor launches multiple collectors. | All DAOs, `ConnectionManager`, `NsdDiscoveryManager`, `FileTransferManager`, `CryptoManager`, preferences, alerts, voice engine. | Medium | Reconstruct by tracing each workflow; large suspend state machines contain numerous JADX errors. |
| `LanChatAlerts` (`notifications`) | Incoming-call notifications and notification lifecycle. | Android notification APIs; repository and service call sites. | Medium | Rebuild after call notification/permission behavior is specified. |
| `NetworkUtils` (`utils`) | Local network address lookup used when constructing local peer/group information. | Android/network interfaces. | Medium | Small utility can be reimplemented after IPv4/IPv6 behavior is validated. |

## Navigation, UI, and ViewModels

| Recovered class (package suffix) | Responsibility and notable behavior | Dependencies / related classes | Confidence | Reuse assessment |
| --- | --- | --- | --- | --- |
| `Screen` (`navigation`) | Typed route set: onboarding, home, call history, nearby, groups, contact requests, group chat, chat, settings, about. Dynamic chat/group routes URI-encode values. | Navigation Compose, `Peer`. | High | Route inventory is reusable; rebuild typed routes and avoid passing key material in route strings. |
| `NavigationKt` (`navigation`) | NavHost maps the route set to screens and creates ViewModels using `ViewModelFactory`; 250 ms fade transitions. | All screens, repository, ViewModels, Navigation Compose. | High | Rebuild using typed/safe navigation arguments. |
| `OnboardingScreenKt` (`ui.screens`) | Onboarding/profile UI. | Repository/settings ViewModel, Compose Material 3. | Medium | Reconstruct; visual behavior should be checked against resources/runtime. |
| `HomeScreenKt` (`ui.screens`) | Conversation/home screen. | `HomeViewModel`, navigation, Compose components. | Medium | Reconstruct from visible source and domain state; no direct copy. |
| `NearbyDevicesScreenKt` (`ui.screens`) | Discovered/manual peer UI and connection navigation. | `NearbyDevicesViewModel`, `Peer`, `NsdDiscoveryManager`. | Medium | Reconstruct with real discovery state only. |
| `ChatScreenKt` (`ui.screens`) | One-to-one conversation, message and transfer presentation, peer fingerprint/verification and call actions. | `ChatViewModel`, repository, Compose, SAF. | Medium | Substantial composable/coroutine output is synthetic; rebuild from verified behavior. |
| `GroupsScreenKt` (`ui.screens`) | Group list, group chat, invitation/member management. | Repository, group models/DAOs, Compose. | Medium | Reconstruct; group permission semantics need protocol tests. |
| `ContactRequestsScreenKt` (`ui.screens`) | Pending/accepted contact request presentation and decision actions. | Repository, `ConversationEntity`, Compose. | Medium | Reconstruct after contact state transitions are resolved. |
| `SettingsScreenKt` (`ui.screens`) | Theme, display-name/listening-port and file preferences. | `SettingsViewModel`, preferences/repository. | Medium | Rebuild; the persisted port preference is not used by `initialize()` as decompiled. |
| `CallHistoryScreenKt` (`ui.screens`) | Call-log display. | `CallLogEntity`, repository, Compose. | Medium | Reconstruct after verifying status labels and navigation. |
| `AboutScreenKt` (`ui.screens`) | About/credits presentation. | Compose/resources. | Medium | Rebuild only if in scope. |
| `ComponentsKt`, `ComposableSingletons$ComponentsKt` (`ui.components`) | Shared composables and compiler-generated singleton lambdas. | Compose Material 3 and theme. | Medium / low for closures | Rebuild authored components; do not reuse compiler output. |
| `ColorKt`, `LanChatColors`, `ThemeKt`, `TypeKt` (`ui.theme`) | Color palette, typography, Material theme. | Compose Material 3. | Medium | Values may inform the new theme; verify against resources. |
| `HomeViewModel`, `ChatViewModel`, `NearbyDevicesViewModel`, `SettingsViewModel` (`ui.viewmodels`) | State and UI actions for home, chat, nearby peers, and settings. `ChatViewModel` computes both fingerprints and exposes `setPeerVerified`. | Repository, domain types, Lifecycle ViewModel/Flow. | Medium | Rebuild typed UI state; decompiled coroutine code is not source-quality. |
| `ViewModelFactory` (`ui.viewmodels`) | Creates feature ViewModels with repository and chat-peer route arguments. | All ViewModels, repository. | High | Rebuild or replace with the project’s chosen ViewModel creation pattern. |

## Preferences and domain

| Class | Responsibility / evidence | Related classes | Confidence / reuse |
| --- | --- | --- | --- |
| `UserPreferencesRepository`, `UserPreferencesRepositoryKt` (`settings`) | DataStore named `lanchat_settings`; theme, device ID, display name, listening port, and onboarding-complete flows/setters. Device ID is a persisted UUID. Empty name falls back to a model-derived name plus four random digits. | `LanChatRepository`, `MainActivity`, settings UI. | High; rebuild storage keys and defaults deliberately. |
| `Peer` (`domain.model`) | Device ID, display name, address/port, public key, availability/connection metadata. | Discovery, connection, groups, ViewModels. | High; use the field model, not synthetic copy methods. |
| `Message`, `MessageStatus`, `MessageType` (`domain.model`) | Message content, sender/conversation, direction, timestamp, delivery state, type, and optional transfer reference. | Repository, database entity, screens, packet conversion. | High for fields; status transitions need tests. |
| `FileTransfer`, `FileTransferStatus` (`domain.model`) | Transfer metadata, URI, direction, byte progress, state/error. | Transfer manager, network, Room, UI. | High for fields; verify transfer lifecycle. |
| `NetworkDiagnostics` (`domain.model`) | Server/discovery/connection and local network diagnostic state. | Repository, settings/about surfaces. | Medium. |
| `ThemeMode` (`domain.model`) | Light/dark theme selection. | Preferences, `MainActivity`, theme. | High. |
| `VoiceCallPhase`, `VoiceCallState` (`domain.model`) | In/outgoing call identity, phase, times, mute/speaker and byte/frame counters. | Repository, audio engine, notifications, call log/UI. | Medium; transitions need end-to-end tests. |

## Persistence

| Recovered class (package suffix) | Responsibility / important methods | Dependencies / related classes | Confidence | Reuse assessment |
| --- | --- | --- | --- | --- |
| `LanChatDatabase` (`data.local`) | Room database `lanchat_database.db`, schema version 6, singleton builder and migrations 1→2→3→4→5→6; exposes five DAOs. | Room; five DAO interfaces, seven entities. | High | Migration SQL and schema are strong evidence; recreate Kotlin entities/DAOs and test migrations. |
| `LanChatDatabase_Impl` (`data.local`) | Room-generated v6 schema validation and SQL. Authoritative table/column/index evidence. | Generated from Room annotations. | High | Use only as a schema cross-check, never copy the generated implementation. |
| `ConversationDao`, `MessageDao`, `FileTransferDao`, `GroupDao`, `CallLogDao` (`data.local.dao`) | Reactive `Flow` queries plus suspend writes, lookup, status, deletion, search, group delivery, and call-history methods. | Seven entities; generated `_Impl` classes. | High for signatures; generated SQL should be checked against v6 schema. |
| `ConversationEntity` (`data.local.entity`) | Peer profile/address/key, verification, online state, last-message preview/time, unread count, contact state, auto-accept-files flag. | `ConversationDao`, repository, contacts UI. | High. |
| `MessageEntity` (`data.local.entity`) | Message ID, conversation/sender IDs, direction, text/time/status/type, optional file ID, deletion flags/request ID. | `MessageDao`, repository, packet model. | High. |
| `FileTransferEntity` (`data.local.entity`) | Transfer/conversation IDs, file metadata/hash/URI, direction, bytes, status/error. | `FileTransferDao`, transfer manager. | High. |
| `GroupEntity` (`data.local.entity`) | Group ID/name/creator/admin flags, message preview/time/unread, invitation state. | `GroupDao`, group repository flows. | High. |
| `GroupMemberEntity` (`data.local.entity`) | Group/device IDs, display name, address/port, public key, role. | `GroupDao`, group invitation packet. | High. |
| `GroupMessageDeliveryEntity` (`data.local.entity`) | Per-message/per-recipient delivery state and last-attempt timestamp. | `GroupDao`, group acknowledgement flow. | High. |
| `CallLogEntity` (`data.local.entity`) | Peer/direction, call times/duration/status, bytes sent/received. | `CallLogDao`, voice repository, history screen. | High. |
| `ConversationDao_Impl`, `MessageDao_Impl`, `FileTransferDao_Impl`, `GroupDao_Impl`, `CallLogDao_Impl` (`data.local.dao`) | Room-generated query/binding implementations. | Corresponding DAO/entity. | High as schema/query evidence; do not port. |

## Network, security, transfer, contacts, groups, calls

| Recovered class (package suffix) | Responsibility and important methods | Dependencies / related classes | Confidence | Reuse assessment |
| --- | --- | --- | --- | --- |
| `NsdDiscoveryManager` (`data.network`) | Advertises/discovers `_lanchat._tcp.` services, resolves host/port/attributes, tracks peers; `startAdvertising`, `startDiscovery`, `handleResolvedService`, `addManualPeer`. | Android `NsdManager`, `Peer`, repository, `ConnectionManager`. | High for normal path; callbacks/fallback name parsing need runtime tests. | Rebuild against current NSD APIs; validate attribute size and Android-version behavior. |
| `ConnectionManager` (`data.network`) | TCP server, incoming and outgoing handshake, connection arbitration, frame I/O, heartbeats, packet dispatch, per-peer message/transfer/group/contact/voice event flows. | `CryptoManager`, packet models, sockets, coroutine flows, repository. | Medium; `listenToConnection` contains a suspicious decompiled null check; one transfer-failure method failed decompilation. | Reconstruct from protocol evidence and validate with two-device integration tests. |
| `PeerSocketConnection` (nested in `ConnectionManager`) | Owns peer IDs/name/key, direction, socket/streams and connection/heartbeat state; closes the socket. | `ConnectionManager`, `Peer`. | Medium-high. | Rebuild a minimal typed connection holder. |
| `NetworkPacket` and nested packet classes (`data.network`) | JSON serializers/parsers for handshake, ping, chat/ACK, transfer, groups, contacts, deletion and voice. | `PacketType`, `JSONObject`, repository and manager. | High for fields/codes; parse error policy and some control flow need verification. | Reimplement exact wire JSON for compatibility; add golden packet fixtures. |
| `PacketType` (`data.network`) | Stable integer wire codes 1–20. | `NetworkPacket`, `ConnectionManager`. | High. | Preserve codes in a dedicated compatibility layer. |
| `CryptoManager` (`security`) | P-256 key persistence, public-key encoding, ECDH/SHA-256 session key, AES-GCM, fingerprint, file hashing. | JCA/JCE, Android Base64, `ConnectionManager`, transfer. | High for visible primitives; key I/O catches are silent and trust model is weak. | Rebuild with explicit errors and compatibility vectors; do not copy private key material. |
| `FileTransferManager` (`filetransfer`) | SAF URI selection/stream access, offer/accept/reject/cancel, persisted states, progress and chunk-send coroutine. | `ConnectionManager`, transfer DAO, crypto/hash helper, Android storage APIs. | Medium; `startSendingChunks` coroutine body failed decompilation. | Rebuild from packet contract and receiver checks; transfer end-to-end tests required. |
| `LanVoiceAudioEngine` (`data.network`) | Android `AudioRecord`/`AudioTrack`, audio focus/routes, capture/playback coroutines, mute/speaker/stats. Uses 16 kHz PCM16, mono, 640-byte capture frames. | `LanChatRepository`, voice packet callback, Android audio APIs. | Medium; complex coroutine and buffer-size branches are damaged. | Reconstruct, do not port generated state machines; validate permission, device support, and frame timing. |
| `LanVoiceAudioStats` (`data.network`) | Voice byte/frame counters. | Audio engine, call state/log. | Medium-high. | Small value model is reusable as evidence. |

## File inventory disposition

The 130 files divide into: UI 62; data/database/network/repository 33;
navigation 12; domain 10; root package 4; file transfer 2; settings 2; and one
each in debug resources, notifications, security, service, and utilities.

The additional files beyond the authored classes listed above are Compose
compiler lambdas/singletons, inline Flow adapters, coroutine continuation and
`SuspendLambda` state machines, generated `R`/`BuildConfig`, and Room `_Impl`
classes. These are included in the 130-file audit, but are implementation
artifacts rather than separate architecture components. Several state-machine
files contain explicit “Method not decompiled” stubs; those methods require
reconstruction from the protocol and call sites, not reuse.

## Confidence flags that affect implementation

1. In `ConnectionManager.listenToConnection`, JADX emits `if (networkPacket ==
   null) handlePacket(connection, networkPacket)`. That is internally
   contradictory to the non-null packet dispatcher and nullable parse result.
   Treat the receive-loop dispatch condition as **unresolved**, not as original
   intended logic. Confirm against DEX or runtime before implementing.
2. `failIncomingTransfersFromPeer` and the transfer sender coroutine have
   explicit decompilation failures. Cleanup/retry behavior is not fully
   recoverable from their Java output.
3. Some long repository workflows (voice start, acceptance and retries) are
   state-machine output with partial or failed reconstruction.
4. Decompiled constructors/copy calls often show bitmask scaffolding; those
   masks are Kotlin default-argument artifacts and should not be translated as
   business rules.
5. The DEX package identifies the original application ID as
   `com.saketh.lanchat.debug`; the new project intentionally uses
   `com.saketh.lanchat.rebuilt` while retaining namespace `com.saketh.lanchat`.
