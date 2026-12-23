package com.saketh.lanchat.ui.viewmodels;

import com.saketh.lanchat.data.local.entity.ConversationEntity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ViewModels.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lcom/saketh/lanchat/data/local/entity/ConversationEntity;", "list", "query", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.ui.viewmodels.HomeViewModel$conversations$1", f = "ViewModels.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class HomeViewModel$conversations$1 extends SuspendLambda implements Function3<List<? extends ConversationEntity>, String, Continuation<? super List<? extends ConversationEntity>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    HomeViewModel$conversations$1(Continuation<? super HomeViewModel$conversations$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(List<? extends ConversationEntity> list, String str, Continuation<? super List<? extends ConversationEntity>> continuation) {
        return invoke2((List<ConversationEntity>) list, str, (Continuation<? super List<ConversationEntity>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<ConversationEntity> list, String str, Continuation<? super List<ConversationEntity>> continuation) {
        HomeViewModel$conversations$1 homeViewModel$conversations$1 = new HomeViewModel$conversations$1(continuation);
        homeViewModel$conversations$1.L$0 = list;
        homeViewModel$conversations$1.L$1 = str;
        return homeViewModel$conversations$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                Iterable list = (List) this.L$0;
                String query = (String) this.L$1;
                if (!StringsKt.isBlank(query)) {
                    Iterable $this$filterTo$iv$iv = list;
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        ConversationEntity it = (ConversationEntity) element$iv$iv;
                        boolean z = true;
                        if (!StringsKt.contains((CharSequence) it.getPeerDisplayName(), (CharSequence) query, true) && !StringsKt.contains((CharSequence) it.getLastMessageText(), (CharSequence) query, true)) {
                            z = false;
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    return (List) destination$iv$iv;
                }
                return list;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
