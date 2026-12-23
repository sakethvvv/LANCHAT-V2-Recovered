package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.saketh.lanchat.ui.theme.LanChatColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$1$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ MutableState<Boolean> $showClearConfirm$delegate;

    SettingsScreenKt$SettingsScreen$1$4(MutableState<Boolean> mutableState, LanChatColors lanChatColors) {
        this.$showClearConfirm$delegate = mutableState;
        this.$colors = lanChatColors;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $showClearConfirm$delegate) {
        SettingsScreenKt.SettingsScreen$lambda$10($showClearConfirm$delegate, false);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C346@14851L28,346@14830L141:SettingsScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1706250609, $changed, -1, "com.saketh.lanchat.ui.screens.SettingsScreen.<anonymous>.<anonymous> (SettingsScreen.kt:346)");
        }
        $composer.startReplaceableGroup(-1030603608);
        ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
        final MutableState<Boolean> mutableState = this.$showClearConfirm$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SettingsScreenKt$SettingsScreen$1$4.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        final LanChatColors lanChatColors = this.$colors;
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer, -951276306, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$4.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope TextButton, Composer $composer2, int $changed2) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                ComposerKt.sourceInformation($composer2, "C347@14907L42:SettingsScreen.kt#2zhzo1");
                if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-951276306, $changed2, -1, "com.saketh.lanchat.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:347)");
                }
                TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), $composer, 805306374, 510);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
