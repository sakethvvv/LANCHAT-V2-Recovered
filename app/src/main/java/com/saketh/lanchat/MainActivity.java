package com.saketh.lanchat;

import android.app.Application;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.EdgeToEdge;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavHostControllerKt;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.ThemeMode;
import com.saketh.lanchat.navigation.NavigationKt;
import com.saketh.lanchat.navigation.Screen;
import com.saketh.lanchat.service.LanChatService;
import com.saketh.lanchat.ui.theme.ThemeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\u0012\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014¨\u0006\n²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u0084\u0002"}, d2 = {"Lcom/saketh/lanchat/MainActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "onStart", "", "onStop", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "app_debug", "themeMode", "Lcom/saketh/lanchat/domain/model/ThemeMode;", "isOnboardingCompleted", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MainActivity extends ComponentActivity {
    public static final int $stable = 0;

    @Override // android.app.Activity
    protected void onStart() {
        LanChatRepository repository;
        super.onStart();
        Application application = getApplication();
        LanChatApp lanChatApp = application instanceof LanChatApp ? (LanChatApp) application : null;
        if (lanChatApp == null || (repository = lanChatApp.getRepository()) == null) {
            return;
        }
        repository.setAppVisible(true);
    }

    @Override // android.app.Activity
    protected void onStop() {
        LanChatRepository repository;
        Application application = getApplication();
        LanChatApp lanChatApp = application instanceof LanChatApp ? (LanChatApp) application : null;
        if (lanChatApp != null && (repository = lanChatApp.getRepository()) != null) {
            repository.setAppVisible(false);
        }
        super.onStop();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable$default(this, null, null, 3, null);
        Application application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.saketh.lanchat.LanChatApp");
        LanChatApp app = (LanChatApp) application;
        LanChatRepository repository = app.getRepository();
        LanChatService.INSTANCE.start(this);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1993341942, true, new AnonymousClass1(repository)), 1, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.MainActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ LanChatRepository $repository;

        AnonymousClass1(LanChatRepository lanChatRepository) {
            this.$repository = lanChatRepository;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        private static final ThemeMode invoke$lambda$0(State<? extends ThemeMode> state) {
            Object thisObj$iv = state.getValue();
            return (ThemeMode) thisObj$iv;
        }

        public final void invoke(Composer $composer, int $changed) {
            ComposerKt.sourceInformation($composer, "C41@1374L40,42@1489L31,44@1534L522:MainActivity.kt#vett5g");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1993341942, $changed, -1, "com.saketh.lanchat.MainActivity.onCreate.<anonymous> (MainActivity.kt:41)");
                }
                State themeMode$delegate = SnapshotStateKt.collectAsState(this.$repository.getThemeMode(), ThemeMode.DARK, null, $composer, 48, 2);
                final State isOnboardingCompleted$delegate = SnapshotStateKt.collectAsState(this.$repository.isOnboardingCompleted(), false, null, $composer, 48, 2);
                ThemeMode themeModeInvoke$lambda$0 = invoke$lambda$0(themeMode$delegate);
                final LanChatRepository lanChatRepository = this.$repository;
                ThemeKt.LanChatTheme(themeModeInvoke$lambda$0, ComposableLambdaKt.composableLambda($composer, -592225284, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.MainActivity.onCreate.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer2, int $changed2) {
                        ComposerKt.sourceInformation($composer2, "C45@1588L454:MainActivity.kt#vett5g");
                        if (($changed2 & 3) != 2 || !$composer2.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-592225284, $changed2, -1, "com.saketh.lanchat.MainActivity.onCreate.<anonymous>.<anonymous> (MainActivity.kt:45)");
                            }
                            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                            final LanChatRepository lanChatRepository2 = lanChatRepository;
                            final State<Boolean> state = isOnboardingCompleted$delegate;
                            SurfaceKt.m2316SurfaceT9BRK9s(modifierFillMaxSize$default, null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -129373161, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.MainActivity.onCreate.1.1.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed3) {
                                    ComposerKt.sourceInformation($composer3, "C46@1673L23,49@1829L195:MainActivity.kt#vett5g");
                                    if (($changed3 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-129373161, $changed3, -1, "com.saketh.lanchat.MainActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:46)");
                                        }
                                        NavHostController navController = NavHostControllerKt.rememberNavController(new Navigator[0], $composer3, 0);
                                        String startRoute = AnonymousClass1.invoke$lambda$1(state) ? Screen.Home.INSTANCE.getRoute() : Screen.Onboarding.INSTANCE.getRoute();
                                        NavigationKt.LanChatNavHost(navController, lanChatRepository2, startRoute, $composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }), $composer2, 12582918, 126);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer2.skipToGroupEnd();
                    }
                }), $composer, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean invoke$lambda$1(State<Boolean> state) {
            Object thisObj$iv = state.getValue();
            return ((Boolean) thisObj$iv).booleanValue();
        }
    }
}
