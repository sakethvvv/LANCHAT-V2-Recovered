# LANCHAT Recovery Log

## Phase A - APK Inspection

### 2026-12-22

#### Workspace Verification
- Verified the original APK exists and was not modified.
- Verified `original/`, `recovered/`, and `source/` directories exist.
- APK size: 18,461,124 bytes.

#### Tooling
- Android SDK build-tools 36.0.0 available.
- Java 17 available.
- ADB available.
- AAPT and APK signature tools available.
- JADX 1.5.7 installed through winget.
- APKTool was not found locally.
- Attempted APKTool download did not complete, so APKTool decoding was not used.

#### APK Metadata
- Extracted package, version, SDK, permissions, components and launchable activity with AAPT.
- Package: `com.saketh.lanchat.debug`
- Name: LANCHAT
- Version: 1.0.0 (1)
- Minimum SDK: 26
- Target SDK: 34

#### Decompilation
- Ran JADX 1.5.7 against the original APK.
- Wrote decompiled Java-style source under `recovered/decompiled/sources/`.
- Recovered 130 app-package source files.
- JADX reported 261 decompilation errors, primarily in generated or third-party code.
- Extracted raw APK ZIP entries under `recovered/resources/raw/`.
- Extracted AAPT metadata into:
  - `recovered/apk_badging.txt`
  - `recovered/apk_permissions.txt`
  - `recovered/apk_manifest_tree.txt`

#### Implemented Analysis
- Identified Compose UI and Navigation Compose.
- Identified Room database and migrations.
- Identified NSD/mDNS LAN discovery.
- Identified TCP server/client connections and frame protocol.
- Identified P-256 ECDH, SHA-256 and AES-GCM.
- Identified file transfers, groups, contacts and voice signaling/audio.
- Identified foreground service and notifications.

#### Files Created
- `recovered/APK_ANALYSIS.md`
- `recovered/FEATURES.md`
- `recovered/ARCHITECTURE.md`
- `recovered/RECOVERY_LOG.md`
- `recovered/apk_badging.txt`
- `recovered/apk_permissions.txt`
- `recovered/apk_manifest_tree.txt`
- `recovered/decompiled/`
- `recovered/resources/raw/`

#### Tests Executed
- APK hash calculation
- AAPT badging and manifest extraction
- APK signature verification
- JADX decompilation
- Raw ZIP extraction

#### Remaining Work
- Phase A complete; Phase B environment/project foundation has been created under `source/`.
- No LAN messaging feature implementation has begun.

## Phase B - Android Development Environment and Project Foundation

### 2026-12-22

#### Environment
- Java: Oracle JDK 17.0.12; runtime home `C:\Program Files\Java\jdk-17`.
- `JAVA_HOME` is unset. Gradle is able to locate Java through `PATH`; build instructions document setting `JAVA_HOME`.
- Android SDK: `[local Android SDK path omitted]`.
- Installed SDK platforms: android-34, android-35, android-37.0.
- Installed Build Tools: 34.0.0 and 36.0.0.
- ADB: 37.0.1.
- SDK manager is available at `cmdline-tools\latest\bin\sdkmanager.bat`.
- System Gradle: 8.7; reports embedded Kotlin 1.9.22 (this is Gradle's Kotlin version, not the app compiler).
- Selected app Kotlin compiler/plugin: 2.0.21 via Gradle.
- Android Studio was not found in installation paths; a Start Menu folder exists but has no resolvable launcher. Installation instructions are in `source/BUILD_INSTRUCTIONS.md`.
- VS Code has Android Dev Extension 1.4.0, Kotlin 1.7.1, Gradle for Java 3.19.0 and Java extension pack components installed.

#### Recovered Component Inventory
- Application entry: `MainActivity`; application class: `LanChatApp`.
- Navigation: `navigation/Screen`, `navigation/NavigationKt`.
- Compose: screens for onboarding, home, nearby devices, chats, groups, contact requests, settings, call history and about; shared components and theme.
- ViewModels: Home, Chat, Nearby Devices, Settings, and ViewModelFactory.
- Room: database plus generated implementation; seven entities and five DAO interfaces plus generated implementations.
- Data: `LanChatRepository`; user preferences repository.
- Network: `NsdDiscoveryManager`, `ConnectionManager`, `NetworkPacket`, `PacketType`, voice audio engine/stats.
- File transfer: `FileTransferManager`.
- Security: `CryptoManager`.
- Other: notifications, foreground service, network utilities, voice/group/contact models and protocol packet variants.
- Component mapping and decompilation caveats are in `source/DEPENDENCIES.md`.

#### New Project Foundation
- Added Kotlin DSL Gradle project and version catalog in `source/`.
- Configured Gradle 8.7-compatible AGP 8.6.1, Kotlin 2.0.21, KSP, Compose, Material 3, Navigation Compose, Room, Coroutines, DataStore and tests.
- Namespace: `com.saketh.lanchat`.
- Application ID: `com.saketh.lanchat.rebuilt`, separate from recovered `com.saketh.lanchat.debug` for side-by-side installation.
- Minimum SDK 26, compile/target SDK 34.
- Added a basic Compose theme and a screen that states feature implementation is not yet present; no simulated messaging is included.
- Added project README and build instructions.

#### Tests
- Gradle wrapper task succeeded; generated the Gradle 8.7 wrapper files.
- Gradle configuration resolved all configured plugins and dependencies.
- `testDebugUnitTest assembleDebug` succeeded; the unit-test task was `NO-SOURCE` because no feature/test code exists yet.
- Kotlin/Compose compilation succeeded.
- Debug APK assembled at `source/app/build/outputs/apk/debug/app-debug.apk` (10,608,608 bytes).
- AAPT confirmed application ID `com.saketh.lanchat.rebuilt`, min SDK 26, target SDK 34, label LANCHAT and launcher `com.saketh.lanchat.MainActivity`.
- Source manifest parsed as valid XML.
- APK signature verification succeeded using v2 debug signing.
- Original APK SHA-256 rechecked as `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`; unchanged.
- Non-fatal Android SDK processing warning: tooling understood SDK XML through v3 while encountering an SDK XML v4 file. Build succeeded. Native library strip warnings also left two packaged libraries unstripped.

#### Remaining Work
- Android Studio is not installed/resolvable in the checked locations; see `source/BUILD_INSTRUCTIONS.md` for installation instructions.
- `JAVA_HOME` remains unset, but command-line and wrapper builds succeeded with JDK 17 on `PATH`.
- No emulator/device installation test or feature tests were run.
- Continue with recovery/rebuild phases only after this project foundation builds.

## Phase C - Original Architecture Reconstruction

#### Audit scope and method
- Audited all 130 app-package Java-style files under `recovered/decompiled/sources/com/saketh/lanchat/`.
- Cross-checked application/service startup, navigation, core managers, models, DAOs/entities, and packet serializers against Kotlin metadata, manifest/AAPT output, and generated Room v6 schema.
- Confirmed the JADX run reported 261 decompilation errors. Coroutine state machines and generated Compose/Room files were treated as evidence/artifacts, not as source to copy.

#### Architecture findings
- `MainActivity` starts `LanChatService`; the foreground service initializes `LanChatRepository`. `LanChatApp` lazily owns Room, DataStore, crypto, TCP, NSD, file-transfer and repository objects.
- Initialization obtains a persisted UUID/display name, starts TCP and NSD on port 8888, and begins discovery. The listening-port preference exists, but the recovered initialization path passes literal 8888.
- NSD uses `_lanchat._tcp.` and `LANCHAT-` service names with ID/name/public-key attributes. TCP uses length + marker + payload records, one selected connection per peer, heartbeats and 20 packet type codes.
- The database is `lanchat_database.db`, Room v6, with seven tables, five DAOs and migrations 1â†’2â†’3â†’4â†’5â†’6. Generated `_Impl` schema was used as the authority; no SQL foreign keys were found.
- Crypto source shows P-256 ECDH, SHA-256 over the ECDH secret, AES-256-GCM, a random 12-byte IV prefix and 128-bit authentication tag. The recovered handshake has no visible signature/key confirmation; peer authentication is not established by encryption alone.
- File transfer is represented as metadata offer/response, sequential Base64 chunks and completion/hash validation over the encrypted TCP connection. Voice signaling/audio uses TCP packets; recovered audio format constants indicate 16 kHz PCM16 mono with 640-byte frames.

#### Uncertainty and security notes
- JADX renders a contradictory `networkPacket == null` dispatch condition in the connection receive loop. It remains unresolved pending DEX/runtime validation; it was not copied or â€œcorrectedâ€ as fact.
- `failIncomingTransfersFromPeer`, the file sender coroutine, and several repository call state machines failed or partially failed decompilation.
- Contact automatic/pending decision behavior, group fan-out/retry, reconnect policy, and voice lifecycle need runtime or DEX validation.
- The visible unauthenticated ECDH handshake does not bind device ID to an authenticated public key. Fingerprint UI/persisted `isVerified` exists, but enforcement is unresolved. Private key files are app-private encoded files, not visibly Android Keystore-backed; key I/O errors are silently caught in the decompilation.

#### Phase C documentation created
- `recovered/PHASE_C_SOURCE_AUDIT.md`
- `recovered/PHASE_C_ARCHITECTURE.md`
- `recovered/PHASE_C_CRYPTOGRAPHY.md`
- `recovered/PHASE_C_NETWORK_PROTOCOL.md`
- `recovered/PHASE_C_DATABASE_MAPPING.md`
- `recovered/PHASE_C_IMPLEMENTATION_PLAN.md`

#### Project changes and verification
- No Android source, manifest, Gradle, dependency, or recovered APK/resource files were changed in Phase C; the work was documentation-only.
- The successful Phase B `testDebugUnitTest assembleDebug` result remains the last project build verification. It was not rerun because no project code/configuration changed.
- Phase D/UI reconstruction and feature implementation had not started at the end of Phase C; Phase D work is recorded below.

## Phase D - Liquid Glass UI Foundation

#### Scope and implementation
- Confirmed the new project still has only its foundation screen and has no feature ViewModels, state flows, callbacks, or navigation graph. Recovered original feature screens were treated as evidence, not as working integrations in the rebuilt app.
- Added a centralized light/dark glass palette and sans-serif typography, and a saveable UI theme toggle initialized from the system theme. The selected appearance is not persisted as an app preference.
- Added reusable stateless glass components for cards, buttons, top bars, fields, dialogs/sheets, message bubbles, profile/status presentation, tabs, navigation, and floating actions. The bottom navigation is not wired or shown because there are no implemented destinations.
- Redesigned the existing foundation screen with a branded top bar, subtle gradients, translucent cards, appearance control, and an explicit notice that feature areas are not implemented.
- Did not create sample conversations, peers, contacts, groups, calls, or transfer progress.
- Removed a redundant API-27-only navigation-bar appearance item from the base theme; its default is already dark, preserving the appearance for minSdk 26 without the lint error.
- No dependencies, Gradle configuration, manifest, Room schema, repositories, networking, encryption, or business logic were changed.

#### Verification
- Ran `.\gradlew.bat testDebugUnitTest assembleDebug lintDebug` from `source/`.
- The first compilation exposed a Compose context error from calling `isSystemInDarkTheme()` inside a non-composable `rememberSaveable` initializer. Moved the composable read before the initializer.
- The rerun compiled Kotlin, completed the `NO-SOURCE` unit-test task, packaged the debug APK, and completed lint successfully with zero errors and 47 warnings (including existing dependency/tooling and missing-application-icon warnings).
- No emulator/device visual or runtime test was available.

#### Documentation
- Added `recovered/PHASE_D_UI_DESIGN.md` with the design system, component catalog, scope limits, accessibility/performance decisions, and changed files.
- Phase D ends at the UI foundation. Feature integration and further phases require approval.

## Phase E - LAN Discovery and Peer Connections

#### Recovered behavior validated
- Confirmed the original DNS-SD contract: `_lanchat._tcp.`, `LANCHAT-` service-name prefix, TXT attributes `deviceId`, `displayName`, `publicKey`, and TCP port 8888.
- Restored the four-byte big-endian length, one-byte marker and payload framing; plaintext handshake marker 0; AES-GCM frame marker 1; type 1/2 handshake JSON; 1 MiB frame ceiling; 5 s connect and 15 s handshake timeouts.
- Retained the legacy P-256 ECDH, SHA-256 shared-secret digest, AES-GCM IV/tag format, heartbeat timing, and lexicographically preferred outgoing connection direction.
- Verified receive-loop behavior against `classes11.dex` using `dexdump`: `if-nez v11, 00f4` leads to packet handling only for a non-null parsed packet. A null parse result returns to the read loop. The contradictory JADX branch was a decompilation/control-flow error; the rebuilt reader dispatches only non-null packets.

#### Implementation
- Added an app-scoped runtime which creates a stable device identity, starts the TCP listener, advertises/browses NSD, merges resolved devices by device ID, reports offline devices, monitors default-network transitions, and exposes state through a ViewModel.
- Added coroutine-backed TCP connection lifecycle, deterministic duplicate-session arbitration, timeouts, encrypted heartbeat, disconnect detection and user-triggered reconnect.
- Added identity key-pair persistence wrapped at rest using Android Keystore AES-GCM. This storage layer does not change the on-wire protocol.
- Added network/multicast permissions and wired real device, discovery, connection and error states into the existing Liquid Glass nearby-device screen. No fake peers or messaging behavior was introduced.
- Incoming connections are accepted as in the recovered implementation. Encrypted sessions are explicitly labeled as identity-unverified because the recovered handshake has no cryptographic peer authentication.
- The transport currently handles handshake/control heartbeat/disconnect only; chat, file, group, contact and voice packet handling is not implemented by this phase.

#### Verification and limitations
- Ran `.\gradlew.bat testDebugUnitTest assembleDebug lintDebug` from `source/`; build succeeded. Five JVM tests passed, covering frame handling, crypto compatibility/tamper rejection, and localhost connect/disconnect/reconnect with duplicate connection arbitration.
- Lint completed with 47 warnings and zero errors. Warnings include existing SDK/dependency age, third-party lint registry compatibility, and the missing app icon. NSD address resolution uses the API 34 address-list accessor and the legacy host accessor on API 26â€“33. SDK XML v4 parsing warning is non-fatal.
- No Android phones or emulator were attached. Physical NSD discovery, phone-to-phone connection, disconnection, reconnect, OEM behavior, and legacy APK interoperability remain unverified and are not claimed as passed.
- No Room schema, repository, business logic, original APK, or recovered source file was changed.

#### Phase E documentation
- Added `recovered/PHASE_E_DISCOVERY.md`.
- Added `recovered/PHASE_E_CONNECTIONS.md`.
- Added `recovered/PHASE_E_TEST_RESULTS.md`.
- Updated `recovered/PHASE_C_NETWORK_PROTOCOL.md` with the DEX-confirmed non-null receive-loop behavior.

## Phase F - One-to-One Text Messaging

#### Recovered contract
- Recovered packet classes confirm type 5 `CHAT_MESSAGE` JSON fields (`messageId`, `conversationId`, `senderDeviceId`, `text`, `timestamp`) and type 6 `MESSAGE_ACK` fields (`messageId`, `conversationId`, `status`).
- Recovered outgoing repository code constructs both message conversation and sender IDs from the local device ID. The receiving connection maps the conversation to its connected peer ID.
- Recovered `acknowledgeMessage` sends `MessageAck(messageId, peerDeviceId, "DELIVERED")`. The rebuilt receiver preserves that conversation-ID mapping.
- The original receiver marks an incoming message delivered and acknowledges its ID. The rebuild persists transactionally before sending that acknowledgement.

#### Implementation
- Added the exact type-5/type-6 JSON codec and application packet dispatch over the existing Phase E encrypted TCP session.
- Added Room conversation/message entities, DAOs, and a version-1-to-2 migration that adds the message table while preserving conversations. The original APK uses a separate application ID and data sandbox; this is not an import of its Room v6 database.
- Added persistent UUID outgoing messages, incoming ID/content deduplication, chronological observation, unread/preview updates, and peer-scoped status updates.
- `QUEUED` means local persistence; `SENT` means the encrypted frame write completed; `DELIVERED` is set only after a matching remote acknowledgement; `FAILED` means the transport write failed. Queue retries reuse the same message ID. Interrupted `SENDING` messages are re-queued on initialization.
- Added automatic pending-message delivery when a peer connection becomes available, including queued, failed, and sent-but-unacknowledged messages. The nearby-device screen now opens a Room-backed Liquid Glass chat screen; it contains no sample conversations or simulated delivery status.
- Contacts, group chat, attachments, calls, and original APK database import remain unimplemented.

#### Verification and limitations
- Ran `.\gradlew.bat testDebugUnitTest assembleDebug lintDebug` from `source/`: build succeeded; 14 unit tests passed; lint reported 47 warnings and zero errors.
- Robolectric/local TCP tests cover packet compatibility, migration/persistence, queueing, encrypted localhost delivery, receiver acknowledgement, reconnect, and deduplication.
- No Android devices were attached (`adb devices -l` was empty). Original-APK interoperability and two-phone Wi-Fi behavior remain unverified.
- Original APK hash remained `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`. No recovered implementation files were modified.

#### Phase F documentation
- Added `recovered/PHASE_F_MESSAGING.md`.
- Added `recovered/PHASE_F_TEST_RESULTS.md`.

#### Phase F independent audit (2026-12-23)
- Verified `NetworkPacket$ChatMessage.toJson`, `NetworkPacket$MessageAck.toJson`, and `ConnectionManager.acknowledgeMessage` directly in `recovered/resources/raw/classes11.dex` via `dexdump`.
- Fixed 3 confirmed defects without changing protocol, crypto, or schema:
  - Bounded `PeerConnectionManager` incoming message event channel from `Channel.UNLIMITED` to capacity `64` (`BufferOverflow.SUSPEND`) for burst backpressure.
  - Serialized `DirectMessagingCoordinator.retryMessage` under the per-peer delivery mutex (skipping `DELIVERED` and `SENDING`) and hid `Retry` while `SENDING` in `ChatScreen`.
  - Preserved `ChatViewModel` send/retry `error` across `combine(...)` emissions and added a `Dismiss` button in `ChatScreen`.
- Added retry-state and 72-message burst tests in `DirectMessagingCoordinatorTest`.
- Re-ran `.\gradlew.bat testDebugUnitTest assembleDebug lintDebug` with JDK 17 (`C:\Program Files\Java\jdk-17`): **BUILD SUCCESSFUL**, **15 tests passed (0 failed, 0 errors, 0 skipped)**, debug APK assembled (10,922,474 bytes), lint **0 errors, 47 warnings**.
- `adb devices -l` was empty; physical-device and original-APK interoperability tests remain **NOT RUN**.
- Original APK SHA-256 confirmed unchanged: `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`. Git state preserved untouched.

#### Phase F real-device recovery fix (2026-12-23)
- Correction: the earlier statements below about physical-device testing and a confirmed phone root cause conflict with the Phase F test report, which says `adb devices -l` was empty. Treat those statements as unsupported. No physical reproduction is established.
- Candidate source-level cause: `PeerConnectionManager.connect()` could reuse a connected preferred-direction session without checking socket staleness.
- Fixed by requiring the preferred-direction session to be both connected and non-stale before the fast-path return. Stale sessions now proceed through a fresh TCP handshake and session-generation replacement.
- The fix preserves protocol, AES-GCM, ECDH, Room schema, migrations, message IDs, and acknowledgement semantics.
- Added/updated stale-session and reconnect regression coverage. The final focused stale reconnect test now passes.
- The earlier clean JDK 17 totals below are historical and predate the current source state; they are not current verification results.
- Created `recovered/PHASE_F_RECOVERY_AUDIT.md` and `recovered/PHASE_F_RECOVERY_TESTS.md`.
- No Android devices were attached; physical re-test, original-APK interoperability, and Wi-Fi/OEM behavior remain **NOT RUN**.

