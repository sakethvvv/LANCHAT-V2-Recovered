package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.ButtonKt;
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
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.ui.theme.LanChatColors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class GroupsScreenKt$GroupChatScreen$4$3 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ String $groupId;
    final /* synthetic */ Message $message;
    final /* synthetic */ LanChatRepository $repository;
    final /* synthetic */ CoroutineScope $scope;
    final /* synthetic */ MutableState<Message> $selectedMessage$delegate;

    GroupsScreenKt$GroupChatScreen$4$3(Message message, CoroutineScope coroutineScope, LanChatRepository lanChatRepository, String str, MutableState<Message> mutableState, LanChatColors lanChatColors) {
        this.$message = message;
        this.$scope = coroutineScope;
        this.$repository = lanChatRepository;
        this.$groupId = str;
        this.$selectedMessage$delegate = mutableState;
        this.$colors = lanChatColors;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        boolean z;
        Object value$iv;
        Object value$iv2;
        ComposerKt.sourceInformation($composer, "C398@19934L579:GroupsScreen.kt#2zhzo1");
        if (($changed & 3) == 2 && $composer.getSkipping()) {
            $composer.skipToGroupEnd();
            return;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1323953390, $changed, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:398)");
        }
        final Message message = this.$message;
        final CoroutineScope coroutineScope = this.$scope;
        final LanChatRepository lanChatRepository = this.$repository;
        final String str = this.$groupId;
        final MutableState<Message> mutableState = this.$selectedMessage$delegate;
        final LanChatColors lanChatColors = this.$colors;
        $composer.startReplaceableGroup(693286680);
        ComposerKt.sourceInformation($composer, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
        Modifier modifier$iv = Modifier.INSTANCE;
        Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
        int $changed$iv$iv = (0 << 3) & 112;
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
        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
        int i2 = ((0 >> 6) & 112) | 6;
        Composer $composer2 = $composer;
        ComposerKt.sourceInformationMarkerStart($composer2, 148294283, "C405@20375L26,405@20354L141:GroupsScreen.kt#2zhzo1");
        $composer2.startReplaceableGroup(1667351510);
        ComposerKt.sourceInformation($composer2, "400@20062L189,400@20041L270");
        if (!message.isOutgoing() || message.getDeletedForEveryone()) {
            $composer2 = $composer2;
            z = false;
        } else {
            $composer2.startReplaceableGroup(1667354590);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changedInstance(coroutineScope) | $composer2.changedInstance(lanChatRepository) | $composer2.changed(str) | $composer2.changed(message);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                z = false;
                value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$3$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GroupsScreenKt$GroupChatScreen$4$3.invoke$lambda$4$lambda$1$lambda$0(coroutineScope, lanChatRepository, str, message, mutableState);
                    }
                };
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv;
                z = false;
            }
            $composer2.endReplaceableGroup();
            ButtonKt.TextButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6498getLambda7$app_debug(), $composer2, 805306368, 510);
        }
        $composer2.endReplaceableGroup();
        Composer $composer3 = $composer2;
        $composer3.startReplaceableGroup(1667364443);
        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
        Object it$iv2 = $composer3.rememberedValue();
        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
            value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$3$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GroupsScreenKt$GroupChatScreen$4$3.invoke$lambda$4$lambda$3$lambda$2(mutableState);
                }
            };
            $composer3.updateRememberedValue(value$iv);
        } else {
            value$iv = it$iv2;
        }
        $composer3.endReplaceableGroup();
        ButtonKt.TextButton((Function0) value$iv, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, 1249445875, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$3$1$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                invoke(rowScope, composer, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(RowScope TextButton, Composer $composer4, int $changed2) {
                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                ComposerKt.sourceInformation($composer4, "C406@20429L44:GroupsScreen.kt#2zhzo1");
                if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                    $composer4.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1249445875, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:406)");
                }
                TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }), $composer3, 805306374, 510);
        ComposerKt.sourceInformationMarkerEnd($composer3);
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
    public static final Unit invoke$lambda$4$lambda$1$lambda$0(CoroutineScope $scope, LanChatRepository $repository, String $groupId, Message $message, MutableState $selectedMessage$delegate) {
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GroupsScreenKt$GroupChatScreen$4$3$1$1$1$1($repository, $groupId, $message, null), 3, null);
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $selectedMessage$delegate) {
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }
}
