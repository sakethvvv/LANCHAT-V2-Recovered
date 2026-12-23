package com.saketh.lanchat.data.local.dao;

import androidx.core.app.NotificationCompat;
import com.saketh.lanchat.data.local.entity.FileTransferEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Daos.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0000\bg\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\n0\u00032\u0006\u0010\u000b\u001a\u00020\u0006H'J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H§@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u0014J6\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H§@¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\rH§@¢\u0006\u0002\u0010\u001aJ\u000e\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0003H'¨\u0006\u001d"}, d2 = {"Lcom/saketh/lanchat/data/local/dao/FileTransferDao;", "", "getTransfer", "Lkotlinx/coroutines/flow/Flow;", "Lcom/saketh/lanchat/data/local/entity/FileTransferEntity;", "transferId", "", "getTransferSync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTransfersForConversation", "", "conversationId", "upsertTransfer", "", "transfer", "(Lcom/saketh/lanchat/data/local/entity/FileTransferEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProgress", "bytesTransferred", "", NotificationCompat.CATEGORY_STATUS, "(Ljava/lang/String;JLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatus", "localUri", "errorMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalTransferCount", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FileTransferDao {
    Object clearAll(Continuation<? super Unit> continuation);

    Flow<Integer> getTotalTransferCount();

    Flow<FileTransferEntity> getTransfer(String transferId);

    Object getTransferSync(String str, Continuation<? super FileTransferEntity> continuation);

    Flow<List<FileTransferEntity>> getTransfersForConversation(String conversationId);

    Object updateProgress(String str, long j, String str2, Continuation<? super Unit> continuation);

    Object updateStatus(String str, String str2, String str3, String str4, Continuation<? super Unit> continuation);

    Object upsertTransfer(FileTransferEntity fileTransferEntity, Continuation<? super Unit> continuation);

    /* JADX INFO: compiled from: Daos.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object updateStatus$default(FileTransferDao fileTransferDao, String str, String str2, String str3, String str4, Continuation continuation, int i, Object obj) {
            String str5;
            String str6;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateStatus");
            }
            if ((i & 4) == 0) {
                str5 = str3;
            } else {
                str5 = null;
            }
            if ((i & 8) == 0) {
                str6 = str4;
            } else {
                str6 = null;
            }
            return fileTransferDao.updateStatus(str, str2, str5, str6, continuation);
        }
    }
}
