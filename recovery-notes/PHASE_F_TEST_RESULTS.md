# Phase F - Test Results

## Automated verification

Command run from `source/`:

```powershell
.\gradlew.bat testDebugUnitTest assembleDebug lintDebug
```

Result: **BUILD SUCCESSFUL**.

- Unit tests: **15 passed, 0 failed, 0 errors, 0 skipped**.
- Debug APK: assembled successfully (`source/app/build/outputs/apk/debug/app-debug.apk`, 10,922,474 bytes).
- Lint: **47 warnings, 0 errors**. The warning set is unchanged from the Phase E report: dependency/tooling age, lint registry compatibility, target SDK, and missing application icon. No lint findings were reported in the Phase F messaging, database, navigation, or chat screen files.
- A non-fatal Android SDK XML v4 compatibility warning may be printed by the installed SDK tooling.

Coverage added:

- `MessagePacketCodecTest`: recovered type-5/type-6 JSON fields, round trips, invalid status, wrong packet type, and missing timestamp.
- `MessageRepositoryTest`: insert-once receive handling, duplicate conflict rejection, unread/preview updates, chronological ordering, and recovery of interrupted sends.
- `LanChatDatabaseMigrationTest`: migration preserves an existing conversation, adds the message table, and retains messages after database reopen.
- `DirectMessagingCoordinatorTest`: localhost encrypted transport queues while offline, delivers after connection, persists before acknowledgement, resumes queued delivery after reconnect, ignores retry on `DELIVERED`/`SENDING`, retries `FAILED` with the original stored ID, and delivers a 72-message burst across the bounded (64-event) transport channel without dropping messages.

## Phase F independent audit fixes (2026-12-23)

- Verified type-5 `CHAT_MESSAGE`, type-6 `MESSAGE_ACK`, and `ConnectionManager.acknowledgeMessage(peerDeviceId, messageId, ...)` directly against `recovered/resources/raw/classes11.dex` using `dexdump`.
- Replaced `Channel.UNLIMITED` in `PeerConnectionManager` with a bounded `Channel(capacity = 64)` (`BufferOverflow.SUSPEND`) for backpressure under bursts.
- Serialized `DirectMessagingCoordinator.retryMessage` under the per-peer delivery mutex (skipping `DELIVERED` and `SENDING`) and hid the `Retry` button while a message is `SENDING` in `ChatScreen`.
- Preserved `ChatViewModel` transient send/retry errors across `combine(...)` flow emissions and added a `Dismiss` action to the error card in `ChatScreen`.

Existing Phase E tests for frame handling, crypto compatibility/tamper rejection, and peer connect/disconnect/reconnect also pass.

## Physical-device tests

**Not run.** `adb devices -l` reported no attached Android devices. Therefore this phase does not claim that the following have passed on physical phones:

- Original-APK interoperability.
- Discovery and message exchange across two phones on Wi-Fi without internet.
- OEM-specific NSD, multicast, background, or Wi-Fi behavior.
- User-visible layout and keyboard behavior on small/large devices.

The localhost coordinator test verifies the application packet path and persistence/acknowledgement flow, but is not a substitute for those device tests.

## Integrity and scope checks

- The original APK SHA-256 remains `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`.
- No recovered source or decompiled resource was modified.
- No networking, identity, or encryption code outside Phase E's `PeerConnectionManager`/runtime integration was replaced.
- No contacts, groups, file-transfer, or voice feature was represented as implemented.

See [`PHASE_F_MESSAGING.md`](./PHASE_F_MESSAGING.md) for the protocol and architecture details.
