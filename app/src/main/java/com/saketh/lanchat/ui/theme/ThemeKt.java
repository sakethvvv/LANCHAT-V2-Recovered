package com.saketh.lanchat.ui.theme;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialThemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.saketh.lanchat.domain.model.ThemeMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a*\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\u0011\u0010\f\u001a\r\u0012\u0004\u0012\u00020\t0\r¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0002\u0010\u000f\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"LocalLanChatColors", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Lcom/saketh/lanchat/ui/theme/LanChatColors;", "getLocalLanChatColors", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "DarkColorScheme", "Landroidx/compose/material3/ColorScheme;", "LightColorScheme", "LanChatTheme", "", "themeMode", "Lcom/saketh/lanchat/domain/model/ThemeMode;", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "(Lcom/saketh/lanchat/domain/model/ThemeMode;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ThemeKt {
    private static final ProvidableCompositionLocal<LanChatColors> LocalLanChatColors = CompositionLocalKt.compositionLocalOf$default(null, new Function0() { // from class: com.saketh.lanchat.ui.theme.ThemeKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ThemeKt.LocalLanChatColors$lambda$0();
        }
    }, 1, null);
    private static final ColorScheme DarkColorScheme = ColorSchemeKt.m1734darkColorSchemeCXl9yA$default(ColorKt.getAccentCyan(), Color.INSTANCE.m3772getBlack0d7_KjU(), 0, 0, 0, ColorKt.getAccentBlue(), 0, 0, 0, ColorKt.getAccentViolet(), 0, 0, 0, ColorKt.getDarkBackgroundStart(), ColorKt.getDarkTextPrimary(), ColorKt.getDarkSurfaceGlass(), ColorKt.getDarkTextPrimary(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -123428, 15, null);
    private static final ColorScheme LightColorScheme = ColorSchemeKt.m1738lightColorSchemeCXl9yA$default(ColorKt.getAccentBlue(), Color.INSTANCE.m3783getWhite0d7_KjU(), 0, 0, 0, ColorKt.getAccentIndigo(), 0, 0, 0, ColorKt.getAccentViolet(), 0, 0, 0, ColorKt.getLightBackgroundStart(), ColorKt.getLightTextPrimary(), ColorKt.getLightSurfaceGlass(), ColorKt.getLightTextPrimary(), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -123428, 15, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatTheme$lambda$3(ThemeMode themeMode, Function2 function2, int i, int i2, Composer composer, int i3) {
        LanChatTheme(themeMode, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final ProvidableCompositionLocal<LanChatColors> getLocalLanChatColors() {
        return LocalLanChatColors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LanChatColors LocalLanChatColors$lambda$0() {
        throw new IllegalStateException("LanChatColors not provided".toString());
    }

    public static final void LanChatTheme(ThemeMode themeMode, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        ThemeMode themeMode2;
        final ThemeMode themeMode3;
        final boolean isDark;
        Object value$iv;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(-1571888235);
        ComposerKt.sourceInformation($composer2, "C(LanChatTheme)P(1)108@3730L7,120@4304L251:Theme.kt#6hmzrj");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            themeMode2 = themeMode;
        } else if (($changed & 6) == 0) {
            themeMode2 = themeMode;
            $dirty |= $composer2.changed(themeMode2) ? 4 : 2;
        } else {
            themeMode2 = themeMode;
        }
        if ((i & 2) != 0) {
            $dirty |= 48;
        } else if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 32 : 16;
        }
        if (($dirty & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            themeMode3 = themeMode2;
        } else {
            themeMode3 = i2 != 0 ? ThemeMode.DARK : themeMode2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1571888235, $dirty, -1, "com.saketh.lanchat.ui.theme.LanChatTheme (Theme.kt:65)");
            }
            $composer2.startReplaceableGroup(-205443073);
            ComposerKt.sourceInformation($composer2, "67@2083L21");
            if (themeMode3 == ThemeMode.SYSTEM) {
                isDark = DarkThemeKt.isSystemInDarkTheme($composer2, 0);
            } else if (themeMode3 == ThemeMode.LIGHT) {
                isDark = false;
            } else {
                if (themeMode3 != ThemeMode.DARK) {
                    throw new NoWhenBranchMatchedException();
                }
                isDark = true;
            }
            $composer2.endReplaceableGroup();
            LanChatColors customColors = isDark ? new LanChatColors(true, Brush.Companion.m3703verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(ColorKt.getDarkBackgroundStart()), Color.m3736boximpl(ColorKt.getDarkBackgroundEnd())}), 0.0f, 0.0f, 0, 14, (Object) null), ColorKt.getDarkCardGlass(), ColorKt.getDarkSurfaceGlass(), ColorKt.getDarkBorderGlass(), ColorKt.getDarkTextPrimary(), ColorKt.getDarkTextSecondary(), ColorKt.getDarkTextMuted(), androidx.compose.ui.graphics.ColorKt.Color(4279840571L), ColorKt.getDarkTextPrimary(), ColorKt.getOutgoingBubbleGradient(), Color.INSTANCE.m3783getWhite0d7_KjU(), ColorKt.getPrimaryGradient(), androidx.compose.ui.graphics.ColorKt.Color(4279446071L), null) : new LanChatColors(false, Brush.Companion.m3703verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(ColorKt.getLightBackgroundStart()), Color.m3736boximpl(ColorKt.getLightBackgroundEnd())}), 0.0f, 0.0f, 0, 14, (Object) null), ColorKt.getLightCardGlass(), ColorKt.getLightSurfaceGlass(), ColorKt.getLightBorderGlass(), ColorKt.getLightTextPrimary(), ColorKt.getLightTextSecondary(), ColorKt.getLightTextMuted(), androidx.compose.ui.graphics.ColorKt.Color(4293981943L), ColorKt.getLightTextPrimary(), ColorKt.getOutgoingBubbleGradient(), Color.INSTANCE.m3783getWhite0d7_KjU(), ColorKt.getPrimaryGradient(), androidx.compose.ui.graphics.ColorKt.Color(4293522164L), null);
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localView);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final View view = (View) objConsume;
            $composer2.startReplaceableGroup(-205388063);
            ComposerKt.sourceInformation($composer2, "110@3787L505,110@3776L516");
            if (!view.isInEditMode()) {
                $composer2.startReplaceableGroup(-205386674);
                ComposerKt.sourceInformation($composer2, "CC(remember):Theme.kt#9igjgp");
                boolean invalid$iv = $composer2.changedInstance(view) | $composer2.changed(isDark);
                Object it$iv = $composer2.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.theme.ThemeKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ThemeKt.LanChatTheme$lambda$2$lambda$1(view, isDark);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer2.endReplaceableGroup();
                EffectsKt.SideEffect((Function0) value$iv, $composer2, 0);
            }
            $composer2.endReplaceableGroup();
            CompositionLocalKt.CompositionLocalProvider(LocalLanChatColors.provides(customColors), ComposableLambdaKt.composableLambda($composer2, -727574443, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.theme.ThemeKt.LanChatTheme.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C121@4381L168:Theme.kt#6hmzrj");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-727574443, $changed2, -1, "com.saketh.lanchat.ui.theme.LanChatTheme.<anonymous> (Theme.kt:121)");
                        }
                        MaterialThemeKt.MaterialTheme(isDark ? ThemeKt.DarkColorScheme : ThemeKt.LightColorScheme, null, TypeKt.getTypography(), content, $composer3, 0, 2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), $composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.theme.ThemeKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ThemeKt.LanChatTheme$lambda$3(themeMode3, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LanChatTheme$lambda$2$lambda$1(View $view, boolean $isDark) {
        Window window;
        Context context = $view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return Unit.INSTANCE;
        }
        window.setStatusBarColor(androidx.compose.ui.graphics.ColorKt.m3800toArgb8_81llA($isDark ? ColorKt.getDarkBackgroundStart() : ColorKt.getLightBackgroundStart()));
        window.setNavigationBarColor(androidx.compose.ui.graphics.ColorKt.m3800toArgb8_81llA($isDark ? ColorKt.getDarkBackgroundEnd() : ColorKt.getLightBackgroundEnd()));
        WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, $view);
        Intrinsics.checkNotNullExpressionValue(controller, "getInsetsController(...)");
        controller.setAppearanceLightStatusBars(!$isDark);
        controller.setAppearanceLightNavigationBars(!$isDark);
        return Unit.INSTANCE;
    }
}
