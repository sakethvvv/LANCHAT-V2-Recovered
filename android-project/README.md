# LANCHAT V2 Android reconstruction

Buildable Android Studio project reconstructed in Kotlin from the old LANCHAT APK and its recovered protocol/database evidence.

## Build

Requirements: JDK 17 and Android SDK Platform 34.

```powershell
./gradlew.bat assembleDebug
```

Install a local build on an attached device with Android Debug Bridge:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Run unit tests with:

```powershell
./gradlew.bat testDebugUnitTest
```

## App identity

- Application ID: `com.saketh.lanchat.rebuilt`
- Minimum Android version: Android 8.0 (API 26)
- Compile and target SDK: 34
- UI: Kotlin, Jetpack Compose, Material 3
- Persistence: Room

The separate application ID allows installing this reconstruction beside the old app. It does not share the old app’s private data or signing identity.

## Recovery limits

This is a new Kotlin project informed by decompiled APK code and recovery notes in the parent folder. It is not the original project reconstructed byte-for-byte. Do not treat decompiled Java-style output in `../app/` as source for this project without checking it against the APK. Packet compatibility, group/file/call feature completeness, and real-device Wi-Fi behavior still need physical two-phone validation.

See the parent [README](../README.md), [recovered feature inventory](../FEATURES.md), [network protocol notes](../PHASE_C_NETWORK_PROTOCOL.md), and [reconnection audit](../PHASE_F_RECOVERY_AUDIT.md).
