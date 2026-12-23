package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.ui.viewmodels.SettingsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showClearConfirm$delegate;
    final /* synthetic */ SettingsViewModel $viewModel;

    SettingsScreenKt$SettingsScreen$1$3(SettingsViewModel settingsViewModel, MutableState<Boolean> mutableState) {
        this.$viewModel = settingsViewModel;
        this.$showClearConfirm$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C338@14513L124,338@14492L264:SettingsScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-508133009, $changed, -1, "com.saketh.lanchat.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:338)");
        }
        $composer.startReplaceableGroup(-1030614328);
        ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$viewModel);
        final SettingsViewModel settingsViewModel = this.$viewModel;
        final MutableState<Boolean> mutableState = this.$showClearConfirm$delegate;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsScreenKt$SettingsScreen$1$3.invoke$lambda$1$lambda$0(settingsViewModel, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$SettingsScreenKt.INSTANCE.m6511getLambda3$app_debug(), $composer, 805306368, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(SettingsViewModel $viewModel, MutableState $showClearConfirm$delegate) {
        $viewModel.clearAllHistory();
        SettingsScreenKt.SettingsScreen$lambda$10($showClearConfirm$delegate, false);
        return Unit.INSTANCE;
    }
}
