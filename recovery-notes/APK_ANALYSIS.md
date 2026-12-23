# LANCHAT APK Analysis

## Source and Scope

- Original APK: `original/LANCHAT.apk`
- APK size: 18,461,124 bytes
- SHA-256: `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`
- SHA-1: `A7D80F879F20AEB7FDD4C72D5EDB2A0E11ED3C11`
- Signature: Android debug certificate, v2 signature scheme
- Certificate SHA-256: `3634178befffc58403876c9b491761155603c2adc4f442a08a8635de4eeac09b`

The APK is a debug build and is not expected to have a production signing key.

## Package and Platform

- Application name: LANCHAT
- Package name: `com.saketh.lanchat.debug`
- Manifest application name: `com.saketh.lanchat.LanChatApp`
- Version name: `1.0.0`
- Version code: `1`
- Minimum SDK: 26
- Target SDK: 34
- Compile SDK: 34
- Supported architectures: `arm64-v8a`, `armeabi-v7a`, `x86`, `x86_64`
- DEX files: `classes.dex`, `classes2.dex`, `classes15.dex`, `classes16.dex`

## Manifest Components

### Activities
- `com.saketh.lanchat.MainActivity` - launcher activity
- `androidx.compose.ui.tooling.PreviewActivity`
- `androidx.activity.ComponentActivity`

### Services
- `com.saketh.lanchat.service.LanChatService` - foreground service
- `androidx.room.MultiInstanceInvalidationService`

### Providers
- `androidx.core.content.FileProvider`
- Authority: `com.saketh.lanchat.debug.provider`
- `androidx.startup.InitializationProvider`

### Receivers
- `androidx.profileinstaller.ProfileInstallReceiver`

## Permissions

- `INTERNET`
- `RECORD_AUDIO`
- `ACCESS_NETWORK_STATE`
- `ACCESS_WIFI_STATE`
- `WRITE_EXTERNAL_STORAGE` (maximum SDK 28)
- `READ_EXTERNAL_STORAGE` (maximum SDK 28)
- `CHANGE_WIFI_MULTICAST_STATE`
- `NEARBY_WIFI_DEVICES`
- `POST_NOTIFICATIONS`
- `FOREGROUND_SERVICE`
- `FOREGROUND_SERVICE_CONNECTED_DEVICE`
- `FOREGROUND_SERVICE_DATA_SYNC`

The app uses Android NSD/mDNS discovery, TCP sockets, local file storage, notification and foreground-service APIs.

## UI and Navigation

The APK uses Jetpack Compose and Navigation Compose.

Recovered routes:
- Onboarding
- Home
- Call history
- Nearby devices
- Groups
- Contact requests
- Group chat
- Individual chat
- Settings
- About

The developer credit is present as:
`Designed and Developed by Saketh Vedullapalli`

## Technology Evidence

- Jetpack Compose Material 3
- Navigation Compose
- Room with migrations
- Kotlin Coroutines and Flow
- Android NsdManager discovery
- TCP `ServerSocket`/`Socket` connections
- Android `FileProvider`
- Elliptic-curve key exchange and AES-GCM encryption
- Foreground service
- Voice audio engine

No evidence of a Firebase SDK, WebSocket client, Retrofit/OkHttp, WebRTC, or internet backend SDK was found in the recovered app package.

## Extraction Results

- JADX 1.5.7 completed source/resource decompilation.
- 130 app-specific Java decompiled files were recovered.
- The full JADX run reported 261 decompilation errors, mostly in generated/third-party code or complex coroutines.
- Raw ZIP entries were extracted to `recovered/resources/raw/`.
- AAPT metadata and manifest trees were saved to `recovered/apk_*.txt`.
- Recovered source is in `recovered/decompiled/sources/`.

## Limitations

- Decompiled Kotlin output is Java-style and may lose Kotlin-specific source details.
- Original Gradle source files, generated resource sources, signing keys and exact comments are not recoverable from the APK.
- APKTool was not available locally and an attempted download did not complete; JADX plus AAPT/raw ZIP extraction provided sufficient Phase A evidence.
- Runtime behavior and bugs can only be confirmed by installation and two-device testing.
