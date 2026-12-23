# Phase E - TCP Peer Connections

## Recovered compatibility target

The implementation follows the original TCP listener/client pattern:

| Setting | Recovered value |
| --- | --- |
| Listening / advertised port | 8888 |
| Frame length | 4-byte big-endian payload length |
| Frame marker | 1 byte |
| Handshake marker | 0 |
| Established encrypted marker | 1 |
| Maximum frame payload | 1,048,576 bytes |
| Outgoing connect timeout | 5 seconds |
| Handshake timeout | 15 seconds |
| Heartbeat interval | 30 seconds |
| Heartbeat timeout | 95 seconds |
| Preferred direction | Lexicographically greater device ID connects out |

The handshake uses the recovered JSON field names and packet identifiers.
Incoming valid handshakes are acknowledged with `accepted=true`, consistent
with the recovered implementation; this is not a user-approved trust prompt.
On simultaneous connections, the preferred direction is retained and the
non-preferred socket is closed. The preferred endpoint retries its outgoing
connection after accepting an incoming non-preferred socket.

## Connection lifecycle

```mermaid
sequenceDiagram
    participant A as Initiating peer
    participant B as Listening peer
    A->>B: TCP connect (5 s timeout)
    A->>B: marker 0 + type 1 handshake JSON
    B->>B: Parse handshake and derive ECDH key
    B-->>A: marker 0 + type 2 accepted acknowledgement
    A->>A: Check acknowledged deviceId and derive key
    A->>B: marker 1 + AES-GCM ping
    B-->>A: marker 1 + AES-GCM pong
    Note over A,B: Heartbeat every 30 s; close on read/heartbeat timeout
```

All accept, connect, read, write, encryption, and heartbeat work runs on
`Dispatchers.IO`. Connection state is published as a `StateFlow`. Socket errors
close resources and transition the relevant peer to disconnected/error. The
user can reconnect from the peer card using Connect/Retry; no automatic
backoff/retry loop is added.

## Packet handling boundary

The connection layer currently implements handshake, encrypted ping/pong, and
disconnect handling. Other established packet codes are recognized as
application packet range but intentionally not delivered to chat, groups,
contacts, file transfer, or voice logic. Those features remain unimplemented in
the rebuilt app; the nearby-device screen does not imply they work.

## Security and trust

- Session encryption remains wire-compatible with the recovered P-256 ECDH,
  SHA-256(shared-secret), and AES-256-GCM construction.
- IV/tag layout is 12-byte random IV prefix followed by ciphertext and a
  128-bit GCM tag.
- The protocol has no visible signature, key confirmation, or binding of a
  public key to the advertised device ID. Encryption is therefore not
  authenticated peer identity. The UI says “encrypted; identity unverified”.
- The outgoing side checks that the handshake acknowledgement's device ID
  matches the discovered ID and, when present, that the public key matches the
  advertised key. These consistency checks are not cryptographic
  authentication.
- Private keys and derived secrets are never logged. New identity key material
  is wrapped at rest with an Android Keystore AES-GCM key.
- The listener accepts incoming handshakes without a UI prompt to match the
  recovered behavior. Firewall/router isolation and hostile LAN peers remain
  relevant risks.

## Test coverage and limitations

The JVM suite includes a localhost two-manager exercise that establishes an
encrypted connection, receives the disconnect, reconnects, and checks that
only one peer connection remains active. This validates TCP protocol mechanics
in one process, not Android NSD or Wi-Fi behavior. Real two-device testing is
still required.

