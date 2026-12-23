# Dependencies and source mapping

## Build versions

The APK includes dependency version markers, but not the old Gradle declarations or reliable direct/transitive dependency boundaries. These are the versions configured for this Kotlin Android Studio project.

| Area | Dependency | Version |
| --- | --- | --- |
| Android build | Android Gradle Plugin | 8.6.1 |
| Build system | Gradle wrapper | 8.7 |
| Kotlin | Kotlin Android and Compose plugins | 2.0.21 |
| Kotlin annotation processing | KSP | 2.0.21-1.0.28 |
| Compose | Compose BOM | 2024.09.00 |
| Activity | `androidx.activity:activity-compose` | 1.9.2 |
| AndroidX Core | `androidx.core:core-ktx` | 1.13.1 |
| Lifecycle | Runtime Compose and ViewModel Compose | 2.8.6 |
| Navigation | Navigation Compose | 2.8.2 |
| Database | Room runtime, KTX and compiler | 2.6.1 |
| Preferences | DataStore Preferences | 1.1.1 |
| Coroutines | `kotlinx-coroutines-android` | 1.9.0 |
| Unit tests | JUnit | 4.13.2 |
| Android tests | AndroidX Test JUnit / Espresso | 1.2.1 / 3.6.1 |

## Recovered dependency evidence

Embedded APK markers identify Kotlin metadata 2.0.0, Compose UI/Foundation/Animation 1.6.8, Material 3 1.2.1, Activity 1.9.0, Core 1.13.1, Lifecycle 2.8.3, Navigation Compose 2.7.7, Room 2.6.1, DataStore 1.1.1, and Coroutines 1.8.1. These include transitive libraries and do not reveal the full original Gradle configuration.

The old app uses Android `NsdManager` and Java TCP sockets for LAN communication. Platform Java/Android APIs provide the recovered cryptography; no external HTTP/WebSocket or crypto dependency was identified for the app-specific code.

## Current project components

| Recovered responsibility | Kotlin project location | Current contents |
| --- | --- | --- |
| Application and runtime ownership | `app/src/main/java/com/saketh/lanchat/LanChatApplication.kt` | Room, repository, and LAN runtime setup |
| Compose activity and navigation | `MainActivity.kt`, `ui/navigation/` | App entry point and routes for conversations, nearby, groups, calls, settings, about, and chat |
| Room storage | `database/` | Seven entities, five DAOs, schema version 8, exported schemas and migration chain |
| LAN discovery and connections | `network/discovery/`, `network/` | NSD discovery, TCP peer sessions, and automatic reconnect handling |
| Packet codecs | `network/protocol/` | Framing, legacy handshake, direct message, contact, group, and file packet formats |
| Identity and encryption | `security/` | Peer identity persistence and legacy P-256 ECDH/SHA-256/AES-GCM compatibility logic |
| Direct messaging and contacts | `messaging/DirectMessagingCoordinator.kt`, `data/repository/` | Contact request decisions, text messages, delivery updates and retry paths |
| Group messaging | `messaging/GroupMessagingCoordinator.kt`, `viewmodel/GroupsViewModel.kt`, `ui/screens/GroupsScreen.kt` | Group creation, invite/sync, message send, member actions, admin-only-send, and group file selection path |
| File transfers | `messaging/FileTransferCoordinator.kt` | Offers, accept/decline, chunk transfer and stored transfer state |
| Notifications | `messaging/LanChatNotifications.kt` | Android message notification channel/notification handling |
| UI and theme | `ui/screens/`, `ui/components/`, `ui/theme/` | Compose screens, glass-style surfaces, light/dark palettes and transitions |

## Verification

The project was clean-built with `assembleDebug`. The `testDebugUnitTest` suite has 26 passing tests covering repository behavior, database migration, direct messaging, reconnect state, packet codecs/framing, and legacy crypto. These tests do not cover all UI paths or physical-device NSD, Wi-Fi transitions, group delivery, file transfer, and background service behavior.

Voice calling is not functional in the current app. Group and file code paths are present, but successful end-to-end operation on two phones remains unverified.

## Package identity

- Supplied old APK application ID: `com.saketh.lanchat.debug`
- Project namespace: `com.saketh.lanchat`
- Current package ID: `com.saketh.lanchat.rebuilt`

The separate package ID allows the APK to install beside the supplied old app. Their private data and signing identities are separate. The current APK is signed with the standard Android debug certificate; no private release key is included.
