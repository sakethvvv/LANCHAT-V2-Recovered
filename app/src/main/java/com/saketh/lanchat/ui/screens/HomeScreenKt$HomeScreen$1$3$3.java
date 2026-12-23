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
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import com.saketh.lanchat.ui.theme.LanChatColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HomeScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class HomeScreenKt$HomeScreen$1$3$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ MutableState<ConversationEntity> $conversationToDelete$delegate;

    HomeScreenKt$HomeScreen$1$3$3(MutableState<ConversationEntity> mutableState, LanChatColors lanChatColors) {
        this.$conversationToDelete$delegate = mutableState;
        this.$colors = lanChatColors;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(MutableState $conversationToDelete$delegate) {
        $conversationToDelete$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C341@15154L31,341@15133L144:HomeScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-976383946, $changed, -1, "com.saketh.lanchat.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:341)");
        }
        $composer.startReplaceableGroup(1362290886);
        ComposerKt.sourceInformation($composer, "CC(remember):HomeScreen.kt#9igjgp");
        final MutableState<ConversationEntity> mutableState = this.$conversationToDelete$delegate;
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.HomeScreenKt$HomeScreen$1$3$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeScreenKt$HomeScreen$1$3$3.invoke$lambda$1$lambda$0(mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        final LanChatColors lanChatColors = this.$colors;
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer, 433154457, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.HomeScreenKt$HomeScreen$1$3$3.2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope TextButton, Composer $composer2, int $changed2) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                ComposerKt.sourceInformation($composer2, "C342@15213L42:HomeScreen.kt#2zhzo1");
                if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(433154457, $changed2, -1, "com.saketh.lanchat.ui.screens.HomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HomeScreen.kt:342)");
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
