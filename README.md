# LANCHAT V2

**Android messaging over local Wi-Fi.** This repository keeps the supplied APK, recovered app code and resources, detailed APK analysis, and the Kotlin Android Studio project together.

## Download

[Download the LANCHAT Android APK](https://github.com/sakethvvv/LANCHAT-V2-Recovered/raw/refs/heads/main/downloads/LANCHAT-V2-debug.apk)

The package is debug-signed and installs as `com.saketh.lanchat.rebuilt`, separately from the supplied older app. Android may ask you to allow installation from your browser or file manager. This is a development package, not a Play Store release.

The older supplied APK is also available as [`LANCHAT.apk`](LANCHAT.apk).

## Source and project

The original APK contains compiled app code and resources; it does not preserve the original Android Studio project, exact Kotlin files, Gradle history, or signing key. The root [`app/`](app/) folder holds JADX output for the app-specific classes and decoded resources. Decompiled files may be incomplete and are provided as reference material.

The [`android-project/`](android-project/) folder is a buildable Kotlin and Jetpack Compose Android Studio project based on the recovered APK, protocol evidence, and database information. Its source compiles and the included JVM test suite passes. It can differ from the original app and is not feature complete: voice calling is not functional, and group/file behavior still needs physical two-phone checks.

## How LANCHAT works

The recovered app is designed for nearby devices on the same Wi-Fi network, without a cloud message server:

1. Android Network Service Discovery advertises and finds LANCHAT devices on the local network.
2. Devices open direct TCP connections and exchange a handshake.
3. The recovered protocol sends length-prefixed JSON packets. The app code uses P-256 ECDH, SHA-256 key derivation, and AES-GCM for session packets.
4. Each phone stores conversations and related state in a local Room database.

Recovered packet types include contacts, groups, file transfers, and voice. A packet type in an APK does not prove every related user flow is complete or interoperable on phones. The old handshake’s identity verification is not established by the recovered code, so this repository does not claim an audited, authenticated end-to-end security design.

## Build from source

Requirements: JDK 17 and Android SDK Platform 34. Open `android-project/` in Android Studio, or run from that directory:

```powershell
./gradlew.bat assembleDebug
```

The output is `android-project/app/build/outputs/apk/debug/app-debug.apk`. The checked-in APK was generated from this project. Unit tests can be run with `./gradlew.bat testDebugUnitTest`.

## Repository layout

| Path | Contents |
| --- | --- |
| `android-project/` | Buildable Kotlin Android Studio project and Gradle wrapper |
| `downloads/LANCHAT-V2-debug.apk` | Installable debug-signed Android package |
| `app/src/main/java/com/saketh/lanchat/` | Recovered app-specific classes |
| `app/src/main/res/` | Decoded Android resources |
| `recovery-notes/` | APK analysis, protocol, database, UI, source audit, and test reports |
| `LANCHAT.apk` | Original APK supplied for recovery |
| `CONTRIBUTING.md` | Guidance for source and documentation changes |

## Author

**Saketh Vedullapalli** · [sakethvedullapalli@gmail.com](mailto:sakethvedullapalli@gmail.com)

## License

No open-source license is currently provided. All rights remain with the respective rights holders. Do not assume permission to redistribute or reuse the APK, source, or assets based on their presence in this repository.
