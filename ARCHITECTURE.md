# LANCHAT Recovered Architecture

## Application Topology

`LanChatApp` constructs and owns:
- Room database
- Crypto manager
- User preferences repository
- TCP connection manager
- NSD discovery manager
- File transfer manager
- Main LANCHAT repository
- Application coroutine scope

The application starts `LanChatService` from `MainActivity`. The service starts repository initialization and foreground operation. `MainActivity` applies the selected theme and routes to onboarding or home.

## Major Layers

### UI
- Jetpack Compose screens
- ViewModels and `ViewModelFactory`
- Navigation Compose
- Material 3 theme and components

### Domain
- Peer
- Message and message status
- File transfer and status
- Theme mode
- Network diagnostics
- Voice call state

### Data
- Room DAO interfaces and implementations
- Conversation, message, file transfer, group and call-log entities
- Repository orchestration

### Networking
- `NsdDiscoveryManager`
- `ConnectionManager`
- `LanVoiceAudioEngine`
- `NetworkPacket`
- `PacketType`

### File Transfer
- `FileTransferManager`
- Storage Access Framework URI handling
- Chunked TCP payloads
- Room transfer state

### Security
- `CryptoManager`
- P-256 ECDH
- SHA-256
- AES-GCM

## Discovery

`NsdDiscoveryManager` registers and discovers `_lanchat._tcp.` services. The service name is prefixed with `LANCHAT-` and includes device/discovery attributes:
- Device ID
- Display name
- Public key
- TCP listening port

Discovery may be supplemented by a manual peer entry.

## Connections

`ConnectionManager` owns one TCP server and a map of active peer connections. It:
- Starts a TCP server on the selected port
- Accepts incoming sockets
- Establishes outgoing connections
- Performs handshake exchange
- Derives/uses an AES-GCM session key
- Sends and reads length-framed packets
- Sends heartbeats
- Tracks connection state

The protocol is packet-type based and includes 20 packet types, from handshake and chat messages through group operations, file transfer and voice signaling/audio.

## Persistence

Room is the local source of truth for:
- Conversations
- Messages
- File transfer records
- Groups
- Group members
- Group-message delivery
- Call logs

The database includes migrations for the documented version progression.

## UI-to-Data Flow

Compose screens use repository/viewmodel state flows. Repository operations update Room and shared networking flows, while networking packets update repository state and the UI.

## V2 Compatibility Boundary

The recovered architecture can support a future transport abstraction:
- LAN transport backed by NSD/TCP
- Internet transport backed by WebSockets/backend signaling
- Shared repository and domain models
- Transport-independent message/file/call domain operations

This is a recommended future boundary, not an already implemented V2 feature.
