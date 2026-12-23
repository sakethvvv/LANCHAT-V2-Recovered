package com.saketh.lanchat.data.local.dao;

import com.saketh.lanchat.data.local.entity.ConversationEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Daos.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0014\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\b\u001a\u00020\tH'J\u0018\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000fJ\u001e\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0013J\u001e\u0010\u0014\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0013J\u0016\u0010\u0016\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0017\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\tH§@¢\u0006\u0002\u0010\u000bJ\u000e\u0010\u0018\u001a\u00020\rH§@¢\u0006\u0002\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/saketh/lanchat/data/local/dao/ConversationDao;", "", "getAllConversations", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/saketh/lanchat/data/local/entity/ConversationEntity;", "getContactRequests", "getConversation", "peerDeviceId", "", "getConversationSync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertConversation", "", "conversation", "(Lcom/saketh/lanchat/data/local/entity/ConversationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOnlineStatus", "isOnline", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateVerification", "isVerified", "resetUnreadCount", "deleteConversation", "clearAll", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ConversationDao {
    Object clearAll(Continuation<? super Unit> continuation);

    Object deleteConversation(String str, Continuation<? super Unit> continuation);

    Flow<List<ConversationEntity>> getAllConversations();

    Flow<List<ConversationEntity>> getContactRequests();

    Flow<ConversationEntity> getConversation(String peerDeviceId);

    Object getConversationSync(String str, Continuation<? super ConversationEntity> continuation);

    Object resetUnreadCount(String str, Continuation<? super Unit> continuation);

    Object updateOnlineStatus(String str, boolean z, Continuation<? super Unit> continuation);

    Object updateVerification(String str, boolean z, Continuation<? super Unit> continuation);

    Object upsertConversation(ConversationEntity conversationEntity, Continuation<? super Unit> continuation);
}
