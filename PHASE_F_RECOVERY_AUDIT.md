# Phase F Real-Device Recovery Audit

## Historical report correction

An earlier draft of this audit described a two-phone Wi-Fi failure as physically observed. That claim is unsupported: the later Phase F test report records that `adb devices -l` showed no attached devices and explicitly says physical-device tests were not run. Treat the two-phone narrative below as an unverified diagnostic hypothesis, not a confirmed physical reproduction.

## Candidate root cause (not physically confirmed)

`PeerConnectionManager.connect()` reused a connected session solely when it matched the legacy preferred connection direction. It did not require the socket to be fresh.

The non-preferred or stale incoming session could therefore satisfy the fast path and return `true` without opening a new TCP connection or replacing the stale socket. The actual retry then selected the stale registered session, wrote failed, and marked the persisted message `FAILED`.

If reproduced, the suspected defect is in session selection, not the Room message ID, packet codec, or delivery acknowledgement. JVM tests alone do not establish that this was the cause on a phone.

## Implemented mitigation

The session fast path now requires both:

1. The preferred-direction session is connected.
2. The session is not stale according to `lastReceivedAt` and the stale-session threshold.

If a connected session is stale, `connect()` continues to `connectBlocking()` and establishes a new session. `installSession()` also replaces stale or superseded sessions by session identity and generation, while `closeSession()` only removes the exact old session instance.

No protocol, encryption, Room schema, migration, message ID, or acknowledgement status changed. This mitigation is source-reviewed and JVM-tested; it is not physically validated.

## State and network behavior reviewed

- Failed messages remain in Room with their original UUID.
- Manual retry preserves the original ID.
- Retry rejects only `DELIVERED` and active `SENDING` states.
- `FAILED` and `QUEUED` can enter `SENDING`, then `SENT`, or return to `FAILED`/`QUEUED`.
- `DELIVERED` is still assigned only after a matching type-6 acknowledgement.
- Network loss is intended to close registered sessions and pause discovery.
- Network availability restarts NSD registration/discovery.
- Reconnection triggers new session generation and queue draining.
- ACK handling is peer-and-ID specific.
- Duplicate incoming packets remain idempotent.

## Diagnostic changes retained

The existing structured `Log.i`, `Log.d`, and `Log.w` calls distinguish peer ID, session generation, socket lifecycle, message ID, state transitions, frame writes, and ACK processing. They do not log plaintext text, private keys, or secret material.

## Files changed for the mitigation

- `android-project/app/src/main/java/com/saketh/lanchat/network/PeerConnectionManager.kt`
- `android-project/app/src/test/java/com/saketh/lanchat/network/PeerConnectionManagerTest.kt`
- `recovery-notes/PHASE_F_RECOVERY_AUDIT.md`
- `recovery-notes/PHASE_F_RECOVERY_TESTS.md`
- `recovery-notes/RECOVERY_LOG.md`

## Remaining limitations

- No Android phone was attached to ADB during the final verification.
- JVM/TCP tests prove stale-session replacement and queue behavior locally; they do not prove physical NSD or Wi-Fi behavior.
- Emulator or two-phone tests are still required for OEM NSD, multicast, background network transitions, socket reuse, and battery/network behavior.
