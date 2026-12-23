package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.ui.viewmodels.ChatViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$2$6 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showVerifyDialog$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$2$6(ChatViewModel chatViewModel, MutableState<Boolean> mutableState) {
        this.$viewModel = chatViewModel;
        this.$showVerifyDialog$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C512@23281L128,512@23260L270:ChatScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-188950866, $changed, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:512)");
        }
        $composer.startReplaceableGroup(1822061953);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel);
        final ChatViewModel chatViewModel = this.$viewModel;
        final MutableState<Boolean> mutableState = this.$showVerifyDialog$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$6$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$2$6.invoke$lambda$1$lambda$0(chatViewModel, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6487getLambda4$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ChatViewModel $viewModel, MutableState $showVerifyDialog$delegate) {
        $viewModel.setPeerVerified(true);
        ChatScreenKt.ChatScreen$lambda$9($showVerifyDialog$delegate, false);
        return Unit.INSTANCE;
    }
}
