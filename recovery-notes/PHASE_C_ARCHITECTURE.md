# Phase C - Reconstructed Architecture and Workflows

## Evidence boundaries

**Directly recovered:** application/service ownership, navigation routes,
DataStore key roles, Room v6 schema, packet numeric codes and JSON object shapes,
NSD type/name/attributes, socket framing, and the cryptographic primitives.

**Partially recovered:** repository workflow ordering, retries, group fan-out,
contact decisions, voice state transitions, and sender-side file-transfer
coroutine. These contain generated coroutine code or JADX errors.

**Not recovered:** original Kotlin source, build declarations, a complete
protocol specification, authoritative device authentication, or runtime
two-device test results. This document records evidence and flags inference; it
does not claim the original app was bug-free.

## Components and ownership

```mermaid
flowchart TD
    Activity[MainActivity] --> App[LanChatApp: lazy app graph]
    Activity --> Service[LanChatService: foreground lifetime]
    Service --> Repo[LanChatRepository]
    App --> DB[Room v6: five DAOs / seven tables]
    App --> Prefs[UserPreferencesRepository / DataStore]
    App --> Crypto[CryptoManager]
    App --> TCP[ConnectionManager]
    App --> NSD[NsdDiscoveryManager]
    App --> Transfer[FileTransferManager]
    Repo --> DB
    Repo --> Prefs
    Repo --> TCP
    Repo --> NSD
    Repo --> Transfer
    Repo --> Crypto
    Repo --> Voice[LanVoiceAudioEngine]
    Repo --> Alerts[LanChatAlerts]
    Repo --> UI[Compose screens / ViewModels / Navigation]
    TCP --> Crypto
    TCP --> Peer[PeerSocketConnection]
    TCP --> Packets[NetworkPacket / PacketType]
    NSD --> PeerModel[Peer]
    UI --> Repo
```

`LanChatApp` constructs dependencies lazily and supplies application-scoped
coroutine work. `MainActivity` starts the service, reads theme/onboarding state,
and renders the navigation host. The foreground service calls repository
initialization. The repository exposes database and network state as Flows and
collects incoming manager events to persist state and update UI-facing flows.

## Workflow reconstruction

### A. Application startup

1. Android creates `LanChatApp`; its `onCreate()` is effectively empty.
2. `MainActivity` obtains lazy dependencies and starts `LanChatService`.
3. Activity observes saved theme and onboarding completion; route is onboarding
   until complete, otherwise home.
4. `LanChatService` establishes a foreground notification and invokes
   `LanChatRepository.initialize()`.
5. Initialization is guarded by a mutex, gets/persists a UUID device ID, reads
   the display name, starts TCP listening on **8888**, advertises that service,
   begins NSD discovery, and updates diagnostics.
6. Repository construction also launches collectors for incoming messages,
   acknowledgements, contacts, groups, transfers, connection status, and calls.

The settings model has a persisted listening-port value, but the recovered
`initialize()` call passes literal `8888` to both TCP and NSD. Whether another
path applies the preference is not established; do not assume settings change
the active server port.

### B. User profile creation

DataStore `lanchat_settings` persists a device ID, display name, theme,
listening-port preference, and onboarding-complete flag. Device ID is generated
as a UUID on first use. The default display name is derived from a sanitized,
truncated `Build.MODEL` plus a random four-digit suffix. Onboarding collects/
sets profile preferences and completion state; the precise initial screen
sequence is UI evidence rather than a network operation. No account/server
identity was found.

### C–E. Discovery, TCP, and peer identification

1. Each device registers an Android NSD service of type `_lanchat._tcp.` with a
   `LANCHAT-` service-name prefix and TXT attributes `deviceId`, `displayName`,
   and Base64 `publicKey`; the service record contains the TCP port.
2. Discovery resolves the advertised host and port, constructs a `Peer`, and
   publishes the current peer list. A fallback attempts to parse the service
   name; a manual-IP peer path is also present.
3. One TCP `ServerSocket` accepts sockets concurrently. Outgoing connection
   attempts have a 5-second connect timeout. A 15-second socket timeout covers
   the handshake; it is cleared after handshake. `TCP_NODELAY` and keepalive
   are enabled.
4. Both endpoints compare device-ID strings lexicographically. The greater ID
   prefers the outgoing side; per-peer mutexes reduce duplicate connection
   attempts and a replacement routine keeps a selected live connection.
5. The handshake advertises device ID, display name, public key, listening port,
   and protocol version (default 1). The response advertises device ID, name,
   public key, and `accepted`. The incoming side visibly sends `accepted=true`
   after parsing the handshake and deriving a session key.
6. Device ID and public key are supplied by the peer, not authenticated by a
   signature or challenge in the recovered handshake. A user-visible
   fingerprint-verification flag exists, but the cryptographic binding and
   enforcement path are not established.

```mermaid
sequenceDiagram
    participant A as Device A (greater device ID)
    participant NSD as Android NSD
    participant B as Device B (TCP server)
    A->>NSD: discover _lanchat._tcp.
    B->>NSD: register LANCHAT-name + ID/name/key + port
    NSD-->>A: resolved host, port and attributes
    A->>B: TCP connect (5 s timeout)
    A->>B: plaintext frame marker 0: HANDSHAKE JSON
    B->>B: parse peer-supplied ID/key; derive cached ECDH key
    B-->>A: plaintext frame marker 0: HANDSHAKE_ACK accepted=true
    A->>A: derive cached ECDH key
    Note over A,B: Subsequent packet frames use AES-GCM marker 1
    A->>B: encrypted JSON packet
    B-->>A: encrypted ACK / PONG / response
```

### F–H. Key exchange and one-to-one messaging

`CryptoManager` generates an EC keypair on `secp256r1`, stores the encoded key
files in the app-private files directory, and advertises the public key in NSD
and handshake JSON. Both sides use ECDH, hash the generated shared-secret bytes
once with SHA-256, and use that 32-byte result as an AES key. There is no
recovered HKDF, salt, transcript binding, or key-confirmation message.

The repository constructs/persists an outgoing message, attempts to establish
the peer connection, sends a `CHAT_MESSAGE` packet through `ConnectionManager`,
and tracks the `MESSAGE_ACK` status. On receipt, `ConnectionManager` converts a
chat packet to a domain message and emits it; repository collectors persist the
incoming message and acknowledge it. The exact send/retry state transitions
are partly obscured by decompilation errors.

The repository and database are local. Chat, ACK, delete, contact, group,
transfer and call signaling data travel directly over the peer TCP connection;
no central server was identified. There is no recovered internet relay.

### I. Group messaging

`createGroup()` validates a nonempty name and at least one selected peer,
creates a UUID group ID, records a local admin member, and prepares group
membership/invitation data. Group invitation/message/ack packet types and a
per-message/per-recipient delivery table are present. Repository operations
persist group and member state and track deliveries. No independent group
encryption key or group cryptographic handshake was recovered; visible packet
transport uses the same per-peer connection/session machinery. Exact fan-out,
retry and role-enforcement behavior require two-or-more-peer tests.

### J. Contact requests

Contact requests and decisions are packet types. `ConnectionManager` checks that
the sender ID inside contact request/decision packets matches the connected
peer ID before emitting them. Conversations store a `contactStatus`; the
repository has accept/decline/block-related paths and the UI exposes a request
screen. In the visible incoming-request path, a `BLOCKED` peer is explicitly
rejected and acknowledged, while other status branches store/request decisions.
Because contact handlers include damaged coroutine output and a surprising
automatic-decision branch, exact “pending versus auto-accept” semantics remain
unresolved.

Contact acceptance is a product-level peer state, not proof of cryptographic
identity. `isVerified` and displayed fingerprints are separate persisted/UI
concepts.

### K. File transfer

The sender selects a SAF URI, computes SHA-256 and size, persists a transfer,
sends a metadata offer, and waits for acceptance. The sender then streams chunks
and persists progress; sender-side coroutine logic is not recoverable as valid
Java. The receiver validates transfer ownership, expected sequential chunk
index, nonempty chunk length (at most 262,144 decoded bytes), and total declared
size before writing. On completion, it finalizes the destination and compares
the computed hash with the offered/completion hash before marking success. A
2 GiB ceiling is indicated by the receiver guard/manager constants. Files move
over the existing encrypted TCP session as JSON/Base64 packet data; there is
no separate file-transfer socket in the recovered design.

### L. Voice signaling and audio

Call signaling and audio are packet types carried over the TCP connection.
Repository state stores incoming/outgoing call phases, sends call signals,
updates a call log, and starts/stops `LanVoiceAudioEngine`. The engine uses
platform `AudioRecord`/`AudioTrack`, 16 kHz PCM16 mono, and a 640-byte capture
frame (20 ms at that format). The voice-audio packet carries call ID, sender
device ID, sequence, and Base64 PCM bytes. No codec, jitter buffer, NAT
traversal, WebRTC, or separate real-time transport was found. Voice state
machines and some buffer-size logic are damaged in JADX output.

## Recovered versus designed

| Classification | Items |
| --- | --- |
| Directly recovered | Namespace/application ID, service ownership, route names, DataStore name/fields, Room v6 tables and migrations, NSD service type/attributes, TCP framing constants, packet codes, visible crypto primitives, voice format constants. |
| Partially recovered | Retry/backoff, receive-loop dispatch, contact status transitions, group fan-out/authorization, sender transfer lifecycle, voice call state machine, shutdown/reconnection. |
| Missing | Original Kotlin source/build declarations, trustworthy complete call traces for all 261 JADX errors, runtime LAN interoperability results, signed identity/key confirmation, explicit protocol specification. |
| New design required (not yet implemented) | Testable typed protocol layer, explicit error surfaces, authenticated peer/key pinning strategy, migration/data import decision, permission/lifecycle policy, regression tests. |

## Compatibility and security risks

- New application ID `com.saketh.lanchat.rebuilt` permits side-by-side installation
  with `com.saketh.lanchat.debug`; Android app sandbox data and database files
  are separate. Room schema similarity does not transfer app-private data.
- NSD attribute limits, Android multicast behavior, and foreground-service
  requirements vary by OS/device and need runtime verification.
- Existing peers depend on packet numeric codes, JSON field names, frame markers,
  key derivation, and AES-GCM byte layout. Changing any of them breaks
  interoperability unless negotiated/versioned.
- The observed unauthenticated ECDH handshake permits an active network
  intermediary to substitute keys unless users authenticate fingerprints by an
  out-of-band trusted process. The `isVerified` value alone does not repair the
  handshake unless its enforcement is demonstrated.
- The receive-loop null-check and several state-machine methods cannot be safely
  reproduced from JADX output. Do not silently “fix” or imitate them without
  DEX/runtime confirmation.
