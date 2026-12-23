# LANCHAT V2 Android Studio project

Kotlin app project based on the old LANCHAT APK and its recovered protocol and database evidence.

## Build

Requirements: JDK 17 and Android SDK Platform 34.

```powershell
./gradlew.bat assembleDebug
```

Install a local build on an attached phone with Android Debug Bridge:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

Run the JVM unit tests with:

```powershell
./gradlew.bat testDebugUnitTest
```

## App details

- Application ID: `com.saketh.lanchat.rebuilt`
- Minimum Android version: Android 8.0 (API 26)
- Compile and target SDK: 34
- UI: Kotlin, Jetpack Compose, Material 3
- Persistence: Room, schema version 8
- Networking: Android NSD and direct TCP sockets

The application ID lets this package install beside the supplied older app. Its local data and signing identity are separate.

## Current validation limits

Source compilation and JVM tests cover the project code paths listed in the test suite. They do not verify Android NSD, OEM Wi-Fi behavior, background lifecycle, or complete interoperability between two phones. Voice calling is not functional. Group and file code and UI are present, but require more end-to-end device testing.

The root `app/` folder contains decompiler output, not the original authoring project. See the parent [README](../README.md), [recovered feature notes](../FEATURES.md), [network protocol report](../PHASE_C_NETWORK_PROTOCOL.md), and [recovery audit](../PHASE_F_RECOVERY_AUDIT.md).
