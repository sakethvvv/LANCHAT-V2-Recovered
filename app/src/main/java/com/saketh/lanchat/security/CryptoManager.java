package com.saketh.lanchat.security;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CryptoManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0017\u001a\u00020\tH\u0002J\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0010J\u000e\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0010J\u0016\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010J\u0016\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\"J\u0016\u0010$\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\"J\u000e\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020(J\u000e\u0010&\u001a\u00020\u00102\u0006\u0010)\u001a\u00020*J\"\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020-0,2\u0006\u0010)\u001a\u00020*2\u0006\u0010.\u001a\u00020-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006/"}, d2 = {"Lcom/saketh/lanchat/security/CryptoManager;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "secureRandom", "Ljava/security/SecureRandom;", "keyPair", "Ljava/security/KeyPair;", "getKeyPair", "()Ljava/security/KeyPair;", "keyPair$delegate", "Lkotlin/Lazy;", "sessionKeyCache", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljavax/crypto/SecretKey;", "myPublicKeyBase64", "getMyPublicKeyBase64", "()Ljava/lang/String;", "myFingerprint", "getMyFingerprint", "loadOrGenerateKeyPair", "computeFingerprint", "publicKey", "Ljava/security/PublicKey;", "pubKeyBase64", "decodePublicKey", "base64Str", "deriveSessionKey", "peerDeviceId", "peerPublicKeyBase64", "encrypt", "", "plainBytes", "decrypt", "cipherBytesWithIv", "calculateSha256", "file", "Ljava/io/File;", "inputStream", "Ljava/io/InputStream;", "calculateSha256AndSize", "Lkotlin/Pair;", "", "maxBytes", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CryptoManager {
    public static final int $stable = 8;
    private final Context context;

    /* JADX INFO: renamed from: keyPair$delegate, reason: from kotlin metadata */
    private final Lazy keyPair;
    private final SecureRandom secureRandom;
    private final ConcurrentHashMap<String, SecretKey> sessionKeyCache;

    public CryptoManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.secureRandom = new SecureRandom();
        this.keyPair = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.security.CryptoManager$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.loadOrGenerateKeyPair();
            }
        });
        this.sessionKeyCache = new ConcurrentHashMap<>();
    }

    private final KeyPair getKeyPair() {
        return (KeyPair) this.keyPair.getValue();
    }

    public final String getMyPublicKeyBase64() {
        String strEncodeToString = Base64.encodeToString(getKeyPair().getPublic().getEncoded(), 2);
        Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    public final String getMyFingerprint() {
        PublicKey publicKey = getKeyPair().getPublic();
        Intrinsics.checkNotNullExpressionValue(publicKey, "getPublic(...)");
        return computeFingerprint(publicKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final KeyPair loadOrGenerateKeyPair() throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        File privFile = new File(this.context.getFilesDir(), "lanchat_ec_priv.key");
        File pubFile = new File(this.context.getFilesDir(), "lanchat_ec_pub.key");
        if (privFile.exists() && pubFile.exists()) {
            try {
                KeyFactory kf = KeyFactory.getInstance("EC");
                byte[] privBytes = FilesKt.readBytes(privFile);
                byte[] pubBytes = FilesKt.readBytes(pubFile);
                PrivateKey privKey = kf.generatePrivate(new PKCS8EncodedKeySpec(privBytes));
                PublicKey pubKey = kf.generatePublic(new X509EncodedKeySpec(pubBytes));
                return new KeyPair(pubKey, privKey);
            } catch (Exception e) {
            }
        }
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
        kpg.initialize(new ECGenParameterSpec("secp256r1"), this.secureRandom);
        KeyPair newKp = kpg.generateKeyPair();
        try {
            byte[] encoded = newKp.getPrivate().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "getEncoded(...)");
            FilesKt.writeBytes(privFile, encoded);
            byte[] encoded2 = newKp.getPublic().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded2, "getEncoded(...)");
            FilesKt.writeBytes(pubFile, encoded2);
        } catch (Exception e2) {
        }
        Intrinsics.checkNotNull(newKp);
        return newKp;
    }

    public final String computeFingerprint(PublicKey publicKey) {
        Intrinsics.checkNotNullParameter(publicKey, "publicKey");
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(publicKey.getEncoded());
        Intrinsics.checkNotNull(digest);
        String hex = ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.saketh.lanchat.security.CryptoManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CryptoManager.computeFingerprint$lambda$1(((Byte) obj).byteValue());
            }
        }, 30, (Object) null);
        return CollectionsKt.joinToString$default(StringsKt.chunked(StringsKt.take(hex, 16), 4), "-", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence computeFingerprint$lambda$1(byte it) {
        String str = String.format("%02X", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String computeFingerprint(String pubKeyBase64) {
        Intrinsics.checkNotNullParameter(pubKeyBase64, "pubKeyBase64");
        try {
            PublicKey pubKey = decodePublicKey(pubKeyBase64);
            return computeFingerprint(pubKey);
        } catch (Exception e) {
            return "UNKNOWN";
        }
    }

    public final PublicKey decodePublicKey(String base64Str) throws InvalidKeySpecException, NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(base64Str, "base64Str");
        byte[] bytes = Base64.decode(base64Str, 2);
        KeyFactory kf = KeyFactory.getInstance("EC");
        PublicKey publicKeyGeneratePublic = kf.generatePublic(new X509EncodedKeySpec(bytes));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }

    public final SecretKey deriveSessionKey(String peerDeviceId, String peerPublicKeyBase64) throws InvalidKeySpecException, NoSuchAlgorithmException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(peerPublicKeyBase64, "peerPublicKeyBase64");
        ConcurrentMap $this$getOrPut$iv = this.sessionKeyCache;
        SecretKey secretKeySpec = $this$getOrPut$iv.get(peerDeviceId);
        if (secretKeySpec == null) {
            PublicKey peerPubKey = decodePublicKey(peerPublicKeyBase64);
            KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
            keyAgreement.init(getKeyPair().getPrivate());
            keyAgreement.doPhase(peerPubKey, true);
            byte[] sharedSecret = keyAgreement.generateSecret();
            byte[] derivedBytes = MessageDigest.getInstance("SHA-256").digest(sharedSecret);
            secretKeySpec = new SecretKeySpec(derivedBytes, "AES");
            SecretKey secretKeyPutIfAbsent = $this$getOrPut$iv.putIfAbsent(peerDeviceId, secretKeySpec);
            if (secretKeyPutIfAbsent != null) {
                secretKeySpec = secretKeyPutIfAbsent;
            }
        }
        Intrinsics.checkNotNullExpressionValue(secretKeySpec, "getOrPut(...)");
        return secretKeySpec;
    }

    public final byte[] encrypt(String peerDeviceId, byte[] plainBytes) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(plainBytes, "plainBytes");
        SecretKey secretKey = this.sessionKeyCache.get(peerDeviceId);
        if (secretKey == null) {
            throw new IllegalStateException("No established session key for peer: " + peerDeviceId);
        }
        byte[] iv = new byte[12];
        this.secureRandom.nextBytes(iv);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec spec = new GCMParameterSpec(128, iv);
        cipher.init(1, secretKey, spec);
        byte[] encryptedBytes = cipher.doFinal(plainBytes);
        byte[] result = new byte[iv.length + encryptedBytes.length];
        System.arraycopy(iv, 0, result, 0, iv.length);
        System.arraycopy(encryptedBytes, 0, result, iv.length, encryptedBytes.length);
        return result;
    }

    public final byte[] decrypt(String peerDeviceId, byte[] cipherBytesWithIv) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(cipherBytesWithIv, "cipherBytesWithIv");
        if (cipherBytesWithIv.length < 28) {
            throw new IllegalArgumentException("Payload too small for AES-GCM ciphertext");
        }
        SecretKey secretKey = this.sessionKeyCache.get(peerDeviceId);
        if (secretKey == null) {
            throw new IllegalStateException("No established session key for peer: " + peerDeviceId);
        }
        byte[] iv = new byte[12];
        System.arraycopy(cipherBytesWithIv, 0, iv, 0, 12);
        byte[] cipherText = new byte[cipherBytesWithIv.length - 12];
        System.arraycopy(cipherBytesWithIv, 12, cipherText, 0, cipherText.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        GCMParameterSpec spec = new GCMParameterSpec(128, iv);
        cipher.init(2, secretKey, spec);
        byte[] bArrDoFinal = cipher.doFinal(cipherText);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    public final String calculateSha256(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileInputStream it = fileInputStream;
            String strCalculateSha256 = calculateSha256(it);
            CloseableKt.closeFinally(fileInputStream, null);
            return strCalculateSha256;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(fileInputStream, th);
                throw th2;
            }
        }
    }

    public final String calculateSha256(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] buffer = new byte[262144];
        while (true) {
            int it = inputStream.read(buffer);
            if (it != -1) {
                md.update(buffer, 0, it);
            } else {
                byte[] bArrDigest = md.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.saketh.lanchat.security.CryptoManager$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CryptoManager.calculateSha256$lambda$5(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence calculateSha256$lambda$5(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final Pair<String, Long> calculateSha256AndSize(InputStream inputStream, long maxBytes) throws NoSuchAlgorithmException, IOException {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] buffer = new byte[262144];
        long totalBytes = 0;
        while (true) {
            int read = inputStream.read(buffer);
            if (read >= 0) {
                totalBytes += (long) read;
                if (!(totalBytes <= maxBytes)) {
                    throw new IllegalArgumentException("File exceeds the supported size limit".toString());
                }
                md.update(buffer, 0, read);
            } else {
                byte[] bArrDigest = md.digest();
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return TuplesKt.to(ArraysKt.joinToString$default(bArrDigest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.saketh.lanchat.security.CryptoManager$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CryptoManager.calculateSha256AndSize$lambda$7(((Byte) obj).byteValue());
                    }
                }, 30, (Object) null), Long.valueOf(totalBytes));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence calculateSha256AndSize$lambda$7(byte it) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(it)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
