package com.saketh.lanchat.ui.screens;

import androidx.compose.material3.ButtonKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.ui.viewmodels.NearbyDevicesViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NearbyDevicesScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NearbyDevicesScreenKt$NearbyDevicesScreen$1$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ MutableState<String> $manualConnectStatus$delegate;
    final /* synthetic */ MutableState<String> $manualIp$delegate;
    final /* synthetic */ MutableState<String> $manualPort$delegate;
    final /* synthetic */ Function1<Peer, Unit> $onPeerSelected;
    final /* synthetic */ MutableState<Boolean> $showManualIpDialog$delegate;
    final /* synthetic */ NearbyDevicesViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(NearbyDevicesViewModel nearbyDevicesViewModel, Function1<? super Peer, Unit> function1, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<String> mutableState3, MutableState<Boolean> mutableState4) {
        this.$viewModel = nearbyDevicesViewModel;
        this.$onPeerSelected = function1;
        this.$manualPort$delegate = mutableState;
        this.$manualIp$delegate = mutableState2;
        this.$manualConnectStatus$delegate = mutableState3;
        this.$showManualIpDialog$delegate = mutableState4;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C273@12261L815,272@12215L997:NearbyDevicesScreen.kt#2zhzo1");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(117863017, $changed, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:272)");
            }
            $composer.startReplaceableGroup(2070021784);
            ComposerKt.sourceInformation($composer, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(this.$viewModel) | $composer.changed(this.$onPeerSelected);
            final NearbyDevicesViewModel nearbyDevicesViewModel = this.$viewModel;
            final MutableState<String> mutableState = this.$manualPort$delegate;
            final MutableState<String> mutableState2 = this.$manualIp$delegate;
            final MutableState<String> mutableState3 = this.$manualConnectStatus$delegate;
            final Function1<Peer, Unit> function1 = this.$onPeerSelected;
            final MutableState<Boolean> mutableState4 = this.$showManualIpDialog$delegate;
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt$NearbyDevicesScreen$1$3.invoke$lambda$2$lambda$1(nearbyDevicesViewModel, mutableState, mutableState2, mutableState3, function1, mutableState4);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceableGroup();
            ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableSingletons$NearbyDevicesScreenKt.INSTANCE.m6502getLambda1$app_debug(), $composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(NearbyDevicesViewModel $viewModel, MutableState $manualPort$delegate, final MutableState $manualIp$delegate, final MutableState $manualConnectStatus$delegate, final Function1 $onPeerSelected, final MutableState $showManualIpDialog$delegate) {
        Integer intOrNull = StringsKt.toIntOrNull(NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$13($manualPort$delegate));
        int port = intOrNull != null ? intOrNull.intValue() : 8888;
        if (!StringsKt.isBlank(NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$10($manualIp$delegate))) {
            $manualConnectStatus$delegate.setValue("Connecting...");
            final int i = port;
            $viewModel.connectManualIp(StringsKt.trim((CharSequence) NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$10($manualIp$delegate)).toString(), port, new Function2() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NearbyDevicesScreenKt$NearbyDevicesScreen$1$3.invoke$lambda$2$lambda$1$lambda$0($onPeerSelected, i, $showManualIpDialog$delegate, $manualConnectStatus$delegate, $manualIp$delegate, ((Boolean) obj).booleanValue(), (Peer) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 $onPeerSelected, int $port, MutableState $showManualIpDialog$delegate, MutableState $manualConnectStatus$delegate, MutableState $manualIp$delegate, boolean success, Peer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        if (success) {
            NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$5($showManualIpDialog$delegate, false);
            $manualConnectStatus$delegate.setValue(null);
            $onPeerSelected.invoke(peer);
        } else {
            $manualConnectStatus$delegate.setValue("Could not reach " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$10($manualIp$delegate) + ":" + $port);
        }
        return Unit.INSTANCE;
    }
}
