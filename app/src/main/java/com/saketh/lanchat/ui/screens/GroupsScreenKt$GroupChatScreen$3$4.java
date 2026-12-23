package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.SendKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.ui.theme.ColorKt;
import com.saketh.lanchat.ui.theme.LanChatColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class GroupsScreenKt$GroupChatScreen$3$4 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ String $groupId;
    final /* synthetic */ LanChatRepository $repository;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<String> $text$delegate;

    GroupsScreenKt$GroupChatScreen$3$4(LanChatColors lanChatColors, CoroutineScope coroutineScope, LanChatRepository lanChatRepository, String str, MutableState<String> mutableState) {
        this.$colors = lanChatColors;
        this.$scope = coroutineScope;
        this.$repository = lanChatRepository;
        this.$groupId = str;
        this.$text$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Object value$iv;
        ComposerKt.sourceInformation($composer, "C349@17299L1515:GroupsScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1231330439, $changed, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:349)");
        }
        Modifier modifier$iv = PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(8), Dp.m6094constructorimpl(6));
        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
        final LanChatColors lanChatColors = this.$colors;
        final CoroutineScope coroutineScope = this.$scope;
        final LanChatRepository lanChatRepository = this.$repository;
        final String str = this.$groupId;
        final MutableState<String> mutableState = this.$text$delegate;
        $composer.startReplaceableGroup(693286680);
        ComposerKt.sourceInformation($composer, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((390 >> 3) & 14) | ((390 >> 3) & 112));
        int $changed$iv$iv = (390 << 3) & 112;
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
        ComposerKt.sourceInformationMarkerStart($composer, -326681643, "C92@4661L9:Row.kt#2w3rfo");
        int i2 = ((390 >> 6) & 112) | 6;
        RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, 145821816, "C356@17790L450,352@17539L13,350@17442L876,368@18438L205,366@18339L457:GroupsScreen.kt#2zhzo1");
        String strGroupChatScreen$lambda$42 = GroupsScreenKt.GroupChatScreen$lambda$42(mutableState);
        TextFieldColors textFieldColorsM2066colors0hiis_0 = OutlinedTextFieldDefaults.INSTANCE.m2066colors0hiis_0(lanChatColors.m6552getTextPrimary0d7_KjU(), lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, 0L, Color.INSTANCE.m3781getTransparent0d7_KjU(), Color.INSTANCE.m3781getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, null, Color.INSTANCE.m3781getTransparent0d7_KjU(), Color.INSTANCE.m3781getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 221184, 432, 0, 0, 3072, 2147477452, 4095);
        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
        $composer.startReplaceableGroup(1667273678);
        ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
        Object value$iv2 = $composer.rememberedValue();
        if (value$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$4$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GroupsScreenKt$GroupChatScreen$3$4.invoke$lambda$4$lambda$1$lambda$0(mutableState, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        }
        $composer.endReplaceableGroup();
        OutlinedTextFieldKt.OutlinedTextField(strGroupChatScreen$lambda$42, (Function1<? super String, Unit>) value$iv2, modifierWeight$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.composableLambda($composer, -662828316, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$4$1$2
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C353@17594L51:GroupsScreen.kt#2zhzo1");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-662828316, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:353)");
                }
                TextKt.m2464Text4IGK_g("Message the group", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 0, (MutableInteractionSource) null, (Shape) null, textFieldColorsM2066colors0hiis_0, $composer, 12582960, 113246208, 0, 3800952);
        boolean z = !StringsKt.isBlank(GroupsScreenKt.GroupChatScreen$lambda$42(mutableState));
        $composer.startReplaceableGroup(1667302638);
        ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(coroutineScope) | $composer.changedInstance(lanChatRepository) | $composer.changed(str);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$4$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GroupsScreenKt$GroupChatScreen$3$4.invoke$lambda$4$lambda$3$lambda$2(coroutineScope, mutableState, lanChatRepository, str);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        IconButtonKt.IconButton((Function0) value$iv, null, z, null, null, ComposableLambdaKt.composableLambda($composer, 118364936, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$4$1$4
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C373@18668L126:GroupsScreen.kt#2zhzo1");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(118364936, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:373)");
                }
                IconKt.m1937Iconww6aTOc(SendKt.getSend(Icons.INSTANCE.getDefault()), "Send to group", (Modifier) null, StringsKt.isBlank(GroupsScreenKt.GroupChatScreen$lambda$42(mutableState)) ^ true ? ColorKt.getAccentCyan() : lanChatColors.m6551getTextMuted0d7_KjU(), $composer2, 48, 4);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endReplaceableGroup();
        $composer.endNode();
        $composer.endReplaceableGroup();
        $composer.endReplaceableGroup();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(MutableState $text$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $text$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(CoroutineScope $scope, MutableState $text$delegate, LanChatRepository $repository, String $groupId) {
        String outgoing = GroupsScreenKt.GroupChatScreen$lambda$42($text$delegate);
        $text$delegate.setValue("");
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GroupsScreenKt$GroupChatScreen$3$4$1$3$1$1($repository, $groupId, outgoing, null), 3, null);
        return Unit.INSTANCE;
    }
}
