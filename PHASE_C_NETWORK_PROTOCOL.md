# Phase C - Network Protocol Recovery

## Evidence boundaries

Recovered from `ConnectionManager`, `NetworkPacket`, `PacketType`,
`NsdDiscoveryManager`, `PeerSocketConnection`, and repository call sites. The
format below is the strongest description supported by those files; it is
not a substitute for packet captures or two-device compatibility tests.
The receive-loop conditional was subsequently checked against the APK's DEX in
Phase E; the DEX evidence is recorded below.

## Discovery and TCP lifecycle

- Android `NsdManager` advertises and browses service type `_lanchat._tcp.`.
- Advertised name is `LANCHAT-<displayName>-<deviceId>`. Service attributes
  include UTF-8 `deviceId`, `displayName`, and Base64 `publicKey`; the NSD
  service record includes the TCP port.
- Resolved `NsdServiceInfo` supplies the peer host and port. If an ID attribute
  is missing, the implementation attempts to recover ID/name from the service
  name; a manual-IP peer path also exists.
- Repository initialization uses port 8888 for server and advertising, even
  though a listening-port preference is stored.
- `ConnectionManager` binds a reusable `ServerSocket` and handles accepted
  sockets in concurrent IO coroutines. Outgoing connection timeout is 5,000 ms;
  handshake socket timeout is 15,000 ms. Once accepted, sockets use
  `TCP_NODELAY` and keepalive and clear the read timeout.
- The device ID string comparison defines a preferred direction: the
  lexicographically greater ID initiates outgoing connections. Per-peer mutexes
  serialize connection attempts; a replacement method arbitrates live socket
  state. Exact reconnect/backoff strategy is not recoverable with confidence.
- A heartbeat coroutine sends pings every 30,000 ms; a peer is considered
  timed out after 95,000 ms without a pong. Exact behavior under a blocked read
  and whether every ping write is synchronized are not established here.

## Frame format

Each record is sent with `DataOutputStream` and read with
`DataInputStream.readFully`:

```text
int32_be payloadLength
uint8  marker
byte[] payload[payloadLength]
```

`writeInt` uses Java big-endian ordering. The length counts payload bytes only,
not the four-byte length field or marker. The recovered `readFrameLength`
requires `1 <= payloadLength <= 1,048,576` bytes. Payload bytes are followed by
a single marker:

| Marker | Meaning on send | Payload |
| --- | --- | --- |
| `0` | Handshake / handshake acknowledgement | UTF-8 JSON packet, plaintext |
| `1` | Normal established-session packet | AES-GCM output: 12-byte IV prefix + ciphertext + 16-byte tag |

The listener decrypts when marker is `1`; otherwise it passes the bytes to the
JSON parser as plaintext. The handshake code reads and discards the marker
without checking that it is `0`. These lax marker checks are observed in
decompiled code and must not be mistaken for a desirable parser contract.

`sendPacket` serializes `NetworkPacket.toJson().toString()` to UTF-8, encrypts
using the cached peer session key, writes length + marker `1` + payload, flushes,
and synchronizes writes on the connection. Handshake code writes marker `0`
directly.

## Packet catalogue

Packet code is the integer JSON field `type`. The following codes and packet
classes are recovered from `PacketType` and the `NetworkPacket` dispatch
switch. These are wire compatibility identifiers.

| Code | Packet class | Purpose / visible field evidence |
| ---: | --- | --- |
| 1 | `HANDSHAKE` | Device ID, display name, public key, port, protocol version (default 1). |
| 2 | `HANDSHAKE_ACK` | Device ID, display name, public key, accepted boolean. |
| 3 | `PING` | Heartbeat request. |
| 4 | `PONG` | Heartbeat response. |
| 5 | `CHAT_MESSAGE` | Message ID, sender device ID, text, timestamp. |
| 6 | `MESSAGE_ACK` | Message ID / delivery result. |
| 7 | `FILE_OFFER` | Transfer ID, sender, file name/size, MIME type, SHA-256. |
| 8 | `FILE_RESPONSE` | Transfer ID, sender, accepted boolean. |
| 9 | `FILE_CHUNK` | Transfer ID, zero-based chunk index, last-chunk flag, Base64 chunk bytes. |
| 10 | `FILE_COMPLETE` | Transfer ID, SHA-256, success boolean. |
| 11 | `DISCONNECT` | Peer disconnect control packet. |
| 12 | `GROUP_INVITE` | Group identity/name/admin and member payloads/invitation state. |
| 13 | `GROUP_MESSAGE` | Group/message/sender identity, text and timestamp. |
| 14 | `GROUP_ACK` | Group/message/sender acknowledgement and acceptance state. |
| 15 | `CONTACT_REQUEST` | Sender identity, display name, request/message identity, text/time. |
| 16 | `CONTACT_DECISION` | Sender identity and accept/decline decision. |
| 17 | `DELETE_MESSAGE` | Message deletion request and sender/request identifiers. |
| 18 | `MESSAGE_DELETE_ACK` | Deletion acknowledgement and sender/request identifiers. |
| 19 | `VOICE_CALL_SIGNAL` | Call ID, sender identity and call action/state. |
| 20 | `VOICE_AUDIO_FRAME` | Call ID, sender ID, sequence and Base64 PCM bytes. |

The exact required/optional JSON keys should be locked down with fixtures from
the serializer methods before implementing a compatible parser. The above
summarizes class fields; it does not infer undocumented optional/default-field
rules.

## Handshake and peer identity

Initiator opens TCP, sends plaintext `HANDSHAKE`, and waits for a plaintext
`HANDSHAKE_ACK`. The incoming handler parses the handshake, derives a session
key from the supplied device ID/public key, sends `accepted=true` with its own
ID/name/public key, then registers the socket and starts its receive loop. The
outgoing side checks the response class and accepted flag, derives its session
key from the ACK public key, then starts its receive loop.

Visible code does not compare the ACK device ID to the requested peer ID, check
the handshake protocol version, perform a key-confirmation exchange, or
cryptographically bind the public key to the device ID. `isVerified` exists in
the conversation model/UI, but enforcement against changed keys is not
established. Accordingly, this is encrypted transport with an unverified
handshake, not proven authenticated end-to-end identity.

## Acknowledgements, errors, and recovery

- A received chat message becomes a domain `Message`; repository code persists
  and acknowledges it. Outgoing message status is updated from the message
  acknowledgement event.
- Group messages have a group acknowledgement and per-recipient delivery rows.
- File offers have accept/reject responses and a completion packet. No
  per-chunk acknowledgement was identified.
- Ping receives pong; pong updates `lastPongAt`. Disconnect closes/removes the
  socket. Socket exceptions close the peer and trigger incoming-transfer cleanup.
- Frame length has a hard 1 MiB cap. The receiver uses `readFully`, so truncated
  records fail the read. Reconnect delay/backoff and duplicate message policy
  are not reliably recovered.
- The network uses JSON/Base64 for file/audio data, so their text expansion and
  encryption overhead count toward the 1 MiB frame limit.

## Parser and decompilation hazards

1. `NetworkPacket.parse` returns null after caught parse exceptions. JADX
   renders the call to `handlePacket` under `if (networkPacket == null)`, which
   contradicts `handlePacket`'s type dispatch. Phase E inspected the
   corresponding receive-loop DEX branch: `if-nez v11, 00f4` reaches packet
   handling only when the parsed packet is non-null; the null branch returns to
   the read loop. The DEX therefore confirms the apparent JADX condition is
   inverted. The Kotlin project's receive loop dispatches non-null packets and skips null parse
   results, matching the bytecode rather than the misleading Java rendering.
2. `PacketType.fromCode` appears to fall back to `PING` for an unknown number.
   Confirm the DEX branch before deciding whether to preserve that behavior.
3. The handshake path discards the marker byte rather than validating it.
4. `failIncomingTransfersFromPeer` has a JADX method-decompilation failure, so
   failure cleanup and resumability are incomplete.
5. The incoming path visibly accepts a handshake with `accepted=true` without
   user approval. Whether higher layers gate useful operations is a separate
   product-level question.

## Reuse and compatibility decision

The observed protocol can be used as a compatibility target only after
validating frame parsing and JSON fixtures against a working original peer.
Preserve numeric packet codes, JSON names/types, marker behavior, length
semantics, handshake fields, crypto derivation, and IV layout for legacy
interoperability. A safer handshake, stricter marker checks, unknown-code
rejection, or binary file/audio framing is a protocol change; implement only
behind explicit version negotiation or a documented incompatible protocol
version.
