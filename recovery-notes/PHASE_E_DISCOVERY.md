# Phase E - LAN Device Discovery

## Scope

Restores real Android NSD browsing and service advertisement for the nearby
devices screen. No sample peers or simulated online states are used. Discovery
is app-scoped and runs while the application process is active.

## Recovered service contract

- DNS-SD service type: `_lanchat._tcp.`
- Service name prefix: `LANCHAT-`
- Advertisement includes UTF-8 TXT attributes `deviceId`, `displayName`, and
  Base64 `publicKey`; the NSD record carries the listening TCP port.
- The original application advertises and listens on port 8888.
- A resolved `NsdServiceInfo` supplies the peer host address and port.
- API 34+ uses the resolved host-address list; API 26–33 uses the legacy
  resolved-host accessor.

The rebuilt application emits the same service type, prefix, fields, and port.
The stable local UUID, display name, and P-256 key pair are created once and
stored app-private. Android Keystore AES-GCM wraps the encoded key-pair file at
rest. This storage-at-rest mechanism is new; it does not alter the NSD or TCP
wire representation.

## Runtime behavior

```mermaid
flowchart TD
    A[Application starts] --> B[Load or create local identity]
    B --> C[Start TCP listener on 8888]
    C --> D[Register LANCHAT DNS-SD service]
    C --> E[Browse _lanchat._tcp.]
    E --> F[Queue service resolution]
    F --> G[Resolve host, port and TXT attributes]
    G --> H{Self or invalid record?}
    H -- Yes --> I[Ignore record]
    H -- No --> J[Merge by deviceId]
    J --> K[Publish real nearby-device state]
    L[NSD service lost] --> M[Mark device offline]
    M --> N[Retain offline entry for up to 120 seconds]
```

- Resolution is serialized because Android NSD resolution should not be
  launched concurrently. Repeated service names are deduplicated while queued
  or already resolved.
- Multiple service records for one `deviceId` collapse to one peer entry.
- A lost service marks its peer offline; offline entries expire after two
  minutes. Discovery restart clears/rebuilds current resolution work.
- Discovery and advertisement errors are separately exposed to the screen.
  The scan/retry action retries missing service registration as well as browsing.
- A held Wi-Fi multicast lock is acquired for active browsing and released on
  stop/failure/network loss.
- Default-network loss marks discovered peers offline, stops browsing and
  advertisement, and releases the multicast lock. A subsequent network
  availability event re-registers and restarts discovery.
- The resolved address is shown in the nearby-device card. No internet service
  is used.

## Compatibility notes

The rebuilt app retains the legacy TXT identifiers and service name shape.
For records that omit an ID attribute, a service-name fallback is used only to
identify the listing; it is not proof of identity. A peer's ID and key remain
unauthenticated until a separately designed trust mechanism is introduced.
No physical-device NSD compatibility test was possible in this environment.

## Changed source files

- `source/app/src/main/java/com/saketh/lanchat/network/discovery/DiscoveredPeer.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/discovery/NsdDiscoveryManager.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/NearbyDevicesState.kt`
- `source/app/src/main/java/com/saketh/lanchat/network/LanChatNetworkRuntime.kt`
- `source/app/src/main/java/com/saketh/lanchat/viewmodel/NearbyDevicesViewModel.kt`
- `source/app/src/main/java/com/saketh/lanchat/ui/screens/NearbyDevicesScreen.kt`
- `source/app/src/main/AndroidManifest.xml`

