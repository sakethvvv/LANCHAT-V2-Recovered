package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import com.saketh.lanchat.ui.viewmodels.HomeViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class HomeScreenKt$HomeScreen$1$3$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ ConversationEntity $conv;
    final /* synthetic */ MutableState<ConversationEntity> $conversationToDelete$delegate;
    final /* synthetic */ HomeViewModel $viewModel;

    HomeScreenKt$HomeScreen$1$3$2(HomeViewModel homeViewModel, ConversationEntity conversationEntity, MutableState<ConversationEntity> mutableState) {
        this.$viewModel = homeViewModel;
        this.$conv = conversationEntity;
        this.$conversationToDelete$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C333@14796L147,333@14775L284:HomeScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(916300664, $changed, -1, "com.saketh.lanchat.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:333)");
        }
        $composer.startReplaceableGroup(1362279546);
        ComposerKt.sourceInformation($composer, "CC(remember):HomeScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$conv);
        final HomeViewModel homeViewModel = this.$viewModel;
        final ConversationEntity conversationEntity = this.$conv;
        final MutableState<ConversationEntity> mutableState = this.$conversationToDelete$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.HomeScreenKt$HomeScreen$1$3$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt$HomeScreen$1$3$2.invoke$lambda$1$lambda$0(homeViewModel, conversationEntity, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$HomeScreenKt.INSTANCE.m6501getLambda3$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(HomeViewModel $viewModel, ConversationEntity $conv, MutableState $conversationToDelete$delegate) {
        $viewModel.deleteConversation($conv.getPeerDeviceId());
        $conversationToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
