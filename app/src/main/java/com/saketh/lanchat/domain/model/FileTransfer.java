package com.saketh.lanchat.domain.model;

import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Models.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010,\u001a\u00020\fHÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\t\u0010.\u001a\u00020\u000fHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J{\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00101\u001a\u00020\f2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u0011\u0010!\u001a\u00020\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u00066"}, d2 = {"Lcom/saketh/lanchat/domain/model/FileTransfer;", "", "transferId", "", "conversationId", "fileName", "fileSize", "", "mimeType", "sha256", "localUri", "isOutgoing", "", "bytesTransferred", NotificationCompat.CATEGORY_STATUS, "Lcom/saketh/lanchat/domain/model/FileTransferStatus;", "errorMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJLcom/saketh/lanchat/domain/model/FileTransferStatus;Ljava/lang/String;)V", "getTransferId", "()Ljava/lang/String;", "getConversationId", "getFileName", "getFileSize", "()J", "getMimeType", "getSha256", "getLocalUri", "()Z", "getBytesTransferred", "getStatus", "()Lcom/saketh/lanchat/domain/model/FileTransferStatus;", "getErrorMessage", NotificationCompat.CATEGORY_PROGRESS, "", "getProgress", "()F", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FileTransfer {
    public static final int $stable = 0;
    private final long bytesTransferred;
    private final String conversationId;
    private final String errorMessage;
    private final String fileName;
    private final long fileSize;
    private final boolean isOutgoing;
    private final String localUri;
    private final String mimeType;
    private final String sha256;
    private final FileTransferStatus status;
    private final String transferId;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTransferId() {
        return this.transferId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final FileTransferStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getFileSize() {
        return this.fileSize;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSha256() {
        return this.sha256;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLocalUri() {
        return this.localUri;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsOutgoing() {
        return this.isOutgoing;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getBytesTransferred() {
        return this.bytesTransferred;
    }

    public final FileTransfer copy(String transferId, String conversationId, String fileName, long fileSize, String mimeType, String sha256, String localUri, boolean isOutgoing, long bytesTransferred, FileTransferStatus status, String errorMessage) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(status, "status");
        return new FileTransfer(transferId, conversationId, fileName, fileSize, mimeType, sha256, localUri, isOutgoing, bytesTransferred, status, errorMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileTransfer)) {
            return false;
        }
        FileTransfer fileTransfer = (FileTransfer) other;
        return Intrinsics.areEqual(this.transferId, fileTransfer.transferId) && Intrinsics.areEqual(this.conversationId, fileTransfer.conversationId) && Intrinsics.areEqual(this.fileName, fileTransfer.fileName) && this.fileSize == fileTransfer.fileSize && Intrinsics.areEqual(this.mimeType, fileTransfer.mimeType) && Intrinsics.areEqual(this.sha256, fileTransfer.sha256) && Intrinsics.areEqual(this.localUri, fileTransfer.localUri) && this.isOutgoing == fileTransfer.isOutgoing && this.bytesTransferred == fileTransfer.bytesTransferred && this.status == fileTransfer.status && Intrinsics.areEqual(this.errorMessage, fileTransfer.errorMessage);
    }

    public int hashCode() {
        return (((((((((((((((((((this.transferId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.fileName.hashCode()) * 31) + Long.hashCode(this.fileSize)) * 31) + this.mimeType.hashCode()) * 31) + this.sha256.hashCode()) * 31) + (this.localUri == null ? 0 : this.localUri.hashCode())) * 31) + Boolean.hashCode(this.isOutgoing)) * 31) + Long.hashCode(this.bytesTransferred)) * 31) + this.status.hashCode()) * 31) + (this.errorMessage != null ? this.errorMessage.hashCode() : 0);
    }

    public String toString() {
        return "FileTransfer(transferId=" + this.transferId + ", conversationId=" + this.conversationId + ", fileName=" + this.fileName + ", fileSize=" + this.fileSize + ", mimeType=" + this.mimeType + ", sha256=" + this.sha256 + ", localUri=" + this.localUri + ", isOutgoing=" + this.isOutgoing + ", bytesTransferred=" + this.bytesTransferred + ", status=" + this.status + ", errorMessage=" + this.errorMessage + ")";
    }

    public FileTransfer(String transferId, String conversationId, String fileName, long fileSize, String mimeType, String sha256, String localUri, boolean isOutgoing, long bytesTransferred, FileTransferStatus status, String errorMessage) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(sha256, "sha256");
        Intrinsics.checkNotNullParameter(status, "status");
        this.transferId = transferId;
        this.conversationId = conversationId;
        this.fileName = fileName;
        this.fileSize = fileSize;
        this.mimeType = mimeType;
        this.sha256 = sha256;
        this.localUri = localUri;
        this.isOutgoing = isOutgoing;
        this.bytesTransferred = bytesTransferred;
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ FileTransfer(String str, String str2, String str3, long j, String str4, String str5, String str6, boolean z, long j2, FileTransferStatus fileTransferStatus, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, j, str4, str5, (i & 64) != 0 ? null : str6, z, (i & 256) != 0 ? 0L : j2, (i & 512) != 0 ? FileTransferStatus.OFFERED : fileTransferStatus, (i & 1024) != 0 ? null : str7);
    }

    public final String getTransferId() {
        return this.transferId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final long getFileSize() {
        return this.fileSize;
    }

    public final String getMimeType() {
        return this.mimeType;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public final String getLocalUri() {
        return this.localUri;
    }

    public final boolean isOutgoing() {
        return this.isOutgoing;
    }

    public final long getBytesTransferred() {
        return this.bytesTransferred;
    }

    public final FileTransferStatus getStatus() {
        return this.status;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final float getProgress() {
        if (this.fileSize > 0) {
            return RangesKt.coerceIn(this.bytesTransferred / this.fileSize, 0.0f, 1.0f);
        }
        return 0.0f;
    }
}
