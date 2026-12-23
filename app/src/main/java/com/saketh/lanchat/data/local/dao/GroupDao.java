package com.saketh.lanchat.data.local.dao;

import androidx.core.app.NotificationCompat;
import com.saketh.lanchat.data.local.entity.GroupEntity;
import com.saketh.lanchat.data.local.entity.GroupMemberEntity;
import com.saketh.lanchat.data.local.entity.GroupMessageDeliveryEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Daos.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0018\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u0018\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\u000eJ\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u001c\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH'J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0012H§@¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H§@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u0016\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001eH§@¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u0004H§@¢\u0006\u0002\u0010!J\u0016\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ.\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H§@¢\u0006\u0002\u0010)J\u0016\u0010*\u001a\u00020+2\u0006\u0010#\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ.\u0010,\u001a\u00020\f2\u0006\u0010#\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b2\u0006\u0010'\u001a\u00020(H§@¢\u0006\u0002\u0010)J\u0016\u0010-\u001a\u00020+2\u0006\u0010#\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u001e\u0010.\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010/\u001a\u00020\bH§@¢\u0006\u0002\u00100J\u0016\u00101\u001a\u00020+2\u0006\u0010#\u001a\u00020\bH§@¢\u0006\u0002\u0010\nJ\u000e\u00102\u001a\u00020\fH§@¢\u0006\u0002\u0010!¨\u00063"}, d2 = {"Lcom/saketh/lanchat/data/local/dao/GroupDao;", "", "getGroups", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/saketh/lanchat/data/local/entity/GroupEntity;", "getGroup", "groupId", "", "getGroupSync", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertGroup", "", "group", "(Lcom/saketh/lanchat/data/local/entity/GroupEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetUnread", "deleteGroup", "getMembers", "Lcom/saketh/lanchat/data/local/entity/GroupMemberEntity;", "getMembersSync", "upsertMember", "member", "(Lcom/saketh/lanchat/data/local/entity/GroupMemberEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsertMembers", "members", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMembers", "deleteDeliveriesForGroup", "insertDelivery", "delivery", "Lcom/saketh/lanchat/data/local/entity/GroupMessageDeliveryEntity;", "(Lcom/saketh/lanchat/data/local/entity/GroupMessageDeliveryEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPendingDeliveries", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "queueDeletionDeliveries", "messageId", "updateDeleteDelivery", "recipientDeviceId", NotificationCompat.CATEGORY_STATUS, "attemptAt", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countPendingDeleteDeliveries", "", "updateDelivery", "countPendingDeliveries", "deleteMember", "deviceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countSentDeliveries", "clearMessagePreviews", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface GroupDao {
    Object clearMessagePreviews(Continuation<? super Unit> continuation);

    Object countPendingDeleteDeliveries(String str, Continuation<? super Integer> continuation);

    Object countPendingDeliveries(String str, Continuation<? super Integer> continuation);

    Object countSentDeliveries(String str, Continuation<? super Integer> continuation);

    Object deleteDeliveriesForGroup(String str, Continuation<? super Unit> continuation);

    Object deleteGroup(String str, Continuation<? super Unit> continuation);

    Object deleteMember(String str, String str2, Continuation<? super Unit> continuation);

    Object deleteMembers(String str, Continuation<? super Unit> continuation);

    Flow<GroupEntity> getGroup(String groupId);

    Object getGroupSync(String str, Continuation<? super GroupEntity> continuation);

    Flow<List<GroupEntity>> getGroups();

    Flow<List<GroupMemberEntity>> getMembers(String groupId);

    Object getMembersSync(String str, Continuation<? super List<GroupMemberEntity>> continuation);

    Object getPendingDeliveries(Continuation<? super List<GroupMessageDeliveryEntity>> continuation);

    Object insertDelivery(GroupMessageDeliveryEntity groupMessageDeliveryEntity, Continuation<? super Unit> continuation);

    Object queueDeletionDeliveries(String str, Continuation<? super Unit> continuation);

    Object resetUnread(String str, Continuation<? super Unit> continuation);

    Object updateDeleteDelivery(String str, String str2, String str3, long j, Continuation<? super Unit> continuation);

    Object updateDelivery(String str, String str2, String str3, long j, Continuation<? super Unit> continuation);

    Object upsertGroup(GroupEntity groupEntity, Continuation<? super Unit> continuation);

    Object upsertMember(GroupMemberEntity groupMemberEntity, Continuation<? super Unit> continuation);

    Object upsertMembers(List<GroupMemberEntity> list, Continuation<? super Unit> continuation);
}
