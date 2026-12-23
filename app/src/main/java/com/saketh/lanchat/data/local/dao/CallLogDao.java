package com.saketh.lanchat.data.local.dao;

import com.saketh.lanchat.data.local.entity.CallLogEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: Daos.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H'J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005H§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH§@¢\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H§@¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/saketh/lanchat/data/local/dao/CallLogDao;", "", "getCallHistory", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/saketh/lanchat/data/local/entity/CallLogEntity;", "upsert", "", "callLog", "(Lcom/saketh/lanchat/data/local/entity/CallLogEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishInterruptedCalls", "endedAt", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delete", "callId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CallLogDao {
    Object delete(String str, Continuation<? super Unit> continuation);

    Object finishInterruptedCalls(long j, Continuation<? super Unit> continuation);

    Flow<List<CallLogEntity>> getCallHistory();

    Object upsert(CallLogEntity callLogEntity, Continuation<? super Unit> continuation);
}
