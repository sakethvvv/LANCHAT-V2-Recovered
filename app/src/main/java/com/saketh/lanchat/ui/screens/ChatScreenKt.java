package com.saketh.lanchat.ui.screens;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.widget.Toast;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CallKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.MicKt;
import androidx.compose.material.icons.filled.MicOffKt;
import androidx.compose.material.icons.filled.VolumeOffKt;
import androidx.compose.material.icons.filled.VolumeUpKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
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
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.domain.model.VoiceCallPhase;
import com.saketh.lanchat.domain.model.VoiceCallState;
import com.saketh.lanchat.ui.components.ComponentsKt;
import com.saketh.lanchat.ui.theme.ColorKt;
import com.saketh.lanchat.ui.theme.LanChatColors;
import com.saketh.lanchat.ui.theme.ThemeKt;
import com.saketh.lanchat.ui.viewmodels.ChatViewModel;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a#\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001ac\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¨\u0006\u0016²\u0006\u0010\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\tX\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0013X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002²\u0006\f\u0010\"\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\f\u0010#\u001a\u0004\u0018\u00010\u0013X\u008a\u008e\u0002"}, d2 = {"ChatScreen", "", "viewModel", "Lcom/saketh/lanchat/ui/viewmodels/ChatViewModel;", "onNavigateBack", "Lkotlin/Function0;", "(Lcom/saketh/lanchat/ui/viewmodels/ChatViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "VoiceCallDialog", NotificationCompat.CATEGORY_CALL, "Lcom/saketh/lanchat/domain/model/VoiceCallState;", "onAccept", "onDecline", "onEnd", "onToggleMute", "onToggleSpeaker", "colors", "Lcom/saketh/lanchat/ui/theme/LanChatColors;", "(Lcom/saketh/lanchat/domain/model/VoiceCallState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/saketh/lanchat/ui/theme/LanChatColors;Landroidx/compose/runtime/Composer;I)V", "formatCallBytes", "", "bytes", "", "app_debug", "messages", "", "Lcom/saketh/lanchat/domain/model/Message;", "isConnected", "", "contact", "Lcom/saketh/lanchat/data/local/entity/ConversationEntity;", "voiceCall", "textInput", "showVerifyDialog", "pendingFileAcceptance", "selectedMessage", "pendingCallPermissionAction"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ChatScreenKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$60(ChatViewModel chatViewModel, Function0 function0, int i, Composer composer, int i2) {
        ChatScreen(chatViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceCallDialog$lambda$63(VoiceCallState voiceCallState, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, LanChatColors lanChatColors, int i, Composer composer, int i2) {
        VoiceCallDialog(voiceCallState, function0, function1, function2, function3, function4, lanChatColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:168:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:169:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:172:0x0606  */
    /* JADX WARN: Code duplicated, block: B:175:0x0619  */
    /* JADX WARN: Code duplicated, block: B:176:0x061c  */
    /* JADX WARN: Code duplicated, block: B:180:0x0744  */
    /* JADX WARN: Code duplicated, block: B:182:0x07c3  */
    /* JADX WARN: Code duplicated, block: B:185:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:186:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:189:0x0802  */
    /* JADX WARN: Code duplicated, block: B:193:0x0818 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:196:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:198:0x0962  */
    /* JADX WARN: Code duplicated, block: B:200:0x0966  */
    /* JADX WARN: Code duplicated, block: B:203:0x096f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0973  */
    /* JADX WARN: Code duplicated, block: B:209:0x0991  */
    /* JADX WARN: Code duplicated, block: B:213:0x09a4  */
    /* JADX WARN: Code duplicated, block: B:216:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:217:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:220:0x0ae4  */
    /* JADX WARN: Code duplicated, block: B:221:0x0ae8  */
    /* JADX WARN: Code duplicated, block: B:223:0x0b09  */
    /* JADX WARN: Code duplicated, block: B:224:0x0b1b  */
    /* JADX WARN: Code duplicated, block: B:228:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:231:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:234:0x0bb7  */
    /* JADX WARN: Code duplicated, block: B:235:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:237:0x0bd0  */
    /* JADX WARN: Code duplicated, block: B:243:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:246:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:250:0x0c02 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:254:0x0c2c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0c39  */
    /* JADX WARN: Code duplicated, block: B:263:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:267:0x0c52 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0c78  */
    /* JADX WARN: Code duplicated, block: B:277:0x0c85  */
    /* JADX WARN: Code duplicated, block: B:280:0x0c91  */
    /* JADX WARN: Code duplicated, block: B:284:0x0c9e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:288:0x0cc4  */
    /* JADX WARN: Code duplicated, block: B:294:0x0cd1  */
    /* JADX WARN: Code duplicated, block: B:297:0x0cdd  */
    /* JADX WARN: Code duplicated, block: B:301:0x0cea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:305:0x0d10  */
    /* JADX WARN: Code duplicated, block: B:311:0x0d1d  */
    /* JADX WARN: Code duplicated, block: B:314:0x0d29  */
    /* JADX WARN: Code duplicated, block: B:318:0x0d36 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:323:0x0d71  */
    /* JADX WARN: Code duplicated, block: B:325:0x0d90  */
    /* JADX WARN: Code duplicated, block: B:326:0x0d9e  */
    /* JADX WARN: Code duplicated, block: B:328:0x0e07  */
    /* JADX WARN: Code duplicated, block: B:331:0x0e29  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ec  */
    public static final void ChatScreen(final ChatViewModel viewModel, final Function0<Unit> onNavigateBack, Composer $composer, final int $changed) {
        boolean z;
        Object value$iv;
        Object value$iv2;
        Object value$iv3;
        Object value$iv4;
        Object value$iv5;
        Object value$iv6;
        Object value$iv7;
        Object value$iv8;
        ChatScreenKt$ChatScreen$1$1 value$iv9;
        Function0<ComposeUiNode> function0;
        CompositionLocalMap localMap$iv$iv;
        MeasurePolicy measurePolicy$iv;
        MeasurePolicy measurePolicy$iv2;
        int compositeKeyHash$iv$iv;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> function1;
        Composer $this$Layout_u24lambda_u240$iv$iv;
        MeasurePolicy measurePolicy$iv3;
        ColumnScope $this$ChatScreen_u24lambda_u2459_u24lambda_u2441;
        final LanChatColors colors;
        String str;
        final ChatViewModel chatViewModel;
        boolean z2;
        final Context context;
        boolean invalid$iv;
        Object value$iv10;
        Message message;
        Object it$iv;
        final MutableState selectedMessage$delegate;
        Object value$iv11;
        VoiceCallState it;
        VoiceCallState call;
        boolean z3;
        boolean invalid$iv2;
        Object value$iv12;
        final MutableState pendingCallPermissionAction$delegate;
        boolean z4;
        boolean invalid$iv3;
        Object value$iv13;
        boolean z5;
        boolean invalid$iv4;
        Object value$iv14;
        boolean z6;
        boolean invalid$iv5;
        Object value$iv15;
        boolean z7;
        boolean invalid$iv6;
        Object value$iv16;
        Object it$iv2;
        Object value$iv17;
        int compositeKeyHash$iv$iv2;
        Function0<ComposeUiNode> constructor2;
        Composer $this$Layout_u24lambda_u240$iv$iv2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onNavigateBack, "onNavigateBack");
        Composer $composer2 = $composer.startRestartGroup(-1016814041);
        ComposerKt.sourceInformation($composer2, "C(ChatScreen)P(1)88@3997L7,89@4041L7,90@4088L37,91@4175L16,92@4229L30,93@4306L16,97@4479L31,98@4539L34,99@4607L42,100@4677L43,101@4760L42,105@4944L363,103@4840L467,115@5356L439,128@5934L767,126@5830L871,161@7550L23,165@7701L93,163@7604L190,172@7874L148,172@7844L178,179@8028L15820:ChatScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= ($changed & 8) == 0 ? $composer2.changed(viewModel) : $composer2.changedInstance(viewModel) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(onNavigateBack) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if (($dirty2 & 19) == 18 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            chatViewModel = viewModel;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1016814041, $dirty2, -1, "com.saketh.lanchat.ui.screens.ChatScreen (ChatScreen.kt:87)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final Context context2 = (Context) objConsume;
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            LanChatColors colors2 = (LanChatColors) objConsume2;
            final State messages$delegate = SnapshotStateKt.collectAsState(viewModel.getMessages(), CollectionsKt.emptyList(), null, $composer2, 48, 2);
            State isConnected$delegate = SnapshotStateKt.collectAsState(viewModel.isPeerConnected(), null, $composer2, 0, 1);
            final State contact$delegate = SnapshotStateKt.collectAsState(viewModel.getContact(), null, null, $composer2, 48, 2);
            State voiceCall$delegate = SnapshotStateKt.collectAsState(viewModel.getVoiceCallState(), null, $composer2, 0, 1);
            if (ChatScreen$lambda$2(contact$delegate) == null) {
                z = true;
            } else {
                ConversationEntity conversationEntityChatScreen$lambda$2 = ChatScreen$lambda$2(contact$delegate);
                if (Intrinsics.areEqual(conversationEntityChatScreen$lambda$2 != null ? conversationEntityChatScreen$lambda$2.getContactStatus() : null, "ACCEPTED")) {
                    z = true;
                } else {
                    z = false;
                }
            }
            boolean canCompose = z;
            ConversationEntity conversationEntityChatScreen$lambda$3 = ChatScreen$lambda$2(contact$delegate);
            boolean canAttach = Intrinsics.areEqual(conversationEntityChatScreen$lambda$3 != null ? conversationEntityChatScreen$lambda$3.getContactStatus() : null, "ACCEPTED");
            $composer2.startReplaceableGroup(758973026);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv3 = $composer2.rememberedValue();
            if (it$iv3 == Composer.INSTANCE.getEmpty()) {
                value$iv = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv3;
            }
            MutableState textInput$delegate = (MutableState) value$iv;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(758974949);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv4 = $composer2.rememberedValue();
            if (it$iv4 == Composer.INSTANCE.getEmpty()) {
                value$iv2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                $composer2.updateRememberedValue(value$iv2);
            } else {
                value$iv2 = it$iv4;
            }
            final MutableState showVerifyDialog$delegate = (MutableState) value$iv2;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(758977133);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv5 = $composer2.rememberedValue();
            if (it$iv5 == Composer.INSTANCE.getEmpty()) {
                value$iv3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv3);
            } else {
                value$iv3 = it$iv5;
            }
            final MutableState pendingFileAcceptance$delegate = (MutableState) value$iv3;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(758979374);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv6 = $composer2.rememberedValue();
            if (it$iv6 == Composer.INSTANCE.getEmpty()) {
                value$iv4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv4);
            } else {
                value$iv4 = it$iv6;
            }
            final MutableState selectedMessage$delegate2 = (MutableState) value$iv4;
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(758982029);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object value$iv18 = $composer2.rememberedValue();
            if (value$iv18 == Composer.INSTANCE.getEmpty()) {
                value$iv18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                $composer2.updateRememberedValue(value$iv18);
            }
            final MutableState pendingCallPermissionAction$delegate2 = (MutableState) value$iv18;
            $composer2.endReplaceableGroup();
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            $composer2.startReplaceableGroup(758988238);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv7 = (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(context2);
            Object it$iv7 = $composer2.rememberedValue();
            if (invalid$iv7 || it$iv7 == Composer.INSTANCE.getEmpty()) {
                value$iv5 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$20$lambda$19(viewModel, context2, pendingFileAcceptance$delegate, ((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv5);
            } else {
                value$iv5 = it$iv7;
            }
            $composer2.endReplaceableGroup();
            final ManagedActivityResultLauncher storagePermissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) value$iv5, $composer2, 0);
            $composer2.startReplaceableGroup(759001498);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv8 = $composer2.changedInstance(context2) | $composer2.changedInstance(storagePermissionLauncher) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv8 = $composer2.rememberedValue();
            if (invalid$iv8 || it$iv8 == Composer.INSTANCE.getEmpty()) {
                value$iv6 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$22$lambda$21(context2, storagePermissionLauncher, viewModel, pendingFileAcceptance$delegate, (String) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv6);
            } else {
                value$iv6 = it$iv8;
            }
            final Function1 acceptIncomingFile = (Function1) value$iv6;
            $composer2.endReplaceableGroup();
            ActivityResultContracts.RequestPermission requestPermission2 = new ActivityResultContracts.RequestPermission();
            $composer2.startReplaceableGroup(759020322);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv9 = (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(viewModel))) | $composer2.changedInstance(context2);
            Object it$iv9 = $composer2.rememberedValue();
            if (invalid$iv9 || it$iv9 == Composer.INSTANCE.getEmpty()) {
                value$iv7 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$26$lambda$25(viewModel, context2, pendingCallPermissionAction$delegate2, ((Boolean) obj).booleanValue());
                    }
                };
                $composer2.updateRememberedValue(value$iv7);
            } else {
                value$iv7 = it$iv9;
            }
            $composer2.endReplaceableGroup();
            final ManagedActivityResultLauncher callPermissionLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission2, (Function1) value$iv7, $composer2, 0);
            LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer2, 0, 3);
            ActivityResultContracts.GetContent getContent = new ActivityResultContracts.GetContent();
            $composer2.startReplaceableGroup(759076192);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv10 = ($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(viewModel));
            Object it$iv10 = $composer2.rememberedValue();
            if (invalid$iv10 || it$iv10 == Composer.INSTANCE.getEmpty()) {
                value$iv8 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$30$lambda$29(viewModel, (Uri) obj);
                    }
                };
                $composer2.updateRememberedValue(value$iv8);
            } else {
                value$iv8 = it$iv10;
            }
            $composer2.endReplaceableGroup();
            ManagedActivityResultLauncher filePickerLauncher = ActivityResultRegistryKt.rememberLauncherForActivityResult(getContent, (Function1) value$iv8, $composer2, 0);
            Integer numValueOf = Integer.valueOf(ChatScreen$lambda$0(messages$delegate).size());
            $composer2.startReplaceableGroup(759081783);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            boolean invalid$iv11 = $composer2.changed(messages$delegate) | $composer2.changed(listState) | (($dirty2 & 14) == 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(viewModel)));
            Object it$iv11 = $composer2.rememberedValue();
            if (invalid$iv11 || it$iv11 == Composer.INSTANCE.getEmpty()) {
                value$iv9 = new ChatScreenKt$ChatScreen$1$1(listState, viewModel, messages$delegate, null);
                $composer2.updateRememberedValue(value$iv9);
            } else {
                value$iv9 = it$iv11;
            }
            $composer2.endReplaceableGroup();
            EffectsKt.LaunchedEffect(numValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) value$iv9, $composer2, 0);
            Modifier modifier$iv = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), colors2.getBackgroundBrush(), null, 0.0f, 6, null)));
            $composer2.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            MeasurePolicy measurePolicy$iv4 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor3;
                $composer2.createNode(function0);
            } else {
                function0 = constructor3;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting()) {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
            } else {
                localMap$iv$iv = localMap$iv$iv2;
                measurePolicy$iv = measurePolicy$iv4;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i2 = ((0 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1089606354, "C186@8211L11252:ChatScreen.kt#2zhzo1");
                Modifier modifier$iv2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                $composer2.startReplaceableGroup(-483455358);
                ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
                int $changed$iv$iv2 = (6 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv3 = $composer2.getCurrentCompositionLocalMap();
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
                int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
                if (!($composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                $composer2.startReusableNode();
                if ($composer2.getInserting()) {
                    function1 = constructor;
                    $composer2.createNode(function1);
                } else {
                    function1 = constructor;
                    $composer2.useNode();
                }
                $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                    measurePolicy$iv3 = measurePolicy$iv2;
                } else {
                    measurePolicy$iv3 = measurePolicy$iv2;
                    if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                    }
                    function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    int i4 = ((6 >> 6) & 112) | 6;
                    $this$ChatScreen_u24lambda_u2459_u24lambda_u2441 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart($composer2, 634794608, "C187@8267L40,190@8351L3187:ChatScreen.kt#2zhzo1");
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer2, 6);
                    colors = colors2;
                    ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(5)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(26)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 2141877520, true, new ChatScreenKt$ChatScreen$2$1$1(onNavigateBack, context2, viewModel, callPermissionLauncher, isConnected$delegate, showVerifyDialog$delegate, colors2, pendingCallPermissionAction$delegate2)), $composer2, 1572870, 60);
                    if (ChatScreen$lambda$0(messages$delegate).isEmpty()) {
                        $composer2.startReplaceableGroup(637820393);
                        ComposerKt.sourceInformation($composer2, "269@11626L1848");
                        Modifier modifier$iv3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getCenter();
                        $composer2.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv5 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv3 = (48 << 3) & 112;
                        $composer2.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                        CompositionLocalMap localMap$iv$iv4 = $composer2.getCurrentCompositionLocalMap();
                        constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
                        int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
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
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                            $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                            $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash3);
                        }
                        function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
                        $composer2.startReplaceableGroup(2058660585);
                        int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i6 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer2, -1627003049, "C275@11844L1612:ChatScreen.kt#2zhzo1");
                        ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m6094constructorimpl(16)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1929734449, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C281@12099L1335:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1929734449, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:281)");
                                    }
                                    Modifier modifier$iv4 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16));
                                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                                    LanChatColors lanChatColors = colors;
                                    $composer3.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                    int $changed$iv$iv4 = (390 << 3) & 112;
                                    $composer3.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor4);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                                    $composer3.startReplaceableGroup(2058660585);
                                    int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i8 = ((390 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -58983913, "C285@12306L261,291@12596L40,292@12665L273,298@12967L40,299@13036L372:ChatScreen.kt#2zhzo1");
                                    IconKt.m1937Iconww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(32)), ColorKt.getAccentCyan(), $composer3, 432, 0);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("End-to-End Encrypted", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Messages and files stay exclusively on your local Wi-Fi. Zero internet or central servers.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5957boximpl(TextAlign.INSTANCE.m5964getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 130546);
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
                        }), $composer2, 1572870, 60);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        ComposerKt.sourceInformationMarkerEnd($composer2);
                        $composer2.endReplaceableGroup();
                        $composer2.endNode();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        $composer2.endReplaceableGroup();
                        chatViewModel = viewModel;
                        str = "CC(remember):ChatScreen.kt#9igjgp";
                        colors = colors;
                        context = context2;
                    } else {
                        $composer2.startReplaceableGroup(639695180);
                        ComposerKt.sourceInformation($composer2, "317@13900L1585,309@13512L1973");
                        Modifier modifierM564paddingVpY3zN4$default = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6094constructorimpl(2), 0.0f, 2, null);
                        PaddingValues paddingValuesM559PaddingValuesa9UjIt4$default = PaddingKt.m559PaddingValuesa9UjIt4$default(0.0f, Dp.m6094constructorimpl(12), 0.0f, Dp.m6094constructorimpl(18), 5, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_4 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                        $composer2.startReplaceableGroup(1821763218);
                        str = "CC(remember):ChatScreen.kt#9igjgp";
                        ComposerKt.sourceInformation($composer2, str);
                        boolean zChanged = $composer2.changed(messages$delegate);
                        if (($dirty2 & 14) != 4) {
                            if (($dirty2 & 8) != 0) {
                                chatViewModel = viewModel;
                                if ($composer2.changedInstance(chatViewModel)) {
                                }
                                context = context2;
                                invalid$iv = zChanged | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                                value$iv10 = $composer2.rememberedValue();
                                if (invalid$iv || value$iv10 == Composer.INSTANCE.getEmpty()) {
                                    value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                        }
                                    };
                                    $composer2.updateRememberedValue(value$iv10);
                                }
                                $composer2.endReplaceableGroup();
                                LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default, listState, paddingValuesM559PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                                $composer2.endReplaceableGroup();
                            } else {
                                chatViewModel = viewModel;
                            }
                            z2 = false;
                            context = context2;
                            invalid$iv = zChanged | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                            value$iv10 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            } else {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            }
                            $composer2.endReplaceableGroup();
                            LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default, listState, paddingValuesM559PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                            $composer2.endReplaceableGroup();
                        } else {
                            chatViewModel = viewModel;
                        }
                        z2 = true;
                        context = context2;
                        invalid$iv = zChanged | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                        value$iv10 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default, listState, paddingValuesM559PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM471spacedBy0680j_4, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                        $composer2.endReplaceableGroup();
                    }
                    if (canCompose) {
                        $composer2.startReplaceableGroup(1821843415);
                        ComposerKt.sourceInformation($composer2, "360@16359L3094");
                        ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(28)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1769215275, true, new ChatScreenKt$ChatScreen$2$1$5(filePickerLauncher, canAttach, colors, viewModel, textInput$delegate)), $composer2, 1572864, 60);
                        $composer2.endReplaceableGroup();
                    } else {
                        $composer2.startReplaceableGroup(641678250);
                        ComposerKt.sourceInformation($composer2, "345@15548L791");
                        ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -388350722, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                String str2;
                                ComposerKt.sourceInformation($composer3, "C349@15767L554:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-388350722, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:349)");
                                    }
                                    ConversationEntity conversationEntityChatScreen$lambda$4 = ChatScreenKt.ChatScreen$lambda$2(contact$delegate);
                                    String contactStatus = conversationEntityChatScreen$lambda$4 != null ? conversationEntityChatScreen$lambda$4.getContactStatus() : null;
                                    if (Intrinsics.areEqual(contactStatus, "PENDING")) {
                                        str2 = "Message request sent · waiting for " + chatViewModel.getPeerDisplayName() + " to accept";
                                    } else {
                                        str2 = Intrinsics.areEqual(contactStatus, "REQUESTED") ? "Accept this message request before replying" : "Messaging is blocked for this contact";
                                    }
                                    TextKt.m2464Text4IGK_g(str2, PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }), $composer2, 1572864, 60);
                        $composer2.endReplaceableGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    message = ChatScreen$lambda$14(selectedMessage$delegate2);
                    $composer2.startReplaceableGroup(1143874001);
                    ComposerKt.sourceInformation($composer2, "*433@19567L26,432@19519L1416");
                    if (message == null) {
                        long jM6544getCardBackground0d7_KjU = colors.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(1821943003);
                        ComposerKt.sourceInformation($composer2, str);
                        it$iv = $composer2.rememberedValue();
                        if (it$iv == Composer.INSTANCE.getEmpty()) {
                            selectedMessage$delegate = selectedMessage$delegate2;
                            value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda6
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$44$lambda$43$lambda$42(selectedMessage$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv11);
                        } else {
                            selectedMessage$delegate = selectedMessage$delegate2;
                            value$iv11 = it$iv;
                        }
                        $composer2.endReplaceableGroup();
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv11, ComposableLambdaKt.composableLambda($composer2, 249283207, true, new ChatScreenKt$ChatScreen$2$2$2(chatViewModel, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 247448841, true, new ChatScreenKt$ChatScreen$2$2$3(message, chatViewModel, selectedMessage$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 245614475, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$4
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C434@19621L51:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(245614475, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:434)");
                                }
                                TextKt.m2464Text4IGK_g("Delete message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, -1902786356, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$5
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C436@19721L192:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1902786356, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:436)");
                                    }
                                    TextKt.m2464Text4IGK_g("Delete this message from your phone, or remove it for everyone in this conversation.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                $composer3.skipToGroupEnd();
                            }
                        }), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                        Unit unit = Unit.INSTANCE;
                        Unit unit2 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceableGroup();
                    it = ChatScreen$lambda$3(voiceCall$delegate);
                    if (it == null && Intrinsics.areEqual(it.getPeerDeviceId(), viewModel.getPeerDeviceId())) {
                        call = it;
                    } else {
                        call = null;
                    }
                    $composer2.startReplaceableGroup(1143921955);
                    ComposerKt.sourceInformation($composer2, "*467@21119L35,468@21184L32,469@21242L28,470@21303L35,471@21374L38,465@21046L413");
                    if (call == null) {
                        pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                    } else {
                        $composer2.startReplaceableGroup(1821992676);
                        ComposerKt.sourceInformation($composer2, str);
                        boolean zChangedInstance = $composer2.changedInstance(context);
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatViewModel))) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        invalid$iv2 = zChangedInstance | z3 | $composer2.changedInstance(callPermissionLauncher);
                        Object it$iv12 = $composer2.rememberedValue();
                        if (!invalid$iv2 || it$iv12 == Composer.INSTANCE.getEmpty()) {
                            pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                            value$iv12 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$47$lambda$46(context, chatViewModel, callPermissionLauncher, pendingCallPermissionAction$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv12);
                        } else {
                            value$iv12 = it$iv12;
                            pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                        }
                        Function0 function2 = (Function0) value$iv12;
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(1821994753);
                        ComposerKt.sourceInformation($composer2, str);
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatViewModel))) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        invalid$iv3 = z4;
                        Object it$iv13 = $composer2.rememberedValue();
                        if (!invalid$iv3 || it$iv13 == Composer.INSTANCE.getEmpty()) {
                            value$iv13 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$49$lambda$48(chatViewModel);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv13);
                        } else {
                            value$iv13 = it$iv13;
                        }
                        Function0 function3 = (Function0) value$iv13;
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(1821996605);
                        ComposerKt.sourceInformation($composer2, str);
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatViewModel))) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        invalid$iv4 = z5;
                        Object it$iv14 = $composer2.rememberedValue();
                        if (!invalid$iv4 || it$iv14 == Composer.INSTANCE.getEmpty()) {
                            value$iv14 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$51$lambda$50(chatViewModel);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv14);
                        } else {
                            value$iv14 = it$iv14;
                        }
                        Function0 function4 = (Function0) value$iv14;
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(1821998564);
                        ComposerKt.sourceInformation($composer2, str);
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatViewModel))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        invalid$iv5 = z6;
                        Object it$iv15 = $composer2.rememberedValue();
                        if (!invalid$iv5 || it$iv15 == Composer.INSTANCE.getEmpty()) {
                            value$iv15 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda10
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$53$lambda$52(chatViewModel);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv15);
                        } else {
                            value$iv15 = it$iv15;
                        }
                        Function0 function5 = (Function0) value$iv15;
                        $composer2.endReplaceableGroup();
                        $composer2.startReplaceableGroup(1822000839);
                        ComposerKt.sourceInformation($composer2, str);
                        if (($dirty2 & 14) != 4 || (($dirty2 & 8) != 0 && $composer2.changedInstance(chatViewModel))) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        invalid$iv6 = z7;
                        Object it$iv16 = $composer2.rememberedValue();
                        if (!invalid$iv6 || it$iv16 == Composer.INSTANCE.getEmpty()) {
                            value$iv16 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda18
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$55$lambda$54(chatViewModel);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv16);
                        } else {
                            value$iv16 = it$iv16;
                        }
                        $composer2.endReplaceableGroup();
                        VoiceCallDialog(call, function2, function3, function4, function5, (Function0) value$iv16, colors, $composer2, 0);
                        Unit unit3 = Unit.INSTANCE;
                        Unit unit4 = Unit.INSTANCE;
                    }
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1143940293);
                    ComposerKt.sourceInformation($composer2, "479@21619L28,478@21571L2261");
                    if (ChatScreen$lambda$8(showVerifyDialog$delegate)) {
                        long jM6544getCardBackground0d7_KjU2 = colors.m6544getCardBackground0d7_KjU();
                        $composer2.startReplaceableGroup(1143940702);
                        ComposerKt.sourceInformation($composer2, str);
                        it$iv2 = $composer2.rememberedValue();
                        if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                            value$iv17 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda19
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$58$lambda$57(showVerifyDialog$delegate);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv17);
                        } else {
                            value$iv17 = it$iv2;
                        }
                        $composer2.endReplaceableGroup();
                        AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv17, ComposableLambdaKt.composableLambda($composer2, -188950866, true, new ChatScreenKt$ChatScreen$2$6(chatViewModel, showVerifyDialog$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 459641904, true, new ChatScreenKt$ChatScreen$2$7(showVerifyDialog$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 1108234674, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$8
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C480@21675L62:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                    $composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1108234674, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:480)");
                                }
                                TextKt.m2464Text4IGK_g("Encryption & Safety Number", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }), ComposableLambdaKt.composableLambda($composer2, -714952589, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$9
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                                invoke(composer, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer $composer3, int $changed2) {
                                ComposerKt.sourceInformation($composer3, "C482@21786L1400:ChatScreen.kt#2zhzo1");
                                if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-714952589, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:482)");
                                    }
                                    ChatViewModel chatViewModel2 = chatViewModel;
                                    LanChatColors lanChatColors = colors;
                                    $composer3.startReplaceableGroup(-483455358);
                                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                    Modifier modifier$iv4 = Modifier.INSTANCE;
                                    Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                    Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                    int $changed$iv$iv4 = (0 << 3) & 112;
                                    $composer3.startReplaceableGroup(-1323940314);
                                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                    int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                    CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
                                    int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
                                    if (!($composer3.getApplier() instanceof Applier)) {
                                        ComposablesKt.invalidApplier();
                                    }
                                    $composer3.startReusableNode();
                                    if ($composer3.getInserting()) {
                                        $composer3.createNode(constructor4);
                                    } else {
                                        $composer3.useNode();
                                    }
                                    Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                    if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                        $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                        $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
                                    }
                                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                                    $composer3.startReplaceableGroup(2058660585);
                                    int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
                                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                    ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                    int i8 = ((0 >> 6) & 112) | 6;
                                    ComposerKt.sourceInformationMarkerStart($composer3, -1617116126, "C483@21819L301,488@22145L41,490@22212L107,491@22344L294,499@22664L40,501@22730L107,502@22862L302:ChatScreen.kt#2zhzo1");
                                    TextKt.m2464Text4IGK_g("Compare these safety numbers with " + chatViewModel2.getPeerDisplayName() + " in person to verify you are communicating securely without interception:", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Peer Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                    TextKt.m2464Text4IGK_g(chatViewModel2.getPeerFingerprint(), (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
                                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                    TextKt.m2464Text4IGK_g("Your Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                    TextKt.m2464Text4IGK_g(chatViewModel2.getMyFingerprint(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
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
                        }), null, jM6544getCardBackground0d7_KjU2, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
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
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash2);
                function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i7 = ($changed$iv$iv$iv2 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i8 = ((6 >> 6) & 112) | 6;
                $this$ChatScreen_u24lambda_u2459_u24lambda_u2441 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 634794608, "C187@8267L40,190@8351L3187:ChatScreen.kt#2zhzo1");
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer2, 6);
                colors = colors2;
                ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(5)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(26)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 2141877520, true, new ChatScreenKt$ChatScreen$2$1$1(onNavigateBack, context2, viewModel, callPermissionLauncher, isConnected$delegate, showVerifyDialog$delegate, colors2, pendingCallPermissionAction$delegate2)), $composer2, 1572870, 60);
                if (ChatScreen$lambda$0(messages$delegate).isEmpty()) {
                    $composer2.startReplaceableGroup(637820393);
                    ComposerKt.sourceInformation($composer2, "269@11626L1848");
                    Modifier modifier$iv4 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv3 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv6 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv3, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv4 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv5 = $composer2.getCurrentCompositionLocalMap();
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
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
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash4);
                    function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i9 = ($changed$iv$iv$iv4 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    int i10 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1627003049, "C275@11844L1612:ChatScreen.kt#2zhzo1");
                    ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m6094constructorimpl(16)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1929734449, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C281@12099L1335:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1929734449, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:281)");
                                }
                                Modifier modifier$iv5 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16));
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getCenterHorizontally();
                                LanChatColors lanChatColors = colors;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv5 = (390 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor4);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                                }
                                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i11 = ($changed$iv$iv$iv5 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i12 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -58983913, "C285@12306L261,291@12596L40,292@12665L273,298@12967L40,299@13036L372:ChatScreen.kt#2zhzo1");
                                IconKt.m1937Iconww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(32)), ColorKt.getAccentCyan(), $composer3, 432, 0);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("End-to-End Encrypted", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Messages and files stay exclusively on your local Wi-Fi. Zero internet or central servers.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5957boximpl(TextAlign.INSTANCE.m5964getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 130546);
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
                    }), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    chatViewModel = viewModel;
                    str = "CC(remember):ChatScreen.kt#9igjgp";
                    colors = colors;
                    context = context2;
                } else {
                    $composer2.startReplaceableGroup(639695180);
                    ComposerKt.sourceInformation($composer2, "317@13900L1585,309@13512L1973");
                    Modifier modifierM564paddingVpY3zN4$default2 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6094constructorimpl(2), 0.0f, 2, null);
                    PaddingValues paddingValuesM559PaddingValuesa9UjIt4$default2 = PaddingKt.m559PaddingValuesa9UjIt4$default(0.0f, Dp.m6094constructorimpl(12), 0.0f, Dp.m6094constructorimpl(18), 5, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_5 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(1821763218);
                    str = "CC(remember):ChatScreen.kt#9igjgp";
                    ComposerKt.sourceInformation($composer2, str);
                    boolean zChanged2 = $composer2.changed(messages$delegate);
                    if (($dirty2 & 14) != 4) {
                        if (($dirty2 & 8) != 0) {
                            chatViewModel = viewModel;
                            if ($composer2.changedInstance(chatViewModel)) {
                            }
                            context = context2;
                            invalid$iv = zChanged2 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                            value$iv10 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            } else {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            }
                            $composer2.endReplaceableGroup();
                            LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default2, listState, paddingValuesM559PaddingValuesa9UjIt4$default2, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                            $composer2.endReplaceableGroup();
                        } else {
                            chatViewModel = viewModel;
                        }
                        z2 = false;
                        context = context2;
                        invalid$iv = zChanged2 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                        value$iv10 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default2, listState, paddingValuesM559PaddingValuesa9UjIt4$default2, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                        $composer2.endReplaceableGroup();
                    } else {
                        chatViewModel = viewModel;
                    }
                    z2 = true;
                    context = context2;
                    invalid$iv = zChanged2 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                    value$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default2, listState, paddingValuesM559PaddingValuesa9UjIt4$default2, false, horizontalOrVerticalM471spacedBy0680j_5, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                    $composer2.endReplaceableGroup();
                }
                if (canCompose) {
                    $composer2.startReplaceableGroup(641678250);
                    ComposerKt.sourceInformation($composer2, "345@15548L791");
                    ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -388350722, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            String str2;
                            ComposerKt.sourceInformation($composer3, "C349@15767L554:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-388350722, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:349)");
                                }
                                ConversationEntity conversationEntityChatScreen$lambda$4 = ChatScreenKt.ChatScreen$lambda$2(contact$delegate);
                                String contactStatus = conversationEntityChatScreen$lambda$4 != null ? conversationEntityChatScreen$lambda$4.getContactStatus() : null;
                                if (Intrinsics.areEqual(contactStatus, "PENDING")) {
                                    str2 = "Message request sent · waiting for " + chatViewModel.getPeerDisplayName() + " to accept";
                                } else {
                                    str2 = Intrinsics.areEqual(contactStatus, "REQUESTED") ? "Accept this message request before replying" : "Messaging is blocked for this contact";
                                }
                                TextKt.m2464Text4IGK_g(str2, PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), $composer2, 1572864, 60);
                    $composer2.endReplaceableGroup();
                } else {
                    $composer2.startReplaceableGroup(1821843415);
                    ComposerKt.sourceInformation($composer2, "360@16359L3094");
                    ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(28)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1769215275, true, new ChatScreenKt$ChatScreen$2$1$5(filePickerLauncher, canAttach, colors, viewModel, textInput$delegate)), $composer2, 1572864, 60);
                    $composer2.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                message = ChatScreen$lambda$14(selectedMessage$delegate2);
                $composer2.startReplaceableGroup(1143874001);
                ComposerKt.sourceInformation($composer2, "*433@19567L26,432@19519L1416");
                if (message == null) {
                    long jM6544getCardBackground0d7_KjU3 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(1821943003);
                    ComposerKt.sourceInformation($composer2, str);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        selectedMessage$delegate = selectedMessage$delegate2;
                        value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$44$lambda$43$lambda$42(selectedMessage$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        selectedMessage$delegate = selectedMessage$delegate2;
                        value$iv11 = it$iv;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv11, ComposableLambdaKt.composableLambda($composer2, 249283207, true, new ChatScreenKt$ChatScreen$2$2$2(chatViewModel, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 247448841, true, new ChatScreenKt$ChatScreen$2$2$3(message, chatViewModel, selectedMessage$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 245614475, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C434@19621L51:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(245614475, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:434)");
                            }
                            TextKt.m2464Text4IGK_g("Delete message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -1902786356, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C436@19721L192:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1902786356, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:436)");
                                }
                                TextKt.m2464Text4IGK_g("Delete this message from your phone, or remove it for everyone in this conversation.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), null, jM6544getCardBackground0d7_KjU3, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    Unit unit5 = Unit.INSTANCE;
                    Unit unit6 = Unit.INSTANCE;
                }
                $composer2.endReplaceableGroup();
                it = ChatScreen$lambda$3(voiceCall$delegate);
                if (it == null) {
                    call = null;
                } else {
                    call = null;
                }
                $composer2.startReplaceableGroup(1143921955);
                ComposerKt.sourceInformation($composer2, "*467@21119L35,468@21184L32,469@21242L28,470@21303L35,471@21374L38,465@21046L413");
                if (call == null) {
                    pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                } else {
                    $composer2.startReplaceableGroup(1821992676);
                    ComposerKt.sourceInformation($composer2, str);
                    boolean zChangedInstance2 = $composer2.changedInstance(context);
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = zChangedInstance2 | z3 | $composer2.changedInstance(callPermissionLauncher);
                    Object it$iv17 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                    }
                    pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                    value$iv12 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$47$lambda$46(context, chatViewModel, callPermissionLauncher, pendingCallPermissionAction$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    Function0 function6 = (Function0) value$iv12;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821994753);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    invalid$iv3 = z4;
                    Object it$iv18 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv13 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$49$lambda$48(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    Function0 function7 = (Function0) value$iv13;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821996605);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    invalid$iv4 = z5;
                    Object it$iv19 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                    }
                    value$iv14 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$51$lambda$50(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    Function0 function8 = (Function0) value$iv14;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821998564);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    invalid$iv5 = z6;
                    Object it$iv110 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                    }
                    value$iv15 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$53$lambda$52(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    Function0 function9 = (Function0) value$iv15;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1822000839);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    invalid$iv6 = z7;
                    Object it$iv111 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                    }
                    value$iv16 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$55$lambda$54(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    $composer2.endReplaceableGroup();
                    VoiceCallDialog(call, function6, function7, function8, function9, (Function0) value$iv16, colors, $composer2, 0);
                    Unit unit7 = Unit.INSTANCE;
                    Unit unit8 = Unit.INSTANCE;
                }
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1143940293);
                ComposerKt.sourceInformation($composer2, "479@21619L28,478@21571L2261");
                if (ChatScreen$lambda$8(showVerifyDialog$delegate)) {
                    long jM6544getCardBackground0d7_KjU4 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(1143940702);
                    ComposerKt.sourceInformation($composer2, str);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv17 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$58$lambda$57(showVerifyDialog$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv17);
                    } else {
                        value$iv17 = it$iv2;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv17, ComposableLambdaKt.composableLambda($composer2, -188950866, true, new ChatScreenKt$ChatScreen$2$6(chatViewModel, showVerifyDialog$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 459641904, true, new ChatScreenKt$ChatScreen$2$7(showVerifyDialog$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 1108234674, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C480@21675L62:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1108234674, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:480)");
                            }
                            TextKt.m2464Text4IGK_g("Encryption & Safety Number", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -714952589, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C482@21786L1400:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-714952589, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:482)");
                                }
                                ChatViewModel chatViewModel2 = chatViewModel;
                                LanChatColors lanChatColors = colors;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Modifier modifier$iv5 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv7 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv5 = (0 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                                int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor4);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash5);
                                }
                                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i11 = ($changed$iv$iv$iv5 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i12 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1617116126, "C483@21819L301,488@22145L41,490@22212L107,491@22344L294,499@22664L40,501@22730L107,502@22862L302:ChatScreen.kt#2zhzo1");
                                TextKt.m2464Text4IGK_g("Compare these safety numbers with " + chatViewModel2.getPeerDisplayName() + " in person to verify you are communicating securely without interception:", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Peer Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                TextKt.m2464Text4IGK_g(chatViewModel2.getPeerFingerprint(), (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Your Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                TextKt.m2464Text4IGK_g(chatViewModel2.getMyFingerprint(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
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
                    }), null, jM6544getCardBackground0d7_KjU4, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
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
            $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
            $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash);
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i11 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            int i12 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1089606354, "C186@8211L11252:ChatScreen.kt#2zhzo1");
            Modifier modifier$iv5 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            $composer2.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer2, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            measurePolicy$iv2 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer2, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv5 = (6 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv6 = $composer2.getCurrentCompositionLocalMap();
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
            int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function1 = constructor;
                $composer2.createNode(function1);
            } else {
                function1 = constructor;
                $composer2.useNode();
            }
            $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                measurePolicy$iv3 = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i13 = ($changed$iv$iv$iv5 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                int i14 = ((6 >> 6) & 112) | 6;
                $this$ChatScreen_u24lambda_u2459_u24lambda_u2441 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart($composer2, 634794608, "C187@8267L40,190@8351L3187:ChatScreen.kt#2zhzo1");
                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer2, 6);
                colors = colors2;
                ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(5)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(26)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 2141877520, true, new ChatScreenKt$ChatScreen$2$1$1(onNavigateBack, context2, viewModel, callPermissionLauncher, isConnected$delegate, showVerifyDialog$delegate, colors2, pendingCallPermissionAction$delegate2)), $composer2, 1572870, 60);
                if (ChatScreen$lambda$0(messages$delegate).isEmpty()) {
                    $composer2.startReplaceableGroup(637820393);
                    ComposerKt.sourceInformation($composer2, "269@11626L1848");
                    Modifier modifier$iv6 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment contentAlignment$iv4 = Alignment.INSTANCE.getCenter();
                    $composer2.startReplaceableGroup(733328855);
                    ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicy$iv7 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv4, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                    int $changed$iv$iv6 = (48 << 3) & 112;
                    $composer2.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                    CompositionLocalMap localMap$iv$iv7 = $composer2.getCurrentCompositionLocalMap();
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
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
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                    }
                    $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                    $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash6);
                    function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                    $composer2.startReplaceableGroup(2058660585);
                    int i15 = ($changed$iv$iv$iv6 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                    int i16 = ((48 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer2, -1627003049, "C275@11844L1612:ChatScreen.kt#2zhzo1");
                    ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m6094constructorimpl(16)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1929734449, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$2$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C281@12099L1335:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1929734449, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:281)");
                                }
                                Modifier modifier$iv7 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16));
                                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                                LanChatColors lanChatColors = colors;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                                int $changed$iv$iv7 = (390 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor4);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash7);
                                }
                                function3ModifierMaterializerOf7.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv7 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i17 = ($changed$iv$iv$iv7 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i18 = ((390 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -58983913, "C285@12306L261,291@12596L40,292@12665L273,298@12967L40,299@13036L372:ChatScreen.kt#2zhzo1");
                                IconKt.m1937Iconww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(32)), ColorKt.getAccentCyan(), $composer3, 432, 0);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("End-to-End Encrypted", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Messages and files stay exclusively on your local Wi-Fi. Zero internet or central servers.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5957boximpl(TextAlign.INSTANCE.m5964getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 130546);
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
                    }), $composer2, 1572870, 60);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $composer2.endReplaceableGroup();
                    $composer2.endNode();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    $composer2.endReplaceableGroup();
                    chatViewModel = viewModel;
                    str = "CC(remember):ChatScreen.kt#9igjgp";
                    colors = colors;
                    context = context2;
                } else {
                    $composer2.startReplaceableGroup(639695180);
                    ComposerKt.sourceInformation($composer2, "317@13900L1585,309@13512L1973");
                    Modifier modifierM564paddingVpY3zN4$default3 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6094constructorimpl(2), 0.0f, 2, null);
                    PaddingValues paddingValuesM559PaddingValuesa9UjIt4$default3 = PaddingKt.m559PaddingValuesa9UjIt4$default(0.0f, Dp.m6094constructorimpl(12), 0.0f, Dp.m6094constructorimpl(18), 5, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_6 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                    $composer2.startReplaceableGroup(1821763218);
                    str = "CC(remember):ChatScreen.kt#9igjgp";
                    ComposerKt.sourceInformation($composer2, str);
                    boolean zChanged3 = $composer2.changed(messages$delegate);
                    if (($dirty2 & 14) != 4) {
                        if (($dirty2 & 8) != 0) {
                            chatViewModel = viewModel;
                            if ($composer2.changedInstance(chatViewModel)) {
                            }
                            context = context2;
                            invalid$iv = zChanged3 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                            value$iv10 = $composer2.rememberedValue();
                            if (invalid$iv) {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            } else {
                                value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                    }
                                };
                                $composer2.updateRememberedValue(value$iv10);
                            }
                            $composer2.endReplaceableGroup();
                            LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default3, listState, paddingValuesM559PaddingValuesa9UjIt4$default3, false, horizontalOrVerticalM471spacedBy0680j_6, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                            $composer2.endReplaceableGroup();
                        } else {
                            chatViewModel = viewModel;
                        }
                        z2 = false;
                        context = context2;
                        invalid$iv = zChanged3 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                        value$iv10 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default3, listState, paddingValuesM559PaddingValuesa9UjIt4$default3, false, horizontalOrVerticalM471spacedBy0680j_6, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                        $composer2.endReplaceableGroup();
                    } else {
                        chatViewModel = viewModel;
                    }
                    z2 = true;
                    context = context2;
                    invalid$iv = zChanged3 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                    value$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default3, listState, paddingValuesM559PaddingValuesa9UjIt4$default3, false, horizontalOrVerticalM471spacedBy0680j_6, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                    $composer2.endReplaceableGroup();
                }
                if (canCompose) {
                    $composer2.startReplaceableGroup(641678250);
                    ComposerKt.sourceInformation($composer2, "345@15548L791");
                    ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -388350722, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            String str2;
                            ComposerKt.sourceInformation($composer3, "C349@15767L554:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-388350722, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:349)");
                                }
                                ConversationEntity conversationEntityChatScreen$lambda$4 = ChatScreenKt.ChatScreen$lambda$2(contact$delegate);
                                String contactStatus = conversationEntityChatScreen$lambda$4 != null ? conversationEntityChatScreen$lambda$4.getContactStatus() : null;
                                if (Intrinsics.areEqual(contactStatus, "PENDING")) {
                                    str2 = "Message request sent · waiting for " + chatViewModel.getPeerDisplayName() + " to accept";
                                } else {
                                    str2 = Intrinsics.areEqual(contactStatus, "REQUESTED") ? "Accept this message request before replying" : "Messaging is blocked for this contact";
                                }
                                TextKt.m2464Text4IGK_g(str2, PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), $composer2, 1572864, 60);
                    $composer2.endReplaceableGroup();
                } else {
                    $composer2.startReplaceableGroup(1821843415);
                    ComposerKt.sourceInformation($composer2, "360@16359L3094");
                    ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(28)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1769215275, true, new ChatScreenKt$ChatScreen$2$1$5(filePickerLauncher, canAttach, colors, viewModel, textInput$delegate)), $composer2, 1572864, 60);
                    $composer2.endReplaceableGroup();
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                message = ChatScreen$lambda$14(selectedMessage$delegate2);
                $composer2.startReplaceableGroup(1143874001);
                ComposerKt.sourceInformation($composer2, "*433@19567L26,432@19519L1416");
                if (message == null) {
                    long jM6544getCardBackground0d7_KjU5 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(1821943003);
                    ComposerKt.sourceInformation($composer2, str);
                    it$iv = $composer2.rememberedValue();
                    if (it$iv == Composer.INSTANCE.getEmpty()) {
                        selectedMessage$delegate = selectedMessage$delegate2;
                        value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$44$lambda$43$lambda$42(selectedMessage$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv11);
                    } else {
                        selectedMessage$delegate = selectedMessage$delegate2;
                        value$iv11 = it$iv;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv11, ComposableLambdaKt.composableLambda($composer2, 249283207, true, new ChatScreenKt$ChatScreen$2$2$2(chatViewModel, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 247448841, true, new ChatScreenKt$ChatScreen$2$2$3(message, chatViewModel, selectedMessage$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 245614475, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$4
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C434@19621L51:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(245614475, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:434)");
                            }
                            TextKt.m2464Text4IGK_g("Delete message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -1902786356, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C436@19721L192:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1902786356, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:436)");
                                }
                                TextKt.m2464Text4IGK_g("Delete this message from your phone, or remove it for everyone in this conversation.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                    return;
                                }
                                return;
                            }
                            $composer3.skipToGroupEnd();
                        }
                    }), null, jM6544getCardBackground0d7_KjU5, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                    Unit unit9 = Unit.INSTANCE;
                    Unit unit10 = Unit.INSTANCE;
                }
                $composer2.endReplaceableGroup();
                it = ChatScreen$lambda$3(voiceCall$delegate);
                if (it == null) {
                    call = null;
                } else {
                    call = null;
                }
                $composer2.startReplaceableGroup(1143921955);
                ComposerKt.sourceInformation($composer2, "*467@21119L35,468@21184L32,469@21242L28,470@21303L35,471@21374L38,465@21046L413");
                if (call == null) {
                    pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                } else {
                    $composer2.startReplaceableGroup(1821992676);
                    ComposerKt.sourceInformation($composer2, str);
                    boolean zChangedInstance3 = $composer2.changedInstance(context);
                    if (($dirty2 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    invalid$iv2 = zChangedInstance3 | z3 | $composer2.changedInstance(callPermissionLauncher);
                    Object it$iv112 = $composer2.rememberedValue();
                    if (invalid$iv2) {
                    }
                    pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                    value$iv12 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$47$lambda$46(context, chatViewModel, callPermissionLauncher, pendingCallPermissionAction$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv12);
                    Function0 function10 = (Function0) value$iv12;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821994753);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z4 = true;
                    } else {
                        z4 = true;
                    }
                    invalid$iv3 = z4;
                    Object it$iv113 = $composer2.rememberedValue();
                    if (invalid$iv3) {
                    }
                    value$iv13 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$49$lambda$48(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv13);
                    Function0 function11 = (Function0) value$iv13;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821996605);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    invalid$iv4 = z5;
                    Object it$iv114 = $composer2.rememberedValue();
                    if (invalid$iv4) {
                    }
                    value$iv14 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$51$lambda$50(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv14);
                    Function0 function12 = (Function0) value$iv14;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1821998564);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    invalid$iv5 = z6;
                    Object it$iv115 = $composer2.rememberedValue();
                    if (invalid$iv5) {
                    }
                    value$iv15 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$53$lambda$52(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv15);
                    Function0 function13 = (Function0) value$iv15;
                    $composer2.endReplaceableGroup();
                    $composer2.startReplaceableGroup(1822000839);
                    ComposerKt.sourceInformation($composer2, str);
                    if (($dirty2 & 14) != 4) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    invalid$iv6 = z7;
                    Object it$iv116 = $composer2.rememberedValue();
                    if (invalid$iv6) {
                    }
                    value$iv16 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$55$lambda$54(chatViewModel);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv16);
                    $composer2.endReplaceableGroup();
                    VoiceCallDialog(call, function10, function11, function12, function13, (Function0) value$iv16, colors, $composer2, 0);
                    Unit unit11 = Unit.INSTANCE;
                    Unit unit12 = Unit.INSTANCE;
                }
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1143940293);
                ComposerKt.sourceInformation($composer2, "479@21619L28,478@21571L2261");
                if (ChatScreen$lambda$8(showVerifyDialog$delegate)) {
                    long jM6544getCardBackground0d7_KjU6 = colors.m6544getCardBackground0d7_KjU();
                    $composer2.startReplaceableGroup(1143940702);
                    ComposerKt.sourceInformation($composer2, str);
                    it$iv2 = $composer2.rememberedValue();
                    if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                        value$iv17 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$58$lambda$57(showVerifyDialog$delegate);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv17);
                    } else {
                        value$iv17 = it$iv2;
                    }
                    $composer2.endReplaceableGroup();
                    AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv17, ComposableLambdaKt.composableLambda($composer2, -188950866, true, new ChatScreenKt$ChatScreen$2$6(chatViewModel, showVerifyDialog$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 459641904, true, new ChatScreenKt$ChatScreen$2$7(showVerifyDialog$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 1108234674, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$8
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C480@21675L62:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                                $composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1108234674, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:480)");
                            }
                            TextKt.m2464Text4IGK_g("Encryption & Safety Number", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }), ComposableLambdaKt.composableLambda($composer2, -714952589, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$9
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                            invoke(composer, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer $composer3, int $changed2) {
                            ComposerKt.sourceInformation($composer3, "C482@21786L1400:ChatScreen.kt#2zhzo1");
                            if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-714952589, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:482)");
                                }
                                ChatViewModel chatViewModel2 = chatViewModel;
                                LanChatColors lanChatColors = colors;
                                $composer3.startReplaceableGroup(-483455358);
                                ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                                Modifier modifier$iv7 = Modifier.INSTANCE;
                                Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                                Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                                MeasurePolicy measurePolicy$iv8 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv7 = (0 << 3) & 112;
                                $composer3.startReplaceableGroup(-1323940314);
                                ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                                int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                                CompositionLocalMap localMap$iv$iv8 = $composer3.getCurrentCompositionLocalMap();
                                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 9) & 7168) | 6;
                                if (!($composer3.getApplier() instanceof Applier)) {
                                    ComposablesKt.invalidApplier();
                                }
                                $composer3.startReusableNode();
                                if ($composer3.getInserting()) {
                                    $composer3.createNode(constructor4);
                                } else {
                                    $composer3.useNode();
                                }
                                Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                                if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                    $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                    $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash7);
                                }
                                function3ModifierMaterializerOf7.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv7 >> 3) & 112));
                                $composer3.startReplaceableGroup(2058660585);
                                int i17 = ($changed$iv$iv$iv7 >> 9) & 14;
                                ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                int i18 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -1617116126, "C483@21819L301,488@22145L41,490@22212L107,491@22344L294,499@22664L40,501@22730L107,502@22862L302:ChatScreen.kt#2zhzo1");
                                TextKt.m2464Text4IGK_g("Compare these safety numbers with " + chatViewModel2.getPeerDisplayName() + " in person to verify you are communicating securely without interception:", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Peer Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                TextKt.m2464Text4IGK_g(chatViewModel2.getPeerFingerprint(), (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
                                SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                                TextKt.m2464Text4IGK_g("Your Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                                TextKt.m2464Text4IGK_g(chatViewModel2.getMyFingerprint(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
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
                    }), null, jM6544getCardBackground0d7_KjU6, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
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
                measurePolicy$iv3 = measurePolicy$iv2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash5);
            function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i17 = ($changed$iv$iv$iv5 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            int i18 = ((6 >> 6) & 112) | 6;
            $this$ChatScreen_u24lambda_u2459_u24lambda_u2441 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer2, 634794608, "C187@8267L40,190@8351L3187:ChatScreen.kt#2zhzo1");
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer2, 6);
            colors = colors2;
            ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(5)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(26)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, 2141877520, true, new ChatScreenKt$ChatScreen$2$1$1(onNavigateBack, context2, viewModel, callPermissionLauncher, isConnected$delegate, showVerifyDialog$delegate, colors2, pendingCallPermissionAction$delegate2)), $composer2, 1572870, 60);
            if (ChatScreen$lambda$0(messages$delegate).isEmpty()) {
                $composer2.startReplaceableGroup(637820393);
                ComposerKt.sourceInformation($composer2, "269@11626L1848");
                Modifier modifier$iv7 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Alignment contentAlignment$iv5 = Alignment.INSTANCE.getCenter();
                $composer2.startReplaceableGroup(733328855);
                ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                MeasurePolicy measurePolicy$iv8 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv5, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                int $changed$iv$iv7 = (48 << 3) & 112;
                $composer2.startReplaceableGroup(-1323940314);
                ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
                CompositionLocalMap localMap$iv$iv8 = $composer2.getCurrentCompositionLocalMap();
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf7 = LayoutKt.modifierMaterializerOf(modifier$iv7);
                int $changed$iv$iv$iv7 = (($changed$iv$iv7 << 9) & 7168) | 6;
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
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash7 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (!$this$Layout_u24lambda_u240$iv$iv2.getInserting()) {
                }
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash7);
                function3ModifierMaterializerOf7.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv7 >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i19 = ($changed$iv$iv$iv7 >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                int i110 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1627003049, "C275@11844L1612:ChatScreen.kt#2zhzo1");
                ComponentsKt.m6463GlassCardafqeVBk(PaddingKt.m562padding3ABfNKs(SizeKt.fillMaxWidth(Modifier.INSTANCE, 0.85f), Dp.m6094constructorimpl(16)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1929734449, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C281@12099L1335:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1929734449, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:281)");
                            }
                            Modifier modifier$iv8 = PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16));
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getCenterHorizontally();
                            LanChatColors lanChatColors = colors;
                            $composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((390 >> 3) & 14) | ((390 >> 3) & 112));
                            int $changed$iv$iv8 = (390 << 3) & 112;
                            $composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv8);
                            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                $composer3.createNode(constructor4);
                            } else {
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash8);
                            }
                            function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                            $composer3.startReplaceableGroup(2058660585);
                            int i111 = ($changed$iv$iv$iv8 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i112 = ((390 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -58983913, "C285@12306L261,291@12596L40,292@12665L273,298@12967L40,299@13036L372:ChatScreen.kt#2zhzo1");
                            IconKt.m1937Iconww6aTOc(LockKt.getLock(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(32)), ColorKt.getAccentCyan(), $composer3, 432, 0);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                            TextKt.m2464Text4IGK_g("End-to-End Encrypted", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                            TextKt.m2464Text4IGK_g("Messages and files stay exclusively on your local Wi-Fi. Zero internet or central servers.", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m5957boximpl(TextAlign.INSTANCE.m5964getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 130546);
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
                }), $composer2, 1572870, 60);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                chatViewModel = viewModel;
                str = "CC(remember):ChatScreen.kt#9igjgp";
                colors = colors;
                context = context2;
            } else {
                $composer2.startReplaceableGroup(639695180);
                ComposerKt.sourceInformation($composer2, "317@13900L1585,309@13512L1973");
                Modifier modifierM564paddingVpY3zN4$default4 = PaddingKt.m564paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$ChatScreen_u24lambda_u2459_u24lambda_u2441, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null), Dp.m6094constructorimpl(2), 0.0f, 2, null);
                PaddingValues paddingValuesM559PaddingValuesa9UjIt4$default4 = PaddingKt.m559PaddingValuesa9UjIt4$default(0.0f, Dp.m6094constructorimpl(12), 0.0f, Dp.m6094constructorimpl(18), 5, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM471spacedBy0680j_7 = Arrangement.INSTANCE.m471spacedBy0680j_4(Dp.m6094constructorimpl(8));
                $composer2.startReplaceableGroup(1821763218);
                str = "CC(remember):ChatScreen.kt#9igjgp";
                ComposerKt.sourceInformation($composer2, str);
                boolean zChanged4 = $composer2.changed(messages$delegate);
                if (($dirty2 & 14) != 4) {
                    if (($dirty2 & 8) != 0) {
                        chatViewModel = viewModel;
                        if ($composer2.changedInstance(chatViewModel)) {
                        }
                        context = context2;
                        invalid$iv = zChanged4 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                        value$iv10 = $composer2.rememberedValue();
                        if (invalid$iv) {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        } else {
                            value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                                }
                            };
                            $composer2.updateRememberedValue(value$iv10);
                        }
                        $composer2.endReplaceableGroup();
                        LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default4, listState, paddingValuesM559PaddingValuesa9UjIt4$default4, false, horizontalOrVerticalM471spacedBy0680j_7, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                        $composer2.endReplaceableGroup();
                    } else {
                        chatViewModel = viewModel;
                    }
                    z2 = false;
                    context = context2;
                    invalid$iv = zChanged4 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                    value$iv10 = $composer2.rememberedValue();
                    if (invalid$iv) {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    } else {
                        value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                            }
                        };
                        $composer2.updateRememberedValue(value$iv10);
                    }
                    $composer2.endReplaceableGroup();
                    LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default4, listState, paddingValuesM559PaddingValuesa9UjIt4$default4, false, horizontalOrVerticalM471spacedBy0680j_7, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                    $composer2.endReplaceableGroup();
                } else {
                    chatViewModel = viewModel;
                }
                z2 = true;
                context = context2;
                invalid$iv = zChanged4 | z2 | $composer2.changed(acceptIncomingFile) | $composer2.changedInstance(context);
                value$iv10 = $composer2.rememberedValue();
                if (invalid$iv) {
                    value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                } else {
                    value$iv10 = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(messages$delegate, viewModel, acceptIncomingFile, context, selectedMessage$delegate2, (LazyListScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv10);
                }
                $composer2.endReplaceableGroup();
                LazyDslKt.LazyColumn(modifierM564paddingVpY3zN4$default4, listState, paddingValuesM559PaddingValuesa9UjIt4$default4, false, horizontalOrVerticalM471spacedBy0680j_7, null, null, false, (Function1) value$iv10, $composer2, 24960, 232);
                $composer2.endReplaceableGroup();
            }
            if (canCompose) {
                $composer2.startReplaceableGroup(641678250);
                ComposerKt.sourceInformation($composer2, "345@15548L791");
                ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(12), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(18)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -388350722, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        String str2;
                        ComposerKt.sourceInformation($composer3, "C349@15767L554:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-388350722, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:349)");
                            }
                            ConversationEntity conversationEntityChatScreen$lambda$4 = ChatScreenKt.ChatScreen$lambda$2(contact$delegate);
                            String contactStatus = conversationEntityChatScreen$lambda$4 != null ? conversationEntityChatScreen$lambda$4.getContactStatus() : null;
                            if (Intrinsics.areEqual(contactStatus, "PENDING")) {
                                str2 = "Message request sent · waiting for " + chatViewModel.getPeerDisplayName() + " to accept";
                            } else {
                                str2 = Intrinsics.areEqual(contactStatus, "REQUESTED") ? "Accept this message request before replying" : "Messaging is blocked for this contact";
                            }
                            TextKt.m2464Text4IGK_g(str2, PaddingKt.m562padding3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(16)), colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3120, 0, 131056);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }), $composer2, 1572864, 60);
                $composer2.endReplaceableGroup();
            } else {
                $composer2.startReplaceableGroup(1821843415);
                ComposerKt.sourceInformation($composer2, "360@16359L3094");
                ComponentsKt.m6463GlassCardafqeVBk(WindowInsetsPadding_androidKt.navigationBarsPadding(PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(8))), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(28)), 0L, 0L, 0.0f, null, ComposableLambdaKt.composableLambda($composer2, -1769215275, true, new ChatScreenKt$ChatScreen$2$1$5(filePickerLauncher, canAttach, colors, viewModel, textInput$delegate)), $composer2, 1572864, 60);
                $composer2.endReplaceableGroup();
            }
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            message = ChatScreen$lambda$14(selectedMessage$delegate2);
            $composer2.startReplaceableGroup(1143874001);
            ComposerKt.sourceInformation($composer2, "*433@19567L26,432@19519L1416");
            if (message == null) {
                long jM6544getCardBackground0d7_KjU7 = colors.m6544getCardBackground0d7_KjU();
                $composer2.startReplaceableGroup(1821943003);
                ComposerKt.sourceInformation($composer2, str);
                it$iv = $composer2.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    selectedMessage$delegate = selectedMessage$delegate2;
                    value$iv11 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$44$lambda$43$lambda$42(selectedMessage$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv11);
                } else {
                    selectedMessage$delegate = selectedMessage$delegate2;
                    value$iv11 = it$iv;
                }
                $composer2.endReplaceableGroup();
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv11, ComposableLambdaKt.composableLambda($composer2, 249283207, true, new ChatScreenKt$ChatScreen$2$2$2(chatViewModel, message, selectedMessage$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 247448841, true, new ChatScreenKt$ChatScreen$2$2$3(message, chatViewModel, selectedMessage$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 245614475, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$4
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C434@19621L51:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(245614475, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:434)");
                        }
                        TextKt.m2464Text4IGK_g("Delete message?", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, -1902786356, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$2$5
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C436@19721L192:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1902786356, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:436)");
                            }
                            TextKt.m2464Text4IGK_g("Delete this message from your phone, or remove it for everyone in this conversation.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                                return;
                            }
                            return;
                        }
                        $composer3.skipToGroupEnd();
                    }
                }), null, jM6544getCardBackground0d7_KjU7, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
                Unit unit13 = Unit.INSTANCE;
                Unit unit14 = Unit.INSTANCE;
            }
            $composer2.endReplaceableGroup();
            it = ChatScreen$lambda$3(voiceCall$delegate);
            if (it == null) {
                call = null;
            } else {
                call = null;
            }
            $composer2.startReplaceableGroup(1143921955);
            ComposerKt.sourceInformation($composer2, "*467@21119L35,468@21184L32,469@21242L28,470@21303L35,471@21374L38,465@21046L413");
            if (call == null) {
                pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
            } else {
                $composer2.startReplaceableGroup(1821992676);
                ComposerKt.sourceInformation($composer2, str);
                boolean zChangedInstance4 = $composer2.changedInstance(context);
                if (($dirty2 & 14) != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                invalid$iv2 = zChangedInstance4 | z3 | $composer2.changedInstance(callPermissionLauncher);
                Object it$iv117 = $composer2.rememberedValue();
                if (invalid$iv2) {
                }
                pendingCallPermissionAction$delegate = pendingCallPermissionAction$delegate2;
                value$iv12 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$47$lambda$46(context, chatViewModel, callPermissionLauncher, pendingCallPermissionAction$delegate);
                    }
                };
                $composer2.updateRememberedValue(value$iv12);
                Function0 function14 = (Function0) value$iv12;
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1821994753);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 14) != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                invalid$iv3 = z4;
                Object it$iv118 = $composer2.rememberedValue();
                if (invalid$iv3) {
                }
                value$iv13 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$49$lambda$48(chatViewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv13);
                Function0 function15 = (Function0) value$iv13;
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1821996605);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 14) != 4) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                invalid$iv4 = z5;
                Object it$iv119 = $composer2.rememberedValue();
                if (invalid$iv4) {
                }
                value$iv14 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$51$lambda$50(chatViewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv14);
                Function0 function16 = (Function0) value$iv14;
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1821998564);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 14) != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                invalid$iv5 = z6;
                Object it$iv1110 = $composer2.rememberedValue();
                if (invalid$iv5) {
                }
                value$iv15 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$53$lambda$52(chatViewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv15);
                Function0 function17 = (Function0) value$iv15;
                $composer2.endReplaceableGroup();
                $composer2.startReplaceableGroup(1822000839);
                ComposerKt.sourceInformation($composer2, str);
                if (($dirty2 & 14) != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                invalid$iv6 = z7;
                Object it$iv1111 = $composer2.rememberedValue();
                if (invalid$iv6) {
                }
                value$iv16 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$59$lambda$56$lambda$55$lambda$54(chatViewModel);
                    }
                };
                $composer2.updateRememberedValue(value$iv16);
                $composer2.endReplaceableGroup();
                VoiceCallDialog(call, function14, function15, function16, function17, (Function0) value$iv16, colors, $composer2, 0);
                Unit unit15 = Unit.INSTANCE;
                Unit unit16 = Unit.INSTANCE;
            }
            $composer2.endReplaceableGroup();
            $composer2.startReplaceableGroup(1143940293);
            ComposerKt.sourceInformation($composer2, "479@21619L28,478@21571L2261");
            if (ChatScreen$lambda$8(showVerifyDialog$delegate)) {
                long jM6544getCardBackground0d7_KjU8 = colors.m6544getCardBackground0d7_KjU();
                $composer2.startReplaceableGroup(1143940702);
                ComposerKt.sourceInformation($composer2, str);
                it$iv2 = $composer2.rememberedValue();
                if (it$iv2 == Composer.INSTANCE.getEmpty()) {
                    value$iv17 = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$59$lambda$58$lambda$57(showVerifyDialog$delegate);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv17);
                } else {
                    value$iv17 = it$iv2;
                }
                $composer2.endReplaceableGroup();
                AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv17, ComposableLambdaKt.composableLambda($composer2, -188950866, true, new ChatScreenKt$ChatScreen$2$6(chatViewModel, showVerifyDialog$delegate)), null, ComposableLambdaKt.composableLambda($composer2, 459641904, true, new ChatScreenKt$ChatScreen$2$7(showVerifyDialog$delegate, colors)), null, ComposableLambdaKt.composableLambda($composer2, 1108234674, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$8
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C480@21675L62:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) == 2 && $composer3.getSkipping()) {
                            $composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1108234674, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:480)");
                        }
                        TextKt.m2464Text4IGK_g("Encryption & Safety Number", (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 6, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }), ComposableLambdaKt.composableLambda($composer2, -714952589, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$9
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                        invoke(composer, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer $composer3, int $changed2) {
                        ComposerKt.sourceInformation($composer3, "C482@21786L1400:ChatScreen.kt#2zhzo1");
                        if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-714952589, $changed2, -1, "com.saketh.lanchat.ui.screens.ChatScreen.<anonymous>.<anonymous> (ChatScreen.kt:482)");
                            }
                            ChatViewModel chatViewModel2 = chatViewModel;
                            LanChatColors lanChatColors = colors;
                            $composer3.startReplaceableGroup(-483455358);
                            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                            Modifier modifier$iv8 = Modifier.INSTANCE;
                            Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                            Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                            MeasurePolicy measurePolicy$iv9 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                            int $changed$iv$iv8 = (0 << 3) & 112;
                            $composer3.startReplaceableGroup(-1323940314);
                            ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                            CompositionLocalMap localMap$iv$iv9 = $composer3.getCurrentCompositionLocalMap();
                            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf8 = LayoutKt.modifierMaterializerOf(modifier$iv8);
                            int $changed$iv$iv$iv8 = (($changed$iv$iv8 << 9) & 7168) | 6;
                            if (!($composer3.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            $composer3.startReusableNode();
                            if ($composer3.getInserting()) {
                                $composer3.createNode(constructor4);
                            } else {
                                $composer3.useNode();
                            }
                            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer3);
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash8 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash8);
                            }
                            function3ModifierMaterializerOf8.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv8 >> 3) & 112));
                            $composer3.startReplaceableGroup(2058660585);
                            int i111 = ($changed$iv$iv$iv8 >> 9) & 14;
                            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                            int i112 = ((0 >> 6) & 112) | 6;
                            ComposerKt.sourceInformationMarkerStart($composer3, -1617116126, "C483@21819L301,488@22145L41,490@22212L107,491@22344L294,499@22664L40,501@22730L107,502@22862L302:ChatScreen.kt#2zhzo1");
                            TextKt.m2464Text4IGK_g("Compare these safety numbers with " + chatViewModel2.getPeerDisplayName() + " in person to verify you are communicating securely without interception:", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                            TextKt.m2464Text4IGK_g("Peer Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                            TextKt.m2464Text4IGK_g(chatViewModel2.getPeerFingerprint(), (Modifier) null, ColorKt.getAccentCyan(), TextUnitKt.getSp(16), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
                            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                            TextKt.m2464Text4IGK_g("Your Safety Number:", (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199686, 0, 131026);
                            TextKt.m2464Text4IGK_g(chatViewModel2.getMyFingerprint(), (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, TextUnitKt.getSp(1), (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 12782592, 0, 130898);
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
                }), null, jM6544getCardBackground0d7_KjU8, 0L, 0L, 0L, 0.0f, null, $composer2, 1772598, 0, 16020);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$60(chatViewModel, onNavigateBack, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Message> ChatScreen$lambda$0(State<? extends List<Message>> state) {
        Object thisObj$iv = state.getValue();
        return (List) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$1(State<Boolean> state) {
        Object thisObj$iv = state.getValue();
        return ((Boolean) thisObj$iv).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConversationEntity ChatScreen$lambda$2(State<ConversationEntity> state) {
        Object thisObj$iv = state.getValue();
        return (ConversationEntity) thisObj$iv;
    }

    private static final VoiceCallState ChatScreen$lambda$3(State<VoiceCallState> state) {
        Object thisObj$iv = state.getValue();
        return (VoiceCallState) thisObj$iv;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ChatScreen$lambda$5(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final boolean ChatScreen$lambda$8(MutableState<Boolean> mutableState) {
        MutableState<Boolean> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$9(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ChatScreen$lambda$11(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final Message ChatScreen$lambda$14(MutableState<Message> mutableState) {
        MutableState<Message> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    private static final String ChatScreen$lambda$17(MutableState<String> mutableState) {
        MutableState<String> $this$getValue$iv = mutableState;
        return $this$getValue$iv.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$20$lambda$19(ChatViewModel $viewModel, Context $context, MutableState $pendingFileAcceptance$delegate, boolean granted) {
        String transferId = ChatScreen$lambda$11($pendingFileAcceptance$delegate);
        $pendingFileAcceptance$delegate.setValue(null);
        if (granted && transferId != null) {
            $viewModel.acceptFile(transferId);
        } else if (!granted) {
            Toast.makeText($context, "Allow storage access to save received files in Downloads/LANCHAT", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$22$lambda$21(Context $context, ManagedActivityResultLauncher $storagePermissionLauncher, ChatViewModel $viewModel, MutableState $pendingFileAcceptance$delegate, String transferId) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        if (Build.VERSION.SDK_INT > 28 || ContextCompat.checkSelfPermission($context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            $viewModel.acceptFile(transferId);
        } else {
            $pendingFileAcceptance$delegate.setValue(transferId);
            $storagePermissionLauncher.launch("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$26$lambda$25(ChatViewModel $viewModel, final Context $context, MutableState $pendingCallPermissionAction$delegate, boolean granted) {
        String action = ChatScreen$lambda$17($pendingCallPermissionAction$delegate);
        $pendingCallPermissionAction$delegate.setValue(null);
        if (granted) {
            if (Intrinsics.areEqual(action, "start")) {
                $viewModel.startVoiceCall(new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$26$lambda$25$lambda$23($context, ((Boolean) obj).booleanValue());
                    }
                });
            } else if (Intrinsics.areEqual(action, "accept")) {
                $viewModel.acceptVoiceCall(new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$26$lambda$25$lambda$24($context, ((Boolean) obj).booleanValue());
                    }
                });
            }
        } else {
            Toast.makeText($context, "Microphone permission is required for voice calls.", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$26$lambda$25$lambda$23(Context $context, boolean started) {
        if (!started) {
            Toast.makeText($context, "Could not start the call. Check the LAN connection and try again.", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$26$lambda$25$lambda$24(Context $context, boolean accepted) {
        if (!accepted) {
            Toast.makeText($context, "Microphone or speaker could not start.", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$requestCallPermission(final Context context, ChatViewModel $viewModel, ManagedActivityResultLauncher<String, Boolean> managedActivityResultLauncher, MutableState<String> mutableState, String action) {
        if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0) {
            if (!Intrinsics.areEqual(action, "start")) {
                if (Intrinsics.areEqual(action, "accept")) {
                    $viewModel.acceptVoiceCall(new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ChatScreenKt.ChatScreen$requestCallPermission$lambda$28(context, ((Boolean) obj).booleanValue());
                        }
                    });
                    return;
                }
                return;
            }
            $viewModel.startVoiceCall(new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ChatScreenKt.ChatScreen$requestCallPermission$lambda$27(context, ((Boolean) obj).booleanValue());
                }
            });
            return;
        }
        mutableState.setValue(action);
        managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$requestCallPermission$lambda$27(Context $context, boolean started) {
        if (!started) {
            Toast.makeText($context, "Could not start the call. Check the LAN connection and try again.", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$requestCallPermission$lambda$28(Context $context, boolean accepted) {
        if (!accepted) {
            Toast.makeText($context, "Microphone or speaker could not start.", 1).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$30$lambda$29(ChatViewModel $viewModel, Uri uri) {
        if (uri != null) {
            $viewModel.sendFile(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39(State $messages$delegate, final ChatViewModel $viewModel, final Function1 $acceptIncomingFile, final Context $context, final MutableState $selectedMessage$delegate, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<Message> listChatScreen$lambda$0 = ChatScreen$lambda$0($messages$delegate);
        final Function1 key$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatScreenKt.ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$lambda$33((Message) obj);
            }
        };
        final Function1 contentType$iv = new Function1() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object p1) {
                return invoke((Message) p1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Message message) {
                return null;
            }
        };
        LazyColumn.items(listChatScreen$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return key$iv.invoke(listChatScreen$lambda$0.get(index));
            }
        }, new Function1<Integer, Object>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int index) {
                return contentType$iv.invoke(listChatScreen$lambda$0.get(index));
            }
        }, ComposableLambdaKt.composableLambdaInstance(-632812321, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$$inlined$items$default$4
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
                Object value$iv4;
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
                final Message msg = (Message) listChatScreen$lambda$0.get(it);
                $composer.startReplaceableGroup(-57304364);
                ComposerKt.sourceInformation($composer, "C*321@14089L34,324@14301L51,325@14395L1024,322@14167L25,319@13988L1457:ChatScreen.kt#2zhzo1");
                $composer.startReplaceableGroup(-1110225376);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv = $composer.changedInstance($viewModel) | (((($changed2 & 112) ^ 48) > 32 && $composer.changed(msg)) || ($changed2 & 48) == 32);
                Object it$iv = $composer.rememberedValue();
                if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                    final ChatViewModel chatViewModel = $viewModel;
                    value$iv = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$3$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            chatViewModel.retryMessage(msg.getId());
                        }
                    };
                    $composer.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv;
                }
                Function0 function0 = (Function0) value$iv;
                $composer.endReplaceableGroup();
                Function1 function1 = $acceptIncomingFile;
                $composer.startReplaceableGroup(-1110218575);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv2 = $composer.changedInstance($viewModel);
                Object it$iv2 = $composer.rememberedValue();
                if (invalid$iv2 || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    final ChatViewModel chatViewModel2 = $viewModel;
                    value$iv2 = (Function1) new Function1<String, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$3$1$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String transferId) {
                            Intrinsics.checkNotNullParameter(transferId, "transferId");
                            chatViewModel2.declineFile(transferId);
                        }
                    };
                    $composer.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv2;
                }
                Function1 function2 = (Function1) value$iv2;
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(-1110214594);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv3 = $composer.changedInstance($context);
                Object it$iv3 = $composer.rememberedValue();
                if (invalid$iv3 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    final Context context = $context;
                    value$iv3 = (Function1) new Function1<String, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$3$1$2$3$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            invoke2(str);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String path) {
                            File file;
                            Uri uriForFile;
                            Intrinsics.checkNotNullParameter(path, "path");
                            try {
                                Uri storedUri = Uri.parse(path);
                                if (Intrinsics.areEqual(storedUri.getScheme(), "content")) {
                                    uriForFile = storedUri;
                                } else {
                                    if (Intrinsics.areEqual(storedUri.getScheme(), "file")) {
                                        String path2 = storedUri.getPath();
                                        if (path2 == null) {
                                            path2 = "";
                                        }
                                        file = new File(path2);
                                    } else {
                                        file = new File(path);
                                    }
                                    uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
                                }
                                Uri fileUri = uriForFile;
                                Intent viewIntent = new Intent("android.intent.action.VIEW");
                                String type = context.getContentResolver().getType(fileUri);
                                if (type == null) {
                                    type = "*/*";
                                }
                                viewIntent.setDataAndType(fileUri, type);
                                viewIntent.addFlags(1);
                                context.startActivity(Intent.createChooser(viewIntent, "Open File"));
                            } catch (Exception e) {
                            }
                        }
                    };
                    $composer.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv3;
                }
                Function1 function3 = (Function1) value$iv3;
                $composer.endReplaceableGroup();
                $composer.startReplaceableGroup(-1110222889);
                ComposerKt.sourceInformation($composer, "CC(remember):ChatScreen.kt#9igjgp");
                boolean invalid$iv4 = ((($changed2 & 112) ^ 48) > 32 && $composer.changed(msg)) || ($changed2 & 48) == 32;
                Object it$iv4 = $composer.rememberedValue();
                if (invalid$iv4 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState = $selectedMessage$delegate;
                    value$iv4 = new Function0<Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$ChatScreen$2$1$3$1$2$4$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState.setValue(msg);
                        }
                    };
                    $composer.updateRememberedValue(value$iv4);
                } else {
                    value$iv4 = it$iv4;
                }
                $composer.endReplaceableGroup();
                ComponentsKt.MessageBubble(msg, null, function0, function1, function2, function3, (Function0) value$iv4, $composer, ($changed2 >> 3) & 14, 2);
                $composer.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatScreen$lambda$59$lambda$41$lambda$40$lambda$39$lambda$33(Message it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$44$lambda$43$lambda$42(MutableState $selectedMessage$delegate) {
        $selectedMessage$delegate.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$56$lambda$47$lambda$46(Context $context, ChatViewModel $viewModel, ManagedActivityResultLauncher $callPermissionLauncher, MutableState $pendingCallPermissionAction$delegate) {
        ChatScreen$requestCallPermission($context, $viewModel, $callPermissionLauncher, $pendingCallPermissionAction$delegate, "accept");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$56$lambda$49$lambda$48(ChatViewModel $viewModel) {
        $viewModel.declineVoiceCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$56$lambda$51$lambda$50(ChatViewModel $viewModel) {
        $viewModel.endVoiceCall();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$56$lambda$53$lambda$52(ChatViewModel $viewModel) {
        $viewModel.toggleVoiceCallMute();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$56$lambda$55$lambda$54(ChatViewModel $viewModel) {
        $viewModel.toggleVoiceCallSpeaker();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$59$lambda$58$lambda$57(MutableState $showVerifyDialog$delegate) {
        ChatScreen$lambda$9($showVerifyDialog$delegate, false);
        return Unit.INSTANCE;
    }

    private static final void VoiceCallDialog(final VoiceCallState call, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final LanChatColors colors, Composer $composer, final int $changed) {
        Object value$iv;
        Composer $composer2 = $composer.startRestartGroup(1416668597);
        ComposerKt.sourceInformation($composer2, "C(VoiceCallDialog)P(!1,2,3,4,5,6)541@24160L2,540@24120L3234:ChatScreen.kt#2zhzo1");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(call) ? 4 : 2;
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
        if (($changed & 24576) == 0) {
            $dirty |= $composer2.changedInstance(function3) ? 16384 : 8192;
        }
        if ((196608 & $changed) == 0) {
            $dirty |= $composer2.changedInstance(function4) ? 131072 : 65536;
        }
        if ((1572864 & $changed) == 0) {
            $dirty |= $composer2.changed(colors) ? 1048576 : 524288;
        }
        int $dirty2 = $dirty;
        if ((599187 & $dirty2) != 599186 || !$composer2.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1416668597, $dirty2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog (ChatScreen.kt:539)");
            }
            long jM6544getCardBackground0d7_KjU = colors.m6544getCardBackground0d7_KjU();
            $composer2.startReplaceableGroup(-79074309);
            ComposerKt.sourceInformation($composer2, "CC(remember):ChatScreen.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceableGroup();
            AndroidAlertDialog_androidKt.m1564AlertDialogOix01E0((Function0) value$iv, ComposableLambdaKt.composableLambda($composer2, 1940624893, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.2

                /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$2$WhenMappings */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCallPhase.values().length];
                        try {
                            iArr[VoiceCallPhase.INCOMING.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[VoiceCallPhase.RINGING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[VoiceCallPhase.ACTIVE.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ComposerKt.sourceInformation($composer3, "C:ChatScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1940624893, $changed2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous> (ChatScreen.kt:576)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[call.getPhase().ordinal()]) {
                            case 1:
                                $composer3.startReplaceableGroup(-869384771);
                                ComposerKt.sourceInformation($composer3, "577@25668L197");
                                ButtonKt.TextButton(function0, null, false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6488getLambda5$app_debug(), $composer3, 805306368, 510);
                                $composer3.endReplaceableGroup();
                                break;
                            case 2:
                                $composer3.startReplaceableGroup(-869377212);
                                ComposerKt.sourceInformation($composer3, "581@25908L76");
                                Function0<Unit> function5 = function2;
                                final LanChatColors lanChatColors = colors;
                                ButtonKt.TextButton(function5, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, -1660114981, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.2.1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        ComposerKt.sourceInformation($composer4, "C581@25938L44:ChatScreen.kt#2zhzo1");
                                        if (($changed3 & 17) == 16 && $composer4.getSkipping()) {
                                            $composer4.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1660114981, $changed3, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous>.<anonymous> (ChatScreen.kt:581)");
                                        }
                                        TextKt.m2464Text4IGK_g("Cancel", (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 6, 0, 131066);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }), $composer3, 805306368, 510);
                                $composer3.endReplaceableGroup();
                                break;
                            case 3:
                                $composer3.startReplaceableGroup(-869373299);
                                ComposerKt.sourceInformation($composer3, "582@26026L213");
                                ButtonKt.TextButton(function2, null, false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6489getLambda6$app_debug(), $composer3, 805306368, 510);
                                $composer3.endReplaceableGroup();
                                break;
                            default:
                                $composer3.startReplaceableGroup(-869386336);
                                $composer3.endReplaceableGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), null, ComposableLambdaKt.composableLambda($composer2, 1960166015, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.3

                /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$3$WhenMappings */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCallPhase.values().length];
                        try {
                            iArr[VoiceCallPhase.INCOMING.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[VoiceCallPhase.ACTIVE.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[VoiceCallPhase.RINGING.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function5;
                    ComposerKt.sourceInformation($composer3, "C:ChatScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1960166015, $changed2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous> (ChatScreen.kt:589)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[call.getPhase().ordinal()]) {
                            case 1:
                                $composer3.startReplaceableGroup(-869362554);
                                ComposerKt.sourceInformation($composer3, "590@26366L78");
                                ButtonKt.TextButton(function1, null, false, null, null, null, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m6490getLambda7$app_debug(), $composer3, 805306368, 510);
                                $composer3.endReplaceableGroup();
                                break;
                            case 2:
                                $composer3.startReplaceableGroup(-869358049);
                                ComposerKt.sourceInformation($composer3, "591@26486L743");
                                Function0<Unit> function6 = function3;
                                Function0<Unit> function7 = function4;
                                final VoiceCallState voiceCallState = call;
                                final LanChatColors lanChatColors = colors;
                                $composer3.startReplaceableGroup(693286680);
                                ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                                Modifier modifier$iv = Modifier.INSTANCE;
                                Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getTop();
                                MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                                int $changed$iv$iv = (0 << 3) & 112;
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
                                    function5 = constructor;
                                    $composer3.createNode(function5);
                                } else {
                                    function5 = constructor;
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
                                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                                int i2 = ((0 >> 6) & 112) | 6;
                                ComposerKt.sourceInformationMarkerStart($composer3, -603328751, "C592@26512L351,599@26884L327:ChatScreen.kt#2zhzo1");
                                ButtonKt.TextButton(function6, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, -506760447, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$3$1$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        ComposerKt.sourceInformation($composer4, "C593@26573L268:ChatScreen.kt#2zhzo1");
                                        if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-506760447, $changed3, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:593)");
                                            }
                                            IconKt.m1937Iconww6aTOc(voiceCallState.getMuted() ? MicOffKt.getMicOff(Icons.INSTANCE.getDefault()) : MicKt.getMic(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, voiceCallState.getMuted() ? androidx.compose.ui.graphics.ColorKt.Color(4294952557L) : lanChatColors.m6552getTextPrimary0d7_KjU(), $composer4, 48, 4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer4.skipToGroupEnd();
                                    }
                                }), $composer3, 805306368, 510);
                                ButtonKt.TextButton(function7, null, false, null, null, null, null, null, null, ComposableLambdaKt.composableLambda($composer3, -1499872776, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$3$1$2
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                                        invoke(rowScope, composer, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(RowScope TextButton, Composer $composer4, int $changed3) {
                                        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                        ComposerKt.sourceInformation($composer4, "C600@26948L241:ChatScreen.kt#2zhzo1");
                                        if (($changed3 & 17) != 16 || !$composer4.getSkipping()) {
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1499872776, $changed3, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:600)");
                                            }
                                            IconKt.m1937Iconww6aTOc(voiceCallState.getSpeakerOn() ? VolumeUpKt.getVolumeUp(Icons.INSTANCE.getDefault()) : VolumeOffKt.getVolumeOff(Icons.INSTANCE.getDefault()), (String) null, (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), $composer4, 48, 4);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                                return;
                                            }
                                            return;
                                        }
                                        $composer4.skipToGroupEnd();
                                    }
                                }), $composer3, 805306368, 510);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                ComposerKt.sourceInformationMarkerEnd($composer3);
                                $composer3.endReplaceableGroup();
                                $composer3.endNode();
                                $composer3.endReplaceableGroup();
                                $composer3.endReplaceableGroup();
                                $composer3.endReplaceableGroup();
                                break;
                            case 3:
                                $composer3.startReplaceableGroup(-869333636);
                                $composer3.endReplaceableGroup();
                                break;
                            default:
                                $composer3.startReplaceableGroup(-869363661);
                                $composer3.endReplaceableGroup();
                                throw new NoWhenBranchMatchedException();
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), ComposableLambdaKt.composableLambda($composer2, 1969936576, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.4

                /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$4$WhenMappings */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCallPhase.values().length];
                        try {
                            iArr[VoiceCallPhase.INCOMING.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[VoiceCallPhase.RINGING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[VoiceCallPhase.ACTIVE.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    ImageVector call2;
                    ComposerKt.sourceInformation($composer3, "C543@24193L319:ChatScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1969936576, $changed2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous> (ChatScreen.kt:543)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[call.getPhase().ordinal()]) {
                            case 1:
                                call2 = CallKt.getCall(Icons.INSTANCE.getDefault());
                                break;
                            case 2:
                            case 3:
                                call2 = CallKt.getCall(Icons.INSTANCE.getDefault());
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        IconKt.m1937Iconww6aTOc(call2, (String) null, (Modifier) null, ColorKt.getAccentCyan(), $composer3, 48, 4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), ComposableLambdaKt.composableLambda($composer2, 1979707137, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.5

                /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$5$WhenMappings */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCallPhase.values().length];
                        try {
                            iArr[VoiceCallPhase.INCOMING.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[VoiceCallPhase.RINGING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[VoiceCallPhase.ACTIVE.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    String str;
                    ComposerKt.sourceInformation($composer3, "C553@24554L360:ChatScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1979707137, $changed2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous> (ChatScreen.kt:553)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[call.getPhase().ordinal()]) {
                            case 1:
                                str = "Incoming voice call";
                                break;
                            case 2:
                                str = "Calling " + call.getPeerDisplayName();
                                break;
                            case 3:
                                str = "Voice call with " + call.getPeerDisplayName();
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        TextKt.m2464Text4IGK_g(str, (Modifier) null, colors.m6552getTextPrimary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), ComposableLambdaKt.composableLambda($composer2, 1989477698, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt.VoiceCallDialog.6

                /* JADX INFO: renamed from: com.saketh.lanchat.ui.screens.ChatScreenKt$VoiceCallDialog$6$WhenMappings */
                /* JADX INFO: compiled from: ChatScreen.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[VoiceCallPhase.values().length];
                        try {
                            iArr[VoiceCallPhase.INCOMING.ordinal()] = 1;
                        } catch (NoSuchFieldError e) {
                        }
                        try {
                            iArr[VoiceCallPhase.RINGING.ordinal()] = 2;
                        } catch (NoSuchFieldError e2) {
                        }
                        try {
                            iArr[VoiceCallPhase.ACTIVE.ordinal()] = 3;
                        } catch (NoSuchFieldError e3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    String string;
                    ComposerKt.sourceInformation($composer3, "C563@24955L600:ChatScreen.kt#2zhzo1");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1989477698, $changed2, -1, "com.saketh.lanchat.ui.screens.VoiceCallDialog.<anonymous> (ChatScreen.kt:563)");
                        }
                        switch (WhenMappings.$EnumSwitchMapping$0[call.getPhase().ordinal()]) {
                            case 1:
                                string = call.getPeerDisplayName() + " is calling over your local Wi-Fi.";
                                break;
                            case 2:
                                string = "Connecting over your local Wi-Fi…";
                                break;
                            case 3:
                                VoiceCallState voiceCallState = call;
                                StringBuilder $this$invoke_u24lambda_u240 = new StringBuilder();
                                $this$invoke_u24lambda_u240.append(voiceCallState.getMuted() ? "Microphone muted" : "Microphone on");
                                $this$invoke_u24lambda_u240.append(" · ↑ " + ChatScreenKt.formatCallBytes(voiceCallState.getBytesSent()) + "  ↓ " + ChatScreenKt.formatCallBytes(voiceCallState.getBytesReceived()));
                                string = $this$invoke_u24lambda_u240.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        TextKt.m2464Text4IGK_g(string, (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 0, 0, 131066);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), null, jM6544getCardBackground0d7_KjU, 0L, 0L, 0L, 0.0f, null, $composer2, 1797174, 0, 16004);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.screens.ChatScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.VoiceCallDialog$lambda$63(call, function0, function1, function2, function3, function4, colors, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String formatCallBytes(long bytes) {
        if (bytes < 1024) {
            return bytes + " B";
        }
        String str = String.format("%.1f KB", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1024.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
