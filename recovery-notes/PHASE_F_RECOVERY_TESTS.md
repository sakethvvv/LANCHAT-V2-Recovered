# Phase F Real-Device Recovery Tests

## Verification command

Run with JDK 17:

```powershell
Set-Location C:\antigravity project\lanchat-vs\source
$env:JAVA_HOME="C:\Program Files\Java\jdk-17"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
.\gradlew.bat clean testDebugUnitTest assembleDebug lintDebug --rerun-tasks
```

## Historical automated result

The totals below are from an earlier source state and must not be presented as the current result.

- **BUILD SUCCESSFUL**
- Unit tests: **19 passed, 0 failed, 0 errors, 0 skipped**
- Debug APK: `source/app/build/outputs/apk/debug/app-debug.apk`
- APK size: **10,871,200 bytes**
- Lint: **47 warnings, 0 errors**
- Original APK SHA-256: `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`
- Connected ADB devices: **none**

## Current workspace check (2026-12-23)

- `testDebugUnitTest assembleDebug lintDebug` completed successfully before the additional v6 migration regression test was added.
- After adding that test, the v6-to-v7 migration test passed and preserved a conversation and queued message. A complete suite rerun then had **22 tests with 1 intermittent messaging failure** (`boundedEventChannelDeliversBurstWithoutDroppingMessages`, `NoSuchElementException`); a separate retry-state messaging test also failed once and passed when run alone.
- Current build APK from the successful requested command: 10,922,474 bytes at `source/app/build/outputs/apk/debug/app-debug.apk`.
- Lint: **47 warnings, 0 errors**.
- `adb devices -l` remains empty. Two-phone reconnect, offline queue replay, ACK-loss/deduplication, and background/process tests remain **NOT RUN**.

## Regression coverage

The stale reconnect regression now verifies that a non-preferred initiator replaces an earlier stale preferred session and receives a new session generation.

Additional existing regression coverage includes:

- Disconnection and reconnection
- Network-loss session closure
- Incoming reconnect replacing stale sessions
- Preferred reconnect replacing an earlier preferred session
- Failed/offline queue persistence
- Manual retry preserving the original message ID
- Retry of `FAILED` and `QUEUED` messages
- `DELIVERED` and active `SENDING` retry no-op behavior
- Matching ACK processing
- Duplicate incoming message prevention
- 72-message burst transport
- Room migration and reopen
- Packet codec and malformed packet handling

## Physical-device tests

**NOT RUN** because `adb devices -l` returned no attached devices.

Not claimed as passed:

- Two-phone NSD discovery after Wi-Fi loss and restoration
- Bidirectional reconnect
- Manual retry of a persisted failed message
- Original APK interoperability
- OEM-specific NSD, multicast, socket, or background-network behavior
- Small-screen/keyboard UI behavior

The local TCP and Room tests verify stale-session replacement and message recovery mechanics. They do not replace the two-phone test.
