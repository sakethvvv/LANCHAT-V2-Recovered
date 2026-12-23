package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Message;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class GroupsScreenKt$GroupChatScreen$4$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ String $groupId;
    final /* synthetic */ Message $message;
    final /* synthetic */ LanChatRepository $repository;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Message> $selectedMessage$delegate;

    GroupsScreenKt$GroupChatScreen$4$2(CoroutineScope coroutineScope, LanChatRepository lanChatRepository, String str, Message message, MutableState<Message> mutableState) {
        this.$scope = coroutineScope;
        this.$repository = lanChatRepository;
        this.$groupId = str;
        this.$message = message;
        this.$selectedMessage$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C392@19666L159,392@19645L227:GroupsScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2068093328, $changed, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:392)");
        }
        $composer.startReplaceableGroup(-745152703);
        ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$repository) | $composer.changed(this.$groupId) | $composer.changed(this.$message);
        final CoroutineScope coroutineScope = this.$scope;
        final LanChatRepository lanChatRepository = this.$repository;
        final String str = this.$groupId;
        final Message message = this.$message;
        final MutableState<Message> mutableState = this.$selectedMessage$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GroupsScreenKt$GroupChatScreen$4$2.invoke$lambda$1$lambda$0(coroutineScope, lanChatRepository, str, message, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6497getLambda6$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, LanChatRepository $repository, String $groupId, Message $message, MutableState $selectedMessage$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GroupsScreenKt$GroupChatScreen$4$2$1$1$1($repository, $groupId, $message, null), 3, null);
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
