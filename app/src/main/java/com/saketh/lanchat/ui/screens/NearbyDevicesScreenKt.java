package com.saketh.lanchat.ui.screens;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.ArrowBackKt;
import androidx.compose.material.icons.filled.InfoKt;
import androidx.compose.material.icons.filled.LanKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.SecurityKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.vector.ImageVector;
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
import com.saketh.lanchat.domain.model.NetworkDiagnostics;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.ui.components.ComponentsKt;
import com.saketh.lanchat.ui.theme.ColorKt;
import com.saketh.lanchat.ui.theme.LanChatColors;
import com.saketh.lanchat.ui.theme.ThemeKt;
import com.saketh.lanchat.ui.viewmodels.NearbyDevicesViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.debug.internal.DebugCoroutineInfoImplKt;

/* JADX INFO: compiled from: NearbyDevicesScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a7\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a+\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0014¨\u0006\u0015²\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\b0\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\fX\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001f\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020!X\u008a\u0084\u0002"}, d2 = {"NearbyDevicesScreen", "", "viewModel", "Lcom/saketh/lanchat/ui/viewmodels/NearbyDevicesViewModel;", "onNavigateBack", "Lkotlin/Function0;", "onPeerSelected", "Lkotlin/Function1;", "Lcom/saketh/lanchat/domain/model/Peer;", "(Lcom/saketh/lanchat/ui/viewmodels/NearbyDevicesViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "RadarHeader", "isDiscovering", "", "peerCount", "", "onShowTroubleshoot", "(ZILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "PeerListItem", "peer", "onConnect", "(Lcom/saketh/lanchat/domain/model/Peer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "peers", "", "diagnostics", "Lcom/saketh/lanchat/domain/model/NetworkDiagnostics;", "showManualIpDialog", "showDiagnosticsDialog", "manualIp", "", "manualPort", "manualConnectStatus", "pulseSize", "", "pulseAlpha"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class NearbyDevicesScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$40(NearbyDevicesViewModel nearbyDevicesViewModel, Function0 function0, Function1 function1, int i, Composer composer, int i2) {
        NearbyDevicesScreen(nearbyDevicesViewModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PeerListItem$lambda$44(Peer peer, Function0 function0, int i, Composer composer, int i2) {
        PeerListItem(peer, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadarHeader$lambda$43(boolean z, int i, Function0 function0, int i2, Composer composer, int i3) {
        RadarHeader(z, i, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0616  */
    /* JADX WARN: Code duplicated, block: B:103:0x061a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0649  */
    /* JADX WARN: Code duplicated, block: B:109:0x065c  */
    /* JADX WARN: Code duplicated, block: B:110:0x065f  */
    /* JADX WARN: Code duplicated, block: B:114:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:117:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:121:0x080b  */
    /* JADX WARN: Code duplicated, block: B:125:0x0821 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:130:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:133:0x099d  */
    /* JADX WARN: Code duplicated, block: B:136:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:137:0x09af  */
    /* JADX WARN: Code duplicated, block: B:140:0x09e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x09f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x0a8b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0a99  */
    /* JADX WARN: Code duplicated, block: B:152:0x0aee  */
    /* JADX WARN: Code duplicated, block: B:156:0x0afb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:161:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0bc9  */
    /* JADX WARN: Code duplicated, block: B:166:0x0c4e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0c5a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0c60  */
    /* JADX WARN: Code duplicated, block: B:173:0x0c93  */
    /* JADX WARN: Code duplicated, block: B:177:0x0ca9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:180:0x0d73  */
    /* JADX WARN: Code duplicated, block: B:182:0x0db8  */
    /* JADX WARN: Code duplicated, block: B:183:0x0dba  */
    /* JADX WARN: Code duplicated, block: B:186:0x0dc5  */
    /* JADX WARN: Code duplicated, block: B:190:0x0dd6  */
    /* JADX WARN: Code duplicated, block: B:194:0x0e45  */
    /* JADX WARN: Code duplicated, block: B:196:0x0e63  */
    /* JADX WARN: Code duplicated, block: B:197:0x0e71  */
    /* JADX WARN: Code duplicated, block: B:199:0x0f00  */
    /* JADX WARN: Code duplicated, block: B:202:0x0f26  */
    /* JADX WARN: Code duplicated, block: B:204:0x0f43  */
    /* JADX WARN: Code duplicated, block: B:205:0x0f55  */
    /* JADX WARN: Code duplicated, block: B:207:0x0fb8  */
    /* JADX WARN: Code duplicated, block: B:210:0x0fde  */
    /* JADX WARN: Code duplicated, block: B:84:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x0527  */
    /* JADX WARN: Code duplicated, block: B:94:0x053a  */
    /* JADX WARN: Code duplicated, block: B:95:0x053d  */
    /* JADX WARN: Code duplicated, block: B:99:0x060a  */
    public static final void NearbyDevicesScreen(final NearbyDevicesViewModel viewModel, final Function0<Unit> onNavigateBack, Function1<? super Peer, Unit> onPeerSelected, Composer $composer, int $changed) {
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        ColumnScope $this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        CompositionLocalMap localMap$iv$iv2;
        Function0<ComposeUiNode> constructor;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        CompositionLocalMap localMap$iv$iv3;
        MeasurePolicy measurePolicy$iv3;
        MeasurePolicy measurePolicy$iv4;
        int compositeKeyHash$iv$iv2;
        CompositionLocalMap localMap$iv$iv4;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        MeasurePolicy measurePolicy$iv5;
        CompositionLocalMap localMap$iv$iv5;
        int compositeKeyHash$iv$iv3;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> function2;
        Composer $this$Layout_u24lambda_u240$iv$iv3;
        String str;
        int compositeKeyHash$iv$iv4;
        Function0<ComposeUiNode> constructor4;
        Function0<ComposeUiNode> function3;
        Composer $this$Layout_u24lambda_u240$iv$iv4;
        Object value$iv6;
        boolean invalid$iv;
        Object value$iv7;
        Object it$iv;
        Object value$iv8;
        int $dirty;
        boolean z;
        boolean invalid$iv2;
        final Function1<? super Peer, Unit> function4;
        Object value$iv9;
        final int $dirty2;
        final LanChatColors colors;
        MutableState showManualIpDialog$delegate;
        Object it$iv2;
        final MutableState showManualIpDialog$delegate2;
        Object value$iv10;
        Object it$iv3;
        final MutableState manualConnectStatus$delegate;
        Object value$iv11;
        int compositeKeyHash$iv$iv5;
        Function0<ComposeUiNode> constructor5;
        Function0<ComposeUiNode> function5;
        Composer $this$Layout_u24lambda_u240$iv$iv5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Intrinsics.checkNotNullParameter(onPeerSelected, "onPeerSelected");
        Composer $composer2 = $composer.startRestartGroup(-244315504);
        ComposerKt.sourceInformation($composer2, "C(NearbyDevicesScreen)P(2)76@3501L7,77@3552L16,78@3618L16,79@3687L16,81@3735L34,82@3803L34,83@3858L31,84@3912L35,85@3979L42,87@4027L11598:NearbyDevicesScreen.kt#2zhzo1");
        int $dirty3 = $changed;
        if (($changed & 6) == 0) {
            $dirty3 |= $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty3 |= $composer2.changedInstance(onNavigateBack) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty3 |= $composer2.changedInstance(onPeerSelected) ? 256 : 128;
        }
        int $dirty4 = $dirty3;
        if (($dirty4 & 147) != 146 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-244315504, $dirty4, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen (NearbyDevicesScreen.kt:75)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LanChatColors colors2 = (LanChatColors) objConsume;
            final State peers$delegate = SnapshotStateKt.collectAsState(viewModel.getDiscoveredPeers(), null, $composer2, 0, 1);
            State isDiscovering$delegate = SnapshotStateKt.collectAsState(viewModel.isDiscovering(), null, $composer2, 0, 1);
            final State diagnostics$delegate = SnapshotStateKt.collectAsState(viewModel.getNetworkDiagnostics(), null, $composer2, 0, 1);
            $composer2.startReplaceableGroup(948489549);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv4;
            }
            final MutableState showManualIpDialog$delegate3 = (MutableState) value$iv;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(948491725);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv5;
            }
            final MutableState showDiagnosticsDialog$delegate = (MutableState) value$iv2;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(948493482);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv6;
            }
            MutableState manualIp$delegate = (MutableState) value$iv3;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(948495214);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            Object it$iv7 = $composer2.rememberedValue();
            if (it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("8888", null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv7;
            }
            MutableState manualPort$delegate = (MutableState) value$iv4;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(948497365);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            Object it$iv8 = $composer2.rememberedValue();
            if (it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv8;
            }
            MutableState manualConnectStatus$delegate2 = (MutableState) value$iv5;
            $composer2.endReplaceableGroup();
            Modifier modifier$iv = WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), colors2.getBackgroundBrush(), null, 0.0f, 6, null));
            $composer2.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv6 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor6;
                $composer2.createNode(function0);
            } else {
                function0 = constructor6;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i2 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1805456174, "C93@4184L5137:NearbyDevicesScreen.kt#2zhzo1");
            Modifier modifier$iv2 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), 0.0f, 2, null);
            $composer2.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv2 = (6 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv7 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor7;
                $composer2.createNode(function1);
            } else {
                function1 = constructor7;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv7 = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv7, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv7, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv7.getInserting()) {
                localMap$iv$iv = localMap$iv$iv7;
                measurePolicy$iv = measurePolicy$iv7;
            } else {
                localMap$iv$iv = localMap$iv$iv7;
                measurePolicy$iv = measurePolicy$iv7;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv7.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv7))) {
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i4 = ((6 >> 6) & 112) | 6;
                $this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, -261578305, "C98@4324L41,101@4401L1734,143@6149L41,149@6382L32,146@6245L183,152@6442L41,214@9270L41:NearbyDevicesScreen.kt#2zhzo1");
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                measurePolicy$iv2 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
                int $changed$iv$iv3 = (438 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default);
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    localMap$iv$iv3 = localMap$iv$iv2;
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    int i6 = ((438 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1148803523, "C106@4619L916,128@5553L568:NearbyDevicesScreen.kt#2zhzo1");
                    Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                    $composer2.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Modifier modifier$iv3 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                    measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                    int $changed$iv$iv4 = (384 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        $composer2.createNode(constructor2);
                    } else {
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        localMap$iv$iv5 = localMap$iv$iv4;
                    } else {
                        measurePolicy$iv5 = measurePolicy$iv4;
                        localMap$iv$iv5 = localMap$iv$iv4;
                        if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                        }
                        function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        int i8 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                        ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                        $composer2.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                        constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function2 = constructor3;
                            $composer2.createNode(function2);
                        } else {
                            function2 = constructor3;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash5);
                        }
                        function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i9 = ($changed$iv$iv$iv5 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i10 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                        TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                        if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                            str = "mDNS Discovery Active";
                        } else {
                            str = "Discovery Idle";
                        }
                        TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(693286680);
                        ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                        Modifier modifier$iv5 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv9 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                        int $changed$iv$iv6 = (0 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv9 = $composer2.getCurrentCompositionLocalMap();
                        constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                        int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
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
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash6);
                        }
                        function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i11 = ($changed$iv$iv$iv6 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        int i12 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                        ImageVector lan = LanKt.getLan(Icons.INSTANCE.getDefault());
                        $composer2.startReplaceableGroup(580239204);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        value$iv6 = $composer2.rememberedValue();
                        if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                            value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv6);
                        }
                        $composer2.endReplaceableGroup();
                        ComponentsKt.m6464GlassIconButtonyrwZFoE(lan, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                        ImageVector refresh = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                        $composer2.startReplaceableGroup(580248903);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        invalid$iv = $composer2.changedInstance(viewModel);
                        Object it$iv9 = $composer2.rememberedValue();
                        if (!invalid$iv || it$iv9 == Composer.INSTANCE.getEmpty()) {
                            value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv7);
                        } else {
                            value$iv7 = it$iv9;
                        }
                        $composer2.endReplaceableGroup();
                        ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                        boolean zNearbyDevicesScreen$lambda$1 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                        int size = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                        $composer2.startReplaceableGroup(2069832873);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv8);
                        } else {
                            value$iv8 = it$iv;
                        }
                        $composer2.endReplaceableGroup();
                        RadarHeader(zNearbyDevicesScreen$lambda$1, size, (Function0) value$iv8, $composer2, 384);
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                        if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                            $composer2.startReplaceableGroup(-259450466);
                            ComposerKt.sourceInformation($composer2, "156@6573L2203");
                            Modifier modifier$iv6 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                            Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                            $composer2.startReplaceableGroup(733328855);
                            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicy$iv10 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                            int $changed$iv$iv7 = (48 << 3) & 112;
                            $composer2.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                            CompositionLocalMap localMap$iv$iv10 = $composer2.getCurrentCompositionLocalMap();
                            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                            int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 9) & 7168) | 6;
                            if (!($composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer2.startReusableNode();
                            if ($composer2.getInserting()) {
                                function5 = constructor5;
                                $composer2.createNode(function5);
                            } else {
                                function5 = constructor5;
                                $composer2.useNode();
                            }
                            $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash7);
                            }
                            function3ModifierMaterializerOf7.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv7 >> 3) & 112));
                            $composer2.startReplaceableGroup(2058660585);
                            int i13 = ($changed$iv$iv$iv7 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            int i14 = ((48 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                            ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            ComposerKt.sourceInformationMarkerEnd($composer2);
                            $composer2.endReplaceableGroup();
                            $composer2.endNode();
                            $composer2.endReplaceableGroup();
                            $composer2.endReplaceableGroup();
                            $composer2.endReplaceableGroup();
                            function4 = onPeerSelected;
                            $dirty4 = $dirty4;
                            $dirty = 6;
                        } else {
                            $dirty = 6;
                            $composer2.startReplaceableGroup(-257282419);
                            ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                            Modifier modifierWeight$default = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                            Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_4 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                            $composer2.startReplaceableGroup(2069915774);
                            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                            boolean zChanged = $composer2.changed(peers$delegate);
                            if (($dirty4 & 896) == 256) {
                                z = true;
                            } else {
                                z = false;
                            }
                            invalid$iv2 = zChanged | z;
                            Object it$iv10 = $composer2.rememberedValue();
                            if (!invalid$iv2 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                                function4 = onPeerSelected;
                                value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv9);
                            } else {
                                function4 = onPeerSelected;
                                value$iv9 = it$iv10;
                            }
                            $composer2.endReplaceableGroup();
                            LazyDslKt.LazyColumn(modifierWeight$default, null, null, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                            $composer2.endReplaceableGroup();
                        }
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(-634337463);
                        ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                        if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                            long jM6544getCardBackground0d7_KjU = colors2.m6544getCardBackground0d7_KjU();
                            $composer2.startReplaceableGroup(-634338853);
                            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                            it$iv3 = $composer2.rememberedValue();
                            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                                manualConnectStatus$delegate = manualConnectStatus$delegate2;
                                value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv11);
                            } else {
                                manualConnectStatus$delegate = manualConnectStatus$delegate2;
                                value$iv11 = it$iv3;
                            }
                            Function0 function6 = (Function0) value$iv11;
                            $composer2.endReplaceableGroup();
                            colors = colors2;
                            $dirty2 = $changed;
                            showManualIpDialog$delegate = showManualIpDialog$delegate3;
                            AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function6, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                                    }
                                    TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                        } else {
                            $dirty2 = $changed;
                            colors = colors2;
                            showManualIpDialog$delegate = showManualIpDialog$delegate3;
                        }
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(-634201763);
                        ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                        if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                            long jM6544getCardBackground0d7_KjU2 = colors.m6544getCardBackground0d7_KjU();
                            $composer2.startReplaceableGroup(-634200821);
                            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                            it$iv2 = $composer2.rememberedValue();
                            if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                                showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                                value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            } else {
                                showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                                value$iv10 = it$iv2;
                            }
                            $composer2.endReplaceableGroup();
                            AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                                    if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                        $composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                                    }
                                    TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                    invoke(composer, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer $composer3, int $changed2) {
                                    ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                        }
                                        LanChatColors lanChatColors = colors;
                                        State<NetworkDiagnostics> state = diagnostics$delegate;
                                        $composer3.startReplaceableGroup(-483455358);
                                        ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                        Modifier modifier$iv7 = Modifier.INSTANCE;
                                        Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                        Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                                        MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                        int $changed$iv$iv8 = (0 << 3) & 112;
                                        $composer3.startReplaceableGroup(-1323940314);
                                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                        int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                        CompositionLocalMap localMap$iv$iv11 = $composer3.getCurrentCompositionLocalMap();
                                        Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                                        int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                                        if (!($composer3.getApplier() instanceof Applier)) {
                                            ComposablesKt.invalidApplier();
                                        }
                                        $composer3.startReusableNode();
                                        if ($composer3.getInserting()) {
                                            $composer3.createNode(constructor8);
                                        } else {
                                            $composer3.useNode();
                                        }
                                        Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                        if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                            $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                            $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash8);
                                        }
                                        function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                                        $composer3.startReplaceableGroup(2058660585);
                                        int i15 = ($changed$iv$iv$iv8 >> 9) & 14;
                                        ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                                        int i16 = ((0 >> 6) & 112) | 6;
                                        ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                        TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                        String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                        if (ssid == null) {
                                            ssid = "N/A";
                                        }
                                        TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                        if (localIp == null) {
                                            localIp = "Unassigned";
                                        }
                                        TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                        TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                        TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                        TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                        TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        ComposerKt.sourceInformationMarkerEnd($composer3);
                                        $composer3.endReplaceableGroup();
                                        $composer3.endNode();
                                        $composer3.endReplaceableGroup();
                                        $composer3.endReplaceableGroup();
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                            return;
                                        }
                                        return;
                                    }
                                    $composer3.skipToGroupEnd();
                                }
                            }), null, jM6544getCardBackground0d7_KjU2, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                        }
                        $composer2.endReplaceableGroup();
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i15 = ($changed$iv$iv$iv4 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                    int i16 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                    $composer2.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Modifier modifier$iv7 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv11 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv8 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv11 = $composer2.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                    int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor3;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash8);
                    function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i17 = ($changed$iv$iv$iv8 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    int i18 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                    if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                        str = "mDNS Discovery Active";
                    } else {
                        str = "Discovery Idle";
                    }
                    TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Modifier modifier$iv8 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv3 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv3 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv12 = RowKt.rowMeasurePolicy(horizontalArrangement$iv3, verticalAlignment$iv3, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv9 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv12 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf9 = LayoutKt.modifierMaterializerOf(modifier$iv8);
                    int $changed$iv$iv$iv9 = (($changed$iv$iv9 << 9) & 7168) | 6;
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
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash9 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash9);
                    function3ModifierMaterializerOf9.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv9 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i19 = ($changed$iv$iv$iv9 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    int i110 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                    ImageVector lan2 = LanKt.getLan(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580239204);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    value$iv6 = $composer2.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    }
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(lan2, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                    ImageVector refresh2 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580248903);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    invalid$iv = $composer2.changedInstance(viewModel);
                    Object it$iv11 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh2, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    boolean zNearbyDevicesScreen$lambda$2 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                    int size2 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                    $composer2.startReplaceableGroup(2069832873);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv;
                    }
                    $composer2.endReplaceableGroup();
                    RadarHeader(zNearbyDevicesScreen$lambda$2, size2, (Function0) value$iv8, $composer2, 384);
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                        $composer2.startReplaceableGroup(-259450466);
                        ComposerKt.sourceInformation($composer2, "156@6573L2203");
                        Modifier modifier$iv9 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                        Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv13 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv3, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv10 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv13 = $composer2.getCurrentCompositionLocalMap();
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf10 = LayoutKt.modifierMaterializerOf(modifier$iv9);
                        int $changed$iv$iv$iv10 = (($changed$iv$iv10 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function5 = constructor5;
                            $composer2.createNode(function5);
                        } else {
                            function5 = constructor5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv13, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash10 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash10);
                        function3ModifierMaterializerOf10.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv10 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i111 = ($changed$iv$iv$iv10 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                        int i112 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        function4 = onPeerSelected;
                        $dirty4 = $dirty4;
                        $dirty = 6;
                    } else {
                        $dirty = 6;
                        $composer2.startReplaceableGroup(-257282419);
                        ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                        Modifier modifierWeight$default2 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_5 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(2069915774);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        boolean zChanged2 = $composer2.changed(peers$delegate);
                        if (($dirty4 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv2 = zChanged2 | z;
                        Object it$iv12 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        } else {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierWeight$default2, null, null, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                        $composer2.endReplaceableGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634337463);
                    ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                    if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                        long jM6544getCardBackground0d7_KjU3 = colors2.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634338853);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = it$iv3;
                        }
                        Function0 function7 = (Function0) value$iv11;
                        $composer2.endReplaceableGroup();
                        colors = colors2;
                        $dirty2 = $changed;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function7, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                                }
                                TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU3, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $dirty2 = $changed;
                        colors = colors2;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    }
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634201763);
                    ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                    if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                        long jM6544getCardBackground0d7_KjU4 = colors.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634200821);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = it$iv2;
                        }
                        $composer2.endReplaceableGroup();
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                                }
                                TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                    }
                                    LanChatColors lanChatColors = colors;
                                    State<NetworkDiagnostics> state = diagnostics$delegate;
                                    $composer3.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Modifier modifier$iv10 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv11 = (0 << 3) & 112;
                                    $composer3.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv14 = $composer3.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf11 = LayoutKt.modifierMaterializerOf(modifier$iv10);
                                    int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 9) & 7168) | 6;
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor8);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash11);
                                    }
                                    function3ModifierMaterializerOf11.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv11 >> 3) & 112));
                                    $composer3.startReplaceableGroup(2058660585);
                                    int i113 = ($changed$iv$iv$iv11 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                                    int i114 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                    TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                    if (ssid == null) {
                                        ssid = "N/A";
                                    }
                                    TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                    if (localIp == null) {
                                        localIp = "Unassigned";
                                    }
                                    TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endReplaceableGroup();
                                    $composer3.endNode();
                                    $composer3.endReplaceableGroup();
                                    $composer3.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }), null, jM6544getCardBackground0d7_KjU4, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                    }
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash3);
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i20 = ($changed$iv$iv$iv3 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                int i21 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1148803523, "C106@4619L916,128@5553L568:NearbyDevicesScreen.kt#2zhzo1");
                Alignment.Vertical verticalAlignment$iv4 = Alignment.INSTANCE.getCenterVertically();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Modifier modifier$iv10 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv4 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv4, verticalAlignment$iv4, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv11 = (384 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf11 = LayoutKt.modifierMaterializerOf(modifier$iv10);
                int $changed$iv$iv$iv11 = (($changed$iv$iv11 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash11 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv5 = localMap$iv$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    function3ModifierMaterializerOf11.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv11 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i113 = ($changed$iv$iv$iv11 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
                    int i114 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                    $composer2.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Modifier modifier$iv11 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv4 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv4 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv14 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv4, horizontalAlignment$iv4, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv12 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv14 = $composer2.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf12 = LayoutKt.modifierMaterializerOf(modifier$iv11);
                    int $changed$iv$iv$iv12 = (($changed$iv$iv12 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor3;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv14, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash12 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash12);
                    function3ModifierMaterializerOf12.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv12 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i115 = ($changed$iv$iv$iv12 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i116 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                    if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                        str = "mDNS Discovery Active";
                    } else {
                        str = "Discovery Idle";
                    }
                    TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Modifier modifier$iv12 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv5 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv5 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv15 = RowKt.rowMeasurePolicy(horizontalArrangement$iv5, verticalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv13 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv15 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf13 = LayoutKt.modifierMaterializerOf(modifier$iv12);
                    int $changed$iv$iv$iv13 = (($changed$iv$iv13 << 9) & 7168) | 6;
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
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv15, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash13 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash13);
                    function3ModifierMaterializerOf13.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv13 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i117 = ($changed$iv$iv$iv13 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
                    int i118 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                    ImageVector lan3 = LanKt.getLan(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580239204);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    value$iv6 = $composer2.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    }
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(lan3, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                    ImageVector refresh3 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580248903);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    invalid$iv = $composer2.changedInstance(viewModel);
                    Object it$iv13 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh3, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    boolean zNearbyDevicesScreen$lambda$3 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                    int size3 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                    $composer2.startReplaceableGroup(2069832873);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv;
                    }
                    $composer2.endReplaceableGroup();
                    RadarHeader(zNearbyDevicesScreen$lambda$3, size3, (Function0) value$iv8, $composer2, 384);
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                        $composer2.startReplaceableGroup(-259450466);
                        ComposerKt.sourceInformation($composer2, "156@6573L2203");
                        Modifier modifier$iv13 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                        Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv16 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv4, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv14 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv16 = $composer2.getCurrentCompositionLocalMap();
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf14 = LayoutKt.modifierMaterializerOf(modifier$iv13);
                        int $changed$iv$iv$iv14 = (($changed$iv$iv14 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function5 = constructor5;
                            $composer2.createNode(function5);
                        } else {
                            function5 = constructor5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv16, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash14 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash14);
                        function3ModifierMaterializerOf14.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv14 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i119 = ($changed$iv$iv$iv14 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        int i1110 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        function4 = onPeerSelected;
                        $dirty4 = $dirty4;
                        $dirty = 6;
                    } else {
                        $dirty = 6;
                        $composer2.startReplaceableGroup(-257282419);
                        ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                        Modifier modifierWeight$default3 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_6 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(2069915774);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        boolean zChanged3 = $composer2.changed(peers$delegate);
                        if (($dirty4 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv2 = zChanged3 | z;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        } else {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierWeight$default3, null, null, false, horizontalOrVerticalM471spacedBy0680j_6, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                        $composer2.endReplaceableGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634337463);
                    ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                    if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                        long jM6544getCardBackground0d7_KjU5 = colors2.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634338853);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = it$iv3;
                        }
                        Function0 function8 = (Function0) value$iv11;
                        $composer2.endReplaceableGroup();
                        colors = colors2;
                        $dirty2 = $changed;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function8, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                                }
                                TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU5, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $dirty2 = $changed;
                        colors = colors2;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    }
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634201763);
                    ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                    if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                        long jM6544getCardBackground0d7_KjU6 = colors.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634200821);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = it$iv2;
                        }
                        $composer2.endReplaceableGroup();
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                                }
                                TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                    }
                                    LanChatColors lanChatColors = colors;
                                    State<NetworkDiagnostics> state = diagnostics$delegate;
                                    $composer3.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Modifier modifier$iv14 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv15 = (0 << 3) & 112;
                                    $composer3.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv17 = $composer3.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf15 = LayoutKt.modifierMaterializerOf(modifier$iv14);
                                    int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 9) & 7168) | 6;
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor8);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash15);
                                    }
                                    function3ModifierMaterializerOf15.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv15 >> 3) & 112));
                                    $composer3.startReplaceableGroup(2058660585);
                                    int i1111 = ($changed$iv$iv$iv15 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                                    int i1112 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                    TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                    if (ssid == null) {
                                        ssid = "N/A";
                                    }
                                    TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                    if (localIp == null) {
                                        localIp = "Unassigned";
                                    }
                                    TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endReplaceableGroup();
                                    $composer3.endNode();
                                    $composer3.endReplaceableGroup();
                                    $composer3.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }), null, jM6544getCardBackground0d7_KjU6, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                    }
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv5 = localMap$iv$iv4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash11);
                function3ModifierMaterializerOf11.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv11 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i1111 = ($changed$iv$iv$iv11 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance9 = RowScopeInstance.INSTANCE;
                int i1112 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                $composer2.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Modifier modifier$iv14 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv5 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv5 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv17 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv5, horizontalAlignment$iv5, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv15 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv17 = $composer2.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf15 = LayoutKt.modifierMaterializerOf(modifier$iv14);
                int $changed$iv$iv$iv15 = (($changed$iv$iv15 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv17, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash15 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash15);
                function3ModifierMaterializerOf15.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv15 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i1113 = ($changed$iv$iv$iv15 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                int i1114 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                    str = "mDNS Discovery Active";
                } else {
                    str = "Discovery Idle";
                }
                TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Modifier modifier$iv15 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv6 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv6 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv18 = RowKt.rowMeasurePolicy(horizontalArrangement$iv6, verticalAlignment$iv6, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv16 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv18 = $composer2.getCurrentCompositionLocalMap();
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf16 = LayoutKt.modifierMaterializerOf(modifier$iv15);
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
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv18, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash16 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash16);
                function3ModifierMaterializerOf16.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv16 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i1115 = ($changed$iv$iv$iv16 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance10 = RowScopeInstance.INSTANCE;
                int i1116 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                ImageVector lan4 = LanKt.getLan(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580239204);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                value$iv6 = $composer2.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                }
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(lan4, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                ImageVector refresh4 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580248903);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(viewModel);
                Object it$iv15 = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh4, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                boolean zNearbyDevicesScreen$lambda$4 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                int size4 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                $composer2.startReplaceableGroup(2069832873);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv;
                }
                $composer2.endReplaceableGroup();
                RadarHeader(zNearbyDevicesScreen$lambda$4, size4, (Function0) value$iv8, $composer2, 384);
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                    $composer2.startReplaceableGroup(-259450466);
                    ComposerKt.sourceInformation($composer2, "156@6573L2203");
                    Modifier modifier$iv16 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                    Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv19 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv5, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv17 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv19 = $composer2.getCurrentCompositionLocalMap();
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf17 = LayoutKt.modifierMaterializerOf(modifier$iv16);
                    int $changed$iv$iv$iv17 = (($changed$iv$iv17 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv19, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash17 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash17);
                    function3ModifierMaterializerOf17.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv17 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i1117 = ($changed$iv$iv$iv17 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i1118 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    function4 = onPeerSelected;
                    $dirty4 = $dirty4;
                    $dirty = 6;
                } else {
                    $dirty = 6;
                    $composer2.startReplaceableGroup(-257282419);
                    ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                    Modifier modifierWeight$default4 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_7 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(2069915774);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    boolean zChanged4 = $composer2.changed(peers$delegate);
                    if (($dirty4 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = zChanged4 | z;
                    Object it$iv16 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    } else {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierWeight$default4, null, null, false, horizontalOrVerticalM471spacedBy0680j_7, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                    $composer2.endReplaceableGroup();
                }
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634337463);
                ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                    long jM6544getCardBackground0d7_KjU7 = colors2.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634338853);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = it$iv3;
                    }
                    Function0 function9 = (Function0) value$iv11;
                    $composer2.endReplaceableGroup();
                    colors = colors2;
                    $dirty2 = $changed;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function9, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                            }
                            TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU7, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                } else {
                    $dirty2 = $changed;
                    colors = colors2;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                }
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634201763);
                ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                    long jM6544getCardBackground0d7_KjU8 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634200821);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                            }
                            TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                }
                                LanChatColors lanChatColors = colors;
                                State<NetworkDiagnostics> state = diagnostics$delegate;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Modifier modifier$iv17 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv18 = (0 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv110 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf18 = LayoutKt.modifierMaterializerOf(modifier$iv17);
                                int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor8);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash18);
                                }
                                function3ModifierMaterializerOf18.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv18 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i1119 = ($changed$iv$iv$iv18 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                                int i11110 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                if (ssid == null) {
                                    ssid = "N/A";
                                }
                                TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                if (localIp == null) {
                                    localIp = "Unassigned";
                                }
                                TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceableGroup();
                                $composer3.endNode();
                                $composer3.endReplaceableGroup();
                                $composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), null, jM6544getCardBackground0d7_KjU8, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                }
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            $this$Layout_u24lambda_u240$iv$iv7.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv7));
            $this$Layout_u24lambda_u240$iv$iv7.apply(Integer.valueOf(compositeKeyHash$iv$iv7), setCompositeKeyHash2);
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i22 = ($changed$iv$iv$iv2 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            int i23 = ((6 >> 6) & 112) | 6;
            $this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, -261578305, "C98@4324L41,101@4401L1734,143@6149L41,149@6382L32,146@6245L183,152@6442L41,214@9270L41:NearbyDevicesScreen.kt#2zhzo1");
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            $composer2.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            measurePolicy$iv2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically2, $composer2, ((438 >> 3) & 14) | ((438 >> 3) & 112));
            int $changed$iv$iv18 = (438 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf18 = LayoutKt.modifierMaterializerOf(modifierFillMaxWidth$default2);
            int $changed$iv$iv$iv18 = (($changed$iv$iv18 << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash18 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                function3ModifierMaterializerOf18.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv18 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i24 = ($changed$iv$iv$iv18 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance11 = RowScopeInstance.INSTANCE;
                int i25 = ((438 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1148803523, "C106@4619L916,128@5553L568:NearbyDevicesScreen.kt#2zhzo1");
                Alignment.Vertical verticalAlignment$iv7 = Alignment.INSTANCE.getCenterVertically();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Modifier modifier$iv17 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv7 = Arrangement.INSTANCE.getStart();
                measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv7, verticalAlignment$iv7, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv19 = (384 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf19 = LayoutKt.modifierMaterializerOf(modifier$iv17);
                int $changed$iv$iv$iv19 = (($changed$iv$iv19 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    $composer2.createNode(constructor2);
                } else {
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash19 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv5 = localMap$iv$iv4;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    }
                    function3ModifierMaterializerOf19.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv19 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i1119 = ($changed$iv$iv$iv19 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance12 = RowScopeInstance.INSTANCE;
                    int i11110 = ((384 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                    $composer2.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Modifier modifier$iv18 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv6 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv6 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv110 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv6, horizontalAlignment$iv6, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv110 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv110 = $composer2.getCurrentCompositionLocalMap();
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf110 = LayoutKt.modifierMaterializerOf(modifier$iv18);
                    int $changed$iv$iv$iv110 = (($changed$iv$iv110 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function2 = constructor3;
                        $composer2.createNode(function2);
                    } else {
                        function2 = constructor3;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash110);
                    function3ModifierMaterializerOf110.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv110 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i11111 = ($changed$iv$iv$iv110 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                    int i11112 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                    TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                    if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                        str = "mDNS Discovery Active";
                    } else {
                        str = "Discovery Idle";
                    }
                    TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(693286680);
                    ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                    Modifier modifier$iv19 = Modifier.INSTANCE;
                    Arrangement.Horizontal horizontalArrangement$iv8 = Arrangement.INSTANCE.getStart();
                    Alignment.Vertical verticalAlignment$iv8 = Alignment.INSTANCE.getTop();
                    MeasurePolicy measurePolicy$iv111 = RowKt.rowMeasurePolicy(horizontalArrangement$iv8, verticalAlignment$iv8, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv111 = (0 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv111 = $composer2.getCurrentCompositionLocalMap();
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf111 = LayoutKt.modifierMaterializerOf(modifier$iv19);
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
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash111);
                    function3ModifierMaterializerOf111.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv111 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i11113 = ($changed$iv$iv$iv111 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance13 = RowScopeInstance.INSTANCE;
                    int i11114 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                    ImageVector lan5 = LanKt.getLan(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580239204);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    value$iv6 = $composer2.rememberedValue();
                    if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                        value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv6);
                    }
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(lan5, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                    SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                    ImageVector refresh5 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                    $composer2.startReplaceableGroup(580248903);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    invalid$iv = $composer2.changedInstance(viewModel);
                    Object it$iv17 = $composer2.rememberedValue();
                    if (!invalid$iv) {
                    }
                    value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    $composer2.endReplaceableGroup();
                    ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh5, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    boolean zNearbyDevicesScreen$lambda$5 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                    int size5 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                    $composer2.startReplaceableGroup(2069832873);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv8);
                    } else {
                        value$iv8 = it$iv;
                    }
                    $composer2.endReplaceableGroup();
                    RadarHeader(zNearbyDevicesScreen$lambda$5, size5, (Function0) value$iv8, $composer2, 384);
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                    if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                        $composer2.startReplaceableGroup(-259450466);
                        ComposerKt.sourceInformation($composer2, "156@6573L2203");
                        Modifier modifier$iv110 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                        Alignment contentAlignment$iv6 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv112 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv6, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv112 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv112 = $composer2.getCurrentCompositionLocalMap();
                        constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf112 = LayoutKt.modifierMaterializerOf(modifier$iv110);
                        int $changed$iv$iv$iv112 = (($changed$iv$iv112 << 9) & 7168) | 6;
                        if (!($composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer2.startReusableNode();
                        if ($composer2.getInserting()) {
                            function5 = constructor5;
                            $composer2.createNode(function5);
                        } else {
                            function5 = constructor5;
                            $composer2.useNode();
                        }
                        $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                        }
                        $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                        $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash112);
                        function3ModifierMaterializerOf112.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv112 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i11115 = ($changed$iv$iv$iv112 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                        int i11116 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                        ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        function4 = onPeerSelected;
                        $dirty4 = $dirty4;
                        $dirty = 6;
                    } else {
                        $dirty = 6;
                        $composer2.startReplaceableGroup(-257282419);
                        ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                        Modifier modifierWeight$default5 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_8 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(2069915774);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        boolean zChanged5 = $composer2.changed(peers$delegate);
                        if (($dirty4 & 896) == 256) {
                            z = true;
                        } else {
                            z = false;
                        }
                        invalid$iv2 = zChanged5 | z;
                        Object it$iv18 = $composer2.rememberedValue();
                        if (!invalid$iv2) {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        } else {
                            function4 = onPeerSelected;
                            value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv9);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierWeight$default5, null, null, false, horizontalOrVerticalM471spacedBy0680j_8, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                        $composer2.endReplaceableGroup();
                    }
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634337463);
                    ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                    if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                        long jM6544getCardBackground0d7_KjU9 = colors2.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634338853);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv3 = $composer2.rememberedValue();
                        if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            manualConnectStatus$delegate = manualConnectStatus$delegate2;
                            value$iv11 = it$iv3;
                        }
                        Function0 function10 = (Function0) value$iv11;
                        $composer2.endReplaceableGroup();
                        colors = colors2;
                        $dirty2 = $changed;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function10, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                                }
                                TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU9, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    } else {
                        $dirty2 = $changed;
                        colors = colors2;
                        showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    }
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(-634201763);
                    ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                    if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                        long jM6544getCardBackground0d7_KjU10 = colors.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(-634200821);
                        ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                            value$iv10 = it$iv2;
                        }
                        $composer2.endReplaceableGroup();
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                                }
                                TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                    }
                                    LanChatColors lanChatColors = colors;
                                    State<NetworkDiagnostics> state = diagnostics$delegate;
                                    $composer3.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Modifier modifier$iv111 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv113 = (0 << 3) & 112;
                                    $composer3.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv113 = $composer3.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf113 = LayoutKt.modifierMaterializerOf(modifier$iv111);
                                    int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 9) & 7168) | 6;
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor8);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                        $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                        $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash113);
                                    }
                                    function3ModifierMaterializerOf113.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv113 >> 3) & 112));
                                    $composer3.startReplaceableGroup(2058660585);
                                    int i11117 = ($changed$iv$iv$iv113 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                                    int i11118 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                    TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                    if (ssid == null) {
                                        ssid = "N/A";
                                    }
                                    TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                    if (localIp == null) {
                                        localIp = "Unassigned";
                                    }
                                    TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                    TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    ComposerKt.sourceInformationMarkerEnd($composer3);
                                    $composer3.endReplaceableGroup();
                                    $composer3.endNode();
                                    $composer3.endReplaceableGroup();
                                    $composer3.endReplaceableGroup();
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }), null, jM6544getCardBackground0d7_KjU10, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                    }
                    $composer2.endReplaceableGroup();
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    measurePolicy$iv5 = measurePolicy$iv4;
                    localMap$iv$iv5 = localMap$iv$iv4;
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash19);
                function3ModifierMaterializerOf19.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv19 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i11117 = ($changed$iv$iv$iv19 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance14 = RowScopeInstance.INSTANCE;
                int i11118 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                $composer2.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Modifier modifier$iv111 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv7 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv7 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv113 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv7, horizontalAlignment$iv7, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv113 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv113 = $composer2.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf113 = LayoutKt.modifierMaterializerOf(modifier$iv111);
                int $changed$iv$iv$iv113 = (($changed$iv$iv113 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv113, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash113);
                function3ModifierMaterializerOf113.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv113 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i11119 = ($changed$iv$iv$iv113 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                int i111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                    str = "mDNS Discovery Active";
                } else {
                    str = "Discovery Idle";
                }
                TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Modifier modifier$iv112 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv9 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv9 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv114 = RowKt.rowMeasurePolicy(horizontalArrangement$iv9, verticalAlignment$iv9, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv114 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv114 = $composer2.getCurrentCompositionLocalMap();
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf114 = LayoutKt.modifierMaterializerOf(modifier$iv112);
                int $changed$iv$iv$iv114 = (($changed$iv$iv114 << 9) & 7168) | 6;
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
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv114, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash114 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash114);
                function3ModifierMaterializerOf114.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv114 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i111111 = ($changed$iv$iv$iv114 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance15 = RowScopeInstance.INSTANCE;
                int i111112 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                ImageVector lan6 = LanKt.getLan(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580239204);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                value$iv6 = $composer2.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                }
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(lan6, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                ImageVector refresh6 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580248903);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(viewModel);
                Object it$iv19 = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh6, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                boolean zNearbyDevicesScreen$lambda$6 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                int size6 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                $composer2.startReplaceableGroup(2069832873);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv;
                }
                $composer2.endReplaceableGroup();
                RadarHeader(zNearbyDevicesScreen$lambda$6, size6, (Function0) value$iv8, $composer2, 384);
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                    $composer2.startReplaceableGroup(-259450466);
                    ComposerKt.sourceInformation($composer2, "156@6573L2203");
                    Modifier modifier$iv113 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                    Alignment contentAlignment$iv7 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv115 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv7, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv115 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv115 = $composer2.getCurrentCompositionLocalMap();
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf115 = LayoutKt.modifierMaterializerOf(modifier$iv113);
                    int $changed$iv$iv$iv115 = (($changed$iv$iv115 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv115, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv115, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash115 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash115);
                    function3ModifierMaterializerOf115.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv115 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i111113 = ($changed$iv$iv$iv115 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                    int i111114 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    function4 = onPeerSelected;
                    $dirty4 = $dirty4;
                    $dirty = 6;
                } else {
                    $dirty = 6;
                    $composer2.startReplaceableGroup(-257282419);
                    ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                    Modifier modifierWeight$default6 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_9 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(2069915774);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    boolean zChanged6 = $composer2.changed(peers$delegate);
                    if (($dirty4 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = zChanged6 | z;
                    Object it$iv110 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    } else {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierWeight$default6, null, null, false, horizontalOrVerticalM471spacedBy0680j_9, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                    $composer2.endReplaceableGroup();
                }
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634337463);
                ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                    long jM6544getCardBackground0d7_KjU11 = colors2.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634338853);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = it$iv3;
                    }
                    Function0 function11 = (Function0) value$iv11;
                    $composer2.endReplaceableGroup();
                    colors = colors2;
                    $dirty2 = $changed;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function11, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                            }
                            TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU11, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                } else {
                    $dirty2 = $changed;
                    colors = colors2;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                }
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634201763);
                ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                    long jM6544getCardBackground0d7_KjU12 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634200821);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                            }
                            TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                }
                                LanChatColors lanChatColors = colors;
                                State<NetworkDiagnostics> state = diagnostics$delegate;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Modifier modifier$iv114 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv116 = (0 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv116 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf116 = LayoutKt.modifierMaterializerOf(modifier$iv114);
                                int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor8);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash116);
                                }
                                function3ModifierMaterializerOf116.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv116 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i111115 = ($changed$iv$iv$iv116 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                                int i111116 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                if (ssid == null) {
                                    ssid = "N/A";
                                }
                                TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                if (localIp == null) {
                                    localIp = "Unassigned";
                                }
                                TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceableGroup();
                                $composer3.endNode();
                                $composer3.endReplaceableGroup();
                                $composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), null, jM6544getCardBackground0d7_KjU12, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                }
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                localMap$iv$iv3 = localMap$iv$iv2;
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash18);
            function3ModifierMaterializerOf18.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv18 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i26 = ($changed$iv$iv$iv18 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance16 = RowScopeInstance.INSTANCE;
            int i27 = ((438 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1148803523, "C106@4619L916,128@5553L568:NearbyDevicesScreen.kt#2zhzo1");
            Alignment.Vertical verticalAlignment$iv10 = Alignment.INSTANCE.getCenterVertically();
            $composer2.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            Modifier modifier$iv114 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv10 = Arrangement.INSTANCE.getStart();
            measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv10, verticalAlignment$iv10, $composer2, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv116 = (384 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf116 = LayoutKt.modifierMaterializerOf(modifier$iv114);
            int $changed$iv$iv$iv116 = (($changed$iv$iv116 << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor2);
            } else {
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash116 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                measurePolicy$iv5 = measurePolicy$iv4;
                localMap$iv$iv5 = localMap$iv$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                }
                function3ModifierMaterializerOf116.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv116 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i111115 = ($changed$iv$iv$iv116 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance17 = RowScopeInstance.INSTANCE;
                int i111116 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
                ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
                $composer2.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Modifier modifier$iv115 = Modifier.INSTANCE;
                Arrangement.Vertical verticalArrangement$iv8 = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv8 = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv116 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv8, horizontalAlignment$iv8, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv117 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv116 = $composer2.getCurrentCompositionLocalMap();
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf117 = LayoutKt.modifierMaterializerOf(modifier$iv115);
                int $changed$iv$iv$iv117 = (($changed$iv$iv117 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function2 = constructor3;
                    $composer2.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv116, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv116, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash117 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash117);
                function3ModifierMaterializerOf117.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv117 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i111117 = ($changed$iv$iv$iv117 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                int i111118 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
                if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                    str = "mDNS Discovery Active";
                } else {
                    str = "Discovery Idle";
                }
                TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Modifier modifier$iv116 = Modifier.INSTANCE;
                Arrangement.Horizontal horizontalArrangement$iv11 = Arrangement.INSTANCE.getStart();
                Alignment.Vertical verticalAlignment$iv11 = Alignment.INSTANCE.getTop();
                MeasurePolicy measurePolicy$iv117 = RowKt.rowMeasurePolicy(horizontalArrangement$iv11, verticalAlignment$iv11, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv118 = (0 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv117 = $composer2.getCurrentCompositionLocalMap();
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf118 = LayoutKt.modifierMaterializerOf(modifier$iv116);
                int $changed$iv$iv$iv118 = (($changed$iv$iv118 << 9) & 7168) | 6;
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
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv117, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv117, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash118 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash118);
                function3ModifierMaterializerOf118.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv118 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i111119 = ($changed$iv$iv$iv118 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance18 = RowScopeInstance.INSTANCE;
                int i1111110 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
                ImageVector lan7 = LanKt.getLan(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580239204);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                value$iv6 = $composer2.rememberedValue();
                if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                    value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                }
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(lan7, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
                ImageVector refresh7 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
                $composer2.startReplaceableGroup(580248903);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                invalid$iv = $composer2.changedInstance(viewModel);
                Object it$iv111 = $composer2.rememberedValue();
                if (!invalid$iv) {
                }
                value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
                $composer2.endReplaceableGroup();
                ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh7, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                boolean zNearbyDevicesScreen$lambda$7 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
                int size7 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
                $composer2.startReplaceableGroup(2069832873);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv8);
                } else {
                    value$iv8 = it$iv;
                }
                $composer2.endReplaceableGroup();
                RadarHeader(zNearbyDevicesScreen$lambda$7, size7, (Function0) value$iv8, $composer2, 384);
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
                if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                    $composer2.startReplaceableGroup(-259450466);
                    ComposerKt.sourceInformation($composer2, "156@6573L2203");
                    Modifier modifier$iv117 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                    Alignment contentAlignment$iv8 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv118 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv8, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv119 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv118 = $composer2.getCurrentCompositionLocalMap();
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf119 = LayoutKt.modifierMaterializerOf(modifier$iv117);
                    int $changed$iv$iv$iv119 = (($changed$iv$iv119 << 9) & 7168) | 6;
                    if (!($composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer2.startReusableNode();
                    if ($composer2.getInserting()) {
                        function5 = constructor5;
                        $composer2.createNode(function5);
                    } else {
                        function5 = constructor5;
                        $composer2.useNode();
                    }
                    $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv118, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv118, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash119 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash119);
                    function3ModifierMaterializerOf119.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv119 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i1111111 = ($changed$iv$iv$iv119 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                    int i1111112 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                    ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    function4 = onPeerSelected;
                    $dirty4 = $dirty4;
                    $dirty = 6;
                } else {
                    $dirty = 6;
                    $composer2.startReplaceableGroup(-257282419);
                    ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                    Modifier modifierWeight$default7 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_10 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(2069915774);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    boolean zChanged7 = $composer2.changed(peers$delegate);
                    if (($dirty4 & 896) == 256) {
                        z = true;
                    } else {
                        z = false;
                    }
                    invalid$iv2 = zChanged7 | z;
                    Object it$iv112 = $composer2.rememberedValue();
                    if (!invalid$iv2) {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    } else {
                        function4 = onPeerSelected;
                        value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv9);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierWeight$default7, null, null, false, horizontalOrVerticalM471spacedBy0680j_10, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                    $composer2.endReplaceableGroup();
                }
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634337463);
                ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
                if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                    long jM6544getCardBackground0d7_KjU13 = colors2.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634338853);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv3 = $composer2.rememberedValue();
                    if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        manualConnectStatus$delegate = manualConnectStatus$delegate2;
                        value$iv11 = it$iv3;
                    }
                    Function0 function12 = (Function0) value$iv11;
                    $composer2.endReplaceableGroup();
                    colors = colors2;
                    $dirty2 = $changed;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function12, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                            }
                            TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU13, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                } else {
                    $dirty2 = $changed;
                    colors = colors2;
                    showManualIpDialog$delegate = showManualIpDialog$delegate3;
                }
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(-634201763);
                ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
                if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                    long jM6544getCardBackground0d7_KjU14 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(-634200821);
                    ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                        value$iv10 = it$iv2;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                            }
                            TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                                }
                                LanChatColors lanChatColors = colors;
                                State<NetworkDiagnostics> state = diagnostics$delegate;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Modifier modifier$iv118 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv1110 = (0 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv119 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf1110 = LayoutKt.modifierMaterializerOf(modifier$iv118);
                                int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor8);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                    $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                    $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash1110);
                                }
                                function3ModifierMaterializerOf1110.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv1110 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i1111113 = ($changed$iv$iv$iv1110 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
                                int i1111114 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                                TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                                if (ssid == null) {
                                    ssid = "N/A";
                                }
                                TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                                if (localIp == null) {
                                    localIp = "Unassigned";
                                }
                                TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                                TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceableGroup();
                                $composer3.endNode();
                                $composer3.endReplaceableGroup();
                                $composer3.endReplaceableGroup();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), null, jM6544getCardBackground0d7_KjU14, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
                }
                $composer2.endReplaceableGroup();
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                measurePolicy$iv5 = measurePolicy$iv4;
                localMap$iv$iv5 = localMap$iv$iv4;
            }
            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash116);
            function3ModifierMaterializerOf116.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv116 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i1111113 = ($changed$iv$iv$iv116 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance19 = RowScopeInstance.INSTANCE;
            int i1111114 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 806591684, "C107@4693L196,112@4910L40,113@4971L546:NearbyDevicesScreen.kt#2zhzo1");
            ComponentsKt.m6464GlassIconButtonyrwZFoE(ArrowBackKt.getArrowBack(Icons.INSTANCE.getDefault()), onNavigateBack, null, "Back", 0L, $composer2, ($dirty4 & 112) | 3072, 20);
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer2, 6);
            $composer2.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Modifier modifier$iv118 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv9 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv9 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv119 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv9, horizontalAlignment$iv9, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1110 = (0 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv119 = $composer2.getCurrentCompositionLocalMap();
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf1110 = LayoutKt.modifierMaterializerOf(modifier$iv118);
            int $changed$iv$iv$iv1110 = (($changed$iv$iv1110 << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor3;
                $composer2.createNode(function2);
            } else {
                function2 = constructor3;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv119, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv119, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1110 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash1110);
            function3ModifierMaterializerOf1110.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv1110 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i1111115 = ($changed$iv$iv$iv1110 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance8 = ColumnScopeInstance.INSTANCE;
            int i1111116 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -807958030, "C114@5004L241,120@5270L225:NearbyDevicesScreen.kt#2zhzo1");
            TextKt.m2464Text4IGK_g("Nearby Peers", (Modifier) null, colors2.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(20), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 199686, 0, 131026);
            if (NearbyDevicesScreen$lambda$1(isDiscovering$delegate)) {
                str = "mDNS Discovery Active";
            } else {
                str = "Discovery Idle";
            }
            TextKt.m2464Text4IGK_g(str, (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 3456, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer2, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            Modifier modifier$iv119 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv12 = Arrangement.INSTANCE.getStart();
            Alignment.Vertical verticalAlignment$iv12 = Alignment.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv1110 = RowKt.rowMeasurePolicy(horizontalArrangement$iv12, verticalAlignment$iv12, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv1111 = (0 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv1110 = $composer2.getCurrentCompositionLocalMap();
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf1111 = LayoutKt.modifierMaterializerOf(modifier$iv119);
            int $changed$iv$iv$iv1111 = (($changed$iv$iv1111 << 9) & 7168) | 6;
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
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv1110, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv1110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1111 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (!$this$Layout_u24lambda_u240$iv$iv4.getInserting()) {
            }
            $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
            $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash1111);
            function3ModifierMaterializerOf1111.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv1111 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i1111117 = ($changed$iv$iv$iv1111 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance110 = RowScopeInstance.INSTANCE;
            int i1111118 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 807461296, "C131@5680L29,129@5579L218,134@5818L39,137@5983L32,135@5878L225:NearbyDevicesScreen.kt#2zhzo1");
            ImageVector lan8 = LanKt.getLan(Icons.INSTANCE.getDefault());
            $composer2.startReplaceableGroup(580239204);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            value$iv6 = $composer2.rememberedValue();
            if (value$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(showManualIpDialog$delegate3);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
            }
            $composer2.endReplaceableGroup();
            ComponentsKt.m6464GlassIconButtonyrwZFoE(lan8, (Function0) value$iv6, null, "Manual IP Connect", 0L, $composer2, 3120, 20);
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer2, 6);
            ImageVector refresh8 = RefreshKt.getRefresh(Icons.INSTANCE.getDefault());
            $composer2.startReplaceableGroup(580248903);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            invalid$iv = $composer2.changedInstance(viewModel);
            Object it$iv113 = $composer2.rememberedValue();
            if (!invalid$iv) {
            }
            value$iv7 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(viewModel);
                }
            };
            $composer2.updateRememberedValue(value$iv7);
            $composer2.endReplaceableGroup();
            ComponentsKt.m6464GlassIconButtonyrwZFoE(refresh8, (Function0) value$iv7, null, "Refresh Discovery", 0L, $composer2, 3072, 20);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
            boolean zNearbyDevicesScreen$lambda$8 = NearbyDevicesScreen$lambda$1(isDiscovering$delegate);
            int size8 = NearbyDevicesScreen$lambda$0(peers$delegate).size();
            $composer2.startReplaceableGroup(2069832873);
            ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
            it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(showDiagnosticsDialog$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv;
            }
            $composer2.endReplaceableGroup();
            RadarHeader(zNearbyDevicesScreen$lambda$8, size8, (Function0) value$iv8, $composer2, 384);
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, 6);
            if (NearbyDevicesScreen$lambda$0(peers$delegate).isEmpty()) {
                $composer2.startReplaceableGroup(-259450466);
                ComposerKt.sourceInformation($composer2, "156@6573L2203");
                Modifier modifier$iv1110 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null);
                Alignment contentAlignment$iv9 = Alignment.INSTANCE.getCenter();
                $composer2.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv1111 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv9, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv1112 = (48 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv1111 = $composer2.getCurrentCompositionLocalMap();
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf1112 = LayoutKt.modifierMaterializerOf(modifier$iv1110);
                int $changed$iv$iv$iv1112 = (($changed$iv$iv1112 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function5 = constructor5;
                    $composer2.createNode(function5);
                } else {
                    function5 = constructor5;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv1111, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv1111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1112 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv5.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash1112);
                function3ModifierMaterializerOf1112.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv1112 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i1111119 = ($changed$iv$iv$iv1112 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                int i11111110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1146634484, "C162@6791L1967:NearbyDevicesScreen.kt#2zhzo1");
                ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.9f), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 1107747560, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$3$1(colors2, showManualIpDialog$delegate3)), $composer2, 1572870, 60);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                function4 = onPeerSelected;
                $dirty4 = $dirty4;
                $dirty = 6;
            } else {
                $dirty = 6;
                $composer2.startReplaceableGroup(-257282419);
                ComposerKt.sourceInformation($composer2, "204@8965L277,201@8814L428");
                Modifier modifierWeight$default8 = ColumnScope.weight$default($this$NearbyDevicesScreen_u24lambda_u2439_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_11 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                $composer2.startReplaceableGroup(2069915774);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                boolean zChanged8 = $composer2.changed(peers$delegate);
                if (($dirty4 & 896) == 256) {
                    z = true;
                } else {
                    z = false;
                }
                invalid$iv2 = zChanged8 | z;
                Object it$iv114 = $composer2.rememberedValue();
                if (!invalid$iv2) {
                    function4 = onPeerSelected;
                    value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                } else {
                    function4 = onPeerSelected;
                    value$iv9 = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(peers$delegate, function4, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv9);
                }
                $composer2.endReplaceableGroup();
                LazyDslKt.LazyColumn(modifierWeight$default8, null, null, false, horizontalOrVerticalM471spacedBy0680j_11, null, null, false, (Function1) value$iv9, $composer2, 24576, 238);
                $composer2.endReplaceableGroup();
            }
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), $composer2, $dirty);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(-634337463);
            ComposerKt.sourceInformation($composer2, "220@9453L113,219@9405L4207");
            if (NearbyDevicesScreen$lambda$4(showManualIpDialog$delegate3)) {
                long jM6544getCardBackground0d7_KjU15 = colors2.m6544getCardBackground0d7_KjU();
                $composer2.startReplaceableGroup(-634338853);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                it$iv3 = $composer2.rememberedValue();
                if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                    manualConnectStatus$delegate = manualConnectStatus$delegate2;
                    value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(showManualIpDialog$delegate3, manualConnectStatus$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                } else {
                    manualConnectStatus$delegate = manualConnectStatus$delegate2;
                    value$iv11 = it$iv3;
                }
                Function0 function13 = (Function0) value$iv11;
                $composer2.endReplaceableGroup();
                colors = colors2;
                $dirty2 = $changed;
                showManualIpDialog$delegate = showManualIpDialog$delegate3;
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0(function13, ComposableLambdaKt.composableLambda($composer2, 117863017, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$3(viewModel, onPeerSelected, manualPort$delegate, manualIp$delegate, manualConnectStatus$delegate, showManualIpDialog$delegate3)), null, ComposableLambdaKt.composableLambda($composer2, -755802585, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$4(showManualIpDialog$delegate, manualConnectStatus$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, -1629468187, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C224@9594L55:NearbyDevicesScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1629468187, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:224)");
                        }
                        TextKt.m2464Text4IGK_g("Connect by Local IP", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, 81182660, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$6(colors, manualIp$delegate, manualPort$delegate, manualConnectStatus$delegate)), null, jM6544getCardBackground0d7_KjU15, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
            } else {
                $dirty2 = $changed;
                colors = colors2;
                showManualIpDialog$delegate = showManualIpDialog$delegate3;
            }
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(-634201763);
            ComposerKt.sourceInformation($composer2, "307@13769L33,306@13721L1888");
            if (NearbyDevicesScreen$lambda$7(showDiagnosticsDialog$delegate)) {
                long jM6544getCardBackground0d7_KjU16 = colors.m6544getCardBackground0d7_KjU();
                $composer2.startReplaceableGroup(-634200821);
                ComposerKt.sourceInformation($composer2, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                    value$iv10 = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(showManualIpDialog$delegate2);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                } else {
                    showManualIpDialog$delegate2 = showDiagnosticsDialog$delegate;
                    value$iv10 = it$iv2;
                }
                $composer2.endReplaceableGroup();
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv10, ComposableLambdaKt.composableLambda($composer2, -166257760, true, new NearbyDevicesScreenKt$NearbyDevicesScreen$1$8(showManualIpDialog$delegate2)), null, null, null, ComposableLambdaKt.composableLambda($composer2, -19332068, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C308@13830L55:NearbyDevicesScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-19332068, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:308)");
                        }
                        TextKt.m2464Text4IGK_g("Wi-Fi & Diagnostics", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, -1056342469, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$10
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C310@13934L1379:NearbyDevicesScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1056342469, $changed2, -1, "com.saketh.lanchat.ui.screens.NearbyDevicesScreen.<anonymous>.<anonymous> (NearbyDevicesScreen.kt:310)");
                            }
                            LanChatColors lanChatColors = colors;
                            State<NetworkDiagnostics> state = diagnostics$delegate;
                            $composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            Modifier modifier$iv1111 = Modifier.INSTANCE;
                            Arrangement.Vertical verticalArrangement$iv10 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv10 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv1112 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv10, horizontalAlignment$iv10, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv1113 = (0 << 3) & 112;
                            $composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv8 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv1112 = $composer3.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf1113 = LayoutKt.modifierMaterializerOf(modifier$iv1111);
                            int $changed$iv$iv$iv1113 = (($changed$iv$iv1113 << 9) & 7168) | 6;
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                $composer3.createNode(constructor8);
                            } else {
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv8 = Updater.m3276constructorimpl($composer3);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, measurePolicy$iv1112, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv8, localMap$iv$iv1112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash1113 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv8.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv8.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv8))) {
                                $this$Layout_u24lambda_u240$iv$iv8.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv8));
                                $this$Layout_u24lambda_u240$iv$iv8.apply(Integer.valueOf(compositeKeyHash$iv$iv8), setCompositeKeyHash1113);
                            }
                            function3ModifierMaterializerOf1113.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv1113 >> 3) & 112));
                            $composer3.startReplaceableGroup(2058660585);
                            int i11111111 = ($changed$iv$iv$iv1113 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance9 = ColumnScopeInstance.INSTANCE;
                            int i11111112 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1139535825, "C311@13967L81,312@14073L72,313@14170L85,314@14280L69,315@14374L110,316@14509L114,317@14648L41,318@14714L82,319@14821L111,320@14957L166,321@15148L143:NearbyDevicesScreen.kt#2zhzo1");
                            TextKt.m2464Text4IGK_g("Network Status:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                            String ssid = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getSsid();
                            if (ssid == null) {
                                ssid = "N/A";
                            }
                            TextKt.m2464Text4IGK_g("SSID: " + ssid, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                            String localIp = NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getLocalIp();
                            if (localIp == null) {
                                localIp = "Unassigned";
                            }
                            TextKt.m2464Text4IGK_g("Your IP: " + localIp, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                            TextKt.m2464Text4IGK_g("Port: " + NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).getServerPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                            TextKt.m2464Text4IGK_g("TCP Server: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isServerRunning() ? DebugCoroutineInfoImplKt.RUNNING : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                            TextKt.m2464Text4IGK_g("mDNS Discovery: " + (NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$2(state).isNsdDiscovering() ? "ACTIVE" : "STOPPED"), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer3, 6);
                            TextKt.m2464Text4IGK_g("Troubleshooting:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 196614, 0, 131034);
                            TextKt.m2464Text4IGK_g("• Ensure AP/Client Isolation is disabled on the router.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                            TextKt.m2464Text4IGK_g("• On guest Wi-Fi networks, routers often block peer communication. Use a regular home Wi-Fi or mobile hotspot.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                            TextKt.m2464Text4IGK_g("• If automatic discovery is slow, use 'Connect by Local IP' with the peer's IP address.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            ComposerKt.sourceInformationMarkerEnd($composer3);
                            $composer3.endReplaceableGroup();
                            $composer3.endNode();
                            $composer3.endReplaceableGroup();
                            $composer3.endReplaceableGroup();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }), null, jM6544getCardBackground0d7_KjU16, 0L, 0L, 0L, 0.0f, null, $composer2, 1769526, 0, 16028);
            }
            $composer2.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            $composer2 = $composer2;
            $dirty2 = $changed;
            function4 = onPeerSelected;
            onNavigateBack = onNavigateBack;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$40(viewModel, onNavigateBack, function4, $dirty2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<Peer> NearbyDevicesScreen$lambda$0(State<? extends List<Peer>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    private static final boolean NearbyDevicesScreen$lambda$1(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NetworkDiagnostics NearbyDevicesScreen$lambda$2(State<NetworkDiagnostics> state) {
        Object thisObj$iv = state.getValue();
        return (NetworkDiagnostics) thisObj$iv;
    }

    private static final boolean NearbyDevicesScreen$lambda$4(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NearbyDevicesScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean NearbyDevicesScreen$lambda$7(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void NearbyDevicesScreen$lambda$8(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NearbyDevicesScreen$lambda$10(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NearbyDevicesScreen$lambda$13(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String NearbyDevicesScreen$lambda$16(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$21$lambda$20(MutableState $showManualIpDialog$delegate) {
        NearbyDevicesScreen$lambda$5($showManualIpDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$34$lambda$25$lambda$24$lambda$23$lambda$22(NearbyDevicesViewModel $viewModel) {
        $viewModel.refreshDiscovery();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$34$lambda$27$lambda$26(MutableState $showDiagnosticsDialog$delegate) {
        NearbyDevicesScreen$lambda$8($showDiagnosticsDialog$delegate, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32(State $peers$delegate, final Function1 $onPeerSelected, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<Peer> listNearbyDevicesScreen$lambda$0 = NearbyDevicesScreen$lambda$0($peers$delegate);
        final Function1 key$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NearbyDevicesScreenKt.NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$lambda$29((Peer) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Peer) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Peer peer) {
                return null;
            }
        };
        LazyColumn.items(listNearbyDevicesScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listNearbyDevicesScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listNearbyDevicesScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$$inlined$items$default$4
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
                final Peer peer = (Peer) listNearbyDevicesScreen$lambda$0.get(it);
                $composer.startReplaceableGroup(-803948180);
                ComposerKt.sourceInformation($composer, "C*208@9152L24,206@9057L145:NearbyDevicesScreen.kt#2zhzo1");
                $composer.startReplaceableGroup(-718667554);
                ComposerKt.sourceInformation($composer, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                boolean invalid$iv = (((($changed2 & 112) ^ 48) > 32 && $composer.changed(peer)) || ($changed2 & 48) == 32) | $composer.changed($onPeerSelected);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final Function1 function1 = $onPeerSelected;
                    value$iv = (Function0) new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$NearbyDevicesScreen$1$1$4$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function1.invoke(peer);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceableGroup();
                NearbyDevicesScreenKt.PeerListItem(peer, (Function0) value$iv, $composer, ($changed2 >> 3) & 14);
                $composer.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object NearbyDevicesScreen$lambda$39$lambda$34$lambda$33$lambda$32$lambda$29(Peer it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getDeviceId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$36$lambda$35(MutableState $showManualIpDialog$delegate, MutableState $manualConnectStatus$delegate) {
        NearbyDevicesScreen$lambda$5($showManualIpDialog$delegate, false);
        $manualConnectStatus$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NearbyDevicesScreen$lambda$39$lambda$38$lambda$37(MutableState $showDiagnosticsDialog$delegate) {
        NearbyDevicesScreen$lambda$8($showDiagnosticsDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void RadarHeader(final boolean isDiscovering, final int peerCount, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2;
        Composer $composer3 = $composer.startRestartGroup(-1234160697);
        ComposerKt.sourceInformation($composer3, "C(RadarHeader)P(!1,2)341@15789L7,343@15827L43,344@15911L268,353@16221L269,363@16496L2710:NearbyDevicesScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(isDiscovering) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer3.changed(peerCount) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer3.changedInstance(function0) ? 256 : 128;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 147) != 146 || !$composer3.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1234160697, $dirty2, -1, "com.saketh.lanchat.ui.screens.RadarHeader (NearbyDevicesScreen.kt:340)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LanChatColors colors = (LanChatColors) objConsume;
            InfiniteTransition infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("radar", $composer3, 6, 0);
            $composer2 = $composer3;
            ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer3, 1565719148, true, new C07561(isDiscovering, colors, InfiniteTransitionKt.animateFloat(infiniteTransition, 40.0f, 90.0f, AnimationSpecKt.m127infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1600, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), "pulseSize", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0), InfiniteTransitionKt.animateFloat(infiniteTransition, 0.6f, 0.0f, AnimationSpecKt.m127infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1600, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Restart, 0L, 4, null), "pulseAlpha", $composer3, InfiniteTransition.$stable | 25008 | (InfiniteRepeatableSpec.$stable << 9), 0), peerCount, function0)), $composer2, 1572870, 60);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer3.skipToGroupEnd();
            $composer2 = $composer3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NearbyDevicesScreenKt.RadarHeader$lambda$43(isDiscovering, peerCount, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float RadarHeader$lambda$41(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float RadarHeader$lambda$42(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$RadarHeader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: NearbyDevicesScreen.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class C07561 implements Function2<Composer, Integer, Unit> {
        final /* synthetic */ LanChatColors $colors;
        final /* synthetic */ boolean $isDiscovering;
        final /* synthetic */ Function0<Unit> $onShowTroubleshoot;
        final /* synthetic */ int $peerCount;
        final /* synthetic */ State<Float> $pulseAlpha$delegate;
        final /* synthetic */ State<Float> $pulseSize$delegate;

        C07561(boolean z, LanChatColors lanChatColors, State<Float> state, State<Float> state2, int i, Function0<Unit> function0) {
            this.$isDiscovering = z;
            this.$colors = lanChatColors;
            this.$pulseSize$delegate = state;
            this.$pulseAlpha$delegate = state2;
            this.$peerCount = i;
            this.$onShowTroubleshoot = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
            invoke(composer, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(Composer $composer, int $changed) {
            Function0<ComposeUiNode> function0;
            Function0<ComposeUiNode> function1;
            Function0<ComposeUiNode> function2;
            Function0<ComposeUiNode> function3;
            Object value$iv;
            Function0<ComposeUiNode> function4;
            ComposerKt.sourceInformation($composer, "C367@16609L2591:NearbyDevicesScreen.kt#2zhzo1");
            if (($changed & 3) != 2 || !$composer.getSkipping()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1565719148, $changed, -1, "com.saketh.lanchat.ui.screens.RadarHeader.<anonymous> (NearbyDevicesScreen.kt:367)");
                }
                Modifier modifier$iv = PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16));
                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                boolean z = this.$isDiscovering;
                LanChatColors lanChatColors = this.$colors;
                State<Float> state = this.$pulseSize$delegate;
                State<Float> state2 = this.$pulseAlpha$delegate;
                int i = this.$peerCount;
                final Function0<Unit> function5 = this.$onShowTroubleshoot;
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
                int i2 = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                int i3 = ((390 >> 6) & 112) | 6;
                RowScope $this$invoke_u24lambda_u246 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer, -731428651, "C373@16794L1045,403@17853L40,405@17907L1283:NearbyDevicesScreen.kt#2zhzo1");
                Modifier modifier$iv2 = SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(90));
                Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                $composer.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                int $changed$iv$iv2 = (54 << 3) & 112;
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
                if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
                }
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer.startReplaceableGroup(2058660585);
                int i4 = ($changed$iv$iv$iv2 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i5 = ((54 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1612102041, "C387@17287L538:NearbyDevicesScreen.kt#2zhzo1");
                $composer.startReplaceableGroup(-1610565250);
                ComposerKt.sourceInformation($composer, "379@17009L242");
                if (z) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    float $this$dp$iv = NearbyDevicesScreenKt.RadarHeader$lambda$41(state);
                    Modifier modifierClip = ClipKt.clip(SizeKt.m611size3ABfNKs(companion, Dp.m6094constructorimpl($this$dp$iv)), RoundedCornerShapeKt.getCircleShape());
                    long accentCyan = ColorKt.getAccentCyan();
                    BoxKt.Box(BackgroundKt.m210backgroundbw27NRU$default(modifierClip, Color.m3744copywmQWz5c(accentCyan, (14 & 1) != 0 ? Color.m3748getAlphaimpl(accentCyan) : NearbyDevicesScreenKt.RadarHeader$lambda$42(state2), (14 & 2) != 0 ? Color.m3752getRedimpl(accentCyan) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(accentCyan) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(accentCyan) : 0.0f), null, 2, null), $composer, 0);
                }
                $composer.endReplaceableGroup();
                Modifier modifier$iv3 = BackgroundKt.background$default(ClipKt.clip(SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(46)), RoundedCornerShapeKt.getCircleShape()), lanChatColors.getAccentGradient(), null, 0.0f, 6, null);
                Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                $composer.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv3 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv3 = (48 << 3) & 112;
                $composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function2 = constructor3;
                    $composer.createNode(function2);
                } else {
                    function2 = constructor3;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                    $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                    $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
                }
                function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                $composer.startReplaceableGroup(2058660585);
                int i6 = ($changed$iv$iv$iv3 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                int i7 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 216646436, "C394@17568L239:NearbyDevicesScreen.kt#2zhzo1");
                IconKt.m1937Iconww6aTOc(RefreshKt.getRefresh(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(24)), Color.INSTANCE.m3783getWhite0d7_KjU(), $composer, 3504, 0);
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
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(14)), $composer, 6);
                Modifier modifier$iv4 = RowScope.weight$default($this$invoke_u24lambda_u246, Modifier.INSTANCE, 1.0f, false, 2, null);
                $composer.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                int $changed$iv$iv4 = (0 << 3) & 112;
                $composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv4 = $composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function3 = constructor4;
                    $composer.createNode(function3);
                } else {
                    function3 = constructor4;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                }
                function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                $composer.startReplaceableGroup(2058660585);
                int i8 = ($changed$iv$iv$iv4 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                int i9 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 1613101078, "C406@17964L268,412@18249L40,413@18306L167,418@18490L40,420@18602L24,419@18547L629:NearbyDevicesScreen.kt#2zhzo1");
                TextKt.m2464Text4IGK_g(i == 0 ? "Scanning Wi-Fi Mesh..." : i + " Peer(s) Discovered", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199680, 0, 131026);
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(2)), $composer, 6);
                TextKt.m2464Text4IGK_g("Zero Internet Required • Same Router", (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 3462, 0, 131058);
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer, 6);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                $composer.startReplaceableGroup(-1610513239);
                ComposerKt.sourceInformation($composer, "CC(remember):NearbyDevicesScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changed(function5);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$RadarHeader$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return NearbyDevicesScreenKt.C07561.invoke$lambda$6$lambda$5$lambda$3$lambda$2(function5);
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                $composer.endReplaceableGroup();
                Modifier modifier$iv5 = ClickableKt.m244clickableXHw0xAI$default(companion2, false, null, null, (Function0) value$iv, 7, null);
                Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                $composer.startReplaceableGroup(693286680);
                ComposerKt.sourceInformation($composer, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                int $changed$iv$iv5 = (384 << 3) & 112;
                $composer.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                CompositionLocalMap localMap$iv$iv5 = $composer.getCurrentCompositionLocalMap();
                Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                if (!($composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer.startReusableNode();
                if ($composer.getInserting()) {
                    function4 = constructor5;
                    $composer.createNode(function4);
                } else {
                    function4 = constructor5;
                    $composer.useNode();
                }
                Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                    $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                    $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer)), $composer, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                $composer.startReplaceableGroup(2058660585);
                int i10 = ($changed$iv$iv$iv5 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                int i11 = ((384 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer, 217809804, "C423@18735L109,424@18865L39,425@18925L233:NearbyDevicesScreen.kt#2zhzo1");
                IconKt.m1937Iconww6aTOc(InfoKt.getInfo(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(14)), lanChatColors.m6551getTextMuted0d7_KjU(), $composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer, 6);
                TextKt.m2464Text4IGK_g("Diagnostics & Help", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer, 199686, 0, 131026);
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
        public static final Unit invoke$lambda$6$lambda$5$lambda$3$lambda$2(Function0 $onShowTroubleshoot) {
            $onShowTroubleshoot.invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PeerListItem(final Peer peer, final Function0<Unit> function0, Composer $composer, final int $changed) {
        Composer $composer2 = $composer.startRestartGroup(-938574234);
        ComposerKt.sourceInformation($composer2, "C(PeerListItem)P(1)442@19330L7,444@19343L2329:NearbyDevicesScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(peer) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) != 18 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-938574234, $dirty2, -1, "com.saketh.lanchat.ui.screens.PeerListItem (NearbyDevicesScreen.kt:441)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LanChatColors colors = (LanChatColors) objConsume;
            ComponentsKt.m6463GlassCardafqeVBk(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(16)), 0L, 0L, 0.0f, function0, ComposableLambdaKt.composableLambda($composer2, 1738564811, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt.PeerListItem.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function1;
                    Function0<ComposeUiNode> function2;
                    Function0<ComposeUiNode> function3;
                    Function0<ComposeUiNode> function4;
                    ComposerKt.sourceInformation($composer3, "C449@19485L2181:NearbyDevicesScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1738564811, $changed2, -1, "com.saketh.lanchat.ui.screens.PeerListItem.<anonymous> (NearbyDevicesScreen.kt:449)");
                        }
                        Modifier modifier$iv = PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12));
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        LanChatColors lanChatColors = colors;
                        Function0<Unit> function5 = function0;
                        Peer peer2 = peer;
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
                            function1 = constructor;
                            $composer3.createNode(function1);
                        } else {
                            function1 = constructor;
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
                        RowScope $this$invoke_u24lambda_u243 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -143426831, "C455@19670L317,465@20001L40,467@20055L953,494@21158L48,491@21022L634:NearbyDevicesScreen.kt#2zhzo1");
                        $composer3.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        Modifier modifier$iv2 = Modifier.INSTANCE;
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
                        MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                            function2 = constructor2;
                            $composer3.createNode(function2);
                        } else {
                            function2 = constructor2;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        int i4 = ((0 >> 6) & 112) | 6;
                        BoxScope $this$invoke_u24lambda_u243_u24lambda_u240 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -948455525, "C456@19692L53,457@19762L211:NearbyDevicesScreen.kt#2zhzo1");
                        ComponentsKt.m6465GradientAvatar942rkJo(peer2.getDisplayName(), null, Dp.m6094constructorimpl(46), null, $composer3, 384, 10);
                        ComponentsKt.m6466StatusIndicator6a0pyJM(peer2.isOnline(), PaddingKt.m562padding3ABfNKs($this$invoke_u24lambda_u243_u24lambda_u240.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd()), Dp.m6094constructorimpl(2)), 0.0f, $composer3, 0, 4);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u243, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer3.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                            function3 = constructor3;
                            $composer3.createNode(function3);
                        } else {
                            function3 = constructor3;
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
                        ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i6 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -948020254, "C468@20112L637,483@20766L40,484@20823L171:NearbyDevicesScreen.kt#2zhzo1");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getCenterVertically();
                        $composer3.startReplaceableGroup(693286680);
                        ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                        Modifier modifier$iv4 = Modifier.INSTANCE;
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getStart();
                        MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
                        int $changed$iv$iv4 = (384 << 3) & 112;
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
                            function4 = constructor4;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor4;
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
                        int i8 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -163234252, "C469@20186L227,475@20434L39,476@20494L237:NearbyDevicesScreen.kt#2zhzo1");
                        TextKt.m2464Text4IGK_g(peer2.getDisplayName(), (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer3, 6);
                        IconKt.m1937Iconww6aTOc(SecurityKt.getSecurity(Icons.INSTANCE.getDefault()), "Encrypted Peer", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(14)), ColorKt.getAccentCyan(), $composer3, 3504, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(2)), $composer3, 6);
                        TextKt.m2464Text4IGK_g(peer2.getIpAddress() + ":" + peer2.getPort(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        ButtonKt.Button(function5, BackgroundKt.background$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(10))), lanChatColors.getAccentGradient(), null, 0.0f, 6, null), false, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(10)), ButtonDefaults.INSTANCE.m1606buttonColorsro_MJ88(Color.INSTANCE.m3781getTransparent0d7_KjU(), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$NearbyDevicesScreenKt.INSTANCE.m6506getLambda5$app_debug(), $composer3, 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.NearbyDevicesScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return NearbyDevicesScreenKt.PeerListItem$lambda$44(peer, function0, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
