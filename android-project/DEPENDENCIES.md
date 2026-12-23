# Dependencies and Recovery Mapping

## Version Strategy

The APK's embedded `META-INF/*.version` metadata identifies shipped AndroidX versions, but does not preserve its Gradle declarations or reliable direct/transitive dependency boundaries. The versions below are pinned, stable, mutually compatible choices for this new project. The build uses Gradle 8.7, Android Gradle Plugin 8.6.1, Kotlin 2.0.21 and JDK 17.

## Configured Dependencies

| Area | Dependency | Version | Use |
| --- | --- | --- | --- |
| Android build | Android Gradle Plugin | 8.6.1 | Android app packaging; compatible with Gradle 8.7 and JDK 17 |
| Kotlin | Kotlin Android and Compose compiler plugins | 2.0.21 | Kotlin and Compose compilation |
| Kotlin annotation processing | KSP | 2.0.21-1.0.28 | Room compiler |
| Compose | Compose BOM | 2024.09.00 | Aligns Compose artifacts |
| Compose UI | Material 3, UI, tooling, preview | BOM-managed | Native UI and previews |
| Activity | `androidx.activity:activity-compose` | 1.9.2 | Compose activity integration |
| AndroidX Core | `androidx.core:core-ktx` | 1.13.1 | Android Kotlin extensions |
| Lifecycle | Runtime Compose and ViewModel Compose | 2.8.6 | Lifecycle-aware state and MVVM |
| Navigation | Navigation Compose | 2.8.2 | Compose navigation foundation |
| Database | Room runtime, KTX and compiler | 2.6.1 | Local persistence and KSP-generated code |
| Preferences | DataStore Preferences | 1.1.1 | Persistent user preferences |
| Coroutines | `kotlinx-coroutines-android` | 1.9.0 | Async work and Flow |
| Unit tests | JUnit | 4.13.2 | JVM tests |
| Android tests | AndroidX Test JUnit / Espresso | 1.2.1 / 3.6.1 | Instrumentation test foundation |

Room is included and its KSP processor is configured, but no database, entities or DAO have been implemented yet.

## Recovered Dependency Evidence

The APK's embedded version markers show these versions:

- Kotlin metadata: 2.0.0
- Compose UI/Foundation/Animation: 1.6.8
- Compose Material 3: 1.2.1
- AndroidX Activity: 1.9.0
- AndroidX Core: 1.13.1
- AndroidX Lifecycle: 2.8.3
- Navigation Compose: 2.7.7
- Room: 2.6.1
- DataStore: 1.1.1
- Kotlin Coroutines: 1.8.1
- AndroidX SQLite: 2.4.0
- Startup: 1.1.1
- Profile Installer: 1.3.1

These entries include transitive libraries and do not identify all direct dependencies.

### AndroidX

Directly relevant recovered families include Activity, Core, Lifecycle, Navigation, Room, DataStore, SQLite, Startup and Profile Installer. Other embedded AndroidX entries (annotation, arch core, autofill, saved state, tracing, emoji, custom view, interpolator and versioned parcelable) may be transitive.

### Jetpack Compose and Material 3

Compose UI, Runtime, Foundation and Animation were recovered at 1.6.8; Material 3 at 1.2.1. The new project uses the Compose BOM to keep the Compose artifacts aligned rather than copying those older per-artifact versions.

### Room and Coroutines

Room 2.6.1 and Coroutines 1.8.1 are evidenced in the APK. The project retains Room 2.6.1 and selects Coroutines 1.9.0.

### Networking

The recovered app uses Android `NsdManager` and Java TCP socket APIs. No dedicated HTTP/WebSocket networking library was identified in the recovered app package.

### Cryptography

Recovered cryptography uses platform APIs (`java.security`, `javax.crypto`, Android Base64); no external cryptography library was identified.

### Other

DataStore Preferences, AndroidX tooling/runtime support, Kotlin standard library, and debug/test UI libraries are present or relevant. The APK also contains AndroidX test/Compose tooling artifacts. Exact original direct dependencies cannot be reconstructed from embedded APK metadata alone.

## Recovered-to-New Component Mapping

| Recovered evidence | New project destination | Current phase |
| --- | --- | --- |
| `MainActivity`, `LanChatApp` | `app/src/main/java/com/saketh/lanchat/` | Activity and Compose theme shell only |
| `navigation/Screen`, `NavigationKt` | `ui/navigation/` (planned) | Navigation dependency configured; routes not yet rebuilt |
| `ui/screens/*`, `ui/components/*`, `ui/theme/*` | `ui/screens/`, `ui/components/`, `ui/theme/` | Theme and honest foundation screen only |
| `ui/viewmodels/*` | `viewmodel/` (planned) | No feature ViewModels yet |
| `data/local/LanChatDatabase`, `data/local/dao/*` | `data/database/`, `data/dao/` | Room/KSP configured; no schema copied |
| `data/local/entity/*` | `data/entities/` | Schema awaits design/validation against recovered source |
| `data/repository/LanChatRepository` | `data/repository/` | Not implemented |
| `data/network/NsdDiscoveryManager` | `network/discovery/` | Not implemented |
| `data/network/ConnectionManager`, `NetworkPacket`, `PacketType` | `network/messaging/` | Not implemented |
| `filetransfer/FileTransferManager` | `network/transfer/` | Not implemented |
| `security/CryptoManager` | `security/` | Not implemented; recovered error handling needs review |
| Group/contact/call models and packet variants | `groups/`, `contacts/`, `calls/` | Not implemented |
| `service/LanChatService` | `services/` | Not implemented |
| `utils/NetworkUtils` | `utils/` | Not implemented |

The 130 recovered app-package Java-style files were inventoried under `recovered/decompiled/sources/com/saketh/lanchat/`. They cover the entries above plus generated Room implementations, Compose compiler output and coroutine state-machine classes. Generated and decompiled implementation files will not be copied wholesale.

## Validation Caveats

- `PacketType.fromCode` decompiles to a `PING` fallback for unknown packet codes. This may be original behavior or a JADX/control-flow reconstruction artifact; inspect DEX bytecode and protocol context before implementing parsing.
- `CryptoManager` decompilation shows broad catches while loading/writing key files and a fingerprint fallback of `UNKNOWN`. Confirm source/bytecode behavior and choose explicit error handling in the replacement.
- Kotlin Compose and coroutine decompilation contains substantial synthetic/control-flow code; prefer recovered model shapes and protocol evidence over translating generated Java output directly.

## Package Identity

- Recovered APK package/application ID: `com.saketh.lanchat.debug`
- New Kotlin namespace: `com.saketh.lanchat`
- New application ID: `com.saketh.lanchat.rebuilt`

The separate application ID allows both APKs to coexist on one device. It is not evidence of a different original identity. Choose the final release application ID before publishing and keep it stable.
