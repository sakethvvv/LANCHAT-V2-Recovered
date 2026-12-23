package com.saketh.lanchat.ui.screens;

import android.net.Uri;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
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
import androidx.compose.ui.draw.ClipKt;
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
import com.saketh.lanchat.ui.theme.LanChatColors;
import com.saketh.lanchat.ui.viewmodels.ChatViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class ChatScreenKt$ChatScreen$2$1$5 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $canAttach;
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ ManagedActivityResultLauncher<String, Uri> $filePickerLauncher;
    final /* synthetic */ MutableState<String> $textInput$delegate;
    final /* synthetic */ ChatViewModel $viewModel;

    ChatScreenKt$ChatScreen$2$1$5(ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher, boolean z, LanChatColors lanChatColors, ChatViewModel chatViewModel, MutableState<String> mutableState) {
        this.$filePickerLauncher = managedActivityResultLauncher;
        this.$canAttach = z;
        this.$colors = lanChatColors;
        this.$viewModel = chatViewModel;
        this.$textInput$delegate = mutableState;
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
        ComposerKt.sourceInformation($composer, "C367@16636L2803:ChatScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1769215275, $changed, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:367)");
        }
        Modifier modifier$iv = PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(10), Dp.m6094constructorimpl(8));
        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
        final ManagedActivityResultLauncher<String, Uri> managedActivityResultLauncher = this.$filePickerLauncher;
        boolean z = this.$canAttach;
        final LanChatColors lanChatColors = this.$colors;
        final ChatViewModel chatViewModel = this.$viewModel;
        final MutableState<String> mutableState = this.$textInput$delegate;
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
        RowScope $this$invoke_u24lambda_u247 = RowScopeInstance.INSTANCE;
        ComposerKt.sourceInformationMarkerStart($composer, -1332969101, "C376@17031L36,374@16940L468,386@17430L39,393@17799L460,391@17627L18,389@17525L909,406@18456L39,414@18888L143,409@18552L869:ChatScreen.kt#2zhzo1");
        $composer.startReplaceableGroup(-735735197);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv = $composer.changedInstance(managedActivityResultLauncher);
        Object it$iv = $composer.rememberedValue();
        if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$5$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$2$1$5.invoke$lambda$7$lambda$1$lambda$0(managedActivityResultLauncher);
                }
            };
            $composer.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv;
        }
        $composer.endReplaceableGroup();
        IconButtonKt.IconButton((Function0) value$iv, null, z, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6484getLambda1$app_debug(), $composer, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 26);
        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer, 6);
        String strChatScreen$lambda$5 = ChatScreenKt.ChatScreen$lambda$5(mutableState);
        TextFieldColors textFieldColorsM2066colors0hiis_0 = OutlinedTextFieldDefaults.INSTANCE.m2066colors0hiis_0(lanChatColors.m6552getTextPrimary0d7_KjU(), lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, 0L, lanChatColors.m6548getInputBackground0d7_KjU(), lanChatColors.m6548getInputBackground0d7_KjU(), 0L, 0L, 0L, 0L, null, Color.INSTANCE.m3781getTransparent0d7_KjU(), Color.INSTANCE.m3781getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 0, 432, 0, 0, 3072, 2147477452, 4095);
        RoundedCornerShape roundedCornerShapeM832RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20));
        Modifier modifierWeight$default = RowScope.weight$default($this$invoke_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
        $composer.startReplaceableGroup(-735716143);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        Object it$iv2 = $composer.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$5$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatScreenKt$ChatScreen$2$1$5.invoke$lambda$7$lambda$3$lambda$2(mutableState, (String) obj);
                }
            };
            $composer.updateRememberedValue(value$iv2);
        } else {
            value$iv2 = it$iv2;
        }
        $composer.endReplaceableGroup();
        OutlinedTextFieldKt.OutlinedTextField(strChatScreen$lambda$5, (Function1<? super String, Unit>) value$iv2, modifierWeight$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.composableLambda($composer, -1341460750, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$5$1$3
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                invoke(composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Composer $composer2, int $changed2) {
                ComposerKt.sourceInformation($composer2, "C392@17687L49:ChatScreen.kt#2zhzo1");
                if (($changed2 & 3) == 2 && $composer2.getSkipping()) {
                    $composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1341460750, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:392)");
                }
                TextKt.m2464Text4IGK_g("Type message...", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 4, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM832RoundedCornerShape0680j_4, textFieldColorsM2066colors0hiis_0, $composer, 12582960, 100663296, 0, 1834872);
        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer, 6);
        Modifier modifierBackground$default = BackgroundKt.background$default(ClipKt.clip(SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(48)), RoundedCornerShapeKt.getCircleShape()), StringsKt.isBlank(ChatScreenKt.ChatScreen$lambda$5(mutableState)) ^ true ? lanChatColors.getAccentGradient() : lanChatColors.getOutgoingBubbleGradient(), null, 0.0f, 6, null);
        boolean z2 = !StringsKt.isBlank(ChatScreenKt.ChatScreen$lambda$5(mutableState));
        $composer.startReplaceableGroup(-735675666);
        ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
        boolean invalid$iv2 = $composer.changedInstance(chatViewModel);
        Object it$iv3 = $composer.rememberedValue();
        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
            value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$5$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ChatScreenKt$ChatScreen$2$1$5.invoke$lambda$7$lambda$5$lambda$4(chatViewModel, mutableState);
                }
            };
            $composer.updateRememberedValue(value$iv3);
        } else {
            value$iv3 = it$iv3;
        }
        $composer.endReplaceableGroup();
        Modifier modifier$iv2 = ClickableKt.m244clickableXHw0xAI$default(modifierBackground$default, z2, null, null, (Function0) value$iv3, 6, null);
        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
        $composer.startReplaceableGroup(733328855);
        ComposerKt.sourceInformation($composer, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
        MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
        int $changed$iv$iv2 = (48 << 3) & 112;
        $composer.startReplaceableGroup(-1323940314);
        ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
        int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
        CompositionLocalMap localMap$iv$iv2 = $composer.getCurrentCompositionLocalMap();
        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
        int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
        if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
        }
        $composer.startReusableNode();
        if ($composer.getInserting()) {
            $composer.createNode(constructor2);
        } else {
            $composer.useNode();
        }
        Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer);
        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
        if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
        }
        function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
        $composer.startReplaceableGroup(2058660585);
        int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
        ComposerKt.sourceInformationMarkerStart($composer, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
        int i4 = ((48 >> 6) & 112) | 6;
        ComposerKt.sourceInformationMarkerStart($composer, -52229757, "C420@19141L258:ChatScreen.kt#2zhzo1");
        IconKt.m1937Iconww6aTOc(SendKt.getSend(Icons.INSTANCE.getDefault()), "Send", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(20)), Color.INSTANCE.m3783getWhite0d7_KjU(), $composer, 3504, 0);
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerEnd($composer);
        $composer.endReplaceableGroup();
        $composer.endNode();
        $composer.endReplaceableGroup();
        $composer.endReplaceableGroup();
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
    public static final Unit invoke$lambda$7$lambda$1$lambda$0(ManagedActivityResultLauncher $filePickerLauncher) {
        $filePickerLauncher.launch("*/*");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$3$lambda$2(MutableState $textInput$delegate, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        $textInput$delegate.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$7$lambda$5$lambda$4(ChatViewModel $viewModel, MutableState $textInput$delegate) {
        $viewModel.sendMessage(ChatScreenKt.ChatScreen$lambda$5($textInput$delegate));
        $textInput$delegate.setValue("");
        return Unit.INSTANCE;
    }
}
