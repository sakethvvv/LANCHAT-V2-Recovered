package com.saketh.lanchat.data.local.dao;

import androidx.core.app.NotificationCompat;
import com.saketh.lanchat.data.local.entity.MessageEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Daos.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\bg\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\rJ\u001e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0013J\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0011\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H§@¢\u0006\u0002\u0010\u0017J0\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0013J\u001e\u0010 \u001a\u00020\u001a2\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0013J\u001e\u0010!\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0013J\u0016\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u0016\u0010#\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u001c\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010%\u001a\u00020\u0007H'J\u0016\u0010&\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u0016\u0010'\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\tJ\u000e\u0010)\u001a\u00020\u000bH§@¢\u0006\u0002\u0010\u0017J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0003H'¨\u0006+"}, d2 = {"Lcom/saketh/lanchat/data/local/dao/MessageDao;", "", "getMessagesForConversation", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/saketh/lanchat/data/local/entity/MessageEntity;", "conversationId", "", "getLatestVisibleMessage", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessage", "", "message", "(Lcom/saketh/lanchat/data/local/entity/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertMessageIfAbsent", "", "updateStatus", "messageId", NotificationCompat.CATEGORY_STATUS, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStatusUnlessDelivered", "getMessage", "getUnconfirmedOutgoingMessages", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingDeletions", "markDeletedForEveryone", "", "pending", "", "requestId", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hideMessageForMe", "completeDeletion", "deleteMessageForMe", "hasOutgoingMessage", "failUnconfirmedOutgoingMessages", "searchMessages", "query", "deleteMessagesForConversation", "deleteIncomingMessagesForConversation", "getUnacknowledgedIncomingMessages", "clearAll", "getTotalMessageCount", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface MessageDao {
    Object clearAll(Continuation<? super Unit> continuation);

    Object completeDeletion(String str, String str2, Continuation<? super Integer> continuation);

    Object deleteIncomingMessagesForConversation(String str, Continuation<? super Unit> continuation);

    Object deleteMessageForMe(String str, String str2, Continuation<? super Integer> continuation);

    Object deleteMessagesForConversation(String str, Continuation<? super Unit> continuation);

    Object failUnconfirmedOutgoingMessages(String str, Continuation<? super Unit> continuation);

    Object getLatestVisibleMessage(String str, Continuation<? super MessageEntity> continuation);

    Object getMessage(String str, Continuation<? super MessageEntity> continuation);

    Flow<List<MessageEntity>> getMessagesForConversation(String conversationId);

    Object getPendingDeletions(Continuation<? super List<MessageEntity>> continuation);

    Flow<Integer> getTotalMessageCount();

    Object getUnacknowledgedIncomingMessages(String str, Continuation<? super List<MessageEntity>> continuation);

    Object getUnconfirmedOutgoingMessages(Continuation<? super List<MessageEntity>> continuation);

    Object hasOutgoingMessage(String str, Continuation<? super Boolean> continuation);

    Object hideMessageForMe(String str, String str2, Continuation<? super Integer> continuation);

    Object insertMessage(MessageEntity messageEntity, Continuation<? super Unit> continuation);

    Object insertMessageIfAbsent(MessageEntity messageEntity, Continuation<? super Long> continuation);

    Object markDeletedForEveryone(String str, String str2, boolean z, String str3, Continuation<? super Integer> continuation);

    Flow<List<MessageEntity>> searchMessages(String query);

    Object updateStatus(String str, String str2, Continuation<? super Unit> continuation);

    Object updateStatusUnlessDelivered(String str, String str2, Continuation<? super Unit> continuation);
}
