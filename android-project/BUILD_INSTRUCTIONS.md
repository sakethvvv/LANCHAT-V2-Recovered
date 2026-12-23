# Build LANCHAT V2

## Requirements

- JDK 17
- Android SDK Platform 34
- Android SDK Build Tools 34.0.0
- Internet access for the first Gradle dependency download

The project includes the Gradle wrapper, so a separate Gradle installation is not required.

## Open in Android Studio

Open this `android-project/` directory as an existing Android Studio project. Install Android SDK Platform 34 and Build Tools 34.0.0 from SDK Manager if needed. Android Studio can configure the SDK path locally; `local.properties` is intentionally not checked in.

## Build and install

From this directory, build the debug APK:

```powershell
./gradlew.bat assembleDebug
```

The output is `app\build\outputs\apk\debug\app-debug.apk`.

To install on a phone connected with USB debugging enabled:

```powershell
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

The app uses application ID `com.saketh.lanchat.rebuilt`, so it installs separately from the old app. This debug build uses the standard Android debug signing certificate. A production release needs a stable private signing key and a configured release build; no private signing key is included.

## Unit tests

Run the current JVM unit tests with:

```powershell
./gradlew.bat testDebugUnitTest
```

Tests cover selected database migrations, packet framing/codecs, legacy crypto behavior, messaging and reconnect state. They do not replace two-phone tests for Android NSD, OEM Wi-Fi behavior, background lifecycle, or complete feature interoperability.

## Troubleshooting

- If Gradle reports an unsupported Java version, select JDK 17 in Android Studio or set `JAVA_HOME` to a JDK 17 installation.
- If Gradle cannot find the Android SDK, use Android Studio SDK Manager or set `ANDROID_SDK_ROOT` to the local SDK directory.
- The first build downloads Android Gradle Plugin and library dependencies. Retry after network access is available if dependency resolution fails.
- Keep signing credentials, keystores, local databases, and personal chat data out of version control.
