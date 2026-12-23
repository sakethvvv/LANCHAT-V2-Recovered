package com.saketh.lanchat.navigation;

import android.os.Bundle;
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
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.ui.screens.ChatScreenKt;
import com.saketh.lanchat.ui.viewmodels.ChatViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NavigationKt$LanChatNavHost$3$1$14 implements Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> {
    final /* synthetic */ NavHostController $navController;
    final /* synthetic */ LanChatRepository $repository;

    NavigationKt$LanChatNavHost$3$1$14(NavHostController navHostController, LanChatRepository lanChatRepository) {
        this.$navController = navHostController;
        this.$repository = lanChatRepository;
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, NavBackStackEntry navBackStackEntry, Composer composer, Integer num) {
        invoke(animatedContentScope, navBackStackEntry, composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer $composer, int $changed) {
        String string;
        String string2;
        Object value$iv;
        String string3;
        String string4;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation($composer, "C190@8119L899,212@9113L32,210@9032L127:Navigation.kt#cy0tm2");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(221670614, $changed, -1, "com.saketh.lanchat.navigation.LanChatNavHost.<anonymous>.<anonymous>.<anonymous> (Navigation.kt:183)");
        }
        Bundle arguments = backStackEntry.getArguments();
        if (arguments == null || (string = arguments.getString("deviceId")) == null) {
            string = "";
        }
        final String deviceId = string;
        Bundle arguments2 = backStackEntry.getArguments();
        String str = "Peer";
        if (arguments2 == null || (string2 = arguments2.getString("displayName")) == null) {
            string2 = "Peer";
        }
        String rawName = string2;
        String str2 = rawName;
        if (!StringsKt.isBlank(str2)) {
            str = str2;
        }
        final String displayName = str;
        Bundle arguments3 = backStackEntry.getArguments();
        final String ip = (arguments3 == null || (string4 = arguments3.getString("ip")) == null) ? "" : string4;
        Bundle arguments4 = backStackEntry.getArguments();
        final int port = arguments4 != null ? arguments4.getInt("port") : 8888;
        Bundle arguments5 = backStackEntry.getArguments();
        final String publicKey = (arguments5 == null || (string3 = arguments5.getString("publicKey")) == null) ? "" : string3;
        String key$iv = "chat-" + deviceId;
        final LanChatRepository lanChatRepository = this.$repository;
        ViewModelProvider.Factory factory$iv = new ViewModelProvider.Factory() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$14$chatVm$1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (!modelClass.isAssignableFrom(ChatViewModel.class)) {
                    throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
                }
                return new ChatViewModel(lanChatRepository, deviceId, displayName, ip, port, publicKey);
            }
        };
        $composer.startReplaceableGroup(1729797275);
        ComposerKt.sourceInformation($composer, "CC(viewModel)P(3,2,1)*54@2502L7,64@2877L63:ViewModel.kt#3tja67");
        ViewModelStoreOwner viewModelStoreOwner$iv = LocalViewModelStoreOwner.INSTANCE.getCurrent($composer, 6);
        if (viewModelStoreOwner$iv == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        CreationExtras extras$iv = viewModelStoreOwner$iv instanceof HasDefaultViewModelProviderFactory ? ((HasDefaultViewModelProviderFactory) viewModelStoreOwner$iv).getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(ChatViewModel.class), viewModelStoreOwner$iv, key$iv, factory$iv, extras$iv, $composer, ((0 << 3) & 112) | ((0 << 3) & 896) | ((0 << 3) & 7168) | (57344 & (0 << 3)), 0);
        $composer.endReplaceableGroup();
        ChatViewModel chatVm = (ChatViewModel) viewModel;
        $composer.startReplaceableGroup(-1083990833);
        ComposerKt.sourceInformation($composer, "CC(remember):Navigation.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(this.$navController);
        final NavHostController navHostController = this.$navController;
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.navigation.NavigationKt$LanChatNavHost$3$1$14$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NavigationKt$LanChatNavHost$3$1$14.invoke$lambda$2$lambda$1(navHostController);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        ChatScreenKt.ChatScreen(chatVm, (Function0) value$iv, $composer, ChatViewModel.$stable);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(NavHostController $navController) {
        $navController.popBackStack();
        return Unit.INSTANCE;
    }
}
