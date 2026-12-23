package com.saketh.lanchat.navigation;

import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.navigation.NamedNavArgument;
import androidx.navigation.NamedNavArgumentKt;
import androidx.navigation.NavArgumentBuilder;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostKt;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.ui.viewmodels.ViewModelFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"LanChatNavHost", "", "navController", "Landroidx/navigation/NavHostController;", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "startDestination", "", "(Landroidx/navigation/NavHostController;Lcom/saketh/lanchat/data/repository/LanChatRepository;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NavigationKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$12(NavHostController navHostController, LanChatRepository lanChatRepository, String str, int i, Composer composer, int i2) {
        LanChatNavHost(navHostController, lanChatRepository, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void LanChatNavHost(final NavHostController navController, final LanChatRepository repository, final String startDestination, Composer $composer, final int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Composer $composer2;
        Intrinsics.checkNotNullParameter(navController, "navController");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(startDestination, "startDestination");
        Composer $composer3 = $composer.startRestartGroup(721740949);
        ComposerKt.sourceInformation($composer3, "C(LanChatNavHost)68@2894L38,69@2959L39,70@3005L6691,65@2775L6921:Navigation.kt#cy0tm2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(navController) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(repository) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changed(startDestination) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(721740949, $dirty2, -1, "com.saketh.lanchat.navigation.LanChatNavHost (Navigation.kt:62)");
            }
            final ViewModelFactory factory = new ViewModelFactory(repository);
            $composer3.startReplaceableGroup(-1206894088);
            ComposerKt.sourceInformation($composer3, "CC(remember):Navigation.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.LanChatNavHost$lambda$1$lambda$0((AnimatedContentTransitionScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Function1 function1 = (Function1) value$iv;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(-1206892007);
            ComposerKt.sourceInformation($composer3, "CC(remember):Navigation.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.LanChatNavHost$lambda$3$lambda$2((AnimatedContentTransitionScope) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            Function1 function2 = (Function1) value$iv2;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(-1206883883);
            ComposerKt.sourceInformation($composer3, "CC(remember):Navigation.kt#9igjgp");
            boolean invalid$iv = $composer3.changedInstance(repository) | $composer3.changedInstance(navController) | $composer3.changedInstance(factory);
            Object it$iv3 = $composer3.rememberedValue();
            if (invalid$iv || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return NavigationKt.LanChatNavHost$lambda$11$lambda$10(repository, navController, factory, (NavGraphBuilder) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer3.endReplaceableGroup();
            $composer2 = $composer3;
            NavHostKt.NavHost(navController, startDestination, null, null, null, function1, function2, null, null, (Function1) value$iv3, $composer3, ($dirty2 & 14) | 1769472 | (($dirty2 >> 3) & 112), 412);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NavigationKt.LanChatNavHost$lambda$12(navController, repository, startDestination, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition LanChatNavHost$lambda$1$lambda$0(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeIn$default(AnimationSpecKt.tween$default(250, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition LanChatNavHost$lambda$3$lambda$2(AnimatedContentTransitionScope NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        return EnterExitTransitionKt.fadeOut$default(AnimationSpecKt.tween$default(250, 0, null, 6, null), 0.0f, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10(LanChatRepository $repository, NavHostController $navController, ViewModelFactory $factory, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, Screen.Onboarding.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1320703219, true, new NavigationKt$LanChatNavHost$3$1$1($repository, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.Home.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1824663580, true, new NavigationKt$LanChatNavHost$3$1$2($factory, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.CallHistory.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(841670203, true, new NavigationKt$LanChatNavHost$3$1$3($repository, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.Nearby.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-141323174, true, new NavigationKt$LanChatNavHost$3$1$4($factory, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.Groups.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1124316551, true, new NavigationKt$LanChatNavHost$3$1$5($repository, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.ContactRequests.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-2107309928, true, new NavigationKt$LanChatNavHost$3$1$6($repository, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.GroupChat.INSTANCE.getRoute(), CollectionsKt.listOf(NamedNavArgumentKt.navArgument("groupId", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$4((NavArgumentBuilder) obj);
            }
        })), null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(1204663991, true, new NavigationKt$LanChatNavHost$3$1$8($repository, $navController)), 124, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.Chat.INSTANCE.getRoute(), CollectionsKt.listOf((Object[]) new NamedNavArgument[]{NamedNavArgumentKt.navArgument("deviceId", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$5((NavArgumentBuilder) obj);
            }
        }), NamedNavArgumentKt.navArgument("displayName", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$6((NavArgumentBuilder) obj);
            }
        }), NamedNavArgumentKt.navArgument("ip", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$7((NavArgumentBuilder) obj);
            }
        }), NamedNavArgumentKt.navArgument("port", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$8((NavArgumentBuilder) obj);
            }
        }), NamedNavArgumentKt.navArgument("publicKey", new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt.LanChatNavHost$lambda$11$lambda$10$lambda$9((NavArgumentBuilder) obj);
            }
        })}), null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(221670614, true, new NavigationKt$LanChatNavHost$3$1$14($navController, $repository)), 124, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.Settings.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-761322763, true, new NavigationKt$LanChatNavHost$3$1$15($factory, $navController)), 126, null);
        NavGraphBuilderKt.composable$default(NavHost, Screen.About.INSTANCE.getRoute(), null, null, null, null, null, null, ComposableLambdaKt.composableLambdaInstance(-1744316140, true, new NavigationKt$LanChatNavHost$3$1$16($navController)), 126, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$4(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.StringType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$5(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.StringType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$6(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.StringType);
        navArgument.setDefaultValue("Peer");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$7(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.StringType);
        navArgument.setDefaultValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$8(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.IntType);
        navArgument.setDefaultValue(8888);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatNavHost$lambda$11$lambda$10$lambda$9(NavArgumentBuilder navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.setType(NavType.StringType);
        navArgument.setDefaultValue("");
        return Unit.INSTANCE;
    }
}
