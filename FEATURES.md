# LANCHAT Recovered Features

## Kotlin project status (2026-12-23)

- Friend requests now use recovered packet types 15 (`CONTACT_REQUEST`) and 16 (`CONTACT_DECISION`). Discovery creates an unauthorized peer record. Direct text sends are blocked until acceptance is saved; incoming text from an unaccepted peer is rejected before durable storage and ACK.
- Contact state persists in Room v8. Migration 7→8 preserves conversation data and clears prior `ACCEPTED` defaults because they did not prove a user acceptance. Automatic reconnect remains independent of friendship state.
- Nearby cards show pending requests and a Message action for accepted contacts. Chat exposes accept, decline, and request controls. The default local name comes from the Android model; users can set a private per-device nickname in chat.
- Local verification: 26 JVM unit tests pass and the debug APK builds. No attached phone was available; Wi-Fi reconnect, cross-phone request flow, and nickname behavior remain physically unverified.
- The Kotlin project contains group creation, member management, group text/file actions, and file transfer coordination. Their end-to-end operation across physical phones is not established by the JVM tests.
- Voice calling is not functional; the call screen is a call-history/diagnostics placeholder.

## Features identified in the supplied APK

### Startup and Identity
- Onboarding screen
- Username/display-name setup
- Persistent local user profile
- Persistent ECDH public/private identity keys
- Device ID and public-key fingerprint
- Dark/light theme support

### Device Discovery
- Android Network Service Discovery (`_lanchat._tcp.`)
- LAN service registration and discovery
- Device ID, display name, public key and port in NSD attributes
- Manual peer entry
- Discovered-peer state and discovery errors
- Peer online/connection state

### Messaging
- Bidirectional TCP messaging
- Handshake and handshake acknowledgement
- JSON packet protocol with frame length and 1 MiB frame limit
- Chat messages
- Message acknowledgements
- 30-second heartbeat and 95-second heartbeat timeout
- 15-second handshake timeout
- Duplicate and ordering support in repository/protocol handling
- Delete-for-me/delete-for-everyone behaviors
- Pending deletion acknowledgements

### Persistence
- Room database named `lanchat_database.db`
- Conversations
- Messages
- File transfers
- Chat groups
- Group members and delivery records
- Call logs
- Database migrations from versions 1 through 6

### File Sharing
- Storage Access Framework-compatible outgoing URI access
- 256 KiB outgoing chunk size
- File offers and responses
- File chunks and completion packets
- Cancellation
- Transfer records and progress flows
- SHA-256 file verification support
- MediaStore handling for incoming downloads
- Max packet-level file size constant of 2 GiB

### Groups and Contacts
- Contact request and decision packets
- Accepted/pending contact status
- Group creation and invitations
- Group member management
- Group messaging and delivery acknowledgements
- Admin-only-send setting

### Voice
- Voice call signaling packet type
- Voice audio-frame packet type
- Audio engine and call state models
- Call history persistence
- Sent/received byte statistics

### UI and User Experience
- Material 3 Compose UI
- Home/chat list
- Nearby devices
- Individual chat
- Group chat
- Contact requests
- Call history
- Settings
- About
- 250 ms navigation fade transitions
- Foreground notification identifying the local service

### Security
- P-256 EC key generation
- ECDH shared-secret derivation
- SHA-256 key derivation
- AES-GCM encryption
- Public-key fingerprint display
- Private/public keys stored in app private files

## Not Confirmed

- Internet cross-network messaging
- Cloud synchronization
- WebRTC voice/video
- Push notifications
- Authentication accounts
- TLS-backed internet transport
- Production server infrastructure

These features are not implemented as separate internet components in the recovered app.
