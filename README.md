# LANCHAT V2 — recovered source archive

**Private messaging over a local Wi-Fi network.** This repository preserves source and Android resources recovered from the original LANCHAT APK, with notes explaining the app’s design and network behavior.

> **Recovery status:** This is JADX decompilation output, not the original Android Studio project. It is an archival source reference and is not currently a guaranteed buildable project. The original Kotlin/Compose code, exact Gradle setup, signing keys, and other files that were not packaged in the APK cannot be reconstructed byte-for-byte.

## What LANCHAT does

LANCHAT is designed for nearby Android devices on the same Wi-Fi network. It does not require an internet connection or a cloud account for local communication.

- Finds nearby LANCHAT devices with Android Network Service Discovery (NSD).
- Connects peers directly over TCP and exchanges messages with delivery acknowledgements.
- Supports contact requests, group invitations and administration, group messages, and message deletion.
- Offers file transfers in chunks with transfer state and SHA-256 verification support.
- Includes voice-call signaling and audio-frame packet types.
- Stores conversations, messages, groups, transfers, and call history in a local Room database.
- Uses P-256 ECDH, SHA-256 key derivation, and AES-GCM for the recovered session-encryption flow.

These are features identified in the recovered implementation. Their presence in decompiled code does not guarantee every flow works in a rebuilt app or on every Android device.

## How it works

1. **Discovery:** Each device advertises a `_lanchat._tcp.` service and browses for other LANCHAT devices on the local network.
2. **Connection:** A discovered peer’s service record provides its device ID, display name, public key, and TCP port. Devices establish a direct TCP connection and exchange a handshake.
3. **Protected packets:** The recovered code derives a session key from the peers’ P-256 key material. After the handshake, packets use AES-GCM. The protocol uses a length-prefixed JSON frame and numeric packet types.
4. **Local storage:** Room stores chats and related state on each phone. Messages, group operations, and file transfers are sent device-to-device; there is no central message server in the recovered design.

**Security note:** The recovered handshake’s identity verification is not established by the available code. Encryption is present, but this archive does not claim authenticated end-to-end identity or a security audit. See [network protocol notes](PHASE_C_NETWORK_PROTOCOL.md).

## Repository contents

| Path | Contents |
| --- | --- |
| `app/src/main/java/com/saketh/lanchat/` | Decompiled application classes and resources references |
| `app/src/main/res/` | Decoded Android resources |
| `app/src/main/AndroidManifest.xml` | Decoded manifest |
| `LANCHAT.apk` | The supplied original APK used for recovery |
| `FEATURES.md` | Recovered feature inventory and limits |
| `ARCHITECTURE.md` | App layers and component relationships |
| `PHASE_C_NETWORK_PROTOCOL.md` | Reconstructed discovery, framing, packets, and handshake |
| `PHASE_C_DATABASE_MAPPING.md` | Recovered Room schema and migration notes |
| `PHASE_F_RECOVERY_AUDIT.md` | Reconnect investigation and verification limits |

## Build and run

This archive does not include a verified Gradle project configuration. Decompiled Kotlin/Compose bytecode is rendered as Java-style source by JADX, and some methods may be incomplete or fail to compile. For that reason, there is no reliable Android Studio build command for this folder yet.

To continue development, create a clean Android project and port the recovered behavior into Kotlin, using the protocol and database notes as references. Validate compatibility against the original APK on two devices before relying on packet-level behavior. No signing keys or private credentials are included.

## Recovery details

- Source APK SHA-256: `46B57CE15E0F71531BE142B191889ABB0EBA16E89E56AC35A8384BA3ABE1EFEA`
- Decompiled with JADX; see the audit notes for known decompilation limitations.
- The original APK is included here for traceability and local comparison.
- This repository does not contain the original authoring project or private signing material.

## Author

**Saketh Vedullapalli** · [sakethvedullapalli@gmail.com](mailto:sakethvedullapalli@gmail.com)

## License

No open-source license is currently provided. All rights remain with the respective rights holders. Do not assume permission to redistribute or reuse the APK, source, or assets based on their presence in this repository.
