# LANCHAT V2

**Android messaging over local Wi-Fi.** This repository contains the recovered old APK source archive, a buildable Kotlin/Jetpack Compose reconstruction project, and a debug APK you can download and install.

## Download the Android app

[Download LANCHAT V2 debug APK](https://github.com/sakethvvv/LANCHAT-V2-Recovered/raw/refs/heads/main/downloads/LANCHAT-V2-debug.apk)

This is a debug-signed, installable build of the reconstruction. Android may ask you to allow installation from the app you used to download it. Its application ID is `com.saketh.lanchat.rebuilt`, so it can install beside the old app. It is not a Play Store release or a full feature-parity clone yet: the rebuild is still in progress, voice calling is not functional, and group/file flows need further completion and two-phone validation. The original APK is kept separately at [`LANCHAT.apk`](LANCHAT.apk).

## Project status

The old APK did not contain its original Android Studio project. The `app/` folder at the repository root is JADX decompilation output: useful for studying the old implementation, but not the original Kotlin/Compose source and not itself a buildable Android project.

The buildable Android Studio project is under [`android-project/`](android-project/). It is a Kotlin reconstruction informed by the old APK’s recovered behavior and protocol notes. It builds successfully, but it is not a byte-for-byte rebuild of the old APK and is not feature complete. Physical two-phone compatibility and every legacy feature have not been verified; see [recovery and validation limits](PHASE_F_RECOVERY_AUDIT.md) and [`android-project/DEPENDENCIES.md`](android-project/DEPENDENCIES.md).

## How LANCHAT works

The recovered design is local-first and does not use a cloud message server:

1. Android Network Service Discovery advertises and finds LANCHAT devices on the same Wi-Fi network.
2. Devices open direct TCP connections and exchange a handshake.
3. The packet protocol sends length-prefixed JSON messages. The recovered code uses P-256 ECDH, SHA-256 key derivation, and AES-GCM for session packets.
4. Each phone keeps its conversations and related state in a local Room database.

The old APK’s packet catalogue includes contacts, groups, file transfers and voice packets. Their existence in recovered bytecode does not prove that the reconstruction fully implements or interoperates with all of them. The handshake’s identity verification is also not established by the recovered code, so this project does not claim an audited, authenticated end-to-end security design.

## Build from source

Requirements: JDK 17 and Android SDK Platform 34. Open `android-project/` in Android Studio, or run from that directory:

```powershell
./gradlew.bat assembleDebug
```

The APK will be at `android-project/app/build/outputs/apk/debug/app-debug.apk`. The checked-in APK is the build output from this project. Unit tests are in `android-project/app/src/test/`; run them with `./gradlew.bat testDebugUnitTest`.

## Repository layout

| Path | Purpose |
| --- | --- |
| `android-project/` | Buildable Kotlin Android reconstruction and Gradle wrapper |
| `downloads/LANCHAT-V2-debug.apk` | Installable debug build |
| `app/src/main/java/` | Decompiled old APK source archive |
| `app/src/main/res/` | Decoded old APK resources |
| `LANCHAT.apk` | Original APK supplied for recovery |
| `FEATURES.md` | Recovered old-app feature inventory and evidence limits |
| `ARCHITECTURE.md` | Recovered old-app architecture notes |
| `PHASE_C_NETWORK_PROTOCOL.md` | Reconstructed LAN protocol notes |
| `PHASE_C_DATABASE_MAPPING.md` | Recovered database schema and migration notes |
| `PHASE_F_RECOVERY_AUDIT.md` | Reconnection investigation and test limits |
| `CONTRIBUTING.md` | Guidance for documentation and reconstruction changes |

## Author

**Saketh Vedullapalli** · [sakethvedullapalli@gmail.com](mailto:sakethvedullapalli@gmail.com)

## License

No open-source license is currently provided. All rights remain with the respective rights holders. Do not assume permission to redistribute or reuse the APK, source, or assets based on their presence in this repository.
