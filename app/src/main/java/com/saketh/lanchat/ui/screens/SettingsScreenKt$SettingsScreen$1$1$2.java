package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.DarkModeKt;
import androidx.compose.material.icons.filled.LightModeKt;
import androidx.compose.material.icons.filled.SettingsBrightnessKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.saketh.lanchat.domain.model.ThemeMode;
import com.saketh.lanchat.ui.viewmodels.SettingsViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class SettingsScreenKt$SettingsScreen$1$1$2 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ State<ThemeMode> $themeMode$delegate;
    final /* synthetic */ SettingsViewModel $viewModel;

    /* JADX WARN: Multi-variable type inference failed */
    SettingsScreenKt$SettingsScreen$1$1$2(SettingsViewModel settingsViewModel, State<? extends ThemeMode> state) {
        this.$viewModel = settingsViewModel;
        this.$themeMode$delegate = state;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        ComposerKt.sourceInformation($composer, "C128@5246L1201:SettingsScreen.kt#2zhzo1");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-797554095, $changed, -1, "com.saketh.lanchat.ui.screens.SettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreen.kt:128)");
            }
            Modifier modifier$iv = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8));
            final SettingsViewModel settingsViewModel = this.$viewModel;
            State<ThemeMode> state = this.$themeMode$delegate;
            $composer.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            $composer.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor;
                $composer.createNode(function0);
            } else {
                function0 = constructor;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer.startReplaceableGroup(2058660585);
            int i = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1816586074, "C134@5599L42,129@5310L353,141@5974L43,136@5684L355,148@6363L44,143@6060L369:SettingsScreen.kt#2zhzo1");
            ImageVector darkMode = DarkModeKt.getDarkMode(Icons.INSTANCE.getDefault());
            boolean z = SettingsScreenKt.SettingsScreen$lambda$0(state) == ThemeMode.DARK;
            $composer.startReplaceableGroup(-1742507596);
            ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean invalid$iv = $composer.changedInstance(settingsViewModel);
            Object it$iv = $composer.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt$SettingsScreen$1$1$2.invoke$lambda$6$lambda$1$lambda$0(settingsViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer.endReplaceableGroup();
            SettingsScreenKt.ThemeOptionRow("Dark Glass", "Deep midnight navy with cyan glows", darkMode, z, (Function0) value$iv, $composer, 54);
            ImageVector lightMode = LightModeKt.getLightMode(Icons.INSTANCE.getDefault());
            boolean z2 = SettingsScreenKt.SettingsScreen$lambda$0(state) == ThemeMode.LIGHT;
            $composer.startReplaceableGroup(-1742495595);
            ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer.changedInstance(settingsViewModel);
            Object it$iv2 = $composer.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$1$2$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt$SettingsScreen$1$1$2.invoke$lambda$6$lambda$3$lambda$2(settingsViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            $composer.endReplaceableGroup();
            SettingsScreenKt.ThemeOptionRow("Light Glass", "Frosty white with indigo accents", lightMode, z2, (Function0) value$iv2, $composer, 54);
            ImageVector settingsBrightness = SettingsBrightnessKt.getSettingsBrightness(Icons.INSTANCE.getDefault());
            boolean z3 = SettingsScreenKt.SettingsScreen$lambda$0(state) == ThemeMode.SYSTEM;
            $composer.startReplaceableGroup(-1742483146);
            ComposerKt.sourceInformation($composer, "CC(remember):SettingsScreen.kt#9igjgp");
            boolean invalid$iv3 = $composer.changedInstance(settingsViewModel);
            Object it$iv3 = $composer.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.SettingsScreenKt$SettingsScreen$1$1$2$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreenKt$SettingsScreen$1$1$2.invoke$lambda$6$lambda$5$lambda$4(settingsViewModel);
                    }
                };
                $composer.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            $composer.endReplaceableGroup();
            SettingsScreenKt.ThemeOptionRow("System Default", "Follow Android system appearance", settingsBrightness, z3, (Function0) value$iv3, $composer, 54);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endReplaceableGroup();
            $composer.endNode();
            $composer.endReplaceableGroup();
            $composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                return;
            }
            return;
        }
        $composer.skipToGroupEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$1$lambda$0(SettingsViewModel $viewModel) {
        $viewModel.setThemeMode(ThemeMode.DARK);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$3$lambda$2(SettingsViewModel $viewModel) {
        $viewModel.setThemeMode(ThemeMode.LIGHT);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$6$lambda$5$lambda$4(SettingsViewModel $viewModel) {
        $viewModel.setThemeMode(ThemeMode.SYSTEM);
        return Unit.INSTANCE;
    }
}
