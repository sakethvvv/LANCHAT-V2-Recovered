# Phase C - Implementation Plan for the New Project

## Current project baseline

The existing Android project is in `source/`. Its module currently has
`MainActivity.kt`, `ui/theme/LanChatTheme.kt`, and `ui/screens/FoundationScreen.kt`;
no recovered feature code has been copied. It is configured for Kotlin 2.0.21,
AGP 8.6.1, Gradle 8.7, Room 2.6.1/KSP, Compose/Material 3, Navigation Compose,
DataStore, Coroutines, namespace `com.saketh.lanchat`, application ID
`com.saketh.lanchat.rebuilt`, min SDK 26 and target/compile SDK 34.

Phase C made documentation changes only. No application architecture or
dependency changes are proposed as part of this phase.

## Target structure

Use source packages that reflect the observed runtime boundaries and avoid
creating empty feature packages:

```text
com.saketh.lanchat/
  MainActivity.kt
  LanChatApp.kt
  services/
    LanChatService.kt
  data/
    preferences/
      UserPreferencesRepository.kt
    repository/
      LanChatRepository.kt
  domain/
    model/
  database/
    LanChatDatabase.kt
    entities/
    dao/
    migration/
  network/
    discovery/
      NsdDiscoveryManager.kt
    messaging/
      ConnectionManager.kt
      PeerSocketConnection.kt
    protocol/
      NetworkPacket.kt
      PacketType.kt
  security/
    CryptoManager.kt
    PeerKeyVerification.kt
  transfer/
    FileTransferManager.kt
  groups/
  contacts/
  calls/
    LanVoiceAudioEngine.kt
    LanVoiceAudioStats.kt
  ui/
    navigation/
    screens/
    components/
    theme/
  viewmodel/
  utils/
```

This is a destination map, not an instruction to create empty directories or
stubs. Group/contact/call responsibilities currently live mainly in
`LanChatRepository`, packet variants, models, and screens; keep them there until
behavior or testability justifies a separate manager.

## Ordered work after Phase C

### Gate 1 - Resolve high-risk evidence before protocol implementation

1. Confirm the suspicious `listenToConnection` dispatch branch against DEX
   bytecode or a controlled original-app runtime trace. Do not implement
   `handlePacket(null)` and do not silently invert the branch.
2. Resolve the `PacketType.fromCode` unknown-code branch and check marker
   validation behavior with the DEX.
3. Capture/derive serializer fixtures for handshake, chat/ack, transfer,
   group/contact, deletion, and voice packets from the recovered methods.
4. Validate contact pending/accept/decline transitions and incoming call signals
   through runtime observation or complete DEX control flow.
5. Decide whether the first rebuild must interoperate with the original app.
   This controls protocol and crypto compatibility decisions.

### Gate 2 - Persistence and domain foundation

1. Define typed domain models and explicit status enums, keeping wire DTOs
   separate from Room entities.
2. Recreate the seven Room v6 entities, five DAOs, database name, indices, and
   migrations using Room/KSP.
3. Export the Room schema and add migration tests for versions 1–6 that are
   supported by the project.
4. Add repository tests for local persistence, message idempotency, unread
   updates, deletion state, group delivery, and interrupted calls.
5. Preserve database/application identity decisions in docs. If original private
   data import is needed, design a user-authorized export/import rather than
   relying on package sandbox access.

### Gate 3 - Compatibility protocol and security primitives

1. Implement framing with strict length bounds and explicit marker validation;
   keep compatibility behavior behind a versioned protocol decision.
2. Implement packet codecs using fixed numeric codes and field names, with
   golden JSON fixtures and malformed-input tests.
3. Recreate legacy P-256 ECDH → SHA-256 → AES-256-GCM byte compatibility only
   where original interoperability is required. Do not write secret material
   to logs.
4. Define a separate peer-authentication/key-change policy. Fingerprint
   confirmation must be bound to the public key used for every session; a
   changed key must not be silently accepted.
5. Test two devices on the same Wi-Fi with packet traces that redact all keys,
   ciphertext and user message content.

### Gate 4 - Background networking and discovery

1. Implement TCP server lifecycle and NSD service discovery with explicit
   foreground-service/permission handling for Android API 26–34.
2. Test simultaneous discovery, duplicate connections, network changes,
   process/service restart, malformed handshake, timeout and shutdown.
3. Verify configured listening-port semantics. Do not keep an inert setting
   without making its effect clear to users.
4. Add state/retry policy based on tests rather than assuming recovery from the
   damaged repository coroutine output.

### Gate 5 - Features in dependency order

1. One-to-one local message persistence and packet acknowledgement.
2. Contacts request state and identity policy.
3. Group invitations, per-peer message delivery/acknowledgements and role rules.
4. File offer/accept/chunk/completion with SAF, size limits, integrity checks,
   interruption cleanup and bounded memory.
5. Voice signaling before audio capture/playback; then runtime tests for
   microphone permission, route, mute, jitter/drop, and call-log transitions.
6. UI/ViewModel reconstruction against the verified domain/repository contract.

This order is a dependency plan, not a feature implementation in Phase C.

## Compatibility decisions to keep explicit

- **Identity:** recovered APK `com.saketh.lanchat.debug`; new app ID
  `com.saketh.lanchat.rebuilt`; shared namespace `com.saketh.lanchat`. Maintain
  the separate ID for side-by-side installs unless the user approves a release
  identity change.
- **Minimum SDK:** retain 26; no compatibility evidence justifies raising it.
- **Protocol:** legacy packet codes, JSON, framing, key derivation, and payload
  layout are coupled. Any improvement needs version negotiation or a
  documented incompatible protocol.
- **Key trust:** recovered handshake does not prove device identity. Do not
  represent encryption as authenticated peer identity.
- **Data:** app-private Room files are isolated by package ID; do not promise
  direct access to the original database.
- **JADX:** generated `SuspendLambda` code is not source. Reconstruct from
  contracts and test observable behavior.

## Explicit stop

Phase C does not begin UI reconstruction, implement messaging features, alter
Gradle/dependency versions, or change application code. The next work must wait
for the user's approval to start the next phase and should first resolve Gate 1
evidence.
