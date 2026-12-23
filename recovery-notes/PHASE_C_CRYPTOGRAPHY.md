# Phase C - Cryptography Recovery

## Evidence and limits

The implementation is visible in `security/CryptoManager.java` and is
cross-referenced from `ConnectionManager` and packet handling. The code is
decompiled Kotlin. The primitives and byte layouts below are directly visible;
protocol authentication properties are assessed separately. No private key,
shared secret, or test secret is included in this report.

## Recovered key lifecycle and encoding

1. `CryptoManager` lazily creates/loads an elliptic-curve keypair using the
   platform JCA provider and curve name `secp256r1` (NIST P-256).
2. If both files exist, it loads the private key with `PKCS8EncodedKeySpec` and
   public key with `X509EncodedKeySpec`, using `KeyFactory("EC")`.
3. Otherwise, it uses `KeyPairGenerator("EC")` with `ECGenParameterSpec(
   "secp256r1")` and `SecureRandom`.
4. Encoded private/public bytes are written under app-private `filesDir` as
   `lanchat_ec_priv.key` and `lanchat_ec_pub.key`. The private key is not
   recovered as Android Keystore-backed or encrypted at rest. A failure to load
   or write is silently caught in this decompilation; a failed load generates a
   replacement pair. That can change the device identity/fingerprint and should
   be addressed explicitly in the reconstruction.
5. Public keys are standard X.509 SubjectPublicKeyInfo encoded bytes, Base64
   encoded with Android Base64 `NO_WRAP` flag, and included in NSD attributes
   and handshake JSON. Private keys are PKCS#8 encoded. No key bytes are logged
   by the visible implementation.

## Key exchange and derivation

For a peer identified by `peerDeviceId`:

```text
peerPublicKey = EC KeyFactory(X.509, Base64(peerPublicKey))
agreement = KeyAgreement("ECDH")
agreement.init(localPrivateKey)
agreement.doPhase(peerPublicKey, lastPhase = true)
sharedSecret = agreement.generateSecret()
aesKeyBytes = SHA-256(sharedSecret)
sessionKey = SecretKeySpec(aesKeyBytes, "AES")
```

The resulting AES key is 256 bits. Session keys are cached in memory in a
concurrent map keyed only by peer device ID. The code has no visible HKDF,
context label, salt, transcript hash, key rotation, key confirmation, or
zeroization. If a cached device ID is reused with a changed public key, the
existing cached entry appears to win until process/cache reset.

The handshake carries the peer ID and public key in plaintext. The responding
side derives its key before sending `HANDSHAKE_ACK`; the initiator derives from
the key in that acknowledgement. The ACK is not encrypted and does not contain a
MAC/proof derived from the shared secret.

## AES-GCM record format

- Transformation: `AES/GCM/NoPadding`.
- IV: a fresh 12-byte array filled by `SecureRandom` for each encrypt call.
- Tag: 128 bits via `GCMParameterSpec(128, iv)`; the JCE `doFinal` output
  includes the authentication tag after ciphertext.
- Serialized encrypted payload: `IV[12] || ciphertext || tag[16]`.
- Decryption rejects payloads shorter than 28 bytes, extracts the first 12
  bytes as IV and passes the remainder (ciphertext plus tag) to GCM.
- No AAD is supplied in the recovered calls.

`ConnectionManager.sendPacket` first serializes a packet to compact
`JSONObject.toString()` UTF-8 bytes, encrypts those bytes with the peer's
session key, then sends a frame whose marker is `1`. Handshake and handshake
ack are serialized as UTF-8 JSON and sent with marker `0`.

## Fingerprints and peer verification

The fingerprint is `SHA-256(publicKey.getEncoded())`; the first 16 hexadecimal
characters are uppercased and grouped in four-character groups separated by
hyphens. `ChatViewModel` computes local and peer fingerprints and exposes a
verification action; `ConversationEntity.isVerified` persists a boolean.
Malformed Base64/public-key input returns `"UNKNOWN"` in the visible helper.

**Not established:** whether a previously verified key is compared against the
key on every connection before deriving/using a session key. The handshake does
not itself prove possession of the advertised private key, sign a transcript,
or bind `deviceId`, public key, roles, and protocol version. Therefore ECDH
provides a shared secret with the presented key, but the recovered evidence does
not establish authenticated peer identity or resistance to an active
man-in-the-middle.

## Exactness and uncertainty

| Property | Finding | Confidence |
| --- | --- | --- |
| Curve | `secp256r1` / P-256 | High |
| Public/private encodings | X.509 public / PKCS#8 private | High |
| ECDH provider API | `KeyAgreement("ECDH")` | High |
| KDF | SHA-256 directly over generated ECDH secret; no HKDF evident | High for visible implementation |
| AES | AES-256-GCM, no padding, 128-bit tag | High |
| IV | 12 random bytes prefixed to ciphertext/tag | High |
| AAD | None supplied by visible calls | High |
| JSON/text encoding | UTF-8 JSON packet string | High |
| Persistence | App-private unencrypted encoded key files; silent catches | High for visible code; storage failure policy must be reconstructed |
| Authentication | No signature or proof in visible handshake; fingerprint UX separate | High that handshake lacks visible proof; enforcement elsewhere unresolved |
| Rekey/replay defense | Fresh IV per encryption; no sequence/replay mechanism in crypto API | High for crypto code; packet/connection-wide policy unresolved |

## Compatibility constraints and next implementation boundary

To interoperate with the original app, a replacement must preserve the
curve/provider-compatible public-key encoding, ECDH input, raw SHA-256 derivation,
AES-GCM tag/IV parameters, IV-prefix layout, UTF-8 JSON encoding, and the
plaintext handshake framing. Any change to derivation, authenticated key
exchange, AAD, key pinning enforcement, or frame/JSON structure is a protocol
change and needs a negotiated new version or an explicitly incompatible fork.

The rebuild should not copy silent error handling. Before implementation,
decide whether compatibility mode remains available and how to surface corrupt
or replaced keys. A stronger authenticated handshake is recommended for newly
designed behavior, but is **not** represented here as original functionality.
No secret material should ever be logged.
