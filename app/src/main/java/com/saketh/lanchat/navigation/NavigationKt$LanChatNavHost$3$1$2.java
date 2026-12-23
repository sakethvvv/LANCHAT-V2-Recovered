package com.saketh.lanchat.navigation;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.ui.screens.HomeScreenKt;
import com.saketh.lanchat.ui.viewmodels.HomeViewModel;
import com.saketh.lanchat.ui.viewmodels.ViewModelFactory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NavigationKt$LanChatNavHost$3$1$2 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ ViewModelFactory $factory;
    final /* synthetic */ NavHostController $navController;

    NavigationKt$LanChatNavHost$3$1$2(ViewModelFactory viewModelFactory, NavHostController navHostController) {
        this.$factory = viewModelFactory;
        this.$navController = navHostController;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, Integer num) {
        invoke(animatedContentScope, navBackStackEntry, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope composable, NavBackStackEntry it, Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C83@3442L28,86@3566L474,97@4079L83,100@4201L83,103@4332L92,106@4465L85,109@4594L88,84@3483L1213:Navigation.kt#cy0tm2");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1824663580, $changed, -1, "com.saketh.lanchat.navigation.LanChatNavHost.<anonymous>.<anonymous>.<anonymous> (Navigation.kt:83)");
        }
        ViewModelProvider.Factory factory$iv = this.$factory;
        int $changed$iv = ViewModelFactory.$stable << 6;
        $composer.startReplaceableGroup(1729797275);
        ComposerKt.sourceInformation($composer, "CC(viewModel)P(3,2,1)*54@2502L7,64@2877L63:ViewModel.kt#3tja67");
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, 6);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = viewModelStoreOwner$iv instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) viewModelStoreOwner$iv).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(HomeViewModel.class), viewModelStoreOwner$iv, (String) null, factory$iv, extras$iv, $composer, (($changed$iv << 3) & 112) | (($changed$iv << 3) & 896) | (($changed$iv << 3) & 7168) | (57344 & ($changed$iv << 3)), 0);
        $composer.endReplaceableGroup();
        HomeViewModel homeVm = (HomeViewModel) viewModel;
        $composer.startReplaceableGroup(-1084167895);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$1$lambda$0(navHostController, (ConversationEntity) obj);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        Function1 function1 = (Function1) value$iv;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084151870);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$3$lambda$2(navHostController2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        Function0 function0 = (Function0) value$iv2;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084147966);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv3 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController3 = this.$navController;
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$5$lambda$4(navHostController3);
                }
            };
            $composer.updateRememberedValue(value$iv3);
        } else {
            value$iv3 = it$iv3;
        }
        Function0 function2 = (Function0) value$iv3;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084143765);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv4 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController4 = this.$navController;
        Object it$iv4 = $composer.rememberedValue();
        if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
            value$iv4 = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$7$lambda$6(navHostController4);
                }
            };
            $composer.updateRememberedValue(value$iv4);
        } else {
            value$iv4 = it$iv4;
        }
        Function0 function3 = (Function0) value$iv4;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084139516);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv5 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController5 = this.$navController;
        Object it$iv5 = $composer.rememberedValue();
        if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
            value$iv5 = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$9$lambda$8(navHostController5);
                }
            };
            $composer.updateRememberedValue(value$iv5);
        } else {
            value$iv5 = it$iv5;
        }
        Function0 function4 = (Function0) value$iv5;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084135385);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv6 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController6 = this.$navController;
        Object it$iv6 = $composer.rememberedValue();
        if (invalid$iv6 || it$iv6 == Composer.INSTANCE.getEmpty()) {
            value$iv6 = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$2$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$2.invoke$lambda$11$lambda$10(navHostController6);
                }
            };
            $composer.updateRememberedValue(value$iv6);
        } else {
            value$iv6 = it$iv6;
        }
        $composer.endReplaceableGroup();
        HomeScreenKt.HomeScreen(homeVm, function1, function0, function2, function3, function4, (Function0) value$iv6, $composer, HomeViewModel.$stable);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController, ConversationEntity conv) {
        Intrinsics.checkNotNullParameter(conv, "conv");
        Peer peer = new Peer(conv.getPeerDeviceId(), conv.getPeerDisplayName(), conv.getPeerIp(), conv.getPeerPort(), conv.getPeerPublicKey(), conv.isOnline(), false, 0L, 192, null);
        NavController.navigate$default($navController, Screen.Chat.INSTANCE.createRoute(peer), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(NavHostController $navController) {
        NavController.navigate$default($navController, Screen.Nearby.INSTANCE.getRoute(), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController) {
        NavController.navigate$default($navController, Screen.Groups.INSTANCE.getRoute(), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$6(NavHostController $navController) {
        NavController.navigate$default($navController, Screen.ContactRequests.INSTANCE.getRoute(), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$9$lambda$8(NavHostController $navController) {
        NavController.navigate$default($navController, Screen.Settings.INSTANCE.getRoute(), null, null, 6, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10(NavHostController $navController) {
        NavController.navigate$default($navController, Screen.CallHistory.INSTANCE.getRoute(), null, null, 6, null);
        return Unit.INSTANCE;
    }
}
