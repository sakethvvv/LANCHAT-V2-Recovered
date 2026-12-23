package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: NearbyDevicesScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NearbyDevicesScreenKt$NearbyDevicesScreen$1$8 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<Boolean> $showDiagnosticsDialog$delegate;

    NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(MutableState<Boolean> mutableState) {
        this.$showDiagnosticsDialog$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showDiagnosticsDialog$delegate) {
        NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$8($showDiagnosticsDialog$delegate, false);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C325@15408L33,325@15387L134:NearbyDevicesScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-166257760, $changed, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:325)");
        }
        $composer.startReplaceableGroup(2070121706);
        ComposerKt.sourceInformation($composer, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$showDiagnosticsDialog$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$8$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NearbyDevicesScreenKt$NearbyDevicesScreen$1$8.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NearbyDevicesScreenKt.INSTANCE.m6505getLambda4$app_debug(), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
