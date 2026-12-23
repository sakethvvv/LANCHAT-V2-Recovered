package com.saketh.lanchat.ui.screens;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.GroupsKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.FloatingActionButtonKt;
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
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.saketh.lanchat.data.local.entity.GroupEntity;
import com.saketh.lanchat.data.local.entity.GroupMemberEntity;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.ui.components.ComponentsKt;
import com.saketh.lanchat.ui.theme.ColorKt;
import com.saketh.lanchat.ui.theme.LanChatColors;
import com.saketh.lanchat.ui.theme.ThemeKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: GroupsScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000l\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a?\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0010\u001aU\u0010\u0011\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052*\u0010\u0016\u001a&\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0018\u0012\u0004\u0012\u00020\u00010\u0017H\u0003¢\u0006\u0002\u0010\u0019\u001a+\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u001c\u001a\u008f\u0001\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00132\u0006\u0010!\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052F\u0010\"\u001aB\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0018\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0$\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010%\u0012\u0006\u0012\u0004\u0018\u00010&0#H\u0003¢\u0006\u0002\u0010'¨\u0006(²\u0006\u0010\u0010)\u001a\b\u0012\u0004\u0012\u00020\f0\u0013X\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020+X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\bX\u008a\u008e\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0018X\u008a\u008e\u0002²\u0006\u0010\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0018X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\f\u0010\u000b\u001a\u0004\u0018\u00010\fX\u008a\u0084\u0002²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0013X\u008a\u0084\u0002²\u0006\u0010\u00100\u001a\b\u0012\u0004\u0012\u0002010\u0013X\u008a\u0084\u0002²\u0006\n\u00102\u001a\u00020\bX\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020+X\u008a\u008e\u0002²\u0006\f\u00104\u001a\u0004\u0018\u000101X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\bX\u008a\u0084\u0002²\u0006\u0010\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0\u0018X\u008a\u008e\u0002²\u0006\u0010\u00105\u001a\b\u0012\u0004\u0012\u00020\b0\u0018X\u008a\u008e\u0002²\u0006\u0016\u00106\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0$X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u00010\bX\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020+X\u008a\u008e\u0002"}, d2 = {"GroupsScreen", "", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "onNavigateBack", "Lkotlin/Function0;", "onOpenGroup", "Lkotlin/Function1;", "", "(Lcom/saketh/lanchat/data/repository/LanChatRepository;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "GroupRow", "group", "Lcom/saketh/lanchat/data/local/entity/GroupEntity;", "onClick", "onAccept", "onDecline", "(Lcom/saketh/lanchat/data/local/entity/GroupEntity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "CreateGroupDialog", "peers", "", "Lcom/saketh/lanchat/domain/model/Peer;", "onDismiss", "onCreate", "Lkotlin/Function3;", "", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "GroupChatScreen", "groupId", "(Lcom/saketh/lanchat/data/repository/LanChatRepository;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ManageGroupMembersDialog", "nearbyPeers", "members", "Lcom/saketh/lanchat/data/local/entity/GroupMemberEntity;", "myDeviceId", "onApply", "Lkotlin/Function4;", "", "Lkotlin/coroutines/Continuation;", "", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/Composer;I)V", "app_debug", "groups", "showCreateDialog", "", "groupName", "selectedIds", "adminIds", "error", "messages", "Lcom/saketh/lanchat/domain/model/Message;", "text", "showManageMembers", "selectedMessage", "addedAdminIds", "roleChanges", "saving"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class GroupsScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateGroupDialog$lambda$37(List list, Function0 function0, Function3 function3, int i, Composer composer, int i2) {
        CreateGroupDialog(list, function0, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$69(LanChatRepository lanChatRepository, String str, Function0 function0, int i, Composer composer, int i2) {
        GroupChatScreen(lanChatRepository, str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupRow$lambda$24(GroupEntity groupEntity, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        GroupRow(groupEntity, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupsScreen$lambda$23(LanChatRepository lanChatRepository, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        GroupsScreen(lanChatRepository, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManageGroupMembersDialog$lambda$91(String str, List list, List list2, String str2, Function0 function0, Function4 function4, int i, Composer composer, int i2) {
        ManageGroupMembersDialog(str, list, list2, str2, function0, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0662 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x076c  */
    /* JADX WARN: Code duplicated, block: B:107:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:110:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:111:0x0804  */
    /* JADX WARN: Code duplicated, block: B:114:0x0837  */
    /* JADX WARN: Code duplicated, block: B:118:0x084d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x0917  */
    /* JADX WARN: Code duplicated, block: B:123:0x094e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0950  */
    /* JADX WARN: Code duplicated, block: B:127:0x095c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0969  */
    /* JADX WARN: Code duplicated, block: B:136:0x0974  */
    /* JADX WARN: Code duplicated, block: B:140:0x0981  */
    /* JADX WARN: Code duplicated, block: B:144:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:145:0x09f6  */
    /* JADX WARN: Code duplicated, block: B:148:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:150:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:151:0x0a84  */
    /* JADX WARN: Code duplicated, block: B:154:0x0a9e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0aab  */
    /* JADX WARN: Code duplicated, block: B:163:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0ab6  */
    /* JADX WARN: Code duplicated, block: B:167:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:171:0x0ad0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:174:0x0aec  */
    /* JADX WARN: Code duplicated, block: B:177:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0319  */
    /* JADX WARN: Code duplicated, block: B:63:0x0325  */
    /* JADX WARN: Code duplicated, block: B:64:0x0329  */
    /* JADX WARN: Code duplicated, block: B:67:0x0358  */
    /* JADX WARN: Code duplicated, block: B:70:0x036b  */
    /* JADX WARN: Code duplicated, block: B:71:0x036e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0456  */
    /* JADX WARN: Code duplicated, block: B:78:0x0462  */
    /* JADX WARN: Code duplicated, block: B:79:0x0468  */
    /* JADX WARN: Code duplicated, block: B:82:0x049b  */
    /* JADX WARN: Code duplicated, block: B:85:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:86:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:90:0x0607  */
    /* JADX WARN: Code duplicated, block: B:93:0x0613  */
    /* JADX WARN: Code duplicated, block: B:94:0x0619  */
    /* JADX WARN: Code duplicated, block: B:97:0x064c  */
    public static final void GroupsScreen(final LanChatRepository repository, final Function0<Unit> onNavigateBack, final Function1<? super String, Unit> onOpenGroup, Composer $composer, final int $changed) {
        Object value$iv$iv$iv;
        Object value$iv;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv3;
        MeasurePolicy measurePolicy$iv3;
        ColumnScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415;
        Alignment.Vertical verticalAlignment$iv;
        MeasurePolicy measurePolicy$iv4;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Alignment.Vertical verticalAlignment$iv2;
        MeasurePolicy measurePolicy$iv5;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        Composer $composer2;
        final LanChatColors colors;
        final State groups$delegate;
        boolean z;
        boolean z2;
        boolean invalid$iv;
        Object value$iv2;
        Object it$iv;
        final MutableState showCreateDialog$delegate;
        Object value$iv3;
        Object it$iv2;
        Object value$iv4;
        boolean z3;
        boolean z4;
        boolean invalid$iv2;
        Object value$iv5;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Intrinsics.checkNotNullParameter(onOpenGroup, "onOpenGroup");
        Composer $composer3 = $composer.startRestartGroup(-1624206749);
        ComposerKt.sourceInformation($composer3, "C(GroupsScreen)P(2)78@3599L7,79@3643L37,80@3721L16,81@3754L24,82@3807L34,84@3847L3480:GroupsScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(repository) : $composer3.changedInstance(repository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onOpenGroup) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1624206749, $dirty2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen (GroupsScreen.kt:77)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LanChatColors colors2 = (LanChatColors) objConsume;
            State groups$delegate2 = SnapshotStateKt.collectAsState(repository.getGroups(), CollectionsKt.emptyList(), null, $composer3, 48, 2);
            State peers$delegate = SnapshotStateKt.collectAsState(repository.getNearbyPeers(), null, $composer3, 0, 1);
            $composer3.startReplaceableGroup(773894976);
            ComposerKt.sourceInformation($composer3, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            $composer3.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation($composer3, "CC(remember):Composables.kt#9igjgp");
            Object it$iv$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv$iv);
            } else {
                value$iv$iv$iv = it$iv$iv$iv;
            }
            $composer3.endReplaceableGroup();
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv$iv;
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(-1419094751);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            MutableState showCreateDialog$delegate2 = (MutableState) value$iv;
            $composer3.endReplaceableGroup();
            Modifier modifier$iv = WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), colors2.getBackgroundBrush(), null, 0.0f, 6, null));
            $composer3.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv6 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer3.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function0 = constructor5;
                $composer3.createNode(function0);
            } else {
                function0 = constructor5;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer3);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv6;
            } else {
                localMap$iv$iv = localMap$iv$iv4;
                measurePolicy$iv = measurePolicy$iv6;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                int i2 = ((0 >> 6) & 112) | 6;
                BoxScope $this$GroupsScreen_u24lambda_u2422 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, -1556300720, "C90@4004L2453,132@6511L27,131@6467L356:GroupsScreen.kt#2zhzo1");
                Modifier modifier$iv2 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), 0.0f, 2, null);
                $composer3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    $composer3.createNode(constructor);
                } else {
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    int i4 = ((6 >> 6) & 112) | 6;
                    $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1266990948, "C91@4077L603:GroupsScreen.kt#2zhzo1");
                    Modifier modifier$iv3 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6094constructorimpl(12), 1, null);
                    verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    $composer3.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv3 = (390 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function1 = constructor2;
                        $composer3.createNode(function1);
                    } else {
                        function1 = constructor2;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        verticalAlignment$iv2 = verticalAlignment$iv;
                        measurePolicy$iv5 = measurePolicy$iv4;
                    } else {
                        verticalAlignment$iv2 = verticalAlignment$iv;
                        measurePolicy$iv5 = measurePolicy$iv4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        int i6 = ((390 >> 6) & 112) | 6;
                        RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u246 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                        ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                        Modifier modifier$iv4 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer3.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv4 = (0 << 3) & 112;
                        $composer3.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function2 = constructor3;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer3.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i8 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                        TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                        TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                            $composer2 = $composer3;
                            $composer2.startReplaceableGroup(1267585527);
                            ComposerKt.sourceInformation($composer2, "104@4734L1070");
                            Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                            $composer2.startReplaceableGroup(733328855);
                            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv8 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv5 = (48 << 3) & 112;
                            $composer2.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function3 = constructor4;
                                $composer2.createNode(function3);
                            } else {
                                function3 = constructor4;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                            }
                            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                            $composer2.startReplaceableGroup(2058660585);
                            int i9 = ($changed$iv$iv$iv5 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            int i10 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                            colors = colors2;
                            ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer4, int $changed2) {
                                    ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                                    if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                        }
                                        Modifier modifier$iv6 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                                        LanChatColors lanChatColors = colors;
                                        $composer4.startReplaceableGroup(-483455358);
                                        ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                        MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                        int $changed$iv$iv6 = (390 << 3) & 112;
                                        $composer4.startReplaceableGroup(-1323940314);
                                        ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                        CompositionLocalMap localMap$iv$iv8 = $composer4.getCurrentCompositionLocalMap();
                                        Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
                                        if (!($composer4.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer4.startReusableNode();
                                        if ($composer4.getInserting()) {
                                            $composer4.createNode(constructor6);
                                        } else {
                                            $composer4.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                            $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                            $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                                        }
                                        function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                                        $composer4.startReplaceableGroup(2058660585);
                                        int i11 = ($changed$iv$iv$iv6 >> 9) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i12 = ((390 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                        IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                        TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                        TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                        TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        ComposerKt.sourceInformationMarkerEnd($composer4);
                                        $composer4.endReplaceableGroup();
                                        $composer4.endNode();
                                        $composer4.endReplaceableGroup();
                                        $composer4.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer4.skipToGroupEnd();
                                }
                            }), $composer2, 1572870, 60);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endReplaceableGroup();
                            $composer2.endNode();
                            $composer2.endReplaceableGroup();
                            $composer2.endReplaceableGroup();
                            $composer2.endReplaceableGroup();
                            groups$delegate = groups$delegate2;
                        } else {
                            $composer2 = $composer3;
                            colors = colors2;
                            $composer2.startReplaceableGroup(1268669814);
                            ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_4 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                            $composer2.startReplaceableGroup(-651809393);
                            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                            groups$delegate = groups$delegate2;
                            boolean zChanged = $composer3.changed(groups$delegate);
                            if (($dirty2 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            boolean zChangedInstance = zChanged | z | $composer3.changedInstance(scope);
                            if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(repository))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            invalid$iv = zChangedInstance | z2;
                            Object it$iv4 = $composer2.rememberedValue();
                            if (!invalid$iv || it$iv4 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv4;
                            }
                            $composer2.endReplaceableGroup();
                            LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                            $composer2.endReplaceableGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        $composer3.startReplaceableGroup(88421017);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        it$iv = $composer3.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            showCreateDialog$delegate = showCreateDialog$delegate2;
                            value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv3);
                        } else {
                            showCreateDialog$delegate = showCreateDialog$delegate2;
                            value$iv3 = it$iv;
                        }
                        $composer3.endReplaceableGroup();
                        FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2422.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                        $composer3.startReplaceableGroup(88431782);
                        ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                        if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                            List<Peer> listGroupsScreen$lambda$1 = GroupsScreen$lambda$1(peers$delegate);
                            $composer3.startReplaceableGroup(88434970);
                            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                            it$iv2 = $composer3.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv4);
                            } else {
                                value$iv4 = it$iv2;
                            }
                            Function0 function4 = (Function0) value$iv4;
                            $composer3.endReplaceableGroup();
                            $composer3.startReplaceableGroup(88437059);
                            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                            boolean zChangedInstance2 = $composer3.changedInstance(scope);
                            if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(repository))) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            boolean z5 = zChangedInstance2 | z3;
                            if (($dirty2 & 896) == 256) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            invalid$iv2 = z5 | z4;
                            Object it$iv5 = $composer3.rememberedValue();
                            if (!invalid$iv2 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                                value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function3
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv5);
                            } else {
                                value$iv5 = it$iv5;
                            }
                            $composer3.endReplaceableGroup();
                            CreateGroupDialog(listGroupsScreen$lambda$1, function4, (Function3) value$iv5, $composer3, 48);
                        }
                        $composer3.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i11 = ($changed$iv$iv$iv3 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i12 = ((390 >> 6) & 112) | 6;
                    RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                    Modifier modifier$iv6 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer3.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash6);
                    function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i13 = ($changed$iv$iv$iv6 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i14 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                    TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                        $composer2 = $composer3;
                        $composer2.startReplaceableGroup(1267585527);
                        ComposerKt.sourceInformation($composer2, "104@4734L1070");
                        Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv10 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv3, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv7 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                        int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function3 = constructor4;
                            $composer2.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash7);
                        function3ModifierMaterializerOf7.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv7 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i15 = ($changed$iv$iv$iv7 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i16 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                        colors = colors2;
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                    }
                                    Modifier modifier$iv8 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getCenterHorizontally();
                                    LanChatColors lanChatColors = colors;
                                    $composer4.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv8 = (390 << 3) & 112;
                                    $composer4.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                    CompositionLocalMap localMap$iv$iv10 = $composer4.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv8);
                                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        $composer4.createNode(constructor6);
                                    } else {
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash8);
                                    }
                                    function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                                    $composer4.startReplaceableGroup(2058660585);
                                    int i17 = ($changed$iv$iv$iv8 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    int i18 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                    IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endReplaceableGroup();
                                    $composer4.endNode();
                                    $composer4.endReplaceableGroup();
                                    $composer4.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        groups$delegate = groups$delegate2;
                    } else {
                        $composer2 = $composer3;
                        colors = colors2;
                        $composer2.startReplaceableGroup(1268669814);
                        ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_5 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(-651809393);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                        groups$delegate = groups$delegate2;
                        boolean zChanged2 = $composer3.changed(groups$delegate);
                        if (($dirty2 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zChangedInstance3 = zChanged2 | z | $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        invalid$iv = zChangedInstance3 | z2;
                        Object it$iv6 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                        $composer2.endReplaceableGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88421017);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = it$iv;
                    }
                    $composer3.endReplaceableGroup();
                    FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2422.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                    $composer3.startReplaceableGroup(88431782);
                    ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                    if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                        List<Peer> listGroupsScreen$lambda$2 = GroupsScreen$lambda$1(peers$delegate);
                        $composer3.startReplaceableGroup(88434970);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv2;
                        }
                        Function0 function5 = (Function0) value$iv4;
                        $composer3.endReplaceableGroup();
                        $composer3.startReplaceableGroup(88437059);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        boolean zChangedInstance4 = $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        boolean z6 = zChangedInstance4 | z3;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = z6 | z4;
                        Object it$iv7 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                        }
                        value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                        $composer3.endReplaceableGroup();
                        CreateGroupDialog(listGroupsScreen$lambda$2, function5, (Function3) value$iv5, $composer3, 48);
                    }
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i17 = ($changed$iv$iv$iv2 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i18 = ((6 >> 6) & 112) | 6;
                $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1266990948, "C91@4077L603:GroupsScreen.kt#2zhzo1");
                Modifier modifier$iv8 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6094constructorimpl(12), 1, null);
                verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                $composer3.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv8 = (390 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv10 = $composer3.getCurrentCompositionLocalMap();
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv8);
                int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    verticalAlignment$iv2 = verticalAlignment$iv;
                    measurePolicy$iv5 = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i19 = ($changed$iv$iv$iv8 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i110 = ((390 >> 6) & 112) | 6;
                    RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u248 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                    Modifier modifier$iv9 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u248, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer3.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv9 = (0 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf9 = LayoutKt.modifierMaterializerOf(modifier$iv9);
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash9);
                    function3ModifierMaterializerOf9.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv9 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i111 = ($changed$iv$iv$iv9 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                    TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                        $composer2 = $composer3;
                        $composer2.startReplaceableGroup(1267585527);
                        ComposerKt.sourceInformation($composer2, "104@4734L1070");
                        Modifier modifier$iv10 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv12 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv4, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv10 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf10 = LayoutKt.modifierMaterializerOf(modifier$iv10);
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function3 = constructor4;
                            $composer2.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash10);
                        function3ModifierMaterializerOf10.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv10 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i113 = ($changed$iv$iv$iv10 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i114 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                        colors = colors2;
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                    }
                                    Modifier modifier$iv11 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getCenterHorizontally();
                                    LanChatColors lanChatColors = colors;
                                    $composer4.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv11 = (390 << 3) & 112;
                                    $composer4.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                    CompositionLocalMap localMap$iv$iv13 = $composer4.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf11 = LayoutKt.modifierMaterializerOf(modifier$iv11);
                                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 9) & 7168) | 6;
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        $composer4.createNode(constructor6);
                                    } else {
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash11);
                                    }
                                    function3ModifierMaterializerOf11.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv11 >> 3) & 112));
                                    $composer4.startReplaceableGroup(2058660585);
                                    int i115 = ($changed$iv$iv$iv11 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                    int i116 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                    IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endReplaceableGroup();
                                    $composer4.endNode();
                                    $composer4.endReplaceableGroup();
                                    $composer4.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        groups$delegate = groups$delegate2;
                    } else {
                        $composer2 = $composer3;
                        colors = colors2;
                        $composer2.startReplaceableGroup(1268669814);
                        ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_6 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(-651809393);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                        groups$delegate = groups$delegate2;
                        boolean zChanged3 = $composer3.changed(groups$delegate);
                        if (($dirty2 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zChangedInstance5 = zChanged3 | z | $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        invalid$iv = zChangedInstance5 | z2;
                        Object it$iv8 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_6, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                        $composer2.endReplaceableGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88421017);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = it$iv;
                    }
                    $composer3.endReplaceableGroup();
                    FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2422.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                    $composer3.startReplaceableGroup(88431782);
                    ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                    if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                        List<Peer> listGroupsScreen$lambda$3 = GroupsScreen$lambda$1(peers$delegate);
                        $composer3.startReplaceableGroup(88434970);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv2;
                        }
                        Function0 function6 = (Function0) value$iv4;
                        $composer3.endReplaceableGroup();
                        $composer3.startReplaceableGroup(88437059);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        boolean zChangedInstance6 = $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        boolean z7 = zChangedInstance6 | z3;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = z7 | z4;
                        Object it$iv9 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                        }
                        value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                        $composer3.endReplaceableGroup();
                        CreateGroupDialog(listGroupsScreen$lambda$3, function6, (Function3) value$iv5, $composer3, 48);
                    }
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    verticalAlignment$iv2 = verticalAlignment$iv;
                    measurePolicy$iv5 = measurePolicy$iv4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash8);
                function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i115 = ($changed$iv$iv$iv8 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                int i116 = ((390 >> 6) & 112) | 6;
                RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u249 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv11 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u249, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv13 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv11 = (0 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv13 = $composer3.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf11 = LayoutKt.modifierMaterializerOf(modifier$iv11);
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash11);
                function3ModifierMaterializerOf11.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv11 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i117 = ($changed$iv$iv$iv11 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                    $composer2 = $composer3;
                    $composer2.startReplaceableGroup(1267585527);
                    ComposerKt.sourceInformation($composer2, "104@4734L1070");
                    Modifier modifier$iv12 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv14 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv5, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv12 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf12 = LayoutKt.modifierMaterializerOf(modifier$iv12);
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor4;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash12);
                    function3ModifierMaterializerOf12.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv12 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i119 = ($changed$iv$iv$iv12 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                    int i1110 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                    colors = colors2;
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                }
                                Modifier modifier$iv13 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getCenterHorizontally();
                                LanChatColors lanChatColors = colors;
                                $composer4.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv13 = (390 << 3) & 112;
                                $composer4.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                CompositionLocalMap localMap$iv$iv15 = $composer4.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf13 = LayoutKt.modifierMaterializerOf(modifier$iv13);
                                int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 9) & 7168) | 6;
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    $composer4.createNode(constructor6);
                                } else {
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash13);
                                }
                                function3ModifierMaterializerOf13.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv13 >> 3) & 112));
                                $composer4.startReplaceableGroup(2058660585);
                                int i1111 = ($changed$iv$iv$iv13 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                int i1112 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endReplaceableGroup();
                                $composer4.endNode();
                                $composer4.endReplaceableGroup();
                                $composer4.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    groups$delegate = groups$delegate2;
                } else {
                    $composer2 = $composer3;
                    colors = colors2;
                    $composer2.startReplaceableGroup(1268669814);
                    ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_7 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(-651809393);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                    groups$delegate = groups$delegate2;
                    boolean zChanged4 = $composer3.changed(groups$delegate);
                    if (($dirty2 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zChangedInstance7 = zChanged4 | z | $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = zChangedInstance7 | z2;
                    Object it$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_7, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                    $composer2.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(88421017);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = it$iv;
                }
                $composer3.endReplaceableGroup();
                FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2422.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                $composer3.startReplaceableGroup(88431782);
                ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                    List<Peer> listGroupsScreen$lambda$4 = GroupsScreen$lambda$1(peers$delegate);
                    $composer3.startReplaceableGroup(88434970);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv2;
                    }
                    Function0 function7 = (Function0) value$iv4;
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88437059);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    boolean zChangedInstance8 = $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean z8 = zChangedInstance8 | z3;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z8 | z4;
                    Object it$iv11 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                    }
                    value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceableGroup();
                    CreateGroupDialog(listGroupsScreen$lambda$4, function7, (Function3) value$iv5, $composer3, 48);
                }
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash);
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i20 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            int i21 = ((0 >> 6) & 112) | 6;
            BoxScope $this$GroupsScreen_u24lambda_u2423 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, -1556300720, "C90@4004L2453,132@6511L27,131@6467L356:GroupsScreen.kt#2zhzo1");
            Modifier modifier$iv13 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), 0.0f, 2, null);
            $composer3.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv13 = (6 << 3) & 112;
            $composer3.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf13 = LayoutKt.modifierMaterializerOf(modifier$iv13);
            int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 9) & 7168) | 6;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor);
            } else {
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                function3ModifierMaterializerOf13.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv13 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i120 = ($changed$iv$iv$iv13 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i121 = ((6 >> 6) & 112) | 6;
                $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1266990948, "C91@4077L603:GroupsScreen.kt#2zhzo1");
                Modifier modifier$iv14 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6094constructorimpl(12), 1, null);
                verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                $composer3.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv14 = (390 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv15 = $composer3.getCurrentCompositionLocalMap();
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf14 = LayoutKt.modifierMaterializerOf(modifier$iv14);
                int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    verticalAlignment$iv2 = verticalAlignment$iv;
                    measurePolicy$iv5 = measurePolicy$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    function3ModifierMaterializerOf14.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv14 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i1111 = ($changed$iv$iv$iv14 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i1112 = ((390 >> 6) & 112) | 6;
                    RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                    Modifier modifier$iv15 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer3.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv15 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv15 = (0 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv16 = $composer3.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf15 = LayoutKt.modifierMaterializerOf(modifier$iv15);
                    int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function2 = constructor3;
                        $composer3.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                    function3ModifierMaterializerOf15.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv15 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i1113 = ($changed$iv$iv$iv15 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i1114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                    TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                        $composer2 = $composer3;
                        $composer2.startReplaceableGroup(1267585527);
                        ComposerKt.sourceInformation($composer2, "104@4734L1070");
                        Modifier modifier$iv16 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                        Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv16 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv6, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv16 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf16 = LayoutKt.modifierMaterializerOf(modifier$iv16);
                        int $changed$iv$iv$iv16 = (($changed$iv$iv16 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function3 = constructor4;
                            $composer2.createNode(function3);
                        } else {
                            function3 = constructor4;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash16);
                        function3ModifierMaterializerOf16.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv16 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i1115 = ($changed$iv$iv$iv16 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                        int i1116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                        colors = colors2;
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer4, int $changed2) {
                                ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                    }
                                    Modifier modifier$iv17 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                    Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getCenterHorizontally();
                                    LanChatColors lanChatColors = colors;
                                    $composer4.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv17 = (390 << 3) & 112;
                                    $composer4.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                    CompositionLocalMap localMap$iv$iv18 = $composer4.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf17 = LayoutKt.modifierMaterializerOf(modifier$iv17);
                                    int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 9) & 7168) | 6;
                                    if (!($composer4.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer4.startReusableNode();
                                    if ($composer4.getInserting()) {
                                        $composer4.createNode(constructor6);
                                    } else {
                                        $composer4.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash17);
                                    }
                                    function3ModifierMaterializerOf17.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv17 >> 3) & 112));
                                    $composer4.startReplaceableGroup(2058660585);
                                    int i1117 = ($changed$iv$iv$iv17 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                                    int i1118 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                    IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                    TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    ComposerKt.sourceInformationMarkerEnd($composer4);
                                    $composer4.endReplaceableGroup();
                                    $composer4.endNode();
                                    $composer4.endReplaceableGroup();
                                    $composer4.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer4.skipToGroupEnd();
                            }
                        }), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        groups$delegate = groups$delegate2;
                    } else {
                        $composer2 = $composer3;
                        colors = colors2;
                        $composer2.startReplaceableGroup(1268669814);
                        ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_8 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(-651809393);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                        groups$delegate = groups$delegate2;
                        boolean zChanged5 = $composer3.changed(groups$delegate);
                        if (($dirty2 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolean zChangedInstance9 = zChanged5 | z | $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z2 = true;
                        } else {
                            z2 = true;
                        }
                        invalid$iv = zChangedInstance9 | z2;
                        Object it$iv12 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv2);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_8, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                        $composer2.endReplaceableGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88421017);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv3);
                    } else {
                        showCreateDialog$delegate = showCreateDialog$delegate2;
                        value$iv3 = it$iv;
                    }
                    $composer3.endReplaceableGroup();
                    FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2423.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                    $composer3.startReplaceableGroup(88431782);
                    ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                    if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                        List<Peer> listGroupsScreen$lambda$5 = GroupsScreen$lambda$1(peers$delegate);
                        $composer3.startReplaceableGroup(88434970);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        it$iv2 = $composer3.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv2;
                        }
                        Function0 function8 = (Function0) value$iv4;
                        $composer3.endReplaceableGroup();
                        $composer3.startReplaceableGroup(88437059);
                        ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                        boolean zChangedInstance10 = $composer3.changedInstance(scope);
                        if (($dirty2 & 14) != 4) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        boolean z9 = zChangedInstance10 | z3;
                        if (($dirty2 & 896) == 256) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv2 = z9 | z4;
                        Object it$iv13 = $composer3.rememberedValue();
                        if (invalid$iv2) {
                        }
                        value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                        $composer3.endReplaceableGroup();
                        CreateGroupDialog(listGroupsScreen$lambda$5, function8, (Function3) value$iv5, $composer3, 48);
                    }
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    verticalAlignment$iv2 = verticalAlignment$iv;
                    measurePolicy$iv5 = measurePolicy$iv4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash14);
                function3ModifierMaterializerOf14.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv14 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i1117 = ($changed$iv$iv$iv14 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                int i1118 = ((390 >> 6) & 112) | 6;
                RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2411 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv17 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2411, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv17 = (0 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv18 = $composer3.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf17 = LayoutKt.modifierMaterializerOf(modifier$iv17);
                int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash17);
                function3ModifierMaterializerOf17.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv17 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i1119 = ($changed$iv$iv$iv17 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i11110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                    $composer2 = $composer3;
                    $composer2.startReplaceableGroup(1267585527);
                    ComposerKt.sourceInformation($composer2, "104@4734L1070");
                    Modifier modifier$iv18 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv18 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv7, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv18 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf18 = LayoutKt.modifierMaterializerOf(modifier$iv18);
                    int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor4;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash18);
                    function3ModifierMaterializerOf18.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv18 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i11111 = ($changed$iv$iv$iv18 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                    int i11112 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                    colors = colors2;
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                }
                                Modifier modifier$iv19 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getCenterHorizontally();
                                LanChatColors lanChatColors = colors;
                                $composer4.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv19 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv19 = (390 << 3) & 112;
                                $composer4.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                CompositionLocalMap localMap$iv$iv110 = $composer4.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf19 = LayoutKt.modifierMaterializerOf(modifier$iv19);
                                int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 9) & 7168) | 6;
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    $composer4.createNode(constructor6);
                                } else {
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash19);
                                }
                                function3ModifierMaterializerOf19.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv19 >> 3) & 112));
                                $composer4.startReplaceableGroup(2058660585);
                                int i11113 = ($changed$iv$iv$iv19 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                                int i11114 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endReplaceableGroup();
                                $composer4.endNode();
                                $composer4.endReplaceableGroup();
                                $composer4.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    groups$delegate = groups$delegate2;
                } else {
                    $composer2 = $composer3;
                    colors = colors2;
                    $composer2.startReplaceableGroup(1268669814);
                    ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_9 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(-651809393);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                    groups$delegate = groups$delegate2;
                    boolean zChanged6 = $composer3.changed(groups$delegate);
                    if (($dirty2 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zChangedInstance11 = zChanged6 | z | $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = zChangedInstance11 | z2;
                    Object it$iv14 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_9, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                    $composer2.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(88421017);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = it$iv;
                }
                $composer3.endReplaceableGroup();
                FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2423.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                $composer3.startReplaceableGroup(88431782);
                ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                    List<Peer> listGroupsScreen$lambda$6 = GroupsScreen$lambda$1(peers$delegate);
                    $composer3.startReplaceableGroup(88434970);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv2;
                    }
                    Function0 function9 = (Function0) value$iv4;
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88437059);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    boolean zChangedInstance12 = $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean z10 = zChangedInstance12 | z3;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z10 | z4;
                    Object it$iv15 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                    }
                    value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceableGroup();
                    CreateGroupDialog(listGroupsScreen$lambda$6, function9, (Function3) value$iv5, $composer3, 48);
                }
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash13);
            function3ModifierMaterializerOf13.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv13 >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i122 = ($changed$iv$iv$iv13 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            int i123 = ((6 >> 6) & 112) | 6;
            $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1266990948, "C91@4077L603:GroupsScreen.kt#2zhzo1");
            Modifier modifier$iv19 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m6094constructorimpl(12), 1, null);
            verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            $composer3.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
            int $changed$iv$iv19 = (390 << 3) & 112;
            $composer3.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf19 = LayoutKt.modifierMaterializerOf(modifier$iv19);
            int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 9) & 7168) | 6;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function1 = constructor2;
                $composer3.createNode(function1);
            } else {
                function1 = constructor2;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                verticalAlignment$iv2 = verticalAlignment$iv;
                measurePolicy$iv5 = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                function3ModifierMaterializerOf19.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv19 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i11113 = ($changed$iv$iv$iv19 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                int i11114 = ((390 >> 6) & 112) | 6;
                RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2412 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                Modifier modifier$iv110 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2412, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv19 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv110 = (0 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv111 = $composer3.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf110 = LayoutKt.modifierMaterializerOf(modifier$iv110);
                int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function2 = constructor3;
                    $composer3.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash110);
                function3ModifierMaterializerOf110.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv110 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i11115 = ($changed$iv$iv$iv110 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i11116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                    $composer2 = $composer3;
                    $composer2.startReplaceableGroup(1267585527);
                    ComposerKt.sourceInformation($composer2, "104@4734L1070");
                    Modifier modifier$iv111 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv110 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv8, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv111 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf111 = LayoutKt.modifierMaterializerOf(modifier$iv111);
                    int $changed$iv$iv$iv111 = (($changed$iv$iv111 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function3 = constructor4;
                        $composer2.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111);
                    function3ModifierMaterializerOf111.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv111 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i11117 = ($changed$iv$iv$iv111 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i11118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                    colors = colors2;
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                                }
                                Modifier modifier$iv112 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                                Alignment.Horizontal horizontalAlignment$iv10 = Alignment.INSTANCE.getCenterHorizontally();
                                LanChatColors lanChatColors = colors;
                                $composer4.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv112 = (390 << 3) & 112;
                                $composer4.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                                CompositionLocalMap localMap$iv$iv113 = $composer4.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf112 = LayoutKt.modifierMaterializerOf(modifier$iv112);
                                int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 9) & 7168) | 6;
                                if (!($composer4.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer4.startReusableNode();
                                if ($composer4.getInserting()) {
                                    $composer4.createNode(constructor6);
                                } else {
                                    $composer4.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                    $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                    $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash112);
                                }
                                function3ModifierMaterializerOf112.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv112 >> 3) & 112));
                                $composer4.startReplaceableGroup(2058660585);
                                int i11119 = ($changed$iv$iv$iv112 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                                int i111110 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                                IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                                TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                ComposerKt.sourceInformationMarkerEnd($composer4);
                                $composer4.endReplaceableGroup();
                                $composer4.endNode();
                                $composer4.endReplaceableGroup();
                                $composer4.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer4.skipToGroupEnd();
                        }
                    }), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    groups$delegate = groups$delegate2;
                } else {
                    $composer2 = $composer3;
                    colors = colors2;
                    $composer2.startReplaceableGroup(1268669814);
                    ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_10 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(-651809393);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                    groups$delegate = groups$delegate2;
                    boolean zChanged7 = $composer3.changed(groups$delegate);
                    if (($dirty2 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zChangedInstance13 = zChanged7 | z | $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                    invalid$iv = zChangedInstance13 | z2;
                    Object it$iv16 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv2);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_10, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                    $composer2.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(88421017);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    showCreateDialog$delegate = showCreateDialog$delegate2;
                    value$iv3 = it$iv;
                }
                $composer3.endReplaceableGroup();
                FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2423.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
                $composer3.startReplaceableGroup(88431782);
                ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
                if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                    List<Peer> listGroupsScreen$lambda$7 = GroupsScreen$lambda$1(peers$delegate);
                    $composer3.startReplaceableGroup(88434970);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv2 = $composer3.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv4);
                    } else {
                        value$iv4 = it$iv2;
                    }
                    Function0 function10 = (Function0) value$iv4;
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(88437059);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    boolean zChangedInstance14 = $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    boolean z11 = zChangedInstance14 | z3;
                    if (($dirty2 & 896) == 256) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    invalid$iv2 = z11 | z4;
                    Object it$iv17 = $composer3.rememberedValue();
                    if (invalid$iv2) {
                    }
                    value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                    $composer3.endReplaceableGroup();
                    CreateGroupDialog(listGroupsScreen$lambda$7, function10, (Function3) value$iv5, $composer3, 48);
                }
                $composer3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                verticalAlignment$iv2 = verticalAlignment$iv;
                measurePolicy$iv5 = measurePolicy$iv4;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash19);
            function3ModifierMaterializerOf19.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv19 >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i11119 = ($changed$iv$iv$iv19 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            int i111110 = ((390 >> 6) & 112) | 6;
            RowScope $this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2413 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1925158220, "C95@4255L85,96@4357L29,97@4403L263:GroupsScreen.kt#2zhzo1");
            ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer3, ($dirty2 & 112) | 3072, 20);
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
            Modifier modifier$iv112 = RowScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415_u24lambda_u2413, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer3.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv10 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv111 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv112 = (0 << 3) & 112;
            $composer3.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf112 = LayoutKt.modifierMaterializerOf(modifier$iv112);
            int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 9) & 7168) | 6;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function2 = constructor3;
                $composer3.createNode(function2);
            } else {
                function2 = constructor3;
                $composer3.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash112);
            function3ModifierMaterializerOf112.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv112 >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i111111 = ($changed$iv$iv$iv112 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i111112 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1617984955, "C98@4453L90,99@4564L84:GroupsScreen.kt#2zhzo1");
            TextKt.m2464Text4IGK_g("Groups", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(22), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
            TextKt.m2464Text4IGK_g("Offline groups on this Wi-Fi", (Modifier) null, colors2.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            if (GroupsScreen$lambda$0(groups$delegate2).isEmpty()) {
                $composer2 = $composer3;
                $composer2.startReplaceableGroup(1267585527);
                ComposerKt.sourceInformation($composer2, "104@4734L1070");
                Modifier modifier$iv113 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupsScreen_u24lambda_u2422_u24lambda_u2415, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenter();
                $composer2.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv112 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv9, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv113 = (48 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf113 = LayoutKt.modifierMaterializerOf(modifier$iv113);
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor4;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash113);
                function3ModifierMaterializerOf113.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv113 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i111113 = ($changed$iv$iv$iv113 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                int i111114 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1925748398, "C105@4833L953:GroupsScreen.kt#2zhzo1");
                colors = colors2;
                ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.92f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1057314549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C106@4934L830:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer4.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1057314549, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:106)");
                            }
                            Modifier modifier$iv114 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24));
                            Alignment.Horizontal horizontalAlignment$iv11 = Alignment.INSTANCE.getCenterHorizontally();
                            LanChatColors lanChatColors = colors;
                            $composer4.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv11 = Arrangement.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv11, horizontalAlignment$iv11, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv114 = (390 << 3) & 112;
                            $composer4.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                            CompositionLocalMap localMap$iv$iv115 = $composer4.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf114 = LayoutKt.modifierMaterializerOf(modifier$iv114);
                            int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 9) & 7168) | 6;
                            if (!($composer4.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer4.startReusableNode();
                            if ($composer4.getInserting()) {
                                $composer4.createNode(constructor6);
                            } else {
                                $composer4.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer4);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash114);
                            }
                            function3ModifierMaterializerOf114.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv114 >> 3) & 112));
                            $composer4.startReplaceableGroup(2058660585);
                            int i111115 = ($changed$iv$iv$iv114 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                            int i111116 = ((390 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer4, 926678583, "C107@5048L84,108@5161L30,109@5220L111,110@5360L29,111@5418L136,112@5583L29,113@5641L97:GroupsScreen.kt#2zhzo1");
                            IconKt.m1937Iconww6aTOc(GroupsKt.getGroups(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(38)), ColorKt.getAccentCyan(), $composer4, 432, 0);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
                            TextKt.m2464Text4IGK_g("Create your class group", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer4, 6);
                            TextKt.m2464Text4IGK_g("Choose nearby LANCHAT members. Admins can post; students receive group messages.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                            TextKt.m2464Text4IGK_g("Members need LANCHAT on the same local Wi-Fi.", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3078, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            ComposerKt.sourceInformationMarkerEnd($composer4);
                            $composer4.endReplaceableGroup();
                            $composer4.endNode();
                            $composer4.endReplaceableGroup();
                            $composer4.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer4.skipToGroupEnd();
                    }
                }), $composer2, 1572870, 60);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                groups$delegate = groups$delegate2;
            } else {
                $composer2 = $composer3;
                colors = colors2;
                $composer2.startReplaceableGroup(1268669814);
                ComposerKt.sourceInformation($composer2, "118@5903L530,118@5842L591");
                Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_11 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                $composer2.startReplaceableGroup(-651809393);
                ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                groups$delegate = groups$delegate2;
                boolean zChanged8 = $composer3.changed(groups$delegate);
                if (($dirty2 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                boolean zChangedInstance15 = zChanged8 | z | $composer3.changedInstance(scope);
                if (($dirty2 & 14) != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                invalid$iv = zChangedInstance15 | z2;
                Object it$iv18 = $composer2.rememberedValue();
                if (invalid$iv) {
                    value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(groups$delegate, onOpenGroup, scope, repository, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv2);
                }
                $composer2.endReplaceableGroup();
                LazyDslKt.LazyColumn(null, null, null, false, horizontalOrVerticalM471spacedBy0680j_11, null, null, false, (Function1) value$iv2, $composer2, 24576, 239);
                $composer2.endReplaceableGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(88421017);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                showCreateDialog$delegate = showCreateDialog$delegate2;
                value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return GroupsScreenKt.GroupsScreen$lambda$22$lambda$17$lambda$16(showCreateDialog$delegate);
                    }
                };
                $composer3.updateRememberedValue(value$iv3);
            } else {
                showCreateDialog$delegate = showCreateDialog$delegate2;
                value$iv3 = it$iv;
            }
            $composer3.endReplaceableGroup();
            FloatingActionButtonKt.m1916FloatingActionButtonXz6DiA((Function0) value$iv3, WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m562padding3ABfNKs($this$GroupsScreen_u24lambda_u2423.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(24))), null, colors.m6544getCardBackground0d7_KjU(), ColorKt.getAccentCyan(), null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6492getLambda1$app_debug(), $composer3, 12582918, 100);
            $composer3.startReplaceableGroup(88431782);
            ComposerKt.sourceInformation($composer3, "143@6947L28,144@7004L293,141@6869L442");
            if (GroupsScreen$lambda$3(showCreateDialog$delegate)) {
                List<Peer> listGroupsScreen$lambda$8 = GroupsScreen$lambda$1(peers$delegate);
                $composer3.startReplaceableGroup(88434970);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv2 = $composer3.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.GroupsScreen$lambda$22$lambda$19$lambda$18(showCreateDialog$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv2;
                }
                Function0 function11 = (Function0) value$iv4;
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(88437059);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean zChangedInstance16 = $composer3.changedInstance(scope);
                if (($dirty2 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                boolean z12 = zChangedInstance16 | z3;
                if (($dirty2 & 896) == 256) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                invalid$iv2 = z12 | z4;
                Object it$iv19 = $composer3.rememberedValue();
                if (invalid$iv2) {
                }
                value$iv5 = new Function3() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return GroupsScreenKt.GroupsScreen$lambda$22$lambda$21$lambda$20(scope, showCreateDialog$delegate, repository, onOpenGroup, (String) obj, (List) obj2, (Set) obj3);
                    }
                };
                $composer3.updateRememberedValue(value$iv5);
                $composer3.endReplaceableGroup();
                CreateGroupDialog(listGroupsScreen$lambda$8, function11, (Function3) value$iv5, $composer3, 48);
            }
            $composer3.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer3.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupsScreenKt.GroupsScreen$lambda$23(repository, onNavigateBack, onOpenGroup, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<GroupEntity> GroupsScreen$lambda$0(State<? extends List<GroupEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final List<Peer> GroupsScreen$lambda$1(State<? extends List<Peer>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean GroupsScreen$lambda$3(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    private static final void GroupsScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13(State $groups$delegate, final Function1 $onOpenGroup, final CoroutineScope $scope, final LanChatRepository $repository, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<GroupEntity> listGroupsScreen$lambda$0 = GroupsScreen$lambda$0($groups$delegate);
        final Function1 key$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GroupsScreenKt.GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$lambda$8((GroupEntity) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((GroupEntity) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(GroupEntity groupEntity) {
                return null;
            }
        };
        LazyColumn.items(listGroupsScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listGroupsScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listGroupsScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object value$iv;
                Object value$iv2;
                Object value$iv3;
                ComposerKt.sourceInformation($composer, "C148@6730L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 14) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 112) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 731) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:148)");
                }
                int $changed2 = $dirty & 14;
                final GroupEntity group = (GroupEntity) listGroupsScreen$lambda$0.get(it);
                $composer.startReplaceableGroup(927609916);
                ComposerKt.sourceInformation($composer, "C*122@6087L60,123@6188L68,124@6298L69,120@5996L397:GroupsScreen.kt#2zhzo1");
                $composer.startReplaceableGroup(-1494095178);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(group)) || ($changed2 & 48) == 32) | $composer.changed($onOpenGroup);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final Function1 function1 = $onOpenGroup;
                    value$iv = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            if (group.getInvitationPending()) {
                                return;
                            }
                            function1.invoke(group.getGroupId());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function0 = (Function0) value$iv;
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(-1494091938);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance($scope) | $composer.changedInstance($repository) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(group)) || ($changed2 & 48) == 32);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    final CoroutineScope coroutineScope = $scope;
                    final LanChatRepository lanChatRepository = $repository;
                    value$iv2 = (Function0) new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$2$1

                        /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$2$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: GroupsScreen.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$2$1$1", f = "GroupsScreen.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ GroupEntity $group;
                            final /* synthetic */ LanChatRepository $repository;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LanChatRepository lanChatRepository, GroupEntity groupEntity, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$repository = lanChatRepository;
                                this.$group = groupEntity;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$repository, this.$group, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object $result) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        this.label = 1;
                                        if (this.$repository.acceptGroupInvitation(this.$group.getGroupId(), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        break;
                                    case 1:
                                        ResultKt.throwOnFailure($result);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(lanChatRepository, group, null), 3, null);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                Function0 function2 = (Function0) value$iv2;
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(-1494088417);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance($scope) | $composer.changedInstance($repository) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(group)) || ($changed2 & 48) == 32);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    final CoroutineScope coroutineScope2 = $scope;
                    final LanChatRepository lanChatRepository2 = $repository;
                    value$iv3 = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$3$1

                        /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$3$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: GroupsScreen.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupsScreen$1$1$3$1$2$3$1$1", f = "GroupsScreen.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ GroupEntity $group;
                            final /* synthetic */ LanChatRepository $repository;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LanChatRepository lanChatRepository, GroupEntity groupEntity, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$repository = lanChatRepository;
                                this.$group = groupEntity;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$repository, this.$group, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object $result) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        this.label = 1;
                                        if (this.$repository.declineGroupInvitation(this.$group.getGroupId(), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        break;
                                    case 1:
                                        ResultKt.throwOnFailure($result);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope2, null, null, new AnonymousClass1(lanChatRepository2, group, null), 3, null);
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                $composer.endReplaceableGroup();
                GroupsScreenKt.GroupRow(group, function0, function2, (Function0) value$iv3, $composer, ($changed2 >> 3) & 14);
                $composer.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object GroupsScreen$lambda$22$lambda$15$lambda$14$lambda$13$lambda$8(GroupEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getGroupId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupsScreen$lambda$22$lambda$17$lambda$16(MutableState $showCreateDialog$delegate) {
        GroupsScreen$lambda$4($showCreateDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupsScreen$lambda$22$lambda$19$lambda$18(MutableState $showCreateDialog$delegate) {
        GroupsScreen$lambda$4($showCreateDialog$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupsScreen$lambda$22$lambda$21$lambda$20(CoroutineScope $scope, MutableState $showCreateDialog$delegate, LanChatRepository $repository, Function1 $onOpenGroup, String name, List selected, Set admins) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(selected, "selected");
        Intrinsics.checkNotNullParameter(admins, "admins");
        GroupsScreen$lambda$4($showCreateDialog$delegate, false);
        BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GroupsScreenKt$GroupsScreen$1$4$1$1($repository, name, selected, admins, $onOpenGroup, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupRow(final GroupEntity group, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-1759209040);
        ComposerKt.sourceInformation($composer2, "C(GroupRow)P(!1,2)158@7488L7,159@7500L1810:GroupsScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(group) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer2.changedInstance(function2) ? 2048 : 1024;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 1171) != 1170 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1759209040, $dirty2, -1, "com.saketh.lanchat.ui.screens.GroupRow (GroupsScreen.kt:157)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LanChatColors colors = (LanChatColors) objConsume;
            ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, function0, ComposableLambdaKt.composableLambda($composer2, 1697584661, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.GroupRow.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    String lastMessageText;
                    Function0<ComposeUiNode> function5;
                    Function0<ComposeUiNode> function6;
                    ComposerKt.sourceInformation($composer3, "C160@7610L1282,185@8944L350:GroupsScreen.kt#2zhzo1");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1697584661, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupRow.<anonymous> (GroupsScreen.kt:160)");
                    }
                    Modifier modifier$iv = PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(14));
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    GroupEntity groupEntity = group;
                    LanChatColors lanChatColors = colors;
                    $composer3.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv = (390 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv = $composer3.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
                    int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function3 = constructor;
                        $composer3.createNode(function3);
                    } else {
                        function3 = constructor;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
                    }
                    function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i = ($changed$iv$iv$iv >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i2 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u242 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer3, -205146403, "C161@7716L40,162@7769L29,163@7811L746:GroupsScreen.kt#2zhzo1");
                    ComponentsKt.m6465GradientAvatar942rkJo(groupEntity.getName(), null, Dp.m6094constructorimpl(48), null, $composer3, 384, 10);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                    Modifier modifier$iv2 = RowScope.weight$default($this$invoke_u24lambda_u242, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer3.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv2 = (0 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor2;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor2;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                        $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                    int i4 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, 870490366, "C164@7857L144,165@8018L29,166@8064L479:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g(groupEntity.getName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 3120, 120786);
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(3)), $composer3, 6);
                    if (groupEntity.getInvitationPending()) {
                        lastMessageText = "Group invitation · Accept to join";
                    } else {
                        lastMessageText = StringsKt.isBlank(groupEntity.getLastMessageText()) ^ true ? groupEntity.getLastMessageText() : "Class group · Admin posts";
                    }
                    TextKt.m2464Text4IGK_g(lastMessageText, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 3120, 120818);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.startReplaceableGroup(-6591152);
                    ComposerKt.sourceInformation($composer3, "179@8615L253");
                    if (groupEntity.getUnreadCount() > 0) {
                        Modifier modifier$iv3 = PaddingKt.m563paddingVpY3zN4(BackgroundKt.background$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), lanChatColors.getAccentGradient(), null, 0.0f, 6, null), Dp.m6094constructorimpl(8), Dp.m6094constructorimpl(4));
                        $composer3.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv3 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv3 = (0 << 3) & 112;
                        $composer3.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function6 = constructor3;
                            $composer3.createNode(function6);
                        } else {
                            function6 = constructor3;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer3);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 871355173, "C180@8747L103:GroupsScreen.kt#2zhzo1");
                        TextKt.m2464Text4IGK_g(String.valueOf(groupEntity.getUnreadCount()), (Modifier) null, Color.INSTANCE.m3783getWhite0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200064, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                    }
                    $composer3.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    if (group.getInvitationPending()) {
                        Modifier modifier$iv4 = PaddingKt.m566paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(68), 0.0f, Dp.m6094constructorimpl(10), Dp.m6094constructorimpl(8), 2, null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getEnd();
                        Function0<Unit> function7 = function2;
                        Function0<Unit> function8 = function1;
                        final LanChatColors lanChatColors2 = colors;
                        $composer3.startReplaceableGroup(693286680);
                        ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv4 = (54 << 3) & 112;
                        $composer3.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                        int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function5 = constructor4;
                            $composer3.createNode(function5);
                        } else {
                            function5 = constructor4;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i8 = ((54 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -203820378, "C186@9083L81,187@9181L99:GroupsScreen.kt#2zhzo1");
                        ButtonKt.TextButton(function7, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, 1099851281, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupRow$1$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation($composer4, "C186@9117L45:GroupsScreen.kt#2zhzo1");
                                if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1099851281, $changed3, -1, "com.saketh.lanchat.ui.screens.GroupRow.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:186)");
                                }
                                TextKt.m2464Text4IGK_g("Decline", (Modifier) null, lanChatColors2.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), $composer3, 805306368, 510);
                        ButtonKt.TextButton(function8, null, false, null, null, null, null, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6493getLambda2$app_debug(), $composer3, 805306368, 510);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), $composer2, (($dirty2 << 12) & 458752) | 1572870, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupsScreenKt.GroupRow$lambda$24(group, function0, function1, function2, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void CreateGroupDialog(final List<Peer> list, final Function0<Unit> function0, Function3<? super String, ? super List<Peer>, ? super Set<String>, Unit> function3, Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Composer $composer2;
        final int i;
        final Function3<? super String, ? super List<Peer>, ? super Set<String>, Unit> function4;
        final Function0<Unit> function1;
        Composer $composer3 = $composer.startRestartGroup(1366137933);
        ComposerKt.sourceInformation($composer3, "C(CreateGroupDialog)P(2,1)199@9503L7,200@9532L31,201@9587L47,202@9655L47,203@9720L42,204@9814L7,206@9827L3873:GroupsScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changedInstance(list) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function3) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1366137933, $dirty2, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog (GroupsScreen.kt:198)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            final LanChatColors colors = (LanChatColors) objConsume;
            $composer3.startReplaceableGroup(1925721227);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            MutableState groupName$delegate = (MutableState) value$iv;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1925723003);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv2 = $composer3.rememberedValue();
            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            MutableState selectedIds$delegate = (MutableState) value$iv2;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1925725179);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState adminIds$delegate = (MutableState) value$iv3;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1925727254);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState error$delegate = (MutableState) value$iv4;
            $composer3.endReplaceableGroup();
            ProvidableCompositionLocal<SoftwareKeyboardController> localSoftwareKeyboardController = CompositionLocalsKt.getLocalSoftwareKeyboardController();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer3.consume(localSoftwareKeyboardController);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            SoftwareKeyboardController keyboard = (SoftwareKeyboardController) objConsume2;
            $composer2 = $composer3;
            i = $changed;
            function4 = function3;
            function1 = function0;
            AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function0, ComposableLambdaKt.composableLambda($composer3, -2144293227, true, new AnonymousClass1(keyboard, list, function3, groupName$delegate, selectedIds$delegate, adminIds$delegate)), null, ComposableLambdaKt.composableLambda($composer3, 1444077463, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.CreateGroupDialog.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C270@13564L80:GroupsScreen.kt#2zhzo1");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1444077463, $changed2, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous> (GroupsScreen.kt:270)");
                    }
                    Function0<Unit> function2 = function0;
                    final LanChatColors lanChatColors = colors;
                    ButtonKt.TextButton(function2, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer4, 1703274900, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.CreateGroupDialog.2.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer $composer5, int $changed3) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            ComposerKt.sourceInformation($composer5, "C270@13598L44:GroupsScreen.kt#2zhzo1");
                            if (($changed3 & 17) == 16 && $composer5.getSkipping()) {
                                $composer5.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1703274900, $changed3, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous>.<anonymous> (GroupsScreen.kt:270)");
                            }
                            TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), $composer4, 805306368, 510);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), null, ComposableLambdaKt.composableLambda($composer3, 737480857, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.CreateGroupDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer4, int $changed2) {
                    ComposerKt.sourceInformation($composer4, "C208@9896L54:GroupsScreen.kt#2zhzo1");
                    if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                        $composer4.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(737480857, $changed2, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous> (GroupsScreen.kt:208)");
                    }
                    TextKt.m2464Text4IGK_g("Create class group", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), ComposableLambdaKt.composableLambda($composer3, -1763301094, true, new AnonymousClass4(colors, list, groupName$delegate, error$delegate, selectedIds$delegate, adminIds$delegate)), null, colors.m6544getCardBackground0d7_KjU(), 0L, 0L, 0L, 0.0f, null, $composer2, (($dirty2 >> 3) & 14) | 1772592, 0, 16020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            function1 = function0;
            $composer2 = $composer3;
            i = $changed;
            function4 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupsScreenKt.CreateGroupDialog$lambda$37(list, function1, function4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CreateGroupDialog$lambda$26(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CreateGroupDialog$lambda$27(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> CreateGroupDialog$lambda$29(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CreateGroupDialog$lambda$30(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> CreateGroupDialog$lambda$32(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CreateGroupDialog$lambda$33(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String CreateGroupDialog$lambda$35(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void CreateGroupDialog$lambda$36(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$4, reason: invalid class name */
    /* JADX INFO: compiled from: GroupsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass4 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Set<String>> $adminIds$delegate;
        final /* synthetic */ LanChatColors $colors;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ MutableState<String> $groupName$delegate;
        final /* synthetic */ List<Peer> $peers;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        AnonymousClass4(LanChatColors lanChatColors, List<Peer> list, MutableState<String> mutableState, MutableState<String> mutableState2, MutableState<Set<String>> mutableState3, MutableState<Set<String>> mutableState4) {
            this.$colors = lanChatColors;
            this.$peers = list;
            this.$groupName$delegate = mutableState;
            this.$error$delegate = mutableState2;
            this.$selectedIds$delegate = mutableState3;
            this.$adminIds$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Object value$iv;
            Function0<ComposeUiNode> function1;
            MutableState<String> mutableState;
            Composer $composer2;
            Function0<ComposeUiNode> function2;
            Object value$iv2;
            Function0<ComposeUiNode> function3;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C210@10014L21,210@9983L3129:GroupsScreen.kt#2zhzo1");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1763301094, $changed, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous> (GroupsScreen.kt:210)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            final LanChatColors lanChatColors = this.$colors;
            List<Peer> list = this.$peers;
            final MutableState<String> mutableState2 = this.$groupName$delegate;
            final MutableState<String> mutableState3 = this.$error$delegate;
            final MutableState<Set<String>> mutableState4 = this.$selectedIds$delegate;
            final MutableState<Set<String>> mutableState5 = this.$adminIds$delegate;
            $composer.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer.startReplaceableGroup(-1323940314);
            String str = "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh";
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
            String str2 = "C79@3979L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            Composer $composer3 = $composer;
            ComposerKt.sourceInformationMarkerStart($composer3, -1031899593, "C217@10413L279,213@10150L32,211@10056L710,225@10783L30,226@10830L91,227@10938L29:GroupsScreen.kt#2zhzo1");
            String strCreateGroupDialog$lambda$26 = GroupsScreenKt.CreateGroupDialog$lambda$26(mutableState2);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, 0, ImeAction.INSTANCE.m5748getDoneeUduSuo(), null, 23, null);
            TextFieldColors textFieldColorsM2066colors0hiis_0 = OutlinedTextFieldDefaults.INSTANCE.m2066colors0hiis_0(lanChatColors.m6552getTextPrimary0d7_KjU(), lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, ColorKt.getAccentCyan(), lanChatColors.m6545getCardBorder0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 0, 0, 0, 0, 3072, 2147477500, 4095);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer3.startReplaceableGroup(-310381750);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv = $composer3.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$4$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return GroupsScreenKt.AnonymousClass4.invoke$lambda$11$lambda$1$lambda$0(mutableState2, mutableState3, (String) obj);
                    }
                };
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer3.endReplaceableGroup();
            OutlinedTextFieldKt.OutlinedTextField(strCreateGroupDialog$lambda$26, (Function1<? super String, Unit>) value$iv, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$GroupsScreenKt.INSTANCE.m6495getLambda4$app_debug(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, textFieldColorsM2066colors0hiis_0, $composer3, 1573296, 12779520, 0, 4030392);
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
            TextKt.m2464Text4IGK_g("Select members · you’ll be an admin", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
            if (list.isEmpty()) {
                $composer3.startReplaceableGroup(-1031045637);
                ComposerKt.sourceInformation($composer3, "229@11027L181");
                TextKt.m2464Text4IGK_g("No nearby peers yet. Connect members to the same Wi-Fi and refresh Nearby Devices.", PaddingKt.m564paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(12), 1, null), lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3126, 0, 131056);
                $composer3.endReplaceableGroup();
                mutableState = mutableState3;
                $composer2 = $composer3;
            } else {
                $composer3.startReplaceableGroup(-1030772093);
                ComposerKt.sourceInformation($composer3, "231@11308L21,231@11254L1741");
                Modifier modifier$iv2 = ScrollKt.verticalScroll$default(SizeKt.m599heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(260), 1, null), ScrollKt.rememberScrollState(0, $composer3, 0, 1), false, null, false, 14, null);
                $composer3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv2 = (0 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function1 = constructor2;
                    $composer3.createNode(function1);
                } else {
                    function1 = constructor2;
                    $composer3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function4 = function3ModifierMaterializerOf2;
                function4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                Composer $composer$iv = $composer3;
                int i4 = 0;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i5 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv, 882043787, "C:GroupsScreen.kt#2zhzo1");
                $composer$iv.startReplaceableGroup(-1357020110);
                ComposerKt.sourceInformation($composer$iv, "*234@11482L1465");
                List<Peer> $this$forEach$iv = list;
                int $i$f$forEach = 0;
                Iterator it = $this$forEach$iv.iterator();
                while (it.hasNext()) {
                    Object element$iv = it.next();
                    Iterable $this$forEach$iv2 = $this$forEach$iv;
                    final Peer peer = (Peer) element$iv;
                    int $i$f$forEach2 = $i$f$forEach;
                    Iterator it2 = it;
                    boolean selected = GroupsScreenKt.CreateGroupDialog$lambda$29(mutableState4).contains(peer.getDeviceId());
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function5 = function4;
                    int i6 = i4;
                    MutableState<String> mutableState6 = mutableState3;
                    Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    $composer$iv.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer$iv, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    Composer $composer4 = $composer3;
                    MeasurePolicy measurePolicy$iv3 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer$iv, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv3 = (390 << 3) & 112;
                    $composer$iv.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer$iv, str);
                    int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer$iv.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                    int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function2 = constructor3;
                        $composer$iv.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer$iv);
                    Composer $composer$iv2 = $composer$iv;
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                        $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                        $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer$iv)), $composer$iv, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                    $composer$iv.startReplaceableGroup(2058660585);
                    int i7 = ($changed$iv$iv$iv3 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i8 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2411_u24lambda_u249_u24lambda_u248_u24lambda_u247 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, -487615440, "C237@11713L268,235@11593L422,242@12048L317:GroupsScreen.kt#2zhzo1");
                    $composer$iv.startReplaceableGroup(1508293907);
                    ComposerKt.sourceInformation($composer$iv, "CC(remember):GroupsScreen.kt#9igjgp");
                    boolean invalid$iv = $composer$iv.changed(peer);
                    Object it$iv2 = $composer$iv.rememberedValue();
                    if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv2 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$4$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.AnonymousClass4.invoke$lambda$11$lambda$9$lambda$8$lambda$7$lambda$3$lambda$2(peer, mutableState4, mutableState5, ((Boolean) obj).booleanValue());
                            }
                        };
                        $composer$iv.updateRememberedValue(value$iv2);
                    } else {
                        value$iv2 = it$iv2;
                    }
                    $composer$iv.endReplaceableGroup();
                    CheckboxKt.Checkbox(selected, (Function1) value$iv2, null, false, null, null, $composer$iv, 0, 60);
                    Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u2411_u24lambda_u249_u24lambda_u248_u24lambda_u247, Modifier.INSTANCE, 1.0f, false, 2, null);
                    MutableState<Set<String>> mutableState7 = mutableState4;
                    $composer$iv.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer$iv, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer$iv, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv4 = (0 << 3) & 112;
                    $composer$iv.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer$iv, str);
                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer$iv.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                    String str3 = str;
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                    if (!($composer$iv.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer$iv.startReusableNode();
                    if ($composer$iv.getInserting()) {
                        function3 = constructor4;
                        $composer$iv.createNode(function3);
                    } else {
                        function3 = constructor4;
                        $composer$iv.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer$iv);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                    }
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer$iv)), $composer$iv, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                    $composer$iv.startReplaceableGroup(2058660585);
                    int i9 = ($changed$iv$iv$iv4 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 276693656, str2);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i10 = ((0 >> 6) & 112) | 6;
                    String str4 = str2;
                    ComposerKt.sourceInformationMarkerStart($composer$iv, 1009992036, "C243@12114L116,244@12267L64:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g(peer.getDisplayName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3072, 3120, 120818);
                    TextKt.m2464Text4IGK_g(peer.getIpAddress(), (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endReplaceableGroup();
                    $composer$iv.endNode();
                    $composer$iv.endReplaceableGroup();
                    $composer$iv.endReplaceableGroup();
                    $composer$iv.startReplaceableGroup(1508316078);
                    ComposerKt.sourceInformation($composer$iv, "247@12471L176,247@12450L433");
                    if (selected) {
                        $composer$iv.startReplaceableGroup(1508318071);
                        ComposerKt.sourceInformation($composer$iv, "CC(remember):GroupsScreen.kt#9igjgp");
                        boolean invalid$iv2 = $composer$iv.changed(peer);
                        Object it$iv3 = $composer$iv.rememberedValue();
                        if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                            value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$4$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.AnonymousClass4.invoke$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(peer, mutableState5);
                                }
                            };
                            $composer$iv.updateRememberedValue(value$iv3);
                        } else {
                            value$iv3 = it$iv3;
                        }
                        $composer$iv.endReplaceableGroup();
                        ButtonKt.TextButton((Function0) value$iv3, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer$iv, -2133172529, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$4$1$2$1$1$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer $composer5, int $changed2) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation($composer5, "C250@12691L154:GroupsScreen.kt#2zhzo1");
                                if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-2133172529, $changed2, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:250)");
                                    }
                                    TextKt.m2464Text4IGK_g(GroupsScreenKt.CreateGroupDialog$lambda$32(mutableState5).contains(peer.getDeviceId()) ? "Admin" : "Student", (Modifier) null, GroupsScreenKt.CreateGroupDialog$lambda$32(mutableState5).contains(peer.getDeviceId()) ? ColorKt.getAccentCyan() : lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 0, 131058);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }), $composer$iv, 805306368, 510);
                    }
                    $composer$iv.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    ComposerKt.sourceInformationMarkerEnd($composer$iv);
                    $composer$iv.endReplaceableGroup();
                    $composer$iv.endNode();
                    $composer$iv.endReplaceableGroup();
                    $composer$iv.endReplaceableGroup();
                    $this$forEach$iv = $this$forEach$iv2;
                    $i$f$forEach = $i$f$forEach2;
                    it = it2;
                    function4 = function5;
                    i4 = i6;
                    mutableState3 = mutableState6;
                    mutableState4 = mutableState7;
                    $composer3 = $composer4;
                    $composer$iv = $composer$iv2;
                    str = str3;
                    str2 = str4;
                }
                mutableState = mutableState3;
                $composer2 = $composer3;
                $composer$iv.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                ComposerKt.sourceInformationMarkerEnd($composer$iv);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
            }
            String it3 = GroupsScreenKt.CreateGroupDialog$lambda$35(mutableState);
            Composer $composer5 = $composer2;
            $composer5.startReplaceableGroup(-310289337);
            ComposerKt.sourceInformation($composer5, "*257@13043L53");
            if (it3 != null) {
                TextKt.m2464Text4IGK_g(it3, (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927484L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3456, 0, 131058);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer5.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer5);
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
        public static final Unit invoke$lambda$11$lambda$1$lambda$0(MutableState $groupName$delegate, MutableState $error$delegate, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            GroupsScreenKt.CreateGroupDialog$lambda$27($groupName$delegate, it);
            GroupsScreenKt.CreateGroupDialog$lambda$36($error$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$9$lambda$8$lambda$7$lambda$3$lambda$2(Peer $peer, MutableState $selectedIds$delegate, MutableState $adminIds$delegate, boolean checked) {
            Set setCreateGroupDialog$lambda$29 = GroupsScreenKt.CreateGroupDialog$lambda$29($selectedIds$delegate);
            String deviceId = $peer.getDeviceId();
            GroupsScreenKt.CreateGroupDialog$lambda$30($selectedIds$delegate, checked ? SetsKt.plus((Set<? extends String>) setCreateGroupDialog$lambda$29, deviceId) : SetsKt.minus((Set<? extends String>) setCreateGroupDialog$lambda$29, deviceId));
            if (!checked) {
                GroupsScreenKt.CreateGroupDialog$lambda$33($adminIds$delegate, SetsKt.minus((Set<? extends String>) GroupsScreenKt.CreateGroupDialog$lambda$32($adminIds$delegate), $peer.getDeviceId()));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$11$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(Peer $peer, MutableState $adminIds$delegate) {
            GroupsScreenKt.CreateGroupDialog$lambda$33($adminIds$delegate, GroupsScreenKt.CreateGroupDialog$lambda$32($adminIds$delegate).contains($peer.getDeviceId()) ? SetsKt.minus((Set<? extends String>) GroupsScreenKt.CreateGroupDialog$lambda$32($adminIds$delegate), $peer.getDeviceId()) : SetsKt.plus((Set<? extends String>) GroupsScreenKt.CreateGroupDialog$lambda$32($adminIds$delegate), $peer.getDeviceId()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$1, reason: invalid class name */
    /* JADX INFO: compiled from: GroupsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass1 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Set<String>> $adminIds$delegate;
        final /* synthetic */ MutableState<String> $groupName$delegate;
        final /* synthetic */ SoftwareKeyboardController $keyboard;
        final /* synthetic */ Function3<String, List<Peer>, Set<String>, Unit> $onCreate;
        final /* synthetic */ List<Peer> $peers;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass1(SoftwareKeyboardController softwareKeyboardController, List<Peer> list, Function3<? super String, ? super List<Peer>, ? super Set<String>, Unit> function3, MutableState<String> mutableState, MutableState<Set<String>> mutableState2, MutableState<Set<String>> mutableState3) {
            this.$keyboard = softwareKeyboardController;
            this.$peers = list;
            this.$onCreate = function3;
            this.$groupName$delegate = mutableState;
            this.$selectedIds$delegate = mutableState2;
            this.$adminIds$delegate = mutableState3;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C263@13278L195,261@13162L364:GroupsScreen.kt#2zhzo1");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2144293227, $changed, -1, "com.saketh.lanchat.ui.screens.CreateGroupDialog.<anonymous> (GroupsScreen.kt:261)");
                }
                boolean z = (StringsKt.isBlank(GroupsScreenKt.CreateGroupDialog$lambda$26(this.$groupName$delegate)) ^ true) && (GroupsScreenKt.CreateGroupDialog$lambda$29(this.$selectedIds$delegate).isEmpty() ^ true);
                $composer.startReplaceableGroup(1012351342);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(this.$keyboard) | $composer.changedInstance(this.$peers) | $composer.changed(this.$onCreate);
                final SoftwareKeyboardController softwareKeyboardController = this.$keyboard;
                final List<Peer> list = this.$peers;
                final Function3<String, List<Peer>, Set<String>, Unit> function3 = this.$onCreate;
                final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                final MutableState<String> mutableState2 = this.$groupName$delegate;
                final MutableState<Set<String>> mutableState3 = this.$adminIds$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$CreateGroupDialog$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.AnonymousClass1.invoke$lambda$2$lambda$1(softwareKeyboardController, list, function3, mutableState, mutableState2, mutableState3);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceableGroup();
                ButtonKt.TextButton((Function0) value$iv, null, z, null, null, null, null, null, null, ComposableSingletons$GroupsScreenKt.INSTANCE.m6494getLambda3$app_debug(), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(SoftwareKeyboardController $keyboard, List $peers, Function3 $onCreate, MutableState $selectedIds$delegate, MutableState $groupName$delegate, MutableState $adminIds$delegate) {
            if ($keyboard != null) {
                $keyboard.hide();
            }
            List $this$filter$iv = $peers;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Peer it = (Peer) element$iv$iv;
                if (GroupsScreenKt.CreateGroupDialog$lambda$29($selectedIds$delegate).contains(it.getDeviceId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            $onCreate.invoke(GroupsScreenKt.CreateGroupDialog$lambda$26($groupName$delegate), (List) destination$iv$iv, GroupsScreenKt.CreateGroupDialog$lambda$32($adminIds$delegate));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x052f  */
    /* JADX WARN: Code duplicated, block: B:144:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:147:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:158:0x06c6  */
    /* JADX WARN: Code duplicated, block: B:160:0x0714  */
    /* JADX WARN: Code duplicated, block: B:162:0x0718  */
    /* JADX WARN: Code duplicated, block: B:165:0x0722  */
    /* JADX WARN: Code duplicated, block: B:167:0x0727  */
    /* JADX WARN: Code duplicated, block: B:171:0x0735  */
    /* JADX WARN: Code duplicated, block: B:175:0x0742  */
    /* JADX WARN: Code duplicated, block: B:178:0x0772  */
    /* JADX WARN: Code duplicated, block: B:179:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:184:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:186:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:187:0x0804 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:188:0x0806  */
    /* JADX WARN: Code duplicated, block: B:189:0x080b  */
    /* JADX WARN: Code duplicated, block: B:193:0x0886  */
    /* JADX WARN: Code duplicated, block: B:194:0x0895  */
    /* JADX WARN: Code duplicated, block: B:196:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:197:0x08c2  */
    /* JADX WARN: Code duplicated, block: B:201:0x0957  */
    /* JADX WARN: Code duplicated, block: B:206:0x0965  */
    /* JADX WARN: Code duplicated, block: B:208:0x0969  */
    /* JADX WARN: Code duplicated, block: B:210:0x099c  */
    /* JADX WARN: Code duplicated, block: B:211:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:220:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:223:0x09d3  */
    /* JADX WARN: Code duplicated, block: B:224:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:231:0x09f4  */
    /* JADX WARN: Code duplicated, block: B:233:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:236:0x0a30  */
    /* JADX WARN: Code duplicated, block: B:242:0x024b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x024d A[LOOP:0: B:57:0x020c->B:68:0x024d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0279  */
    public static final void GroupChatScreen(LanChatRepository repository, String groupId, final Function0<Unit> onNavigateBack, Composer $composer, final int $changed) {
        Object value$iv$iv$iv;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Object value$iv4;
        CompositionLocalMap localMap$iv$iv;
        String str;
        ColumnScope $this$GroupChatScreen_u24lambda_u2462;
        String str2;
        final State messages$delegate;
        final LanChatRepository lanChatRepository;
        boolean z5;
        boolean invalid$iv;
        final MutableState selectedMessage$delegate;
        Object value$iv5;
        GroupEntity groupEntityGroupChatScreen$lambda$38;
        boolean z6;
        String notice;
        Message message;
        Object it$iv;
        Object value$iv6;
        int i;
        Composer $composer2;
        final LanChatColors colors;
        final String str3;
        GroupEntity groupEntityGroupChatScreen$lambda$39;
        int i2;
        Composer $this$cache$iv;
        Object it$iv2;
        Object value$iv7;
        boolean z7;
        boolean z8;
        boolean invalid$iv2;
        Composer $this$cache$iv2;
        Object value$iv8;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function0;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer $composer3 = $composer.startRestartGroup(150984810);
        ComposerKt.sourceInformation($composer3, "C(GroupChatScreen)P(2)281@13864L7,282@13918L30,283@14004L37,284@14099L37,285@14157L23,286@14197L24,287@14238L31,288@14299L34,289@14361L43,290@14447L28,298@14772L40,298@14748L64,299@14847L165,299@14817L195,306@15018L4281,417@20766L16,420@20882L29,421@20935L145,415@20660L430:GroupsScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer3.changed(repository) : $composer3.changedInstance(repository) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(groupId) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(onNavigateBack) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) == 146 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            lanChatRepository = repository;
            str3 = groupId;
            $composer2 = $composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(150984810, $dirty2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen (GroupsScreen.kt:280)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LanChatColors lanChatColors = (LanChatColors) objConsume;
            State group$delegate = SnapshotStateKt.collectAsState(repository.getGroup(groupId), null, null, $composer3, 48, 2);
            State members$delegate = SnapshotStateKt.collectAsState(repository.getGroupMembers(groupId), CollectionsKt.emptyList(), null, $composer3, 48, 2);
            State messages$delegate2 = SnapshotStateKt.collectAsState(repository.getGroupMessages(groupId), CollectionsKt.emptyList(), null, $composer3, 48, 2);
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer3, 0, 3);
            $composer3.startReplaceableGroup(773894976);
            ComposerKt.sourceInformation($composer3, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            $composer3.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation($composer3, "CC(remember):Composables.kt#9igjgp");
            Object it$iv$iv$iv = $composer3.rememberedValue();
            if (it$iv$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer3));
                $composer3.updateRememberedValue(value$iv$iv$iv);
            } else {
                value$iv$iv$iv = it$iv$iv$iv;
            }
            $composer3.endReplaceableGroup();
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv$iv;
            final CoroutineScope scope = wrapper$iv.getCoroutineScope();
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1292379843);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv3 = $composer3.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer3.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            MutableState text$delegate = (MutableState) value$iv;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1292381798);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv4 = $composer3.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer3.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            final MutableState showManageMembers$delegate = (MutableState) value$iv2;
            $composer3.endReplaceableGroup();
            $composer3.startReplaceableGroup(1292383791);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv5 = $composer3.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer3.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv5;
            }
            MutableState mutableState = (MutableState) value$iv3;
            $composer3.endReplaceableGroup();
            State myDeviceId$delegate = SnapshotStateKt.collectAsState(repository.getDeviceId(), "", null, $composer3, 48, 2);
            Iterable $this$any$iv = GroupChatScreen$lambda$39(members$delegate);
            if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        z2 = false;
                        break;
                    }
                    Object element$iv = it.next();
                    GroupMemberEntity it2 = (GroupMemberEntity) element$iv;
                    if (Intrinsics.areEqual(it2.getDeviceId(), GroupChatScreen$lambda$50(myDeviceId$delegate))) {
                        z = false;
                    } else {
                        z = false;
                        if (SetsKt.setOf((Object[]) new String[]{"ADMIN", "STUDENT"}).contains(it2.getRole())) {
                            z3 = true;
                        }
                        if (z3) {
                            z2 = true;
                            break;
                        }
                    }
                    z3 = z;
                    if (z3) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                z2 = false;
                z = false;
            }
            boolean hasAcceptedRecipients = z2;
            GroupEntity it3 = GroupChatScreen$lambda$38(group$delegate);
            if (it3 == null) {
                z4 = z;
            } else {
                if ((it3.getInvitationPending() || !hasAcceptedRecipients || (!it3.isAdmin() && it3.getOnlyAdminsCanSend())) ? z : true) {
                    z4 = true;
                } else {
                    z4 = z;
                }
            }
            boolean canPost = z4;
            $composer3.startReplaceableGroup(1292396940);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv3 = (($dirty2 & 112) == 32 ? true : z) | ((($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(repository))) ? true : z);
            Object it$iv6 = $composer3.rememberedValue();
            if (invalid$iv3 || it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = new GroupsScreenKt$GroupChatScreen$1$1(repository, groupId, null);
                $composer3.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv6;
            }
            $composer3.endReplaceableGroup();
            EffectsKt.LaunchedEffect(groupId, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv4, $composer3, ($dirty2 >> 3) & 14);
            Integer numValueOf = Integer.valueOf(GroupChatScreen$lambda$40(messages$delegate2).size());
            $composer3.startReplaceableGroup(1292399465);
            ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv4 = $composer3.changed(messages$delegate2) | $composer3.changed(listState) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer3.changedInstance(repository))) | (($dirty2 & 112) == 32);
            Object value$iv9 = $composer3.rememberedValue();
            if (invalid$iv4 || value$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new GroupsScreenKt$GroupChatScreen$2$1(listState, repository, groupId, messages$delegate2, null);
                $composer3.updateRememberedValue(value$iv9);
            }
            $composer3.endReplaceableGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer3, 0);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), lanChatColors.getBackgroundBrush(), null, 0.0f, 6, null)));
            $composer3.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer3.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer3.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                $composer3.createNode(constructor2);
            } else {
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer3);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                str = "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh";
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                str = "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh";
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i3 = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i4 = ((0 >> 6) & 112) | 6;
                $this$GroupChatScreen_u24lambda_u2462 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer3, 1873658792, "C309@15141L1140:GroupsScreen.kt#2zhzo1");
                str2 = str;
                ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(6)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer3, -2121841767, true, new GroupsScreenKt$GroupChatScreen$3$1(onNavigateBack, group$delegate, lanChatColors, canPost, members$delegate, showManageMembers$delegate)), $composer3, 1572870, 60);
                if (GroupChatScreen$lambda$40(r5).isEmpty()) {
                    $composer3.startReplaceableGroup(1874701383);
                    ComposerKt.sourceInformation($composer3, "328@16329L192");
                    Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2462, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                    $composer3.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv2 = (48 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, str2);
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv3 = $composer3.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                    int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function0 = constructor;
                        $composer3.createNode(function0);
                    } else {
                        function0 = constructor;
                        $composer3.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                        $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                        $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i5 = ($changed$iv$iv$iv2 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    int i6 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -1628115730, "C329@16424L83:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Group messages will appear here", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    lanChatRepository = repository;
                    selectedMessage$delegate = mutableState;
                    messages$delegate = messages$delegate2;
                } else {
                    $composer3.startReplaceableGroup(1874932519);
                    ComposerKt.sourceInformation($composer3, "336@16740L355,332@16551L544");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2462, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_4 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(4));
                    $composer3.startReplaceableGroup(1030319302);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    messages$delegate = r5;
                    boolean zChanged = $composer3.changed(messages$delegate) | $composer3.changedInstance(scope);
                    if (($dirty2 & 14) != 4) {
                        if (($dirty2 & 8) != 0) {
                            lanChatRepository = repository;
                            if ($composer3.changedInstance(lanChatRepository)) {
                            }
                            invalid$iv = zChanged | z5;
                            Object it$iv7 = $composer3.rememberedValue();
                            if (!invalid$iv || it$iv7 == Composer.INSTANCE.getEmpty()) {
                                selectedMessage$delegate = mutableState;
                                value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                                    }
                                };
                                $composer3.updateRememberedValue(value$iv5);
                            } else {
                                value$iv5 = it$iv7;
                                selectedMessage$delegate = mutableState;
                            }
                            $composer3.endReplaceableGroup();
                            LazyDslKt.LazyColumn(modifierFillMaxWidth$default, listState, null, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                            $composer3.endReplaceableGroup();
                        } else {
                            lanChatRepository = repository;
                        }
                        z5 = false;
                        invalid$iv = zChanged | z5;
                        Object it$iv8 = $composer3.rememberedValue();
                        if (invalid$iv) {
                            selectedMessage$delegate = mutableState;
                            value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            selectedMessage$delegate = mutableState;
                            value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        }
                        $composer3.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierFillMaxWidth$default, listState, null, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                        $composer3.endReplaceableGroup();
                    } else {
                        lanChatRepository = repository;
                    }
                    z5 = true;
                    invalid$iv = zChanged | z5;
                    Object it$iv9 = $composer3.rememberedValue();
                    if (invalid$iv) {
                        selectedMessage$delegate = mutableState;
                        value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        selectedMessage$delegate = mutableState;
                        value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    }
                    $composer3.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxWidth$default, listState, null, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                    $composer3.endReplaceableGroup();
                }
                if (canPost) {
                    $composer3.startReplaceableGroup(1875554193);
                    ComposerKt.sourceInformation($composer3, "348@17142L1686");
                    ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer3, 1231330439, true, new GroupsScreenKt$GroupChatScreen$3$4(lanChatColors, scope, repository, groupId, text$delegate)), $composer3, 1572864, 60);
                    $composer3.endReplaceableGroup();
                } else {
                    $composer3.startReplaceableGroup(1877217374);
                    ComposerKt.sourceInformation($composer3, "382@19152L131");
                    groupEntityGroupChatScreen$lambda$38 = GroupChatScreen$lambda$38(group$delegate);
                    if (groupEntityGroupChatScreen$lambda$38 == null && groupEntityGroupChatScreen$lambda$38.getInvitationPending()) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        notice = "Accept this group invitation to join";
                    } else if (hasAcceptedRecipients) {
                        notice = "Only group admins can send messages";
                    } else {
                        notice = "Waiting for members to accept the group invitation";
                    }
                    TextKt.m2464Text4IGK_g(notice, PaddingKt.m562padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m6094constructorimpl(16)), lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131056);
                    $composer3.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                message = GroupChatScreen$lambda$48(selectedMessage$delegate);
                $composer3.startReplaceableGroup(1292543773);
                ComposerKt.sourceInformation($composer3, "*388@19391L26,387@19347L1242");
                if (message == null) {
                    i = 1;
                    colors = lanChatColors;
                    $composer2 = $composer3;
                } else {
                    long jM6544getCardBackground0d7_KjU = lanChatColors.m6544getCardBackground0d7_KjU();
                    $composer3.startReplaceableGroup(1030403805);
                    ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                    it$iv = $composer3.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupChatScreen$lambda$65$lambda$64$lambda$63(selectedMessage$delegate);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv6);
                    } else {
                        value$iv6 = it$iv;
                    }
                    Function0 function1 = (Function0) value$iv6;
                    $composer3.endReplaceableGroup();
                    i = 1;
                    $composer2 = $composer3;
                    colors = lanChatColors;
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function1, ComposableLambdaKt.composableLambda($composer3, 2068093328, true, new GroupsScreenKt$GroupChatScreen$4$2(scope, repository, groupId, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, -1323953390, true, new GroupsScreenKt$GroupChatScreen$4$3(message, scope, repository, groupId, selectedMessage$delegate, lanChatColors)), null, ComposableLambdaKt.composableLambda($composer2, -421032812, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C389@19441L57:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-421032812, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:389)");
                            }
                            TextKt.m2464Text4IGK_g("Delete group message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -2117056171, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer4, int $changed2) {
                            ComposerKt.sourceInformation($composer4, "C390@19523L72:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-2117056171, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:390)");
                            }
                            TextKt.m2464Text4IGK_g("Choose how to remove this message.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    Unit unit = Unit.INSTANCE;
                    Unit unit2 = Unit.INSTANCE;
                }
                $composer2.endReplaceableGroup();
                if (GroupChatScreen$lambda$45(showManageMembers$delegate)) {
                    groupEntityGroupChatScreen$lambda$39 = GroupChatScreen$lambda$38(group$delegate);
                    if (groupEntityGroupChatScreen$lambda$39 == null && groupEntityGroupChatScreen$lambda$39.isAdmin() == i) {
                        i2 = i;
                    } else {
                        i2 = 0;
                    }
                    if (i2 != 0) {
                        List list = (List) SnapshotStateKt.collectAsState(repository.getNearbyPeers(), null, $composer2, 0, i).getValue();
                        List<GroupMemberEntity> listGroupChatScreen$lambda$39 = GroupChatScreen$lambda$39(members$delegate);
                        String strGroupChatScreen$lambda$50 = GroupChatScreen$lambda$50(myDeviceId$delegate);
                        $composer2.startReplaceableGroup(1292592449);
                        ComposerKt.sourceInformation($composer2, r9);
                        $this$cache$iv = $composer2;
                        it$iv2 = $this$cache$iv.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.GroupChatScreen$lambda$67$lambda$66(showManageMembers$delegate);
                                }
                            };
                            $this$cache$iv.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = it$iv2;
                        }
                        Function0 function2 = (Function0) value$iv7;
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(1292594261);
                        ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(lanChatRepository))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (($dirty2 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        invalid$iv2 = z7 | z8;
                        $this$cache$iv2 = $composer2;
                        Object it$iv10 = $this$cache$iv2.rememberedValue();
                        if (!invalid$iv2 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                            str3 = groupId;
                            value$iv8 = new GroupsScreenKt$GroupChatScreen$6$1(lanChatRepository, str3, null);
                            $this$cache$iv2.updateRememberedValue(value$iv8);
                        } else {
                            value$iv8 = it$iv10;
                            str3 = groupId;
                        }
                        $composer2.endReplaceableGroup();
                        ManageGroupMembersDialog(groupId, list, listGroupChatScreen$lambda$39, strGroupChatScreen$lambda$50, function2, (Function4) value$iv8, $composer2, (($dirty2 >> 3) & 14) | 24576);
                    } else {
                        str3 = groupId;
                    }
                } else {
                    str3 = groupId;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i7 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            int i8 = ((0 >> 6) & 112) | 6;
            $this$GroupChatScreen_u24lambda_u2462 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1873658792, "C309@15141L1140:GroupsScreen.kt#2zhzo1");
            str2 = str;
            ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(6)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer3, -2121841767, true, new GroupsScreenKt$GroupChatScreen$3$1(onNavigateBack, group$delegate, lanChatColors, canPost, members$delegate, showManageMembers$delegate)), $composer3, 1572870, 60);
            if (GroupChatScreen$lambda$40(r5).isEmpty()) {
                $composer3.startReplaceableGroup(1874701383);
                ComposerKt.sourceInformation($composer3, "328@16329L192");
                Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2462, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                $composer3.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                $composer3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer3, str2);
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer3.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                if (!($composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer3.startReusableNode();
                if ($composer3.getInserting()) {
                    function0 = constructor;
                    $composer3.createNode(function0);
                } else {
                    function0 = constructor;
                    $composer3.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                $composer3.startReplaceableGroup(2058660585);
                int i9 = ($changed$iv$iv$iv3 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i10 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer3, -1628115730, "C329@16424L83:GroupsScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Group messages will appear here", (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                ComposerKt.sourceInformationMarkerEnd($composer3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                lanChatRepository = repository;
                selectedMessage$delegate = mutableState;
                messages$delegate = messages$delegate2;
            } else {
                $composer3.startReplaceableGroup(1874932519);
                ComposerKt.sourceInformation($composer3, "336@16740L355,332@16551L544");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$GroupChatScreen_u24lambda_u2462, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_5 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(4));
                $composer3.startReplaceableGroup(1030319302);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                messages$delegate = r5;
                boolean zChanged2 = $composer3.changed(messages$delegate) | $composer3.changedInstance(scope);
                if (($dirty2 & 14) != 4) {
                    if (($dirty2 & 8) != 0) {
                        lanChatRepository = repository;
                        if ($composer3.changedInstance(lanChatRepository)) {
                        }
                        invalid$iv = zChanged2 | z5;
                        Object it$iv11 = $composer3.rememberedValue();
                        if (invalid$iv) {
                            selectedMessage$delegate = mutableState;
                            value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        } else {
                            selectedMessage$delegate = mutableState;
                            value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv5);
                        }
                        $composer3.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierFillMaxWidth$default2, listState, null, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                        $composer3.endReplaceableGroup();
                    } else {
                        lanChatRepository = repository;
                    }
                    z5 = false;
                    invalid$iv = zChanged2 | z5;
                    Object it$iv12 = $composer3.rememberedValue();
                    if (invalid$iv) {
                        selectedMessage$delegate = mutableState;
                        value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    } else {
                        selectedMessage$delegate = mutableState;
                        value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                            }
                        };
                        $composer3.updateRememberedValue(value$iv5);
                    }
                    $composer3.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierFillMaxWidth$default2, listState, null, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                    $composer3.endReplaceableGroup();
                } else {
                    lanChatRepository = repository;
                }
                z5 = true;
                invalid$iv = zChanged2 | z5;
                Object it$iv13 = $composer3.rememberedValue();
                if (invalid$iv) {
                    selectedMessage$delegate = mutableState;
                    value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    selectedMessage$delegate = mutableState;
                    value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60(messages$delegate, scope, lanChatRepository, selectedMessage$delegate, (LazyListScope) obj);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                }
                $composer3.endReplaceableGroup();
                LazyDslKt.LazyColumn(modifierFillMaxWidth$default2, listState, null, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv5, $composer3, 24576, 236);
                $composer3.endReplaceableGroup();
            }
            if (canPost) {
                $composer3.startReplaceableGroup(1875554193);
                ComposerKt.sourceInformation($composer3, "348@17142L1686");
                ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(22)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer3, 1231330439, true, new GroupsScreenKt$GroupChatScreen$3$4(lanChatColors, scope, repository, groupId, text$delegate)), $composer3, 1572864, 60);
                $composer3.endReplaceableGroup();
            } else {
                $composer3.startReplaceableGroup(1877217374);
                ComposerKt.sourceInformation($composer3, "382@19152L131");
                groupEntityGroupChatScreen$lambda$38 = GroupChatScreen$lambda$38(group$delegate);
                if (groupEntityGroupChatScreen$lambda$38 == null) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    notice = "Accept this group invitation to join";
                } else if (hasAcceptedRecipients) {
                    notice = "Waiting for members to accept the group invitation";
                } else {
                    notice = "Only group admins can send messages";
                }
                TextKt.m2464Text4IGK_g(notice, PaddingKt.m562padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m6094constructorimpl(16)), lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131056);
                $composer3.endReplaceableGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            message = GroupChatScreen$lambda$48(selectedMessage$delegate);
            $composer3.startReplaceableGroup(1292543773);
            ComposerKt.sourceInformation($composer3, "*388@19391L26,387@19347L1242");
            if (message == null) {
                i = 1;
                colors = lanChatColors;
                $composer2 = $composer3;
            } else {
                long jM6544getCardBackground0d7_KjU2 = lanChatColors.m6544getCardBackground0d7_KjU();
                $composer3.startReplaceableGroup(1030403805);
                ComposerKt.sourceInformation($composer3, "CC(remember):GroupsScreen.kt#9igjgp");
                it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.GroupChatScreen$lambda$65$lambda$64$lambda$63(selectedMessage$delegate);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv6);
                } else {
                    value$iv6 = it$iv;
                }
                Function0 function3 = (Function0) value$iv6;
                $composer3.endReplaceableGroup();
                i = 1;
                $composer2 = $composer3;
                colors = lanChatColors;
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function3, ComposableLambdaKt.composableLambda($composer3, 2068093328, true, new GroupsScreenKt$GroupChatScreen$4$2(scope, repository, groupId, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, -1323953390, true, new GroupsScreenKt$GroupChatScreen$4$3(message, scope, repository, groupId, selectedMessage$delegate, lanChatColors)), null, ComposableLambdaKt.composableLambda($composer2, -421032812, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C389@19441L57:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-421032812, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:389)");
                        }
                        TextKt.m2464Text4IGK_g("Delete group message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, -2117056171, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$4$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer4, int $changed2) {
                        ComposerKt.sourceInformation($composer4, "C390@19523L72:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer4.getSkipping()) {
                            $composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2117056171, $changed2, -1, "com.saketh.lanchat.ui.screens.GroupChatScreen.<anonymous>.<anonymous> (GroupsScreen.kt:390)");
                        }
                        TextKt.m2464Text4IGK_g("Choose how to remove this message.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), null, jM6544getCardBackground0d7_KjU2, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                Unit unit3 = Unit.INSTANCE;
                Unit unit4 = Unit.INSTANCE;
            }
            $composer2.endReplaceableGroup();
            if (GroupChatScreen$lambda$45(showManageMembers$delegate)) {
                str3 = groupId;
            } else {
                groupEntityGroupChatScreen$lambda$39 = GroupChatScreen$lambda$38(group$delegate);
                if (groupEntityGroupChatScreen$lambda$39 == null) {
                    i2 = 0;
                } else {
                    i2 = 0;
                }
                if (i2 != 0) {
                    List list2 = (List) SnapshotStateKt.collectAsState(repository.getNearbyPeers(), null, $composer2, 0, i).getValue();
                    List<GroupMemberEntity> listGroupChatScreen$lambda$310 = GroupChatScreen$lambda$39(members$delegate);
                    String strGroupChatScreen$lambda$51 = GroupChatScreen$lambda$50(myDeviceId$delegate);
                    $composer2.startReplaceableGroup(1292592449);
                    ComposerKt.sourceInformation($composer2, r9);
                    $this$cache$iv = $composer2;
                    it$iv2 = $this$cache$iv.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.GroupChatScreen$lambda$67$lambda$66(showManageMembers$delegate);
                            }
                        };
                        $this$cache$iv.updateRememberedValue(value$iv7);
                    } else {
                        value$iv7 = it$iv2;
                    }
                    Function0 function4 = (Function0) value$iv7;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1292594261);
                    ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
                    if (($dirty2 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (($dirty2 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    invalid$iv2 = z7 | z8;
                    $this$cache$iv2 = $composer2;
                    Object it$iv14 = $this$cache$iv2.rememberedValue();
                    if (invalid$iv2) {
                        str3 = groupId;
                        value$iv8 = new GroupsScreenKt$GroupChatScreen$6$1(lanChatRepository, str3, null);
                        $this$cache$iv2.updateRememberedValue(value$iv8);
                    } else {
                        str3 = groupId;
                        value$iv8 = new GroupsScreenKt$GroupChatScreen$6$1(lanChatRepository, str3, null);
                        $this$cache$iv2.updateRememberedValue(value$iv8);
                    }
                    $composer2.endReplaceableGroup();
                    ManageGroupMembersDialog(groupId, list2, listGroupChatScreen$lambda$310, strGroupChatScreen$lambda$51, function4, (Function4) value$iv8, $composer2, (($dirty2 >> 3) & 14) | 24576);
                } else {
                    str3 = groupId;
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupsScreenKt.GroupChatScreen$lambda$69(lanChatRepository, str3, onNavigateBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GroupEntity GroupChatScreen$lambda$38(State<GroupEntity> state) {
        Object thisObj$iv = state.getValue();
        return (GroupEntity) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<GroupMemberEntity> GroupChatScreen$lambda$39(State<? extends List<GroupMemberEntity>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Message> GroupChatScreen$lambda$40(State<? extends List<Message>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String GroupChatScreen$lambda$42(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean GroupChatScreen$lambda$45(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void GroupChatScreen$lambda$46(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final Message GroupChatScreen$lambda$48(MutableState<Message> mutableState) {
        MutableState<Message> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String GroupChatScreen$lambda$50(State<String> state) {
        Object thisObj$iv = state.getValue();
        return (String) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$62$lambda$61$lambda$60(State $messages$delegate, final CoroutineScope $scope, final LanChatRepository $repository, final MutableState $selectedMessage$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<Message> listGroupChatScreen$lambda$40 = GroupChatScreen$lambda$40($messages$delegate);
        final Function1 key$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GroupsScreenKt.GroupChatScreen$lambda$62$lambda$61$lambda$60$lambda$56((Message) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$lambda$62$lambda$61$lambda$60$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Message) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Message message) {
                return null;
            }
        };
        LazyColumn.items(listGroupChatScreen$lambda$40.size(), new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$lambda$62$lambda$61$lambda$60$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listGroupChatScreen$lambda$40.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$lambda$62$lambda$61$lambda$60$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listGroupChatScreen$lambda$40.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$lambda$62$lambda$61$lambda$60$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope $this$items, int it, Composer $composer, int $changed) {
                Object value$iv;
                Object value$iv2;
                ComposerKt.sourceInformation($composer, "C148@6730L22:LazyDsl.kt#428nma");
                int $dirty = $changed;
                if (($changed & 14) == 0) {
                    $dirty |= $composer.changed($this$items) ? 4 : 2;
                }
                if (($changed & 112) == 0) {
                    $dirty |= $composer.changed(it) ? 32 : 16;
                }
                if (($dirty & 731) == 146 && $composer.getSkipping()) {
                    $composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-632812321, $dirty, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:148)");
                }
                int $changed2 = $dirty & 14;
                final Message message = (Message) listGroupChatScreen$lambda$40.get(it);
                $composer.startReplaceableGroup(1380714004);
                ComposerKt.sourceInformation($composer, "C*340@16911L61,341@17012L29,338@16824L239:GroupsScreen.kt#2zhzo1");
                $composer.startReplaceableGroup(1845657085);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance($scope) | $composer.changedInstance($repository) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(message)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final CoroutineScope coroutineScope = $scope;
                    final LanChatRepository lanChatRepository = $repository;
                    value$iv = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$3$1$2$1$1

                        /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$3$1$2$1$1$1, reason: invalid class name */
                        /* JADX INFO: compiled from: GroupsScreen.kt */
                        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
                        @DebugMetadata(c = "com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$3$1$2$1$1$1", f = "GroupsScreen.kt", i = {}, l = {341}, m = "invokeSuspend", n = {}, s = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ Message $message;
                            final /* synthetic */ LanChatRepository $repository;
                            int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LanChatRepository lanChatRepository, Message message, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$repository = lanChatRepository;
                                this.$message = message;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$repository, this.$message, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object $result) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0:
                                        ResultKt.throwOnFailure($result);
                                        this.label = 1;
                                        if (this.$repository.retryGroupMessage(this.$message.getId(), this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        break;
                                    case 1:
                                        ResultKt.throwOnFailure($result);
                                        break;
                                    default:
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                return Unit.INSTANCE;
                            }
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass1(lanChatRepository, message, null), 3, null);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function0 = (Function0) value$iv;
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(1845660285);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv2 = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(message)) || ($changed2 & 48) == 32;
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState = $selectedMessage$delegate;
                    value$iv2 = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$GroupChatScreen$3$3$1$2$2$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState.setValue(message);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                $composer.endReplaceableGroup();
                ComponentsKt.MessageBubble(message, null, function0, null, null, null, (Function0) value$iv2, $composer, ($changed2 >> 3) & 14, 58);
                $composer.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object GroupChatScreen$lambda$62$lambda$61$lambda$60$lambda$56(Message it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$65$lambda$64$lambda$63(MutableState $selectedMessage$delegate) {
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GroupChatScreen$lambda$67$lambda$66(MutableState $showManageMembers$delegate) {
        GroupChatScreen$lambda$46($showManageMembers$delegate, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0434  */
    private static final void ManageGroupMembersDialog(final String groupId, final List<Peer> list, final List<GroupMemberEntity> list2, final String myDeviceId, final Function0<Unit> function0, final Function4<? super List<Peer>, ? super Set<String>, ? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> function4, Composer $composer, final int $changed) {
        Object value$iv$iv$iv;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        boolean z;
        Object value$iv7;
        int $dirty;
        Object value$iv8;
        Composer $composer2 = $composer.startRestartGroup(-1590942577);
        ComposerKt.sourceInformation($composer2, "C(ManageGroupMembersDialog)P(!1,3!2,5)437@21442L7,438@21466L24,439@21512L67,440@21605L99,443@21728L56,444@21810L56,445@21890L73,446@21981L42,447@22042L34,450@22122L28,449@22082L5155:GroupsScreen.kt#2zhzo1");
        int $dirty2 = $changed;
        if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(groupId) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(list) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty2 |= $composer2.changedInstance(list2) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty2 |= $composer2.changed(myDeviceId) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty2 |= $composer2.changedInstance(function0) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty2 |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            $dirty = $dirty2;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1590942577, $dirty2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog (GroupsScreen.kt:436)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LanChatColors colors = (LanChatColors) objConsume;
            $composer2.startReplaceableGroup(773894976);
            ComposerKt.sourceInformation($composer2, "CC(rememberCoroutineScope)489@20472L144:Effects.kt#9igjgp");
            $composer2.startReplaceableGroup(-492369756);
            ComposerKt.sourceInformation($composer2, "CC(remember):Composables.kt#9igjgp");
            Object it$iv$iv$iv = $composer2.rememberedValue();
            if (it$iv$iv$iv == Composer.INSTANCE.getEmpty()) {
                value$iv$iv$iv = new CompositionScopedCoroutineScopeCanceller(EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, $composer2));
                $composer2.updateRememberedValue(value$iv$iv$iv);
            } else {
                value$iv$iv$iv = it$iv$iv$iv;
            }
            $composer2.endReplaceableGroup();
            CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller) value$iv$iv$iv;
            CoroutineScope scope = wrapper$iv.getCoroutineScope();
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853875337);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(list2);
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                List<GroupMemberEntity> $this$mapTo$iv = list2;
                Collection destination$iv = (Set) new LinkedHashSet();
                for (Object item$iv : $this$mapTo$iv) {
                    GroupMemberEntity it = (GroupMemberEntity) item$iv;
                    destination$iv.add(it.getDeviceId());
                }
                value$iv = (Set) destination$iv;
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            Set currentIds = (Set) value$iv;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853878345);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv2 = $composer2.changed(list) | $composer2.changed(currentIds);
            int $i$f$cache = 0;
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                List<Peer> $this$filter$iv = list;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    Peer it2 = (Peer) element$iv$iv;
                    int $i$f$cache2 = $i$f$cache;
                    if (!currentIds.contains(it2.getDeviceId())) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $i$f$cache = $i$f$cache2;
                }
                value$iv2 = (List) destination$iv$iv;
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv2;
            }
            List availablePeers = (List) value$iv2;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853882238);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv3 = ($dirty2 & 14) == 4;
            Object it$iv3 = $composer2.rememberedValue();
            if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv3;
            }
            MutableState selectedIds$delegate = (MutableState) value$iv3;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853884862);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv4 = ($dirty2 & 14) == 4;
            Object it$iv4 = $composer2.rememberedValue();
            if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SetsKt.emptySet(), null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv4;
            }
            MutableState addedAdminIds$delegate = (MutableState) value$iv4;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853887439);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv5 = (($dirty2 & 14) == 4) | $composer2.changed(list2);
            Object it$iv5 = $composer2.rememberedValue();
            if (invalid$iv5 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(MapsKt.emptyMap(), null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv5;
            }
            MutableState roleChanges$delegate = (MutableState) value$iv5;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853890320);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv6;
            }
            MutableState error$delegate = (MutableState) value$iv6;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1853892264);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                z = false;
                value$iv7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv7);
            } else {
                z = false;
                value$iv7 = it$iv7;
            }
            final MutableState saving$delegate = (MutableState) value$iv7;
            $composer2.endReplaceableGroup();
            long jM6544getCardBackground0d7_KjU = colors.m6544getCardBackground0d7_KjU();
            $composer2.startReplaceableGroup(1853894818);
            ComposerKt.sourceInformation($composer2, "CC(remember):GroupsScreen.kt#9igjgp");
            boolean invalid$iv6 = (57344 & $dirty2) == 16384 ? true : z;
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv6) {
                $dirty = $dirty2;
            } else {
                $dirty = $dirty2;
                if (it$iv8 != Composer.INSTANCE.getEmpty()) {
                    value$iv8 = it$iv8;
                }
                $composer2.endReplaceableGroup();
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv8, ComposableLambdaKt.composableLambda($composer2, 58882887, true, new C07532(availablePeers, selectedIds$delegate, scope, function4, addedAdminIds$delegate, roleChanges$delegate, function0, saving$delegate, error$delegate)), null, ComposableLambdaKt.composableLambda($composer2, -2136345979, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C527@27082L99:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-2136345979, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:527)");
                        }
                        boolean z2 = !GroupsScreenKt.ManageGroupMembersDialog$lambda$87(saving$delegate);
                        Function0<Unit> function1 = function0;
                        final LanChatColors lanChatColors = colors;
                        ButtonKt.TextButton(function1, null, z2, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, -236921816, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.3.1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation($composer4, "C527@27135L44:GroupsScreen.kt#2zhzo1");
                                if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                    $composer4.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-236921816, $changed3, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous> (GroupsScreen.kt:527)");
                                }
                                TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), $composer3, 805306368, 506);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), null, ComposableLambdaKt.composableLambda($composer2, -36607549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C451@22170L56:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-36607549, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:451)");
                        }
                        TextKt.m2464Text4IGK_g("Manage group members", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, 1013261666, true, new AnonymousClass5(colors, list2, availablePeers, roleChanges$delegate, myDeviceId, error$delegate, selectedIds$delegate, addedAdminIds$delegate)), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16020);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return GroupsScreenKt.ManageGroupMembersDialog$lambda$90$lambda$89(function0, saving$delegate);
                }
            };
            $composer2.updateRememberedValue(value$iv8);
            $composer2.endReplaceableGroup();
            AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv8, ComposableLambdaKt.composableLambda($composer2, 58882887, true, new C07532(availablePeers, selectedIds$delegate, scope, function4, addedAdminIds$delegate, roleChanges$delegate, function0, saving$delegate, error$delegate)), null, ComposableLambdaKt.composableLambda($composer2, -2136345979, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C527@27082L99:GroupsScreen.kt#2zhzo1");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2136345979, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:527)");
                    }
                    boolean z2 = !GroupsScreenKt.ManageGroupMembersDialog$lambda$87(saving$delegate);
                    Function0<Unit> function1 = function0;
                    final LanChatColors lanChatColors = colors;
                    ButtonKt.TextButton(function1, null, z2, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, -236921816, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.3.1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            ComposerKt.sourceInformation($composer4, "C527@27135L44:GroupsScreen.kt#2zhzo1");
                            if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-236921816, $changed3, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous> (GroupsScreen.kt:527)");
                            }
                            TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), $composer3, 805306368, 506);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), null, ComposableLambdaKt.composableLambda($composer2, -36607549, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C451@22170L56:GroupsScreen.kt#2zhzo1");
                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                        $composer3.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-36607549, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:451)");
                    }
                    TextKt.m2464Text4IGK_g("Manage group members", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }), ComposableLambdaKt.composableLambda($composer2, 1013261666, true, new AnonymousClass5(colors, list2, availablePeers, roleChanges$delegate, myDeviceId, error$delegate, selectedIds$delegate, addedAdminIds$delegate)), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772592, 0, 16020);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GroupsScreenKt.ManageGroupMembersDialog$lambda$91(groupId, list, list2, myDeviceId, function0, function4, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ManageGroupMembersDialog$lambda$75(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageGroupMembersDialog$lambda$76(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set<String> ManageGroupMembersDialog$lambda$78(MutableState<Set<String>> mutableState) {
        MutableState<Set<String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageGroupMembersDialog$lambda$79(MutableState<Set<String>> mutableState, Set<String> set) {
        mutableState.setValue(set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> ManageGroupMembersDialog$lambda$81(MutableState<Map<String, String>> mutableState) {
        MutableState<Map<String, String>> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageGroupMembersDialog$lambda$82(MutableState<Map<String, String>> mutableState, Map<String, String> map) {
        mutableState.setValue(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ManageGroupMembersDialog$lambda$84(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageGroupMembersDialog$lambda$85(MutableState<String> mutableState, String str) {
        mutableState.setValue(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ManageGroupMembersDialog$lambda$87(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ManageGroupMembersDialog$lambda$88(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManageGroupMembersDialog$lambda$90$lambda$89(Function0 $onDismiss, MutableState $saving$delegate) {
        if (!ManageGroupMembersDialog$lambda$87($saving$delegate)) {
            $onDismiss.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5, reason: invalid class name */
    /* JADX INFO: compiled from: GroupsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class AnonymousClass5 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Set<String>> $addedAdminIds$delegate;
        final /* synthetic */ List<Peer> $availablePeers;
        final /* synthetic */ LanChatColors $colors;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ List<GroupMemberEntity> $members;
        final /* synthetic */ String $myDeviceId;
        final /* synthetic */ MutableState<Map<String, String>> $roleChanges$delegate;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        AnonymousClass5(LanChatColors lanChatColors, List<GroupMemberEntity> list, List<Peer> list2, MutableState<Map<String, String>> mutableState, String str, MutableState<String> mutableState2, MutableState<Set<String>> mutableState3, MutableState<Set<String>> mutableState4) {
            this.$colors = lanChatColors;
            this.$members = list;
            this.$availablePeers = list2;
            this.$roleChanges$delegate = mutableState;
            this.$myDeviceId = str;
            this.$error$delegate = mutableState2;
            this.$selectedIds$delegate = mutableState3;
            this.$addedAdminIds$delegate = mutableState4;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Code duplicated, block: B:118:0x091a  */
        /* JADX WARN: Code duplicated, block: B:121:0x0926  */
        /* JADX WARN: Code duplicated, block: B:122:0x092c  */
        /* JADX WARN: Code duplicated, block: B:133:0x0a66  */
        /* JADX WARN: Code duplicated, block: B:139:0x0a8c  */
        /* JADX WARN: Code duplicated, block: B:141:0x0acb  */
        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            final MutableState<Set<String>> mutableState;
            boolean invalid$iv;
            Object value$iv;
            int compositeKeyHash$iv$iv;
            Function0<ComposeUiNode> constructor;
            Function0<ComposeUiNode> function2;
            Composer $this$Layout_u24lambda_u240$iv$iv;
            boolean invalid$iv2;
            Object value$iv2;
            Function0<ComposeUiNode> function3;
            Function0<ComposeUiNode> function4;
            final MutableState<String> mutableState2;
            Object value$iv3;
            ComposerKt.sourceInformation($composer, "C453@22313L21,453@22259L4032:GroupsScreen.kt#2zhzo1");
            if (($changed & 3) == 2 && $composer.getSkipping()) {
                $composer.skipToGroupEnd();
                return;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1013261666, $changed, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:453)");
            }
            Modifier modifier$iv = ScrollKt.verticalScroll$default(SizeKt.m599heightInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(430), 1, null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, null, false, 14, null);
            final LanChatColors lanChatColors = this.$colors;
            Iterable iterable = this.$members;
            List<Peer> list = this.$availablePeers;
            final MutableState<Map<String, String>> mutableState3 = this.$roleChanges$delegate;
            String str = this.$myDeviceId;
            MutableState<String> mutableState4 = this.$error$delegate;
            MutableState<Set<String>> mutableState5 = this.$selectedIds$delegate;
            MutableState<Set<String>> mutableState6 = this.$addedAdminIds$delegate;
            $composer.startReplaceableGroup(-483455358);
            String str2 = "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo";
            ComposerKt.sourceInformation($composer, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer.startReplaceableGroup(-1323940314);
            String str3 = "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh";
            ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer.startReusableNode();
            if ($composer.getInserting()) {
                function0 = constructor2;
                $composer.createNode(function0);
            } else {
                function0 = constructor2;
                $composer.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash);
            }
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function5 = function3ModifierMaterializerOf;
            function5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer.startReplaceableGroup(2058660585);
            int i = ($changed$iv$iv$iv >> 9) & 14;
            Composer $composer$iv = $composer;
            String str4 = "C79@3979L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart($composer$iv, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            Composer $composer2 = $composer$iv;
            ComposerKt.sourceInformationMarkerStart($composer2, -1121704371, "C454@22355L105,480@24159L30,481@24206L108:GroupsScreen.kt#2zhzo1");
            TextKt.m2464Text4IGK_g("Current members", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv, 199686, 0, 131026);
            $composer2.startReplaceableGroup(-2114392100);
            ComposerKt.sourceInformation($composer2, "*457@22609L1514");
            Iterable $this$forEach$iv = iterable;
            int $i$f$forEach = 0;
            for (Object element$iv : $this$forEach$iv) {
                Iterable $this$forEach$iv2 = $this$forEach$iv;
                final GroupMemberEntity member = (GroupMemberEntity) element$iv;
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function6 = function5;
                int $i$f$forEach2 = $i$f$forEach;
                final String displayedRole = (String) GroupsScreenKt.ManageGroupMembersDialog$lambda$81(mutableState3).get(member.getDeviceId());
                if (displayedRole == null) {
                    displayedRole = member.getRole();
                }
                MutableState<Set<String>> mutableState7 = mutableState6;
                Composer $composer$iv2 = $composer$iv;
                MutableState<Set<String>> mutableState8 = mutableState5;
                Modifier modifier$iv2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                List<Peer> list2 = list;
                MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                int $changed$iv$iv2 = (390 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function3 = constructor3;
                    $composer2.createNode(function3);
                } else {
                    function3 = constructor3;
                    $composer2.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                MutableState<String> mutableState9 = mutableState4;
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                Composer $composer$iv3 = $composer2;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                int i4 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u2413_u24lambda_u244_u24lambda_u243 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, -372696780, "C458@22712L689:GroupsScreen.kt#2zhzo1");
                Composer $composer3 = $composer2;
                Modifier modifier$iv3 = PaddingKt.m564paddingVpY3zN4$default(RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u244_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, Dp.m6094constructorimpl(5), 1, null);
                $composer$iv3.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer$iv3, str2);
                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer$iv3, $i$f$Column);
                int $changed$iv$iv3 = (0 << 3) & 112;
                $composer$iv3.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer$iv3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer$iv3, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer$iv3.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                if (!($composer$iv3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer$iv3.startReusableNode();
                if ($composer$iv3.getInserting()) {
                    function4 = constructor4;
                    $composer$iv3.createNode(function4);
                } else {
                    function4 = constructor4;
                    $composer$iv3.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer$iv3);
                String str5 = str2;
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer$iv3)), $composer$iv3, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                $composer$iv3.startReplaceableGroup(2058660585);
                int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                int i6 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer$iv3, 944171454, "C459@22795L118,465@23257L118:GroupsScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g(member.getDisplayName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv3, 3072, 3120, 120818);
                String roleLabel = Intrinsics.areEqual(displayedRole, "PENDING_ADMIN") ? "Invitation pending · Admin" : Intrinsics.areEqual(displayedRole, "PENDING_STUDENT") ? "Invitation pending · Student" : displayedRole;
                TextKt.m2464Text4IGK_g(Intrinsics.areEqual(member.getDeviceId(), str) ? "You · " + roleLabel : roleLabel, (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer$iv3, 3072, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer$iv3.endReplaceableGroup();
                $composer$iv3.endNode();
                $composer$iv3.endReplaceableGroup();
                $composer$iv3.endReplaceableGroup();
                $composer$iv3.startReplaceableGroup(-150547675);
                ComposerKt.sourceInformation($composer$iv3, "468@23553L350,468@23532L543");
                if (Intrinsics.areEqual(member.getDeviceId(), str) || StringsKt.startsWith$default(displayedRole, "PENDING_", false, 2, (Object) null)) {
                    mutableState2 = mutableState9;
                } else {
                    $composer$iv3.startReplaceableGroup(-150543936);
                    ComposerKt.sourceInformation($composer$iv3, "CC(remember):GroupsScreen.kt#9igjgp");
                    boolean invalid$iv3 = $composer$iv3.changed(displayedRole) | $composer$iv3.changed(mutableState3) | $composer$iv3.changed(member);
                    Object it$iv = $composer$iv3.rememberedValue();
                    if (invalid$iv3 || it$iv == Composer.INSTANCE.getEmpty()) {
                        mutableState2 = mutableState9;
                        value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$4$lambda$3$lambda$2$lambda$1(displayedRole, member, mutableState3, mutableState2);
                            }
                        };
                        $composer$iv3.updateRememberedValue(value$iv3);
                    } else {
                        value$iv3 = it$iv;
                        mutableState2 = mutableState9;
                    }
                    $composer$iv3.endReplaceableGroup();
                    ButtonKt.TextButton((Function0) value$iv3, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer$iv3, 1254508139, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$1$1$1$3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                            invoke(rowScope, composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(RowScope TextButton, Composer $composer4, int $changed2) {
                            Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                            ComposerKt.sourceInformation($composer4, "C474@23939L106:GroupsScreen.kt#2zhzo1");
                            if (($changed2 & 17) == 16 && $composer4.getSkipping()) {
                                $composer4.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1254508139, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:474)");
                            }
                            TextKt.m2464Text4IGK_g(Intrinsics.areEqual(displayedRole, "ADMIN") ? "Make student" : "Make admin", (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 0, 131058);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), $composer$iv3, 805306368, 510);
                }
                $composer$iv3.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                ComposerKt.sourceInformationMarkerEnd($composer$iv3);
                $composer3.endReplaceableGroup();
                $composer3.endNode();
                $composer3.endReplaceableGroup();
                $composer3.endReplaceableGroup();
                mutableState4 = mutableState2;
                $this$forEach$iv = $this$forEach$iv2;
                $i$f$forEach = $i$f$forEach2;
                function5 = function6;
                $composer$iv = $composer$iv2;
                mutableState6 = mutableState7;
                mutableState5 = mutableState8;
                list = list2;
                $composer2 = $composer3;
                str2 = str5;
            }
            MutableState<Set<String>> mutableState10 = mutableState6;
            Composer $composer4 = $composer2;
            String str6 = str2;
            Composer $composer$iv4 = $composer$iv;
            List<Peer> list3 = list;
            MutableState<String> mutableState11 = mutableState4;
            final MutableState<Set<String>> mutableState12 = mutableState5;
            $composer4.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer4, 6);
            TextKt.m2464Text4IGK_g("Add nearby members", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199686, 0, 131026);
            if (list3.isEmpty()) {
                $composer4.startReplaceableGroup(-1119829523);
                ComposerKt.sourceInformation($composer4, "483@24383L169");
                TextKt.m2464Text4IGK_g("No new nearby peers found. Ask them to open LANCHAT on the same Wi-Fi.", PaddingKt.m564paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(10), 1, null), lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3126, 0, 131056);
                $composer4.endReplaceableGroup();
            } else {
                $composer4.startReplaceableGroup(-1119572626);
                ComposerKt.sourceInformation($composer4, "*487@24723L1429");
                List<Peer> $this$forEach$iv3 = list3;
                int $i$f$forEach3 = 0;
                Iterator it = $this$forEach$iv3.iterator();
                while (it.hasNext()) {
                    Object element$iv2 = it.next();
                    final Peer peer = (Peer) element$iv2;
                    boolean selected = GroupsScreenKt.ManageGroupMembersDialog$lambda$75(mutableState12).contains(peer.getDeviceId());
                    Iterable $this$forEach$iv4 = $this$forEach$iv3;
                    Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                    $composer4.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer4, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer4, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                    int $changed$iv$iv4 = (390 << 3) & 112;
                    $composer4.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer4, str3);
                    int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                    int $i$f$forEach4 = $i$f$forEach3;
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function1 = constructor5;
                        $composer4.createNode(function1);
                    } else {
                        function1 = constructor5;
                        $composer4.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer4);
                    Iterator it2 = it;
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        Object objRememberedValue = $this$Layout_u24lambda_u240$iv$iv5.rememberedValue();
                        Object element$iv3 = Integer.valueOf(compositeKeyHash$iv$iv5);
                        if (!Intrinsics.areEqual(objRememberedValue, element$iv3)) {
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                        $composer4.startReplaceableGroup(2058660585);
                        int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        int i8 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u2413_u24lambda_u2411_u24lambda_u2410 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer4, -370598607, "C490@24942L266,488@24830L408,495@25267L305:GroupsScreen.kt#2zhzo1");
                        $composer4.startReplaceableGroup(-150499572);
                        ComposerKt.sourceInformation($composer4, "CC(remember):GroupsScreen.kt#9igjgp");
                        mutableState12 = mutableState12;
                        mutableState = mutableState10;
                        invalid$iv = $composer4.changed(mutableState12) | $composer4.changed(peer) | $composer4.changed(mutableState);
                        Object it$iv2 = $composer4.rememberedValue();
                        if (!invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$11$lambda$10$lambda$6$lambda$5(peer, mutableState12, mutableState, ((Boolean) obj).booleanValue());
                                }
                            };
                            $composer4.updateRememberedValue(value$iv);
                        } else {
                            value$iv = it$iv2;
                        }
                        $composer4.endReplaceableGroup();
                        CheckboxKt.Checkbox(selected, (Function1) value$iv, null, false, null, null, $composer4, 0, 60);
                        Modifier modifier$iv5 = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2411_u24lambda_u2410, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer4.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation($composer4, str6);
                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv5 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        $composer4.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer4, str3);
                        compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer4.getCurrentCompositionLocalMap();
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                        String str7 = str3;
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                        if (!($composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer4.startReusableNode();
                        if ($composer4.getInserting()) {
                            function2 = constructor;
                            $composer4.createNode(function2);
                        } else {
                            function2 = constructor;
                            $composer4.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer4);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
                        }
                        function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                        $composer4.startReplaceableGroup(2058660585);
                        int i9 = ($changed$iv$iv$iv5 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer4, 276693656, str4);
                        ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        String str8 = str4;
                        ComposerKt.sourceInformationMarkerStart($composer4, 946673805, "C496@25329L116,497@25478L64:GroupsScreen.kt#2zhzo1");
                        TextKt.m2464Text4IGK_g(peer.getDisplayName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3120, 120818);
                        TextKt.m2464Text4IGK_g(peer.getIpAddress(), (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endReplaceableGroup();
                        $composer4.endNode();
                        $composer4.endReplaceableGroup();
                        $composer4.endReplaceableGroup();
                        $composer4.startReplaceableGroup(-150478225);
                        ComposerKt.sourceInformation($composer4, "500@25670L188,500@25649L447");
                        if (selected) {
                            $composer4.startReplaceableGroup(-150476354);
                            ComposerKt.sourceInformation($composer4, "CC(remember):GroupsScreen.kt#9igjgp");
                            invalid$iv2 = $composer4.changed(mutableState) | $composer4.changed(peer);
                            Object it$iv3 = $composer4.rememberedValue();
                            if (!invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                                value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda2
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$11$lambda$10$lambda$9$lambda$8(peer, mutableState);
                                    }
                                };
                                $composer4.updateRememberedValue(value$iv2);
                            } else {
                                value$iv2 = it$iv3;
                            }
                            $composer4.endReplaceableGroup();
                            ButtonKt.TextButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer4, 952079619, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$1$2$1$4
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                    invoke(rowScope, composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(RowScope TextButton, Composer $composer5, int $changed2) {
                                    Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                    ComposerKt.sourceInformation($composer5, "C503@25898L164:GroupsScreen.kt#2zhzo1");
                                    if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(952079619, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:503)");
                                        }
                                        TextKt.m2464Text4IGK_g(GroupsScreenKt.ManageGroupMembersDialog$lambda$78(mutableState).contains(peer.getDeviceId()) ? "Admin" : "Student", (Modifier) null, GroupsScreenKt.ManageGroupMembersDialog$lambda$78(mutableState).contains(peer.getDeviceId()) ? ColorKt.getAccentCyan() : lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 0, 131058);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer5.skipToGroupEnd();
                                }
                            }), $composer4, 805306368, 510);
                        }
                        $composer4.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        ComposerKt.sourceInformationMarkerEnd($composer4);
                        $composer4.endReplaceableGroup();
                        $composer4.endNode();
                        $composer4.endReplaceableGroup();
                        $composer4.endReplaceableGroup();
                        mutableState10 = mutableState;
                        $this$forEach$iv3 = $this$forEach$iv4;
                        $i$f$forEach3 = $i$f$forEach4;
                        it = it2;
                        str3 = str7;
                        str4 = str8;
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash4);
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                    $composer4.startReplaceableGroup(2058660585);
                    int i11 = ($changed$iv$iv$iv4 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    int i12 = ((390 >> 6) & 112) | 6;
                    RowScope $this$invoke_u24lambda_u2413_u24lambda_u2411_u24lambda_u2411 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer4, -370598607, "C490@24942L266,488@24830L408,495@25267L305:GroupsScreen.kt#2zhzo1");
                    $composer4.startReplaceableGroup(-150499572);
                    ComposerKt.sourceInformation($composer4, "CC(remember):GroupsScreen.kt#9igjgp");
                    mutableState12 = mutableState12;
                    mutableState = mutableState10;
                    invalid$iv = $composer4.changed(mutableState12) | $composer4.changed(peer) | $composer4.changed(mutableState);
                    Object it$iv4 = $composer4.rememberedValue();
                    if (invalid$iv) {
                    }
                    value$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$11$lambda$10$lambda$6$lambda$5(peer, mutableState12, mutableState, ((Boolean) obj).booleanValue());
                        }
                    };
                    $composer4.updateRememberedValue(value$iv);
                    $composer4.endReplaceableGroup();
                    CheckboxKt.Checkbox(selected, (Function1) value$iv, null, false, null, null, $composer4, 0, 60);
                    Modifier modifier$iv6 = RowScope.weight$default($this$invoke_u24lambda_u2413_u24lambda_u2411_u24lambda_u2411, Modifier.INSTANCE, 1.0f, false, 2, null);
                    $composer4.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer4, str6);
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    $composer4.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer4, str3);
                    compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer4.getCurrentCompositionLocalMap();
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                    String str9 = str3;
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
                    if (!($composer4.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer4.startReusableNode();
                    if ($composer4.getInserting()) {
                        function2 = constructor;
                        $composer4.createNode(function2);
                    } else {
                        function2 = constructor;
                        $composer4.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer4);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                    $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash6);
                    function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                    $composer4.startReplaceableGroup(2058660585);
                    int i13 = ($changed$iv$iv$iv6 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer4, 276693656, str4);
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    int i14 = ((0 >> 6) & 112) | 6;
                    String str10 = str4;
                    ComposerKt.sourceInformationMarkerStart($composer4, 946673805, "C496@25329L116,497@25478L64:GroupsScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g(peer.getDisplayName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 3120, 120818);
                    TextKt.m2464Text4IGK_g(peer.getIpAddress(), (Modifier) null, lanChatColors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endReplaceableGroup();
                    $composer4.endNode();
                    $composer4.endReplaceableGroup();
                    $composer4.endReplaceableGroup();
                    $composer4.startReplaceableGroup(-150478225);
                    ComposerKt.sourceInformation($composer4, "500@25670L188,500@25649L447");
                    if (selected) {
                        $composer4.startReplaceableGroup(-150476354);
                        ComposerKt.sourceInformation($composer4, "CC(remember):GroupsScreen.kt#9igjgp");
                        invalid$iv2 = $composer4.changed(mutableState) | $composer4.changed(peer);
                        Object it$iv5 = $composer4.rememberedValue();
                        if (invalid$iv2) {
                            value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$11$lambda$10$lambda$9$lambda$8(peer, mutableState);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv2);
                        } else {
                            value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return GroupsScreenKt.AnonymousClass5.invoke$lambda$13$lambda$11$lambda$10$lambda$9$lambda$8(peer, mutableState);
                                }
                            };
                            $composer4.updateRememberedValue(value$iv2);
                        }
                        $composer4.endReplaceableGroup();
                        ButtonKt.TextButton((Function0) value$iv2, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer4, 952079619, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$5$1$2$1$4
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                invoke(rowScope, composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer $composer5, int $changed2) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation($composer5, "C503@25898L164:GroupsScreen.kt#2zhzo1");
                                if (($changed2 & 17) != 16 || !$composer5.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(952079619, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (GroupsScreen.kt:503)");
                                    }
                                    TextKt.m2464Text4IGK_g(GroupsScreenKt.ManageGroupMembersDialog$lambda$78(mutableState).contains(peer.getDeviceId()) ? "Admin" : "Student", (Modifier) null, GroupsScreenKt.ManageGroupMembersDialog$lambda$78(mutableState).contains(peer.getDeviceId()) ? ColorKt.getAccentCyan() : lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 3072, 0, 131058);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer5.skipToGroupEnd();
                            }
                        }), $composer4, 805306368, 510);
                    }
                    $composer4.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    ComposerKt.sourceInformationMarkerEnd($composer4);
                    $composer4.endReplaceableGroup();
                    $composer4.endNode();
                    $composer4.endReplaceableGroup();
                    $composer4.endReplaceableGroup();
                    mutableState10 = mutableState;
                    $this$forEach$iv3 = $this$forEach$iv4;
                    $i$f$forEach3 = $i$f$forEach4;
                    it = it2;
                    str3 = str9;
                    str4 = str10;
                }
                $composer4.endReplaceableGroup();
            }
            String it3 = GroupsScreenKt.ManageGroupMembersDialog$lambda$84(mutableState11);
            $composer4.startReplaceableGroup(-2114274303);
            ComposerKt.sourceInformation($composer4, "*509@26222L53");
            if (it3 != null) {
                TextKt.m2464Text4IGK_g(it3, (Modifier) null, androidx.compose.ui.graphics.ColorKt.Color(4294927484L), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3456, 0, 131058);
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            }
            $composer4.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer$iv4);
            $composer.endReplaceableGroup();
            $composer.endNode();
            $composer.endReplaceableGroup();
            $composer.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$4$lambda$3$lambda$2$lambda$1(String $displayedRole, GroupMemberEntity $member, MutableState $roleChanges$delegate, MutableState $error$delegate) {
            String next = Intrinsics.areEqual($displayedRole, "ADMIN") ? "STUDENT" : "ADMIN";
            GroupsScreenKt.ManageGroupMembersDialog$lambda$82($roleChanges$delegate, Intrinsics.areEqual(next, $member.getRole()) ? MapsKt.minus((Map<? extends String, ? extends V>) GroupsScreenKt.ManageGroupMembersDialog$lambda$81($roleChanges$delegate), $member.getDeviceId()) : MapsKt.plus(GroupsScreenKt.ManageGroupMembersDialog$lambda$81($roleChanges$delegate), TuplesKt.to($member.getDeviceId(), next)));
            GroupsScreenKt.ManageGroupMembersDialog$lambda$85($error$delegate, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$11$lambda$10$lambda$6$lambda$5(Peer $peer, MutableState $selectedIds$delegate, MutableState $addedAdminIds$delegate, boolean checked) {
            Set setManageGroupMembersDialog$lambda$75 = GroupsScreenKt.ManageGroupMembersDialog$lambda$75($selectedIds$delegate);
            String deviceId = $peer.getDeviceId();
            GroupsScreenKt.ManageGroupMembersDialog$lambda$76($selectedIds$delegate, checked ? SetsKt.plus((Set<? extends String>) setManageGroupMembersDialog$lambda$75, deviceId) : SetsKt.minus((Set<? extends String>) setManageGroupMembersDialog$lambda$75, deviceId));
            if (!checked) {
                GroupsScreenKt.ManageGroupMembersDialog$lambda$79($addedAdminIds$delegate, SetsKt.minus((Set<? extends String>) GroupsScreenKt.ManageGroupMembersDialog$lambda$78($addedAdminIds$delegate), $peer.getDeviceId()));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$13$lambda$11$lambda$10$lambda$9$lambda$8(Peer $peer, MutableState $addedAdminIds$delegate) {
            GroupsScreenKt.ManageGroupMembersDialog$lambda$79($addedAdminIds$delegate, GroupsScreenKt.ManageGroupMembersDialog$lambda$78($addedAdminIds$delegate).contains($peer.getDeviceId()) ? SetsKt.minus((Set<? extends String>) GroupsScreenKt.ManageGroupMembersDialog$lambda$78($addedAdminIds$delegate), $peer.getDeviceId()) : SetsKt.plus((Set<? extends String>) GroupsScreenKt.ManageGroupMembersDialog$lambda$78($addedAdminIds$delegate), $peer.getDeviceId()));
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GroupsScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07532 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ MutableState<Set<String>> $addedAdminIds$delegate;
        final /* synthetic */ List<Peer> $availablePeers;
        final /* synthetic */ MutableState<String> $error$delegate;
        final /* synthetic */ Function4<List<Peer>, Set<String>, Map<String, String>, Continuation<? super Unit>, Object> $onApply;
        final /* synthetic */ Function0<Unit> $onDismiss;
        final /* synthetic */ MutableState<Map<String, String>> $roleChanges$delegate;
        final /* synthetic */ MutableState<Boolean> $saving$delegate;
        final /* synthetic */ CoroutineScope $scope;
        final /* synthetic */ MutableState<Set<String>> $selectedIds$delegate;

        /* JADX WARN: Multi-variable type inference failed */
        C07532(List<Peer> list, MutableState<Set<String>> mutableState, CoroutineScope coroutineScope, Function4<? super List<Peer>, ? super Set<String>, ? super Map<String, String>, ? super Continuation<? super Unit>, ? extends Object> function4, MutableState<Set<String>> mutableState2, MutableState<Map<String, String>> mutableState3, Function0<Unit> function0, MutableState<Boolean> mutableState4, MutableState<String> mutableState5) {
            this.$availablePeers = list;
            this.$selectedIds$delegate = mutableState;
            this.$scope = coroutineScope;
            this.$onApply = function4;
            this.$addedAdminIds$delegate = mutableState2;
            this.$roleChanges$delegate = mutableState3;
            this.$onDismiss = function0;
            this.$saving$delegate = mutableState4;
            this.$error$delegate = mutableState5;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Object value$iv;
            ComposerKt.sourceInformation($composer, "C515@26472L486,513@26341L703:GroupsScreen.kt#2zhzo1");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(58882887, $changed, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous> (GroupsScreen.kt:513)");
                }
                boolean z = !GroupsScreenKt.ManageGroupMembersDialog$lambda$87(this.$saving$delegate) && ((GroupsScreenKt.ManageGroupMembersDialog$lambda$75(this.$selectedIds$delegate).isEmpty() ^ true) || (GroupsScreenKt.ManageGroupMembersDialog$lambda$81(this.$roleChanges$delegate).isEmpty() ^ true));
                $composer.startReplaceableGroup(-1337795797);
                ComposerKt.sourceInformation($composer, "CC(remember):GroupsScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance(this.$availablePeers) | $composer.changed(this.$selectedIds$delegate) | $composer.changedInstance(this.$scope) | $composer.changedInstance(this.$onApply) | $composer.changed(this.$addedAdminIds$delegate) | $composer.changed(this.$roleChanges$delegate) | $composer.changed(this.$onDismiss);
                final List<Peer> list = this.$availablePeers;
                final CoroutineScope coroutineScope = this.$scope;
                final MutableState<Set<String>> mutableState = this.$selectedIds$delegate;
                final MutableState<Boolean> mutableState2 = this.$saving$delegate;
                final Function4<List<Peer>, Set<String>, Map<String, String>, Continuation<? super Unit>, Object> function4 = this.$onApply;
                final MutableState<Set<String>> mutableState3 = this.$addedAdminIds$delegate;
                final MutableState<Map<String, String>> mutableState4 = this.$roleChanges$delegate;
                final Function0<Unit> function0 = this.$onDismiss;
                final MutableState<String> mutableState5 = this.$error$delegate;
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt$ManageGroupMembersDialog$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return GroupsScreenKt.C07532.invoke$lambda$2$lambda$1(list, coroutineScope, mutableState, mutableState2, function4, mutableState3, mutableState4, function0, mutableState5);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function1 = (Function0) value$iv;
                $composer.endReplaceableGroup();
                final MutableState<Boolean> mutableState6 = this.$saving$delegate;
                ButtonKt.TextButton(function1, null, z, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer, 1958307050, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.GroupsScreenKt.ManageGroupMembersDialog.2.2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                        invoke(rowScope, composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(RowScope TextButton, Composer $composer2, int $changed2) {
                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                        ComposerKt.sourceInformation($composer2, "C525@26975L67:GroupsScreen.kt#2zhzo1");
                        if (($changed2 & 17) == 16 && $composer2.getSkipping()) {
                            $composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1958307050, $changed2, -1, "com.saketh.lanchat.ui.screens.ManageGroupMembersDialog.<anonymous>.<anonymous> (GroupsScreen.kt:525)");
                        }
                        TextKt.m2464Text4IGK_g(GroupsScreenKt.ManageGroupMembersDialog$lambda$87(mutableState6) ? "Saving…" : "Save changes", (Modifier) null, ColorKt.getAccentCyan(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), $composer, 805306368, 506);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                    return;
                }
                return;
            }
            $composer.skipToGroupEnd();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(List $availablePeers, CoroutineScope $scope, MutableState $selectedIds$delegate, MutableState $saving$delegate, Function4 $onApply, MutableState $addedAdminIds$delegate, MutableState $roleChanges$delegate, Function0 $onDismiss, MutableState $error$delegate) {
            List $this$filter$iv = $availablePeers;
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv : $this$filter$iv) {
                Peer it = (Peer) element$iv$iv;
                if (GroupsScreenKt.ManageGroupMembersDialog$lambda$75($selectedIds$delegate).contains(it.getDeviceId())) {
                    destination$iv$iv.add(element$iv$iv);
                }
            }
            List selectedPeers = (List) destination$iv$iv;
            BuildersKt__Builders_commonKt.launch$default($scope, null, null, new GroupsScreenKt$ManageGroupMembersDialog$2$1$1$1($saving$delegate, $onApply, selectedPeers, $addedAdminIds$delegate, $roleChanges$delegate, $onDismiss, $error$delegate, null), 3, null);
            return Unit.INSTANCE;
        }
    }
}
