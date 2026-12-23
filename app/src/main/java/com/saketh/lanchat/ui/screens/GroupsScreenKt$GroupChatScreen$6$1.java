package com.saketh.lanchat.ui.screens;

import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Peer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\tH\n"}, d2 = {"<anonymous>", "", "additions", "", "Lcom/saketh/lanchat/domain/model/Peer;", "newAdmins", "", "", "roleChanges", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$6$1", f = "GroupsScreen.kt", i = {}, l = {423}, m = "invokeSuspend", n = {}, s = {})
final class GroupsScreenKt$GroupChatScreen$6$1 extends SuspendLambda implements Function4<List<? extends Peer>, Set<? extends String>, Map<String, ? extends String>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $groupId;
    final /* synthetic */ LanChatRepository $repository;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GroupsScreenKt$GroupChatScreen$6$1(LanChatRepository lanChatRepository, String str, Continuation<? super GroupsScreenKt$GroupChatScreen$6$1> continuation) {
        super(4, continuation);
        this.$repository = lanChatRepository;
        this.$groupId = str;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(List<? extends Peer> list, Set<? extends String> set, Map<String, ? extends String> map, Continuation<? super Unit> continuation) {
        return invoke2((List<Peer>) list, (Set<String>) set, (Map<String, String>) map, continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(List<Peer> list, Set<String> set, Map<String, String> map, Continuation<? super Unit> continuation) {
        GroupsScreenKt$GroupChatScreen$6$1 groupsScreenKt$GroupChatScreen$6$1 = new GroupsScreenKt$GroupChatScreen$6$1(this.$repository, this.$groupId, continuation);
        groupsScreenKt$GroupChatScreen$6$1.L$0 = list;
        groupsScreenKt$GroupChatScreen$6$1.L$1 = set;
        groupsScreenKt$GroupChatScreen$6$1.L$2 = map;
        return groupsScreenKt$GroupChatScreen$6$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object $result) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                List<Peer> list = (List) this.L$0;
                Set<String> set = (Set) this.L$1;
                Map<String, String> map = (Map) this.L$2;
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (this.$repository.updateGroupMembership(this.$groupId, list, set, map, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                ResultKt.throwOnFailure($result);
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
