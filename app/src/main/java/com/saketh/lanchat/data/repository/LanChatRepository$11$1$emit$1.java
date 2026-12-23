package com.saketh.lanchat.data.repository;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: LanChatRepository.kt */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.data.repository.LanChatRepository$11$1", f = "LanChatRepository.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 4, 4}, l = {191, 191, 195, 194, 198}, m = "emit", n = {"this", "states", "peerId", "this", "states", "peerId", "this", "states", "peerId", "this", "states", "this", "states"}, s = {"L$0", "L$1", "L$4", "L$0", "L$1", "L$4", "L$0", "L$1", "L$4", "L$0", "L$1", "L$0", "L$1"})
final class LanChatRepository$11$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LanChatRepository.AnonymousClass11.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    LanChatRepository$11$1$emit$1(LanChatRepository.AnonymousClass11.AnonymousClass1<? super T> anonymousClass1, Continuation<? super LanChatRepository$11$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Map<String, Boolean>) null, (Continuation<? super Unit>) this);
    }
}
