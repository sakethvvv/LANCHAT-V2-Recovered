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
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.PopUpToBuilder;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt;
import com.saketh.lanchat.ui.viewmodels.NearbyDevicesViewModel;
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
final class NavigationKt$LanChatNavHost$3$1$4 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ ViewModelFactory $factory;
    final /* synthetic */ NavHostController $navController;

    NavigationKt$LanChatNavHost$3$1$4(ViewModelFactory viewModelFactory, NavHostController navHostController) {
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
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation($composer, "C120@4965L28,123@5098L32,124@5165L200,121@5006L373:Navigation.kt#cy0tm2");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-141323174, $changed, -1, "com.saketh.lanchat.navigation.LanChatNavHost.<anonymous>.<anonymous>.<anonymous> (Navigation.kt:120)");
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
        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(NearbyDevicesViewModel.class), viewModelStoreOwner$iv, (String) null, factory$iv, extras$iv, $composer, (($changed$iv << 3) & 112) | (($changed$iv << 3) & 896) | (($changed$iv << 3) & 7168) | (57344 & ($changed$iv << 3)), 0);
        $composer.endReplaceableGroup();
        NearbyDevicesViewModel nearbyVm = (NearbyDevicesViewModel) viewModel;
        $composer.startReplaceableGroup(-1084119313);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$4.invoke$lambda$1$lambda$0(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        Function0 function0 = (Function0) value$iv;
        $composer.endReplaceableGroup();
        $composer.startReplaceableGroup(-1084117001);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(this.$navController);
        final NavHostController navHostController2 = this.$navController;
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$4$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return NavigationKt$LanChatNavHost$3$1$4.invoke$lambda$5$lambda$4(navHostController2, (Peer) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        $composer.endReplaceableGroup();
        NearbyDevicesScreenKt.NearbyDevicesScreen(nearbyVm, function0, (Function1) value$iv2, $composer, NearbyDevicesViewModel.$stable);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4(NavHostController $navController, Peer peer) {
        Intrinsics.checkNotNullParameter(peer, "peer");
        $navController.navigate(Screen.Chat.INSTANCE.createRoute(peer), new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$4$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt$LanChatNavHost$3$1$4.invoke$lambda$5$lambda$4$lambda$3((NavOptionsBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3(NavOptionsBuilder navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.popUpTo(Screen.Nearby.INSTANCE.getRoute(), new Function1() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$4$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavigationKt$LanChatNavHost$3$1$4.invoke$lambda$5$lambda$4$lambda$3$lambda$2((PopUpToBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(PopUpToBuilder popUpTo) {
        Intrinsics.checkNotNullParameter(popUpTo, "$this$popUpTo");
        popUpTo.setInclusive(false);
        return Unit.INSTANCE;
    }
}
