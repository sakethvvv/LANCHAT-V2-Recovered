package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowBackKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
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
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.saketh.lanchat.data.local.entity.GroupEntity;
import com.saketh.lanchat.data.local.entity.GroupMemberEntity;
import com.saketh.lanchat.ui.components.ComponentsKt;
import com.saketh.lanchat.ui.theme.LanChatColors;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class GroupsScreenKt$GroupChatScreen$3$1 implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ boolean $canPost;
    final /* synthetic */ LanChatColors $colors;
    final /* synthetic */ State<GroupEntity> $group$delegate;
    final /* synthetic */ State<List<GroupMemberEntity>> $members$delegate;
    final /* synthetic */ Function0<Unit> $onNavigateBack;
    final /* synthetic */ MutableState<Boolean> $showManageMembers$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    GroupsScreenKt$GroupChatScreen$3$1(Function0<Unit> function0, State<GroupEntity> state, LanChatColors lanChatColors, boolean z, State<? extends List<GroupMemberEntity>> state2, MutableState<Boolean> mutableState) {
        this.$onNavigateBack = function0;
        this.$group$delegate = state;
        this.$colors = lanChatColors;
        this.$canPost = z;
        this.$members$delegate = state2;
        this.$showManageMembers$delegate = mutableState;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
        invoke(composer, num.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0338  */
    /* JADX WARN: Code duplicated, block: B:57:0x037b  */
    /* JADX WARN: Code duplicated, block: B:58:0x037e  */
    /* JADX WARN: Code duplicated, block: B:64:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:66:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x041a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0428  */
    /* JADX WARN: Code duplicated, block: B:73:0x046a  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public final void invoke(Composer $composer, int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        String str;
        GroupEntity groupEntityGroupChatScreen$lambda$38;
        String str2;
        String str3;
        GroupEntity groupEntityGroupChatScreen$lambda$39;
        boolean z;
        Object it$iv;
        Object value$iv;
        String name;
        String name2;
        ComposerKt.sourceInformation($composer, "C310@15270L1001:GroupsScreen.kt#2zhzo1");
        if (($changed & 3) != 2 || !$composer.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2121841767, $changed, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:310)");
            }
            Modifier modifier$iv = PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(8));
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            Function0<Unit> function2 = this.$onNavigateBack;
            State<GroupEntity> state = this.$group$delegate;
            LanChatColors lanChatColors = this.$colors;
            boolean z2 = this.$canPost;
            State<List<GroupMemberEntity>> state2 = this.$members$delegate;
            final MutableState<Boolean> mutableState = this.$showManageMembers$delegate;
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
            RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer, 143760564, "C311@15379L85,312@15481L29,313@15527L52,314@15596L29,315@15642L333:GroupsScreen.kt#2zhzo1");
            ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), function2, null, "Back", 0L, $composer, 3072, 20);
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer, 6);
            GroupEntity groupEntityGroupChatScreen$lambda$310 = GroupsScreenKt.GroupChatScreen$lambda$38(state);
            ComponentsKt.m6465GradientAvatar942rkJo((groupEntityGroupChatScreen$lambda$310 == null || (name2 = groupEntityGroupChatScreen$lambda$310.getName()) == null) ? "Group" : name2, null, Dp.m6094constructorimpl(42), null, $composer, 384, 10);
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer, 6);
            Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv2 = (0 << 3) & 112;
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
                function1 = constructor2;
                $composer.createNode(function1);
            } else {
                function1 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                str = "Group";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer.startReplaceableGroup(2058660585);
                int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i4 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1379591866, "C316@15692L122,317@15835L122:GroupsScreen.kt#2zhzo1");
                groupEntityGroupChatScreen$lambda$38 = GroupsScreenKt.GroupChatScreen$lambda$38(state);
                if (groupEntityGroupChatScreen$lambda$38 != null || (name = groupEntityGroupChatScreen$lambda$38.getName()) == null) {
                    str2 = str;
                } else {
                    str2 = name;
                }
                TextKt.m2464Text4IGK_g(str2, (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3072, 122834);
                int size = GroupsScreenKt.GroupChatScreen$lambda$39(state2).size();
                if (z2) {
                    str3 = "Admin";
                } else {
                    str3 = "Read only";
                }
                TextKt.m2464Text4IGK_g(size + " members · " + str3, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer);
                ComposerKt.sourceInformationMarkerEnd($composer);
                $composer.endReplaceableGroup();
                $composer.endNode();
                $composer.endReplaceableGroup();
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(1667224426);
                ComposerKt.sourceInformation($composer, "320@16063L28,320@16042L197");
                groupEntityGroupChatScreen$lambda$39 = GroupsScreenKt.GroupChatScreen$lambda$38(state);
                if (groupEntityGroupChatScreen$lambda$39 == null && groupEntityGroupChatScreen$lambda$39.isAdmin()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    $composer.startReplaceableGroup(1667226461);
                    ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv = $composer.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt$GroupChatScreen$3$1.invoke$lambda$3$lambda$2$lambda$1(mutableState);
                            }
                        };
                        $composer.updateRememberedValue(value$iv);
                    } else {
                        value$iv = it$iv;
                    }
                    $composer.endReplaceableGroup();
                    IconButtonKt.IconButton((Function0) value$iv, null, false, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6496getLambda5$app_debug(), $composer, 196614, 30);
                }
                $composer.endReplaceableGroup();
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
            str = "Group";
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
            $composer.startReplaceableGroup(2058660585);
            int i5 = ($changed$iv$iv$iv2 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i6 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer, 1379591866, "C316@15692L122,317@15835L122:GroupsScreen.kt#2zhzo1");
            groupEntityGroupChatScreen$lambda$38 = GroupsScreenKt.GroupChatScreen$lambda$38(state);
            if (groupEntityGroupChatScreen$lambda$38 != null) {
                str2 = str;
            } else {
                str2 = str;
            }
            TextKt.m2464Text4IGK_g(str2, (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 3072, 122834);
            int size2 = GroupsScreenKt.GroupChatScreen$lambda$39(state2).size();
            if (z2) {
                str3 = "Admin";
            } else {
                str3 = "Read only";
            }
            TextKt.m2464Text4IGK_g(size2 + " members · " + str3, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endReplaceableGroup();
            $composer.endNode();
            $composer.endReplaceableGroup();
            $composer.endReplaceableGroup();
            $composer.startReplaceableGroup(1667224426);
            ComposerKt.sourceInformation($composer, "320@16063L28,320@16042L197");
            groupEntityGroupChatScreen$lambda$39 = GroupsScreenKt.GroupChatScreen$lambda$38(state);
            if (groupEntityGroupChatScreen$lambda$39 == null) {
                z = false;
            } else {
                z = false;
            }
            if (z) {
                $composer.startReplaceableGroup(1667226461);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv = $composer.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt$GroupChatScreen$3$1.invoke$lambda$3$lambda$2$lambda$1(mutableState);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceableGroup();
                IconButtonKt.IconButton((Function0) value$iv, null, false, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6496getLambda5$app_debug(), $composer, 196614, 30);
            }
            $composer.endReplaceableGroup();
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
    public static final Unit invoke$lambda$3$lambda$2$lambda$1(MutableState $showManageMembers$delegate) {
        GroupsScreenKt.GroupChatScreen$lambda$46($showManageMembers$delegate, true);
        return Unit.INSTANCE;
    }
}
