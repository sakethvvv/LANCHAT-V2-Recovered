package com.saketh.lanchat.ui.screens;

import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Peer;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$4$1$1", f = "GroupsScreen.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
final class GroupsScreenKt$GroupsScreen$1$4$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Set<String> $admins;
    final /* synthetic */ String $name;
    final /* synthetic */ Function1<String, Unit> $onOpenGroup;
    final /* synthetic */ LanChatRepository $repository;
    final /* synthetic */ List<Peer> $selected;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    GroupsScreenKt$GroupsScreen$1$4$1$1(LanChatRepository lanChatRepository, String str, List<Peer> list, Set<String> set, Function1<? super String, Unit> function1, Continuation<? super GroupsScreenKt$GroupsScreen$1$4$1$1> continuation) {
        super(2, continuation);
        this.$repository = lanChatRepository;
        this.$name = str;
        this.$selected = list;
        this.$admins = set;
        this.$onOpenGroup = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupsScreenKt$GroupsScreen$1$4$1$1 groupsScreenKt$GroupsScreen$1$4$1$1 = new GroupsScreenKt$GroupsScreen$1$4$1$1(this.$repository, this.$name, this.$selected, this.$admins, this.$onOpenGroup, continuation);
        groupsScreenKt$GroupsScreen$1$4$1$1.L$0 = obj;
        return groupsScreenKt$GroupsScreen$1$4$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GroupsScreenKt$GroupsScreen$1$4$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    LanChatRepository lanChatRepository = this.$repository;
                    String str = this.$name;
                    List<Peer> list = this.$selected;
                    Set<String> set = this.$admins;
                    Result.Companion companion = Result.INSTANCE;
                    this.label = 1;
                    Object objCreateGroup = lanChatRepository.createGroup(str, list, set, this);
                    if (objCreateGroup == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = objCreateGroup;
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                $result = Result.m6558constructorimpl((String) $result);
            } catch (Throwable th) {
                th = th;
                $result = $result;
                Result.Companion companion2 = Result.INSTANCE;
                $result = Result.m6558constructorimpl(ResultKt.createFailure(th));
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Function1<String, Unit> function1 = this.$onOpenGroup;
        if (Result.m6565isSuccessimpl($result)) {
            String it = (String) $result;
            function1.invoke(it);
        }
        return Unit.INSTANCE;
    }
}
