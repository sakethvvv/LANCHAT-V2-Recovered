package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.AttachFileKt;
import androidx.compose.material.icons.filled.CallEndKt;
import androidx.compose.material.icons.filled.CallKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import com.saketh.lanchat.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
public final class ComposableSingletons$ChatScreenKt {
    public static final ComposableSingletons$ChatScreenKt INSTANCE = new ComposableSingletons$ChatScreenKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    public static Function2<Composer, Integer, Unit> f83lambda1 = ComposableLambdaKt.composableLambdaInstance(-351446506, false, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C378@17116L270:ChatScreen.kt#2zhzo1");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-351446506, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-1.<anonymous> (ChatScreen.kt:378)");
                }
                IconKt.m1937Iconww6aTOc(AttachFileKt.getAttachFile(Icons.INSTANCE.getDefault()), "Attach File", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24)), ColorKt.getAccentCyan(), $composer, 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f84lambda2 = ComposableLambdaKt.composableLambdaInstance(593932868, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C445@20147L41:ChatScreen.kt#2zhzo1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(593932868, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-2.<anonymous> (ChatScreen.kt:445)");
            }
            TextKt.m2464Text4IGK_g("Delete for me", (Modifier) null, ColorKt.getAccentCyan(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-3, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f85lambda3 = ComposableLambdaKt.composableLambdaInstance(-106658619, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-3$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C453@20569L54:ChatScreen.kt#2zhzo1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-106658619, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-3.<anonymous> (ChatScreen.kt:453)");
            }
            TextKt.m2464Text4IGK_g("Delete for everyone", (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927484L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 390, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-4, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f86lambda4 = ComposableLambdaKt.composableLambdaInstance(1476390379, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-4$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C516@23437L71:ChatScreen.kt#2zhzo1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1476390379, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-4.<anonymous> (ChatScreen.kt:516)");
            }
            TextKt.m2464Text4IGK_g("Mark Verified", (Modifier) null, ColorKt.getAccentCyan(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 196614, 0, 131034);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-5, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f87lambda5 = ComposableLambdaKt.composableLambdaInstance(-2137610574, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-5$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C578@25721L70,579@25812L35:ChatScreen.kt#2zhzo1");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2137610574, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-5.<anonymous> (ChatScreen.kt:578)");
                }
                IconKt.m1937Iconww6aTOc(CallKt.getCall(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, ColorKt.getAccentCyan(), $composer, 48, 4);
                TextKt.m2464Text4IGK_g(" Answer", (Modifier) null, ColorKt.getAccentCyan(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-6, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f88lambda6 = ComposableLambdaKt.composableLambdaInstance(50535866, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-6$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C583@26076L80,584@26177L44:ChatScreen.kt#2zhzo1");
            if (($changed & 17) != 16 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(50535866, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-6.<anonymous> (ChatScreen.kt:583)");
                }
                IconKt.m1937Iconww6aTOc(CallEndKt.getCallEnd(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927994L), $composer, 3120, 4);
                TextKt.m2464Text4IGK_g(" End call", (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927994L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 390, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }
    });

    /* JADX INFO: renamed from: lambda-7, reason: not valid java name */
    public static Function3<RowScope, Composer, Integer, Unit> f89lambda7 = ComposableLambdaKt.composableLambdaInstance(-2118069452, false, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt$lambda-7$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
            invoke(rowScope, composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(RowScope TextButton, Composer $composer, int $changed) {
            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
            ComposerKt.sourceInformation($composer, "C590@26400L42:ChatScreen.kt#2zhzo1");
            if (($changed & 17) == 16 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2118069452, $changed, -1, "com.saketh.lanchat.ui.screens.ComposableSingletons$ChatScreenKt.lambda-7.<anonymous> (ChatScreen.kt:590)");
            }
            TextKt.m2464Text4IGK_g("Decline", (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927994L), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 390, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$app_debug, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m6484getLambda1$app_debug() {
        return f83lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6485getLambda2$app_debug() {
        return f84lambda2;
    }

    /* JADX INFO: renamed from: getLambda-3$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6486getLambda3$app_debug() {
        return f85lambda3;
    }

    /* JADX INFO: renamed from: getLambda-4$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6487getLambda4$app_debug() {
        return f86lambda4;
    }

    /* JADX INFO: renamed from: getLambda-5$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6488getLambda5$app_debug() {
        return f87lambda5;
    }

    /* JADX INFO: renamed from: getLambda-6$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6489getLambda6$app_debug() {
        return f88lambda6;
    }

    /* JADX INFO: renamed from: getLambda-7$app_debug, reason: not valid java name */
    public final Function3<RowScope, Composer, Integer, Unit> m6490getLambda7$app_debug() {
        return f89lambda7;
    }
}
