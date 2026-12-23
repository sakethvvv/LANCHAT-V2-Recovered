package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.ui.viewmodels.ChatViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$2$2$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ Message $message;
    final /* synthetic */ MutableState<Message> $selectedMessage$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$2$2$2(ChatViewModel chatViewModel, Message message, MutableState<Message> mutableState) {
        this.$viewModel = chatViewModel;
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
        ComposerKt.sourceInformation($composer, "C442@20008L135,442@19987L203:ChatScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(249283207, $changed, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:442)");
        }
        $composer.startReplaceableGroup(1471796455);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$message);
        final ChatViewModel chatViewModel = this.$viewModel;
        final Message message = this.$message;
        final MutableState<Message> mutableState = this.$selectedMessage$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$2$2$2.invoke$lambda$1$lambda$0(chatViewModel, message, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6485getLambda2$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, Message $message, MutableState $selectedMessage$delegate) {
        $viewModel.deleteMessageForMe($message.getId());
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
