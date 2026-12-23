# LANCHAT V2

**Private messaging over local Wi-Fi.** This project includes the Android app, its source materials, technical notes, and an installable APK.

## Download

[Download LANCHAT.apk](https://github.com/sakethvvv/LANCHAT-V2-Recovered/raw/refs/heads/main/downloads/LANCHAT.apk)

Install the APK on Android. If prompted, allow installs from the browser or file manager used to open it.

## Project

Open [`android-project/`](android-project/) in Android Studio. The app discovers nearby LANCHAT devices on the same Wi-Fi network, connects directly, and stores conversations on the phone. The project includes messaging, contacts, group and file transfer flows. Device-to-device behavior should be checked on the phones and network where you plan to use it.

The [`app/`](app/) directory contains app classes and Android resources for reference. The supplied older package is preserved as [`LANCHAT-original.apk`](LANCHAT-original.apk).

## Build

Requirements: JDK 17 and Android SDK Platform 34. From `android-project/`, run:

```powershell
./gradlew.bat assembleDebug
```

The APK is created at `android-project/app/build/outputs/apk/debug/app-debug.apk`. Unit tests can be run with `./gradlew.bat testDebugUnitTest`.

## Repository layout

| Path | Contents |
| --- | --- |
| `android-project/` | Android Studio project and Gradle wrapper |
| `downloads/LANCHAT.apk` | Installable Android app |
| `app/src/main/` | App classes and Android resources |
| `recovery-notes/` | Technical reports and reference notes |
| `LANCHAT-original.apk` | Supplied earlier package |

## Author

**Saketh Vedullapalli** · [sakethvedullapalli@gmail.com](mailto:sakethvedullapalli@gmail.com)

## License

No open-source license is provided. All rights remain with the respective rights holders.

