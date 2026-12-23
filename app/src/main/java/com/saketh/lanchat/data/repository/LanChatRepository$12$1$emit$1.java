package com.saketh.lanchat.data.repository;

import com.saketh.lanchat.domain.model.Peer;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: LanChatRepository.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.data.repository.LanChatRepository$12$1", f = "LanChatRepository.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
final class LanChatRepository$12$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LanChatRepository.AnonymousClass12.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LanChatRepository$12$1$emit$1(LanChatRepository.AnonymousClass12.AnonymousClass1<? super T> anonymousClass1, Continuation<? super LanChatRepository$12$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((List<Peer>) null, (Continuation<? super Unit>) this);
    }
}
