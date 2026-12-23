package com.saketh.lanchat.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavHostController;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.ui.screens.CallHistoryScreenKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NavigationKt$LanChatNavHost$3$1$3 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ LanChatRepository $repository;

    NavigationKt$LanChatNavHost$3$1$3(LanChatRepository lanChatRepository, NavHostController navHostController) {
        this.$repository = lanChatRepository;
        this.$navController = navHostController;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, Integer num) {
        invoke(animatedContentScope, navBackStackEntry, composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object value$iv;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C116@4827L32,116@4767L93:Navigation.kt#cy0tm2");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(841670203, $changed, -1, "com.saketh.lanchat.navigation.LanChatNavHost.<anonymous>.<anonymous>.<anonymous> (Navigation.kt:116)");
        }
        LanChatRepository lanChatRepository = this.$repository;
        $composer.startReplaceableGroup(-1084127985);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$3$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$3.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        CallHistoryScreenKt.CallHistoryScreen(lanChatRepository, (Function0) value$iv, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }
}
