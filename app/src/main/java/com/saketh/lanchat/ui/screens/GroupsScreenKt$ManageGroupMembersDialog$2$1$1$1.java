package com.saketh.lanchat.ui.screens;

import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.domain.model.Peer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1", f = "GroupsScreen.kt", i = {}, l = {520}, m = "invokeSuspend", n = {}, s = {})
final class GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableState<Set<String>> $addedAdminIds$delegate;
    final /* synthetic */ MutableState<String> $error$delegate;
    final /* synthetic */ Function4<List<Peer>, Set<String>, Map<String, String>, Continuation<? super Unit>, Object> $onApply;
    final /* synthetic */ Function0<Unit> $onDismiss;
    final /* synthetic */ MutableState<Map<String, String>> $roleChanges$delegate;
    final /* synthetic */ MutableState<Boolean> $saving$delegate;
    final /* synthetic */ List<Peer> $selectedPeers;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1(MutableState<Boolean> mutableState, Function4<? super List<Peer>, ? super Set<String>, ? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> function4, List<Peer> list, MutableState<Set<String>> mutableState2, MutableState<Map<String, String>> mutableState3, Function0<Unit> function0, MutableState<String> mutableState4, Continuation<? super GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1> continuation) {
        super(2, continuation);
        this.$saving$delegate = mutableState;
        this.$onApply = function4;
        this.$selectedPeers = list;
        this.$addedAdminIds$delegate = mutableState2;
        this.$roleChanges$delegate = mutableState3;
        this.$onDismiss = function0;
        this.$error$delegate = mutableState4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1 groupsScreenKt$ManageGroupMembersDialog$2$1$1$1 = new GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1(this.$saving$delegate, this.$onApply, this.$selectedPeers, this.$addedAdminIds$delegate, this.$roleChanges$delegate, this.$onDismiss, this.$error$delegate, continuation);
        groupsScreenKt$ManageGroupMembersDialog$2$1$1$1.L$0 = obj;
        return groupsScreenKt$ManageGroupMembersDialog$2$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object objM6558constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    GroupsScreenKt.ManageGroupMembersDialog$lambda$88(this.$saving$delegate, true);
                    Function4<List<Peer>, Set<String>, Map<String, String>, Continuation<? super Unit>, Object> function4 = this.$onApply;
                    List<Peer> list = this.$selectedPeers;
                    MutableState<Set<String>> mutableState = this.$addedAdminIds$delegate;
                    MutableState<Map<String, String>> mutableState2 = this.$roleChanges$delegate;
                    Result.Companion companion = Result.INSTANCE;
                    Set<String> setManageGroupMembersDialog$lambda$78 = GroupsScreenKt.ManageGroupMembersDialog$lambda$78(mutableState);
                    Map<String, String> mapManageGroupMembersDialog$lambda$81 = GroupsScreenKt.ManageGroupMembersDialog$lambda$81(mutableState2);
                    this.label = 1;
                    if (function4.invoke(list, setManageGroupMembersDialog$lambda$78, mapManageGroupMembersDialog$lambda$81, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objM6558constructorimpl = Result.m6558constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6558constructorimpl = Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
        Function0<Unit> function0 = this.$onDismiss;
        if (Result.m6565isSuccessimpl(objM6558constructorimpl)) {
            function0.invoke();
        }
        MutableState<String> mutableState3 = this.$error$delegate;
        Throwable it = Result.m6561exceptionOrNullimpl(objM6558constructorimpl);
        if (it != null) {
            String message = it.getMessage();
            if (message == null) {
                message = "Could not update the group";
            }
            GroupsScreenKt.ManageGroupMembersDialog$lambda$85(mutableState3, message);
        }
        GroupsScreenKt.ManageGroupMembersDialog$lambda$88(this.$saving$delegate, false);
        return Unit.INSTANCE;
    }
}
