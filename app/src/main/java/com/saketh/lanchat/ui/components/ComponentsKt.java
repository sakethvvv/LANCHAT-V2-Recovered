package com.saketh.lanchat.ui.components;

import androidx.autofill.HintConstants;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.InfiniteRepeatableSpec;
import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.animation.core.InfiniteTransitionKt;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckKt;
import androidx.compose.material.icons.filled.DoneAllKt;
import androidx.compose.material.icons.filled.ErrorOutlineKt;
import androidx.compose.material.icons.filled.FileDownloadKt;
import androidx.compose.material.icons.filled.FileUploadKt;
import androidx.compose.material.icons.filled.ScheduleKt;
import androidx.compose.material.icons.filled.WifiKt;
import androidx.compose.material.icons.filled.WifiOffKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.TileMode;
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
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.profileinstaller.ProfileVerifier;
import com.saketh.lanchat.domain.model.FileTransfer;
import com.saketh.lanchat.domain.model.FileTransferStatus;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.domain.model.MessageStatus;
import com.saketh.lanchat.domain.model.NetworkDiagnostics;
import com.saketh.lanchat.ui.theme.LanChatColors;
import com.saketh.lanchat.ui.theme.ThemeKt;
import com.saketh.lanchat.utils.NetworkUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Components.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\u001af\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0011\u0010\r\u001a\r\u0012\u0004\u0012\u00020\u00010\f¢\u0006\u0002\b\u000eH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010\u001a\u001aE\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a5\u0010 \u001a\u00020\u00012\u0006\u0010!\u001a\u00020\u00132\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\u0019H\u0007¢\u0006\u0004\b#\u0010$\u001a+\u0010%\u001a\u00020\u00012\u0006\u0010&\u001a\u00020\u00152\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\"\u001a\u00020\nH\u0007¢\u0006\u0004\b'\u0010(\u001a1\u0010)\u001a\u00020\u00012\u0006\u0010*\u001a\u00020+2\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0007¢\u0006\u0002\u0010-\u001a\u008b\u0001\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u00101\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\f2\u0016\b\u0002\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u0001032\u0016\b\u0002\u00104\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u0001032\u0016\b\u0002\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0001\u0018\u0001032\u0010\b\u0002\u00106\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\fH\u0007¢\u0006\u0002\u00107\u001aG\u00108\u001a\u00020\u00012\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u00152\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0002\u0010?¨\u0006@²\u0006\n\u0010A\u001a\u00020BX\u008a\u0084\u0002"}, d2 = {"GlassCard", "", "modifier", "Landroidx/compose/ui/Modifier;", "shape", "Landroidx/compose/ui/graphics/Shape;", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "borderColor", "borderWidth", "Landroidx/compose/ui/unit/Dp;", "onClick", "Lkotlin/Function0;", "content", "Landroidx/compose/runtime/Composable;", "GlassCard-afqeVBk", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "GradientButton", "text", "", "enabled", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "gradient", "Landroidx/compose/ui/graphics/Brush;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/vector/ImageVector;Landroidx/compose/ui/graphics/Brush;Landroidx/compose/runtime/Composer;II)V", "GlassIconButton", "contentDescription", "tint", "GlassIconButton-yrwZFoE", "(Landroidx/compose/ui/graphics/vector/ImageVector;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/String;JLandroidx/compose/runtime/Composer;II)V", "GradientAvatar", HintConstants.AUTOFILL_HINT_NAME, "size", "GradientAvatar-942rkJo", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/runtime/Composer;II)V", "StatusIndicator", "isOnline", "StatusIndicator-6a0pyJM", "(ZLandroidx/compose/ui/Modifier;FLandroidx/compose/runtime/Composer;II)V", "NetworkStatusBanner", "diagnostics", "Lcom/saketh/lanchat/domain/model/NetworkDiagnostics;", "onDetailsClick", "(Lcom/saketh/lanchat/domain/model/NetworkDiagnostics;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "MessageBubble", "message", "Lcom/saketh/lanchat/domain/model/Message;", "onRetryClick", "onAcceptFile", "Lkotlin/Function1;", "onDeclineFile", "onOpenFile", "onLongClick", "(Lcom/saketh/lanchat/domain/model/Message;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "FileTransferPreview", "transfer", "Lcom/saketh/lanchat/domain/model/FileTransfer;", "isOutgoing", "onAccept", "onDecline", "onOpen", "(Lcom/saketh/lanchat/domain/model/FileTransfer;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_debug", "alpha", ""}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ComponentsKt {

    /* JADX INFO: compiled from: Components.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MessageStatus.values().length];
            try {
                iArr[MessageStatus.QUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[MessageStatus.SENDING.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[MessageStatus.SENT.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[MessageStatus.DELIVERED.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                iArr[MessageStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[FileTransferStatus.values().length];
            try {
                iArr2[FileTransferStatus.OFFERED.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
            }
            try {
                iArr2[FileTransferStatus.ACCEPTED.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
            }
            try {
                iArr2[FileTransferStatus.TRANSFERRING.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
            }
            try {
                iArr2[FileTransferStatus.COMPLETED.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
            }
            try {
                iArr2[FileTransferStatus.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError e10) {
            }
            try {
                iArr2[FileTransferStatus.REJECTED.ordinal()] = 6;
            } catch (NoSuchFieldError e11) {
            }
            try {
                iArr2[FileTransferStatus.CANCELLED.ordinal()] = 7;
            } catch (NoSuchFieldError e12) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FileTransferPreview$lambda$38(FileTransfer fileTransfer, boolean z, Function0 function0, Function0 function1, Function0 function2, int i, Composer composer, int i2) {
        FileTransferPreview(fileTransfer, z, function0, function1, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard_afqeVBk$lambda$3(Modifier modifier, Shape shape, long j, long j2, float f, Function0 function0, Function2 function2, int i, int i2, Composer composer, int i3) {
        m6463GlassCardafqeVBk(modifier, shape, j, j2, f, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassIconButton_yrwZFoE$lambda$8(ImageVector imageVector, Function0 function0, Modifier modifier, String str, long j, int i, int i2, Composer composer, int i3) {
        m6464GlassIconButtonyrwZFoE(imageVector, function0, modifier, str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientAvatar_942rkJo$lambda$12(String str, Modifier modifier, float f, Brush brush, int i, int i2, Composer composer, int i3) {
        m6465GradientAvatar942rkJo(str, modifier, f, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GradientButton$lambda$4(String str, Function0 function0, Modifier modifier, boolean z, ImageVector imageVector, Brush brush, int i, int i2, Composer composer, int i3) {
        GradientButton(str, function0, modifier, z, imageVector, brush, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$31(Message message, Modifier modifier, Function0 function0, Function1 function1, Function1 function2, Function1 function3, Function0 function4, int i, int i2, Composer composer, int i3) {
        MessageBubble(message, modifier, function0, function1, function2, function3, function4, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NetworkStatusBanner$lambda$15(NetworkDiagnostics networkDiagnostics, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        NetworkStatusBanner(networkDiagnostics, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit StatusIndicator_6a0pyJM$lambda$14(boolean z, Modifier modifier, float f, int i, int i2, Composer composer, int i3) {
        m6466StatusIndicator6a0pyJM(z, modifier, f, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: GlassCard-afqeVBk, reason: not valid java name */
    public static final void m6463GlassCardafqeVBk(Modifier modifier, Shape shape, long backgroundColor, long borderColor, float borderWidth, Function0<Unit> function0, final Function2<? super Composer, ? super Integer, Unit> content, Composer $composer, final int $changed, final int i) {
        Shape shape2;
        long backgroundColor2;
        long borderColor2;
        float borderWidth2;
        final Function0<Unit> function1;
        Modifier modifier2;
        Modifier.Companion clickModifier;
        Modifier modifier3;
        Shape shape3;
        Function0<ComposeUiNode> function2;
        long backgroundColor3;
        long borderColor3;
        Function0<Unit> function3;
        float borderWidth3;
        Intrinsics.checkNotNullParameter(content, "content");
        Composer $composer2 = $composer.startRestartGroup(532740911);
        ComposerKt.sourceInformation($composer2, "C(GlassCard)P(4,6,0:c#ui.graphics.Color,1:c#ui.graphics.Color,2:c#ui.unit.Dp,5)82@3830L216:Components.kt#su8as2");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(modifier) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            if ((i & 2) == 0) {
                shape2 = shape;
                int i3 = $composer2.changed(shape2) ? 32 : 16;
                $dirty |= i3;
            } else {
                shape2 = shape;
            }
            $dirty |= i3;
        } else {
            shape2 = shape;
        }
        if (($changed & 384) == 0) {
            if ((i & 4) == 0) {
                backgroundColor2 = backgroundColor;
                int i4 = $composer2.changed(backgroundColor2) ? 256 : 128;
                $dirty |= i4;
            } else {
                backgroundColor2 = backgroundColor;
            }
            $dirty |= i4;
        } else {
            backgroundColor2 = backgroundColor;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                borderColor2 = borderColor;
                int i5 = $composer2.changed(borderColor2) ? 2048 : 1024;
                $dirty |= i5;
            } else {
                borderColor2 = borderColor;
            }
            $dirty |= i5;
        } else {
            borderColor2 = borderColor;
        }
        int i6 = i & 16;
        if (i6 != 0) {
            $dirty |= 24576;
            borderWidth2 = borderWidth;
        } else if (($changed & 24576) == 0) {
            borderWidth2 = borderWidth;
            $dirty |= $composer2.changed(borderWidth2) ? 16384 : 8192;
        } else {
            borderWidth2 = borderWidth;
        }
        int i7 = i & 32;
        if (i7 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function1 = function0;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 131072 : 65536;
        } else {
            function1 = function0;
        }
        if ((i & 64) != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer2.changedInstance(content) ? 1048576 : 524288;
        }
        if (($dirty & 599187) == 599186 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier;
            shape3 = shape2;
            backgroundColor3 = backgroundColor2;
            borderColor3 = borderColor2;
            function3 = function1;
            borderWidth3 = borderWidth2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "75@3543L7,76@3611L7");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier;
                if ((i & 2) != 0) {
                    $dirty &= -113;
                    shape2 = RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(20));
                }
                if ((i & 4) != 0) {
                    ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localLanChatColors);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    backgroundColor2 = ((LanChatColors) objConsume).m6544getCardBackground0d7_KjU();
                    $dirty &= -897;
                }
                if ((i & 8) != 0) {
                    ProvidableCompositionLocal<LanChatColors> localLanChatColors2 = ThemeKt.getLocalLanChatColors();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume2 = $composer2.consume(localLanChatColors2);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $dirty &= -7169;
                    borderColor2 = ((LanChatColors) objConsume2).m6545getCardBorder0d7_KjU();
                }
                if (i6 != 0) {
                    borderWidth2 = Dp.m6094constructorimpl(1);
                }
                if (i7 != 0) {
                    function1 = null;
                    modifier2 = modifier4;
                } else {
                    modifier2 = modifier4;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 2) != 0) {
                    $dirty &= -113;
                }
                if ((i & 4) != 0) {
                    $dirty &= -897;
                }
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                }
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(532740911, $dirty, -1, "com.saketh.lanchat.ui.components.GlassCard (Components.kt:80)");
            }
            $composer2.startReplaceableGroup(-1569708273);
            ComposerKt.sourceInformation($composer2, "81@3798L13");
            if (function1 != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                $composer2.startReplaceableGroup(-1569707047);
                ComposerKt.sourceInformation($composer2, "CC(remember):Components.kt#9igjgp");
                boolean invalid$iv = (458752 & $dirty) == 131072;
                Object value$iv = $composer2.rememberedValue();
                if (invalid$iv || value$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.GlassCard_afqeVBk$lambda$1$lambda$0(function1);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv);
                }
                $composer2.endReplaceableGroup();
                clickModifier = ClickableKt.m244clickableXHw0xAI$default(companion, false, null, null, (Function0) value$iv, 7, null);
            } else {
                clickModifier = Modifier.INSTANCE;
            }
            $composer2.endReplaceableGroup();
            Modifier modifier$iv = BackgroundKt.m210backgroundbw27NRU$default(BorderKt.m221borderxT4_qwU(ClipKt.clip(modifier2, shape2), borderWidth2, borderColor2, shape2), backgroundColor2, null, 2, null).then(clickModifier);
            modifier3 = modifier2;
            $composer2.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            Alignment contentAlignment$iv = Alignment.INSTANCE.getTopStart();
            shape3 = shape2;
            MeasurePolicy measurePolicy$iv = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer2, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv = (0 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            long backgroundColor4 = backgroundColor2;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function2 = constructor;
                $composer2.createNode(function2);
            } else {
                function2 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i8 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1526646159, "C89@4031L9:Components.kt#su8as2");
            content.invoke($composer2, Integer.valueOf(($dirty >> 18) & 14));
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            backgroundColor3 = backgroundColor4;
            borderColor3 = borderColor2;
            function3 = function1;
            borderWidth3 = borderWidth2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Shape shape4 = shape3;
            final long j = backgroundColor3;
            final long j2 = borderColor3;
            final float f = borderWidth3;
            final Function0<Unit> function4 = function3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.GlassCard_afqeVBk$lambda$3(modifier5, shape4, j, j2, f, function4, content, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassCard_afqeVBk$lambda$1$lambda$0(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    public static final void GradientButton(final String text, final Function0<Unit> onClick, Modifier modifier, boolean enabled, ImageVector icon, Brush gradient, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        boolean enabled2;
        ImageVector icon2;
        Brush gradient2;
        Modifier.Companion modifier3;
        int $dirty;
        boolean enabled3;
        final ImageVector icon3;
        Brush gradient3;
        boolean enabled4;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(981494660);
        ComposerKt.sourceInformation($composer2, "C(GradientButton)P(5,4,3!1,2)106@4429L48,102@4292L922:Components.kt#su8as2");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(text) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(onClick) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
            enabled2 = enabled;
        } else if (($changed & 3072) == 0) {
            enabled2 = enabled;
            $dirty2 |= $composer2.changed(enabled2) ? 2048 : 1024;
        } else {
            enabled2 = enabled;
        }
        int i4 = i & 16;
        if (i4 != 0) {
            $dirty2 |= 24576;
            icon2 = icon;
        } else if (($changed & 24576) == 0) {
            icon2 = icon;
            $dirty2 |= $composer2.changed(icon2) ? 16384 : 8192;
        } else {
            icon2 = icon;
        }
        if ((196608 & $changed) == 0) {
            if ((i & 32) == 0) {
                gradient2 = gradient;
                int i5 = $composer2.changed(gradient2) ? 131072 : 65536;
                $dirty2 |= i5;
            } else {
                gradient2 = gradient;
            }
            $dirty2 |= i5;
        } else {
            gradient2 = gradient;
        }
        if ((74899 & $dirty2) == 74898 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            enabled4 = enabled2;
            modifier4 = modifier2;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "100@4261L7");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                if (i3 != 0) {
                    enabled2 = true;
                }
                if (i4 != 0) {
                    icon2 = null;
                }
                if ((i & 32) != 0) {
                    ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localLanChatColors);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $dirty = $dirty2 & (-458753);
                    gradient3 = ((LanChatColors) objConsume).getAccentGradient();
                    enabled3 = enabled2;
                    icon3 = icon2;
                } else {
                    $dirty = $dirty2;
                    enabled3 = enabled2;
                    icon3 = icon2;
                    gradient3 = gradient2;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 32) != 0) {
                    $dirty2 &= -458753;
                }
                $dirty = $dirty2;
                modifier3 = modifier2;
                enabled3 = enabled2;
                icon3 = icon2;
                gradient3 = gradient2;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(981494660, $dirty, -1, "com.saketh.lanchat.ui.components.GradientButton (Components.kt:101)");
            }
            ButtonKt.Button(onClick, BackgroundKt.background$default(ClipKt.clip(modifier3, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(16))), enabled3 ? gradient3 : Brush.INSTANCE.m3707linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(Color.INSTANCE.m3776getGray0d7_KjU()), Color.m3736boximpl(Color.INSTANCE.m3775getDarkGray0d7_KjU())}), (14 & 2) != 0 ? Offset.INSTANCE.m3521getZeroF1C5BW0() : 0L, (14 & 4) != 0 ? Offset.INSTANCE.m3519getInfiniteF1C5BW0() : 0L, (14 & 8) != 0 ? TileMode.INSTANCE.m4118getClamp3opZhB0() : 0), null, 0.0f, 6, null), enabled3, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(16)), ButtonDefaults.INSTANCE.m1606buttonColorsro_MJ88(Color.INSTANCE.m3781getTransparent0d7_KjU(), 0L, 0L, 0L, $composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableLambdaKt.composableLambda($composer2, 1535903604, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.components.ComponentsKt.GradientButton.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer, Integer num) {
                    invoke(rowScope, composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(RowScope Button, Composer $composer3, int $changed2) {
                    Composer $composer4;
                    Intrinsics.checkNotNullParameter(Button, "$this$Button");
                    ComposerKt.sourceInformation($composer3, "C111@4677L531:Components.kt#su8as2");
                    if (($changed2 & 17) != 16 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1535903604, $changed2, -1, "com.saketh.lanchat.ui.components.GradientButton.<anonymous> (Components.kt:111)");
                        }
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                        ImageVector imageVector = icon3;
                        String str = text;
                        $composer3.startReplaceableGroup(693286680);
                        ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                        Modifier modifier$iv = Modifier.INSTANCE;
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(center, centerVertically, $composer3, ((432 >> 3) & 14) | ((432 >> 3) & 112));
                        int $changed$iv$iv = (432 << 3) & 112;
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
                            $composer3.createNode(constructor);
                        } else {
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
                        int i6 = ($changed$iv$iv$iv >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i7 = ((432 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, 421084394, "C119@5030L168:Components.kt#su8as2");
                        $composer3.startReplaceableGroup(1676151172);
                        ComposerKt.sourceInformation($composer3, "116@4857L90,117@4964L39");
                        if (imageVector != null) {
                            IconKt.m1937Iconww6aTOc(imageVector, (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(20)), Color.INSTANCE.m3783getWhite0d7_KjU(), $composer3, 3504, 0);
                            $composer4 = $composer3;
                            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer4, 6);
                        } else {
                            $composer4 = $composer3;
                        }
                        $composer4.endReplaceableGroup();
                        Composer $composer5 = $composer4;
                        TextKt.m2464Text4IGK_g(str, (Modifier) null, Color.INSTANCE.m3783getWhite0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer5, 200064, 0, 131026);
                        ComposerKt.sourceInformationMarkerEnd($composer5);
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
            }), $composer2, (($dirty >> 3) & 14) | 805306368 | (($dirty >> 3) & 896), 480);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            enabled4 = enabled3;
            modifier4 = modifier3;
            icon2 = icon3;
            gradient2 = gradient3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier4;
            final boolean z = enabled4;
            final ImageVector imageVector = icon2;
            final Brush brush = gradient2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.GradientButton$lambda$4(text, onClick, modifier5, z, imageVector, brush, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0339  */
    /* JADX INFO: renamed from: GlassIconButton-yrwZFoE, reason: not valid java name */
    public static final void m6464GlassIconButtonyrwZFoE(final ImageVector icon, final Function0<Unit> onClick, Modifier modifier, String contentDescription, long tint, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        String str;
        long j;
        int $dirty;
        String contentDescription2;
        long tint2;
        Modifier modifier3;
        Object value$iv;
        Function0<ComposeUiNode> function0;
        MeasurePolicy measurePolicy$iv;
        String contentDescription3;
        Modifier modifier4;
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer $composer2 = $composer.startRestartGroup(820092834);
        ComposerKt.sourceInformation($composer2, "C(GlassIconButton)P(1,3,2!,4:c#ui.graphics.Color)141@5573L7,142@5649L7,143@5696L13,137@5439L435:Components.kt#su8as2");
        int $dirty2 = $changed;
        if ((i & 1) != 0) {
            $dirty2 |= 6;
        } else if (($changed & 6) == 0) {
            $dirty2 |= $composer2.changed(icon) ? 4 : 2;
        }
        if ((i & 2) != 0) {
            $dirty2 |= 48;
        } else if (($changed & 48) == 0) {
            $dirty2 |= $composer2.changedInstance(onClick) ? 32 : 16;
        }
        int i2 = i & 4;
        if (i2 != 0) {
            $dirty2 |= 384;
            modifier2 = modifier;
        } else if (($changed & 384) == 0) {
            modifier2 = modifier;
            $dirty2 |= $composer2.changed(modifier2) ? 256 : 128;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 8;
        if (i3 != 0) {
            $dirty2 |= 3072;
            str = contentDescription;
        } else if (($changed & 3072) == 0) {
            str = contentDescription;
            $dirty2 |= $composer2.changed(str) ? 2048 : 1024;
        } else {
            str = contentDescription;
        }
        if (($changed & 24576) == 0) {
            if ((i & 16) == 0) {
                j = tint;
                int i4 = $composer2.changed(j) ? 16384 : 8192;
                $dirty2 |= i4;
            } else {
                j = tint;
            }
            $dirty2 |= i4;
        } else {
            j = tint;
        }
        if (($dirty2 & 9363) == 9362 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            contentDescription3 = str;
            tint2 = j;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "135@5411L7");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                Modifier.Companion modifier5 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                String contentDescription4 = i3 != 0 ? null : str;
                if ((i & 16) != 0) {
                    ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localLanChatColors);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    $dirty = $dirty2 & (-57345);
                    modifier3 = modifier5;
                    contentDescription2 = contentDescription4;
                    tint2 = ((LanChatColors) objConsume).m6552getTextPrimary0d7_KjU();
                } else {
                    $dirty = $dirty2;
                    contentDescription2 = contentDescription4;
                    tint2 = j;
                    modifier3 = modifier5;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 16) != 0) {
                    $dirty2 &= -57345;
                }
                $dirty = $dirty2;
                contentDescription2 = str;
                tint2 = j;
                modifier3 = modifier2;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(820092834, $dirty, -1, "com.saketh.lanchat.ui.components.GlassIconButton (Components.kt:136)");
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m611size3ABfNKs(modifier3, Dp.m6094constructorimpl(42)), RoundedCornerShapeKt.getCircleShape());
            float fM6094constructorimpl = Dp.m6094constructorimpl(1);
            ProvidableCompositionLocal<LanChatColors> localLanChatColors2 = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume2 = $composer2.consume(localLanChatColors2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM221borderxT4_qwU = BorderKt.m221borderxT4_qwU(modifierClip, fM6094constructorimpl, ((LanChatColors) objConsume2).m6545getCardBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
            ProvidableCompositionLocal<LanChatColors> localLanChatColors3 = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume3 = $composer2.consume(localLanChatColors3);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            Modifier modifierM210backgroundbw27NRU$default = BackgroundKt.m210backgroundbw27NRU$default(modifierM221borderxT4_qwU, ((LanChatColors) objConsume3).m6544getCardBackground0d7_KjU(), null, 2, null);
            $composer2.startReplaceableGroup(-217190572);
            ComposerKt.sourceInformation($composer2, "CC(remember):Components.kt#9igjgp");
            boolean invalid$iv = ($dirty & 112) == 32;
            Object it$iv = $composer2.rememberedValue();
            if (invalid$iv || it$iv == Composer.INSTANCE.getEmpty()) {
                value$iv = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ComponentsKt.GlassIconButton_yrwZFoE$lambda$6$lambda$5(onClick);
                    }
                };
                $composer2.updateRememberedValue(value$iv);
            } else {
                value$iv = it$iv;
            }
            $composer2.endReplaceableGroup();
            Modifier modifier$iv = ClickableKt.m244clickableXHw0xAI$default(modifierM210backgroundbw27NRU$default, false, null, null, (Function0) value$iv, 7, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            $composer2.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                $composer2.createNode(constructor);
            } else {
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                function0 = constructor;
                measurePolicy$iv = measurePolicy$iv2;
            } else {
                function0 = constructor;
                measurePolicy$iv = measurePolicy$iv2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i5 = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, 1554352220, "C146@5771L97:Components.kt#su8as2");
                IconKt.m1937Iconww6aTOc(icon, contentDescription2, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(20)), tint2, $composer2, ($dirty & 14) | 384 | (($dirty >> 6) & 112) | (($dirty >> 3) & 7168), 0);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                contentDescription3 = contentDescription2;
                modifier4 = modifier3;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i7 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, 1554352220, "C146@5771L97:Components.kt#su8as2");
            IconKt.m1937Iconww6aTOc(icon, contentDescription2, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(20)), tint2, $composer2, ($dirty & 14) | 384 | (($dirty >> 6) & 112) | (($dirty >> 3) & 7168), 0);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            contentDescription3 = contentDescription2;
            modifier4 = modifier3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier6 = modifier4;
            final String str2 = contentDescription3;
            final long j2 = tint2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.GlassIconButton_yrwZFoE$lambda$8(icon, onClick, modifier6, str2, j2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GlassIconButton_yrwZFoE$lambda$6$lambda$5(Function0 $onClick) {
        $onClick.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x035a  */
    /* JADX INFO: renamed from: GradientAvatar-942rkJo, reason: not valid java name */
    public static final void m6465GradientAvatar942rkJo(final String name, Modifier modifier, float size, Brush gradient, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float f;
        Brush brush;
        Modifier.Companion modifier3;
        float size2;
        Brush gradient2;
        Modifier modifier4;
        Function0<ComposeUiNode> function0;
        Brush gradient3;
        float size3;
        Intrinsics.checkNotNullParameter(name, "name");
        Composer $composer2 = $composer.startRestartGroup(1601354505);
        ComposerKt.sourceInformation($composer2, "C(GradientAvatar)P(2,1,3:c#ui.unit.Dp)164@6242L414:Components.kt#su8as2");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(name) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            f = size;
        } else if (($changed & 384) == 0) {
            f = size;
            $dirty |= $composer2.changed(f) ? 256 : 128;
        } else {
            f = size;
        }
        if (($changed & 3072) == 0) {
            if ((i & 8) == 0) {
                brush = gradient;
                int i4 = $composer2.changed(brush) ? 2048 : 1024;
                $dirty |= i4;
            } else {
                brush = gradient;
            }
            $dirty |= i4;
        } else {
            brush = gradient;
        }
        if (($dirty & 1171) == 1170 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier4 = modifier2;
            gradient3 = brush;
            size3 = f;
        } else {
            $composer2.startDefaults();
            ComposerKt.sourceInformation($composer2, "155@6026L7");
            if (($changed & 1) == 0 || $composer2.getDefaultsInvalid()) {
                modifier3 = i2 != 0 ? Modifier.INSTANCE : modifier2;
                size2 = i3 != 0 ? Dp.m6094constructorimpl(48) : f;
                if ((i & 8) != 0) {
                    ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
                    ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
                    Object objConsume = $composer2.consume(localLanChatColors);
                    ComposerKt.sourceInformationMarkerEnd($composer2);
                    gradient2 = ((LanChatColors) objConsume).getAccentGradient();
                    $dirty &= -7169;
                } else {
                    gradient2 = brush;
                }
            } else {
                $composer2.skipToGroupEnd();
                if ((i & 8) != 0) {
                    $dirty &= -7169;
                }
                modifier3 = modifier2;
                size2 = f;
                gradient2 = brush;
            }
            $composer2.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1601354505, $dirty, -1, "com.saketh.lanchat.ui.components.GradientAvatar (Components.kt:156)");
            }
            Iterable $this$mapNotNull$iv = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) name).toString(), new String[]{" "}, false, 0, 6, (Object) null);
            Collection destination$iv$iv = new ArrayList();
            for (Object element$iv$iv$iv : $this$mapNotNull$iv) {
                String it = (String) element$iv$iv$iv;
                Character chFirstOrNull = StringsKt.firstOrNull(it);
                String string = chFirstOrNull != null ? chFirstOrNull.toString() : null;
                if (string != null) {
                    destination$iv$iv.add(string);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(CollectionsKt.take((List) destination$iv$iv, 2), "", null, null, 0, null, null, 62, null);
            if (strJoinToString$default.length() == 0) {
                strJoinToString$default = "P";
            }
            String initials = strJoinToString$default.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(initials, "toUpperCase(...)");
            Modifier modifier$iv = BorderKt.m221borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m611size3ABfNKs(modifier3, size2), RoundedCornerShapeKt.getCircleShape()), gradient2, null, 0.0f, 6, null), Dp.m6094constructorimpl((float) 1.5d), ColorKt.Color(1728053247), RoundedCornerShapeKt.getCircleShape());
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            $composer2.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer2, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer2, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv = (48 << 3) & 112;
            $composer2.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer2, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer2, 0);
            CompositionLocalMap localMap$iv$iv = $composer2.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            modifier4 = modifier3;
            if (!($composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer2.startReusableNode();
            if ($composer2.getInserting()) {
                function0 = constructor;
                $composer2.createNode(function0);
            } else {
                function0 = constructor;
                $composer2.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer2);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting()) {
                gradient3 = gradient2;
            } else {
                gradient3 = gradient2;
                if (!Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                }
                function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
                $composer2.startReplaceableGroup(2058660585);
                int i5 = ($changed$iv$iv$iv >> 9) & 14;
                ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                int i6 = ((48 >> 6) & 112) | 6;
                ComposerKt.sourceInformationMarkerStart($composer2, -1087303978, "C172@6485L165:Components.kt#su8as2");
                TextKt.m2464Text4IGK_g(initials, (Modifier) null, Color.INSTANCE.m3783getWhite0d7_KjU(), TextUnitKt.getSp(0.4f * size2), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 196992, 0, 131026);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                ComposerKt.sourceInformationMarkerEnd($composer2);
                $composer2.endReplaceableGroup();
                $composer2.endNode();
                $composer2.endReplaceableGroup();
                $composer2.endReplaceableGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                size3 = size2;
            }
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
            $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer2)), $composer2, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer2.startReplaceableGroup(2058660585);
            int i7 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer2, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            int i8 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer2, -1087303978, "C172@6485L165:Components.kt#su8as2");
            TextKt.m2464Text4IGK_g(initials, (Modifier) null, Color.INSTANCE.m3783getWhite0d7_KjU(), TextUnitKt.getSp(0.4f * size2), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer2, 196992, 0, 131026);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            size3 = size2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier4;
            final float f2 = size3;
            final Brush brush2 = gradient3;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.GradientAvatar_942rkJo$lambda$12(name, modifier5, f2, brush2, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: StatusIndicator-6a0pyJM, reason: not valid java name */
    public static final void m6466StatusIndicator6a0pyJM(final boolean isOnline, Modifier modifier, float size, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        float size2;
        Modifier modifier3;
        Composer $composer2 = $composer.startRestartGroup(524284426);
        ComposerKt.sourceInformation($composer2, "C(StatusIndicator)P(!,2:c#ui.unit.Dp)189@6865L43,190@6945L286,200@7237L215:Components.kt#su8as2");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(isOnline) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            size2 = size;
        } else if (($changed & 384) == 0) {
            size2 = size;
            $dirty |= $composer2.changed(size2) ? 256 : 128;
        } else {
            size2 = size;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            float size3 = i3 != 0 ? Dp.m6094constructorimpl(10) : size2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(524284426, $dirty, -1, "com.saketh.lanchat.ui.components.StatusIndicator (Components.kt:186)");
            }
            long color = isOnline ? com.saketh.lanchat.ui.theme.ColorKt.getStatusOnline() : Color.INSTANCE.m3776getGray0d7_KjU();
            InfiniteTransition infiniteTransition = InfiniteTransitionKt.rememberInfiniteTransition("pulse", $composer2, 6, 0);
            Modifier modifierM210backgroundbw27NRU$default = BackgroundKt.m210backgroundbw27NRU$default(ClipKt.clip(SizeKt.m611size3ABfNKs(modifier4, size3), RoundedCornerShapeKt.getCircleShape()), Color.m3744copywmQWz5c(color, (14 & 1) != 0 ? Color.m3748getAlphaimpl(color) : StatusIndicator_6a0pyJM$lambda$13(InfiniteTransitionKt.animateFloat(infiniteTransition, isOnline ? 0.5f : 1.0f, 1.0f, AnimationSpecKt.m127infiniteRepeatable9IiC70o$default(AnimationSpecKt.tween$default(1200, 0, EasingKt.getFastOutSlowInEasing(), 2, null), RepeatMode.Reverse, 0L, 4, null), "alpha", $composer2, InfiniteTransition.$stable | 24960 | (InfiniteRepeatableSpec.$stable << 9), 0)), (14 & 2) != 0 ? Color.m3752getRedimpl(color) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(color) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(color) : 0.0f), null, 2, null);
            float fM6094constructorimpl = Dp.m6094constructorimpl(1);
            long jM3783getWhite0d7_KjU = Color.INSTANCE.m3783getWhite0d7_KjU();
            BoxKt.Box(BorderKt.m221borderxT4_qwU(modifierM210backgroundbw27NRU$default, fM6094constructorimpl, Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU) : 0.6f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU) : 0.0f), RoundedCornerShapeKt.getCircleShape()), $composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            size2 = size3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final float f = size2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.StatusIndicator_6a0pyJM$lambda$14(isOnline, modifier5, f, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float StatusIndicator_6a0pyJM$lambda$13(State<Float> state) {
        Object thisObj$iv = state.getValue();
        return ((Number) thisObj$iv).floatValue();
    }

    public static final void NetworkStatusBanner(final NetworkDiagnostics diagnostics, Modifier modifier, Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function1;
        Modifier modifier3;
        Function0<Unit> function2;
        Intrinsics.checkNotNullParameter(diagnostics, "diagnostics");
        Composer $composer2 = $composer.startRestartGroup(804191111);
        ComposerKt.sourceInformation($composer2, "C(NetworkStatusBanner)215@7646L7,218@7704L2543:Components.kt#su8as2");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer2.changed(diagnostics) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer2.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function1 = function0;
        } else if (($changed & 384) == 0) {
            function1 = function0;
            $dirty |= $composer2.changedInstance(function1) ? 256 : 128;
        } else {
            function1 = function0;
        }
        if (($dirty & 147) == 146 && $composer2.getSkipping()) {
            $composer2.skipToGroupEnd();
            function2 = function1;
            modifier3 = modifier2;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            Function0<Unit> function3 = i3 != 0 ? null : function1;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(804191111, $dirty, -1, "com.saketh.lanchat.ui.components.NetworkStatusBanner (Components.kt:214)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer2, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer2.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer2);
            final LanChatColors colors = (LanChatColors) objConsume;
            final boolean isWifi = diagnostics.isWifiConnected();
            m6463GlassCardafqeVBk(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(16)), 0L, 0L, 0.0f, function3, ComposableLambdaKt.composableLambda($composer2, -121814292, true, new Function2<Composer, Integer, Unit>() { // from class: com.saketh.lanchat.ui.components.ComponentsKt.NetworkStatusBanner.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer $composer3, int $changed2) {
                    Function0<ComposeUiNode> function4;
                    Function0<ComposeUiNode> function5;
                    Function0<ComposeUiNode> function6;
                    Function0<ComposeUiNode> function7;
                    String ssid;
                    Function0<ComposeUiNode> function8;
                    String str;
                    ComposerKt.sourceInformation($composer3, "C223@7851L2390:Components.kt#su8as2");
                    if (($changed2 & 3) != 2 || !$composer3.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-121814292, $changed2, -1, "com.saketh.lanchat.ui.components.NetworkStatusBanner.<anonymous> (Components.kt:223)");
                        }
                        Modifier modifier$iv = PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(12));
                        Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
                        boolean z = isWifi;
                        NetworkDiagnostics networkDiagnostics = diagnostics;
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
                            function4 = constructor;
                            $composer3.createNode(function4);
                        } else {
                            function4 = constructor;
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
                        int i4 = ($changed$iv$iv$iv >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        int i5 = ((390 >> 6) & 112) | 6;
                        RowScope $this$invoke_u24lambda_u244 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -638401019, "C229@8067L582,244@8663L40,246@8717L1514:Components.kt#su8as2");
                        Modifier modifier$iv2 = BackgroundKt.m210backgroundbw27NRU$default(ClipKt.clip(SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(36)), RoundedCornerShapeKt.getCircleShape()), ColorKt.Color(z ? 855700222 : 871318596), null, 2, null);
                        Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
                        $composer3.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv2 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer3, ((48 >> 3) & 14) | ((48 >> 3) & 112));
                        int $changed$iv$iv2 = (48 << 3) & 112;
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
                            function5 = constructor2;
                            $composer3.createNode(function5);
                        } else {
                            function5 = constructor2;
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
                        int i6 = ($changed$iv$iv$iv2 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        int i7 = ((48 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -958178370, "C236@8351L284:Components.kt#su8as2");
                        Icons.Filled filled = Icons.INSTANCE.getDefault();
                        IconKt.m1937Iconww6aTOc(z ? WifiKt.getWifi(filled) : WifiOffKt.getWifiOff(filled), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(20)), z ? com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan() : com.saketh.lanchat.ui.theme.ColorKt.getStatusFailed(), $composer3, 432, 0);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), $composer3, 6);
                        Modifier modifier$iv3 = RowScope.weight$default($this$invoke_u24lambda_u244, Modifier.INSTANCE, 1.0f, false, 2, null);
                        $composer3.startReplaceableGroup(-483455358);
                        ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                        Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                        Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
                        int $i$f$Column = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, $i$f$Column);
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
                        int i8 = ($changed$iv$iv$iv3 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        int i9 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -957722825, "C247@8774L1005,269@9796L40,270@9853L364:Components.kt#su8as2");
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
                            function7 = constructor4;
                            $composer3.createNode(function7);
                        } else {
                            function7 = constructor4;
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
                        int i10 = ($changed$iv$iv$iv4 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        int i11 = ((384 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -560000726, "C248@8848L289,254@9158L39,255@9218L543:Components.kt#su8as2");
                        if (z) {
                            ssid = networkDiagnostics.getSsid();
                            if (ssid == null) {
                                ssid = "Connected to Wi-Fi";
                            }
                        } else {
                            ssid = "Wi-Fi Disconnected";
                        }
                        TextKt.m2464Text4IGK_g(ssid, (Modifier) null, lanChatColors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(14), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 199680, 0, 131026);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(6)), $composer3, 6);
                        Modifier modifier$iv5 = PaddingKt.m563paddingVpY3zN4(BackgroundKt.m210backgroundbw27NRU$default(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(6))), ColorKt.Color(642755838), null, 2, null), Dp.m6094constructorimpl(6), Dp.m6094constructorimpl(2));
                        $composer3.startReplaceableGroup(733328855);
                        ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
                        Alignment contentAlignment$iv2 = Alignment.INSTANCE.getTopStart();
                        int $i$f$Box = ((0 >> 3) & 14) | ((0 >> 3) & 112);
                        MeasurePolicy measurePolicy$iv5 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv2, false, $composer3, $i$f$Box);
                        int $changed$iv$iv5 = (0 << 3) & 112;
                        $composer3.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            function8 = constructor5;
                            $composer3.createNode(function8);
                        } else {
                            function8 = constructor5;
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer3);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i12 = ($changed$iv$iv$iv5 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        int i13 = ((0 >> 6) & 112) | 6;
                        ComposerKt.sourceInformationMarkerStart($composer3, -1874488780, "C261@9507L232:Components.kt#su8as2");
                        TextKt.m2464Text4IGK_g("OFFLINE MESH", (Modifier) null, com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan(), TextUnitKt.getSp(9), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 200070, 0, 131026);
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
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(2)), $composer3, 6);
                        if (z) {
                            String localIp = networkDiagnostics.getLocalIp();
                            if (localIp == null) {
                                localIp = "Resolving...";
                            }
                            str = "IP: " + localIp + " • No Internet Needed";
                        } else {
                            str = "Connect to local router for peer discovery";
                        }
                        TextKt.m2464Text4IGK_g(str, (Modifier) null, lanChatColors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(12), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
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
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    $composer3.skipToGroupEnd();
                }
            }), $composer2, (($dirty << 9) & 458752) | 1572864, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier4;
            function2 = function3;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Function0<Unit> function4 = function2;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.NetworkStatusBanner$lambda$15(diagnostics, modifier5, function4, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void MessageBubble(final Message message, Modifier modifier, Function0<Unit> function0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function2, Function1<? super String, Unit> function3, Function0<Unit> function4, Composer $composer, final int $changed, final int i) {
        Modifier modifier2;
        Function0<Unit> function5;
        Function1<? super String, Unit> function6;
        Function1<? super String, Unit> function7;
        Function1<? super String, Unit> function8;
        Modifier modifier3;
        Function0<ComposeUiNode> function9;
        Composer $composer2;
        Modifier modifierM221borderxT4_qwU;
        Modifier.Companion companionM247combinedClickablecJG_KMw;
        Function0<Unit> function10;
        Function0<ComposeUiNode> function11;
        Function0<ComposeUiNode> function12;
        Function1<? super String, Unit> function13;
        final Function1<? super String, Unit> function14;
        Object value$iv;
        final Message message2;
        final Function1<? super String, Unit> function15;
        Object value$iv2;
        final Function1<? super String, Unit> function16;
        Object value$iv3;
        Function1<? super String, Unit> function17;
        Function0<ComposeUiNode> function18;
        final Function0<Unit> function19;
        Object value$iv4;
        Function0<Unit> function20;
        long jM6551getTextMuted0d7_KjU;
        long jM6551getTextMuted0d7_KjU2;
        long jM6551getTextMuted0d7_KjU3;
        Object value$iv5;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer $composer3 = $composer.startRestartGroup(803765616);
        ComposerKt.sourceInformation($composer3, "C(MessageBubble)P(!2,6!2,5)295@10635L7,298@10688L6013:Components.kt#su8as2");
        int $dirty = $changed;
        if ((i & 1) != 0) {
            $dirty |= 6;
        } else if (($changed & 6) == 0) {
            $dirty |= $composer3.changed(message) ? 4 : 2;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            $dirty |= 48;
            modifier2 = modifier;
        } else if (($changed & 48) == 0) {
            modifier2 = modifier;
            $dirty |= $composer3.changed(modifier2) ? 32 : 16;
        } else {
            modifier2 = modifier;
        }
        int i3 = i & 4;
        if (i3 != 0) {
            $dirty |= 384;
            function5 = function0;
        } else if (($changed & 384) == 0) {
            function5 = function0;
            $dirty |= $composer3.changedInstance(function5) ? 256 : 128;
        } else {
            function5 = function0;
        }
        int i4 = i & 8;
        if (i4 != 0) {
            $dirty |= 3072;
            function6 = function1;
        } else if (($changed & 3072) == 0) {
            function6 = function1;
            $dirty |= $composer3.changedInstance(function6) ? 2048 : 1024;
        } else {
            function6 = function1;
        }
        int i5 = i & 16;
        if (i5 != 0) {
            $dirty |= 24576;
            function7 = function2;
        } else if (($changed & 24576) == 0) {
            function7 = function2;
            $dirty |= $composer3.changedInstance(function7) ? 16384 : 8192;
        } else {
            function7 = function2;
        }
        int i6 = i & 32;
        if (i6 != 0) {
            $dirty |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            function8 = function3;
        } else if (($changed & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            function8 = function3;
            $dirty |= $composer3.changedInstance(function8) ? 131072 : 65536;
        } else {
            function8 = function3;
        }
        int i7 = i & 64;
        if (i7 != 0) {
            $dirty |= 1572864;
        } else if (($changed & 1572864) == 0) {
            $dirty |= $composer3.changedInstance(function4) ? 1048576 : 524288;
        }
        if (($dirty & 599187) == 599186 && $composer3.getSkipping()) {
            $composer3.skipToGroupEnd();
            function10 = function4;
            $dirty = $dirty;
            modifier3 = modifier2;
            function17 = function8;
            function20 = function5;
            function13 = function6;
            $composer2 = $composer3;
        } else {
            Modifier.Companion modifier4 = i2 != 0 ? Modifier.INSTANCE : modifier2;
            if (i3 != 0) {
                function5 = null;
            }
            if (i4 != 0) {
                function6 = null;
            }
            if (i5 != 0) {
                function7 = null;
            }
            if (i6 != 0) {
                function8 = null;
            }
            Function0<Unit> function21 = i7 != 0 ? null : function4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(803765616, $dirty, -1, "com.saketh.lanchat.ui.components.MessageBubble (Components.kt:294)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer3, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer3.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            LanChatColors colors = (LanChatColors) objConsume;
            boolean isOutgoing = message.isOutgoing();
            modifier3 = modifier4;
            Modifier modifier$iv = PaddingKt.m563paddingVpY3zN4(SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null), Dp.m6094constructorimpl(14), Dp.m6094constructorimpl(5));
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Horizontal horizontalAlignment$iv = isOutgoing ? companion.getEnd() : companion.getStart();
            $composer3.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                function9 = constructor;
                $composer3.createNode(function9);
            } else {
                function9 = constructor;
                $composer3.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer3);
            Function0<Unit> function22 = function5;
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer3.startReplaceableGroup(2058660585);
            int i8 = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i9 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1965057034, "C304@10908L5787:Components.kt#su8as2");
            $composer2 = $composer3;
            Modifier modifierClip = ClipKt.clip(SizeKt.m618widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(320), 1, null), RoundedCornerShapeKt.m833RoundedCornerShapea9UjIt4(Dp.m6094constructorimpl(22), Dp.m6094constructorimpl(22), isOutgoing ? Dp.m6094constructorimpl(6) : Dp.m6094constructorimpl(22), isOutgoing ? Dp.m6094constructorimpl(22) : Dp.m6094constructorimpl(6)));
            if (isOutgoing) {
                modifierM221borderxT4_qwU = BackgroundKt.background$default(Modifier.INSTANCE, colors.getOutgoingBubbleGradient(), null, 0.0f, 6, null);
            } else {
                modifierM221borderxT4_qwU = BorderKt.m221borderxT4_qwU(BackgroundKt.m210backgroundbw27NRU$default(Modifier.INSTANCE, colors.m6546getIncomingBubbleBackground0d7_KjU(), null, 2, null), Dp.m6094constructorimpl(1), colors.m6545getCardBorder0d7_KjU(), RoundedCornerShapeKt.m833RoundedCornerShapea9UjIt4(Dp.m6094constructorimpl(22), Dp.m6094constructorimpl(22), Dp.m6094constructorimpl(22), Dp.m6094constructorimpl(6)));
            }
            Modifier modifierThen = modifierClip.then(modifierM221borderxT4_qwU);
            $composer3.startReplaceableGroup(1737751819);
            ComposerKt.sourceInformation($composer3, "328@11997L2");
            if (function21 == null || message.getDeletedForEveryone()) {
                companionM247combinedClickablecJG_KMw = Modifier.INSTANCE;
            } else {
                Modifier.Companion companion2 = Modifier.INSTANCE;
                $composer3.startReplaceableGroup(1737755444);
                ComposerKt.sourceInformation($composer3, "CC(remember):Components.kt#9igjgp");
                Object it$iv = $composer3.rememberedValue();
                if (it$iv == Composer.INSTANCE.getEmpty()) {
                    value$iv5 = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    $composer3.updateRememberedValue(value$iv5);
                } else {
                    value$iv5 = it$iv;
                }
                $composer3.endReplaceableGroup();
                companionM247combinedClickablecJG_KMw = ClickableKt.m247combinedClickablecJG_KMw(companion2, (47 & 1) != 0, (47 & 2) != 0 ? null : null, (47 & 4) != 0 ? null : null, (47 & 8) != 0 ? null : null, (47 & 16) != 0 ? null : function21, (47 & 32) != 0 ? null : null, (Function0) value$iv5);
            }
            $composer3.endReplaceableGroup();
            Modifier modifier$iv2 = PaddingKt.m563paddingVpY3zN4(modifierThen.then(companionM247combinedClickablecJG_KMw), Dp.m6094constructorimpl(16), Dp.m6094constructorimpl(12));
            $composer3.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer3, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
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
            function10 = function21;
            if (!($composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer3.startReusableNode();
            if ($composer3.getInserting()) {
                function11 = constructor2;
                $composer3.createNode(function11);
            } else {
                function11 = constructor2;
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
            int i10 = ($changed$iv$iv$iv2 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i11 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, -1347649202, "C333@12169L4516:Components.kt#su8as2");
            $composer3.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Modifier modifier$iv3 = Modifier.INSTANCE;
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv3 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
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
                function12 = constructor3;
                $composer3.createNode(function12);
            } else {
                function12 = constructor3;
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
            int i12 = ($changed$iv$iv$iv3 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            int i13 = ((0 >> 6) & 112) | 6;
            ColumnScope $this$MessageBubble_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer3, 1765014742, "C358@13394L40,360@13452L3219:Components.kt#su8as2");
            if (message.getDeletedForEveryone()) {
                $composer3.startReplaceableGroup(1764917742);
                ComposerKt.sourceInformation($composer3, "335@12248L284");
                if (isOutgoing) {
                    long jM3783getWhite0d7_KjU = Color.INSTANCE.m3783getWhite0d7_KjU();
                    jM6551getTextMuted0d7_KjU3 = Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU) : 0.78f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU) : 0.0f);
                } else {
                    jM6551getTextMuted0d7_KjU3 = colors.m6551getTextMuted0d7_KjU();
                }
                TextKt.m2464Text4IGK_g("This message was deleted", (Modifier) null, jM6551getTextMuted0d7_KjU3, TextUnitKt.getSp(14), FontStyle.m5677boximpl(FontStyle.INSTANCE.m5686getItalic_LCdwA()), (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131042);
                $composer3.endReplaceableGroup();
                function13 = function6;
                function14 = function8;
            } else if (message.getFileTransfer() != null) {
                $composer3.startReplaceableGroup(1765283573);
                ComposerKt.sourceInformation($composer3, "345@12774L57,346@12869L58,347@12962L65,342@12612L437");
                FileTransfer fileTransfer = message.getFileTransfer();
                $composer3.startReplaceableGroup(1858065417);
                ComposerKt.sourceInformation($composer3, "CC(remember):Components.kt#9igjgp");
                boolean invalid$iv = (($dirty & 7168) == 2048) | (($dirty & 14) == 4);
                Object it$iv2 = $composer3.rememberedValue();
                if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                    message2 = message;
                    function15 = function6;
                    value$iv = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.MessageBubble$lambda$30$lambda$29$lambda$28$lambda$19$lambda$18(function15, message2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv);
                } else {
                    value$iv = it$iv2;
                    message2 = message;
                    function15 = function6;
                }
                Function0 function23 = (Function0) value$iv;
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(1858068458);
                ComposerKt.sourceInformation($composer3, "CC(remember):Components.kt#9igjgp");
                function13 = function15;
                boolean invalid$iv2 = ((57344 & $dirty) == 16384) | (($dirty & 14) == 4);
                Object it$iv3 = $composer3.rememberedValue();
                if (invalid$iv2 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    function16 = function7;
                    value$iv2 = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.MessageBubble$lambda$30$lambda$29$lambda$28$lambda$21$lambda$20(function16, message2);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv2);
                } else {
                    value$iv2 = it$iv3;
                    function16 = function7;
                }
                Function0 function24 = (Function0) value$iv2;
                $composer3.endReplaceableGroup();
                $composer3.startReplaceableGroup(1858071441);
                ComposerKt.sourceInformation($composer3, "CC(remember):Components.kt#9igjgp");
                function7 = function16;
                boolean invalid$iv3 = (($dirty & 14) == 4) | ((458752 & $dirty) == 131072);
                Object it$iv4 = $composer3.rememberedValue();
                if (invalid$iv3 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    function14 = function8;
                    value$iv3 = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ComponentsKt.MessageBubble$lambda$30$lambda$29$lambda$28$lambda$24$lambda$23(message2, function14);
                        }
                    };
                    $composer3.updateRememberedValue(value$iv3);
                } else {
                    value$iv3 = it$iv4;
                    function14 = function8;
                }
                $composer3.endReplaceableGroup();
                FileTransferPreview(fileTransfer, isOutgoing, function23, function24, (Function0) value$iv3, $composer3, 0);
                $composer3.endReplaceableGroup();
            } else {
                function13 = function6;
                function14 = function8;
                $composer3.startReplaceableGroup(1765757315);
                ComposerKt.sourceInformation($composer3, "350@13095L263");
                TextKt.m2464Text4IGK_g(message.getText(), (Modifier) null, isOutgoing ? colors.m6549getOutgoingBubbleText0d7_KjU() : colors.m6547getIncomingBubbleText0d7_KjU(), TextUnitKt.getSp(15), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(20), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 6, 130034);
                $composer3.endReplaceableGroup();
            }
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
            Modifier modifier$iv4 = $this$MessageBubble_u24lambda_u2430_u24lambda_u2429_u24lambda_u2428.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd());
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            $composer3.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            function17 = function14;
            MeasurePolicy measurePolicy$iv4 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer3, ((384 >> 3) & 14) | ((384 >> 3) & 112));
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
                function18 = constructor4;
                $composer3.createNode(function18);
            } else {
                function18 = constructor4;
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
            int i14 = ($changed$iv$iv$iv4 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i15 = ((384 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer3, 1304367137, "C364@13626L237:Components.kt#su8as2");
            TextKt.m2464Text4IGK_g(NetworkUtils.INSTANCE.formatTimestamp(message.getTimestamp()), (Modifier) null, isOutgoing ? ColorKt.Color(3439329279L) : colors.m6551getTextMuted0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
            if (message.getDeletedForEveryone() && message.getDeletePending()) {
                $composer3.startReplaceableGroup(1304608998);
                ComposerKt.sourceInformation($composer3, "371@13968L39,372@14032L235,377@14292L345");
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                if (isOutgoing) {
                    long jM3783getWhite0d7_KjU2 = Color.INSTANCE.m3783getWhite0d7_KjU();
                    jM6551getTextMuted0d7_KjU = Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU2, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU2) : 0.8f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU2) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU2) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU2) : 0.0f);
                } else {
                    jM6551getTextMuted0d7_KjU = colors.m6551getTextMuted0d7_KjU();
                }
                TextKt.m2464Text4IGK_g("Waiting for recipient", (Modifier) null, jM6551getTextMuted0d7_KjU, TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 0, 131058);
                ImageVector schedule = ScheduleKt.getSchedule(Icons.INSTANCE.getDefault());
                if (isOutgoing) {
                    long jM3783getWhite0d7_KjU3 = Color.INSTANCE.m3783getWhite0d7_KjU();
                    jM6551getTextMuted0d7_KjU2 = Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU3, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU3) : 0.8f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU3) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU3) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU3) : 0.0f);
                } else {
                    jM6551getTextMuted0d7_KjU2 = colors.m6551getTextMuted0d7_KjU();
                }
                IconKt.m1937Iconww6aTOc(schedule, "Waiting for everyone to receive the deletion", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), jM6551getTextMuted0d7_KjU2, $composer3, 432, 0);
                $composer3.endReplaceableGroup();
                $dirty = $dirty;
                function19 = function22;
            } else if (isOutgoing) {
                $composer3.startReplaceableGroup(1305380991);
                ComposerKt.sourceInformation($composer3, "384@14707L39");
                SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                switch (WhenMappings.$EnumSwitchMapping$0[message.getStatus().ordinal()]) {
                    case 1:
                    case 2:
                        $dirty = $dirty;
                        function19 = function22;
                        $composer3.startReplaceableGroup(1305518941);
                        ComposerKt.sourceInformation($composer3, "387@14904L310");
                        ImageVector schedule2 = ScheduleKt.getSchedule(Icons.INSTANCE.getDefault());
                        long jM3783getWhite0d7_KjU4 = Color.INSTANCE.m3783getWhite0d7_KjU();
                        IconKt.m1937Iconww6aTOc(schedule2, "Sending", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU4, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU4) : 0.8f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU4) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU4) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU4) : 0.0f), $composer3, 3504, 0);
                        $composer3.endReplaceableGroup();
                        Unit unit = Unit.INSTANCE;
                        break;
                    case 3:
                        $dirty = $dirty;
                        function19 = function22;
                        $composer3.startReplaceableGroup(1305940355);
                        ComposerKt.sourceInformation($composer3, "395@15329L304");
                        ImageVector check = CheckKt.getCheck(Icons.INSTANCE.getDefault());
                        long jM3783getWhite0d7_KjU5 = Color.INSTANCE.m3783getWhite0d7_KjU();
                        IconKt.m1937Iconww6aTOc(check, "Sent", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(12)), Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU5, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU5) : 0.9f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU5) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU5) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU5) : 0.0f), $composer3, 3504, 0);
                        $composer3.endReplaceableGroup();
                        Unit unit2 = Unit.INSTANCE;
                        break;
                    case 4:
                        $dirty = $dirty;
                        function19 = function22;
                        $composer3.startReplaceableGroup(1306360560);
                        ComposerKt.sourceInformation($composer3, "403@15753L291");
                        IconKt.m1937Iconww6aTOc(DoneAllKt.getDoneAll(Icons.INSTANCE.getDefault()), "Delivered", SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(14)), com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan(), $composer3, 3504, 0);
                        $composer3.endReplaceableGroup();
                        Unit unit3 = Unit.INSTANCE;
                        break;
                    case 5:
                        $composer3.startReplaceableGroup(1306769109);
                        ComposerKt.sourceInformation($composer3, "417@16515L26,411@16161L414");
                        ImageVector errorOutline = ErrorOutlineKt.getErrorOutline(Icons.INSTANCE.getDefault());
                        long statusFailed = com.saketh.lanchat.ui.theme.ColorKt.getStatusFailed();
                        Modifier modifierM611size3ABfNKs = SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(14));
                        $composer3.startReplaceableGroup(-1204760183);
                        ComposerKt.sourceInformation($composer3, "CC(remember):Components.kt#9igjgp");
                        boolean invalid$iv4 = ($dirty & 896) == 256;
                        Object it$iv5 = $composer3.rememberedValue();
                        if (invalid$iv4 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                            function19 = function22;
                            value$iv4 = new Function0() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ComponentsKt.MessageBubble$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(function19);
                                }
                            };
                            $composer3.updateRememberedValue(value$iv4);
                        } else {
                            value$iv4 = it$iv5;
                            function19 = function22;
                        }
                        $composer3.endReplaceableGroup();
                        IconKt.m1937Iconww6aTOc(errorOutline, "Failed", ClickableKt.m244clickableXHw0xAI$default(modifierM611size3ABfNKs, false, null, null, (Function0) value$iv4, 7, null), statusFailed, $composer3, 3120, 0);
                        $composer3.endReplaceableGroup();
                        Unit unit4 = Unit.INSTANCE;
                        break;
                    default:
                        $composer3.startReplaceableGroup(-1204814157);
                        $composer3.endReplaceableGroup();
                        throw new NoWhenBranchMatchedException();
                }
                $composer3.endReplaceableGroup();
            } else {
                $dirty = $dirty;
                function19 = function22;
                $composer3.startReplaceableGroup(1307276083);
                $composer3.endReplaceableGroup();
            }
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
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer3.endReplaceableGroup();
            $composer3.endNode();
            $composer3.endReplaceableGroup();
            $composer3.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer3);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function20 = function19;
            function7 = function7;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Modifier modifier5 = modifier3;
            final Function0<Unit> function25 = function20;
            final Function1<? super String, Unit> function26 = function13;
            final Function1<? super String, Unit> function27 = function7;
            final Function1<? super String, Unit> function28 = function17;
            final Function0<Unit> function29 = function10;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.MessageBubble$lambda$31(message, modifier5, function25, function26, function27, function28, function29, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$30$lambda$29$lambda$28$lambda$19$lambda$18(Function1 $onAcceptFile, Message $message) {
        if ($onAcceptFile != null) {
            $onAcceptFile.invoke($message.getFileTransfer().getTransferId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$30$lambda$29$lambda$28$lambda$21$lambda$20(Function1 $onDeclineFile, Message $message) {
        if ($onDeclineFile != null) {
            $onDeclineFile.invoke($message.getFileTransfer().getTransferId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$30$lambda$29$lambda$28$lambda$24$lambda$23(Message $message, Function1 $onOpenFile) {
        String it = $message.getFileTransfer().getLocalUri();
        if (it != null && $onOpenFile != null) {
            $onOpenFile.invoke(it);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MessageBubble$lambda$30$lambda$29$lambda$28$lambda$27$lambda$26$lambda$25(Function0 $onRetryClick) {
        if ($onRetryClick != null) {
            $onRetryClick.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final void FileTransferPreview(final FileTransfer transfer, final boolean isOutgoing, final Function0<Unit> onAccept, final Function0<Unit> onDecline, final Function0<Unit> onOpen, Composer $composer, final int $changed) {
        Function0<ComposeUiNode> function0;
        Function0<ComposeUiNode> function1;
        Function0<ComposeUiNode> function2;
        Composer $composer2;
        Function0<ComposeUiNode> function3;
        Composer $composer3;
        Function0<ComposeUiNode> function4;
        Intrinsics.checkNotNullParameter(transfer, "transfer");
        Intrinsics.checkNotNullParameter(onAccept, "onAccept");
        Intrinsics.checkNotNullParameter(onDecline, "onDecline");
        Intrinsics.checkNotNullParameter(onOpen, "onOpen");
        Composer $composer4 = $composer.startRestartGroup(-971676366);
        ComposerKt.sourceInformation($composer4, "C(FileTransferPreview)P(4)436@16911L7,438@16924L5311:Components.kt#su8as2");
        int $dirty = $changed;
        if (($changed & 6) == 0) {
            $dirty |= $composer4.changed(transfer) ? 4 : 2;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer4.changed(isOutgoing) ? 32 : 16;
        }
        if (($changed & 384) == 0) {
            $dirty |= $composer4.changedInstance(onAccept) ? 256 : 128;
        }
        if (($changed & 3072) == 0) {
            $dirty |= $composer4.changedInstance(onDecline) ? 2048 : 1024;
        }
        if (($changed & 24576) == 0) {
            $dirty |= $composer4.changedInstance(onOpen) ? 16384 : 8192;
        }
        if (($dirty & 9363) != 9362 || !$composer4.getSkipping()) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-971676366, $dirty, -1, "com.saketh.lanchat.ui.components.FileTransferPreview (Components.kt:435)");
            }
            ProvidableCompositionLocal<LanChatColors> localLanChatColors = ThemeKt.getLocalLanChatColors();
            ComposerKt.sourceInformationMarkerStart($composer4, 2023513938, "CC:CompositionLocal.kt#9igjgp");
            Object objConsume = $composer4.consume(localLanChatColors);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            LanChatColors colors = (LanChatColors) objConsume;
            Modifier modifier$iv = SizeKt.fillMaxWidth$default(SizeKt.m618widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m6094constructorimpl(264), 1, null), 0.0f, 1, null);
            $composer4.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer4, ((6 >> 3) & 14) | ((6 >> 3) & 112));
            int $changed$iv$iv = (6 << 3) & 112;
            $composer4.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv = $composer4.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf = LayoutKt.modifierMaterializerOf(modifier$iv);
            int $changed$iv$iv$iv = (($changed$iv$iv << 9) & 7168) | 6;
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function0 = constructor;
                $composer4.createNode(function0);
            } else {
                function0 = constructor;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv = Updater.m3276constructorimpl($composer4);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv))) {
                $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv));
                $this$Layout_u24lambda_u240$iv$iv.apply(Integer.valueOf(compositeKeyHash$iv$iv), setCompositeKeyHash);
            }
            function3ModifierMaterializerOf.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv >> 3) & 112));
            $composer4.startReplaceableGroup(2058660585);
            int i = ($changed$iv$iv$iv >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            int i2 = ((6 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 590064789, "C439@16999L1441,473@18450L41:Components.kt#su8as2");
            Alignment.Vertical verticalAlignment$iv = Alignment.INSTANCE.getCenterVertically();
            $composer4.startReplaceableGroup(693286680);
            ComposerKt.sourceInformation($composer4, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
            Modifier modifier$iv2 = Modifier.INSTANCE;
            Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv2 = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer4, ((384 >> 3) & 14) | ((384 >> 3) & 112));
            int $changed$iv$iv2 = (384 << 3) & 112;
            $composer4.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv2 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv2 = $composer4.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf2 = LayoutKt.modifierMaterializerOf(modifier$iv2);
            int $changed$iv$iv$iv2 = (($changed$iv$iv2 << 9) & 7168) | 6;
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function1 = constructor2;
                $composer4.createNode(function1);
            } else {
                function1 = constructor2;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv2 = Updater.m3276constructorimpl($composer4);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, measurePolicy$iv2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv2, localMap$iv$iv2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash2 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv2.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv2.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv2))) {
                $this$Layout_u24lambda_u240$iv$iv2.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv2));
                $this$Layout_u24lambda_u240$iv$iv2.apply(Integer.valueOf(compositeKeyHash$iv$iv2), setCompositeKeyHash2);
            }
            function3ModifierMaterializerOf2.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv2 >> 3) & 112));
            $composer4.startReplaceableGroup(2058660585);
            int i3 = ($changed$iv$iv$iv2 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -326681643, "C92@4661L9:Row.kt#2w3rfo");
            int i4 = ((384 >> 6) & 112) | 6;
            RowScope $this$FileTransferPreview_u24lambda_u2437_u24lambda_u2434 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart($composer4, -99310033, "C440@17065L618,454@17696L40,455@17749L681:Components.kt#su8as2");
            Modifier modifier$iv3 = BackgroundKt.m210backgroundbw27NRU$default(ClipKt.clip(SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(44)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(14))), ColorKt.Color(isOutgoing ? 654311423 : 860859646), null, 2, null);
            Alignment contentAlignment$iv = Alignment.INSTANCE.getCenter();
            $composer4.startReplaceableGroup(733328855);
            ComposerKt.sourceInformation($composer4, "CC(Box)P(2,1,3)71@3309L67,72@3381L130:Box.kt#2w3rfo");
            MeasurePolicy measurePolicy$iv3 = BoxKt.rememberBoxMeasurePolicy(contentAlignment$iv, false, $composer4, ((48 >> 3) & 14) | ((48 >> 3) & 112));
            int $changed$iv$iv3 = (48 << 3) & 112;
            $composer4.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv3 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv3 = $composer4.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf3 = LayoutKt.modifierMaterializerOf(modifier$iv3);
            int $changed$iv$iv$iv3 = (($changed$iv$iv3 << 9) & 7168) | 6;
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function2 = constructor3;
                $composer4.createNode(function2);
            } else {
                function2 = constructor3;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv3 = Updater.m3276constructorimpl($composer4);
            $composer2 = $composer4;
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, measurePolicy$iv3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv3, localMap$iv$iv3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash3 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv3.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv3.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv3))) {
                $this$Layout_u24lambda_u240$iv$iv3.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv3));
                $this$Layout_u24lambda_u240$iv$iv3.apply(Integer.valueOf(compositeKeyHash$iv$iv3), setCompositeKeyHash3);
            }
            function3ModifierMaterializerOf3.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv3 >> 3) & 112));
            $composer4.startReplaceableGroup(2058660585);
            int i5 = ($changed$iv$iv$iv3 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, -1253629263, "C73@3426L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            int i6 = ((48 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1222622231, "C447@17367L302:Components.kt#su8as2");
            Icons.Filled filled = Icons.INSTANCE.getDefault();
            IconKt.m1937Iconww6aTOc(isOutgoing ? FileUploadKt.getFileUpload(filled) : FileDownloadKt.getFileDownload(filled), (String) null, SizeKt.m611size3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(22)), isOutgoing ? Color.INSTANCE.m3783getWhite0d7_KjU() : com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan(), $composer4, 432, 0);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endReplaceableGroup();
            $composer4.endNode();
            $composer4.endReplaceableGroup();
            $composer4.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer4, 6);
            Modifier modifier$iv4 = RowScope.weight$default($this$FileTransferPreview_u24lambda_u2437_u24lambda_u2434, Modifier.INSTANCE, 1.0f, false, 2, null);
            $composer4.startReplaceableGroup(-483455358);
            ComposerKt.sourceInformation($composer4, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
            Arrangement.Vertical verticalArrangement$iv2 = Arrangement.INSTANCE.getTop();
            Alignment.Horizontal horizontalAlignment$iv2 = Alignment.INSTANCE.getStart();
            MeasurePolicy measurePolicy$iv4 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv2, horizontalAlignment$iv2, $composer4, ((0 >> 3) & 14) | ((0 >> 3) & 112));
            int $changed$iv$iv4 = (0 << 3) & 112;
            $composer4.startReplaceableGroup(-1323940314);
            ComposerKt.sourceInformation($composer4, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
            int compositeKeyHash$iv$iv4 = ComposablesKt.getCurrentCompositeKeyHash($composer4, 0);
            CompositionLocalMap localMap$iv$iv4 = $composer4.getCurrentCompositionLocalMap();
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf4 = LayoutKt.modifierMaterializerOf(modifier$iv4);
            int $changed$iv$iv$iv4 = (($changed$iv$iv4 << 9) & 7168) | 6;
            if (!($composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            $composer4.startReusableNode();
            if ($composer4.getInserting()) {
                function3 = constructor4;
                $composer4.createNode(function3);
            } else {
                function3 = constructor4;
                $composer4.useNode();
            }
            Composer $this$Layout_u24lambda_u240$iv$iv4 = Updater.m3276constructorimpl($composer4);
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, measurePolicy$iv4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv4, localMap$iv$iv4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash4 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if ($this$Layout_u24lambda_u240$iv$iv4.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv4.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv4))) {
                $this$Layout_u24lambda_u240$iv$iv4.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv4));
                $this$Layout_u24lambda_u240$iv$iv4.apply(Integer.valueOf(compositeKeyHash$iv$iv4), setCompositeKeyHash4);
            }
            function3ModifierMaterializerOf4.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer4)), $composer4, Integer.valueOf(($changed$iv$iv$iv4 >> 3) & 112));
            $composer4.startReplaceableGroup(2058660585);
            int i7 = ($changed$iv$iv$iv4 >> 9) & 14;
            ComposerKt.sourceInformationMarkerStart($composer4, 276693656, "C79@3979L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            int i8 = ((0 >> 6) & 112) | 6;
            ComposerKt.sourceInformationMarkerStart($composer4, 1223067267, "C456@17806L369,465@18192L224:Components.kt#su8as2");
            TextKt.m2464Text4IGK_g(transfer.getFileName(), (Modifier) null, isOutgoing ? Color.INSTANCE.m3783getWhite0d7_KjU() : colors.m6552getTextPrimary0d7_KjU(), TextUnitKt.getSp(13), (FontStyle) null, FontWeight.INSTANCE.getSemiBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(16), TextOverflow.INSTANCE.m6014getEllipsisgIe3tQ8(), false, 2, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 199680, 3126, 119762);
            TextKt.m2464Text4IGK_g(NetworkUtils.INSTANCE.formatFileSize(transfer.getFileSize()), (Modifier) null, isOutgoing ? ColorKt.Color(3439329279L) : colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3072, 0, 131058);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endReplaceableGroup();
            $composer4.endNode();
            $composer4.endReplaceableGroup();
            $composer4.endReplaceableGroup();
            ComposerKt.sourceInformationMarkerEnd($composer4);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer4.endReplaceableGroup();
            $composer4.endNode();
            $composer4.endReplaceableGroup();
            $composer4.endReplaceableGroup();
            SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(10)), $composer4, 6);
            switch (WhenMappings.$EnumSwitchMapping$1[transfer.getStatus().ordinal()]) {
                case 1:
                    $composer3 = $composer4;
                    $composer3.startReplaceableGroup(591512271);
                    ComposerKt.sourceInformation($composer3, "");
                    if (!isOutgoing) {
                        $composer3.startReplaceableGroup(591541504);
                        ComposerKt.sourceInformation($composer3, "478@18625L265,484@18911L40,485@18972L1151");
                        TextKt.m2464Text4IGK_g("Accepting once will allow future files from this contact automatically.", (Modifier) null, colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(10), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, TextUnitKt.getSp(13), 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3078, 6, 130034);
                        SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                        Modifier modifier$iv5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.Horizontal horizontalArrangement$iv2 = Arrangement.INSTANCE.getSpaceBetween();
                        $composer3.startReplaceableGroup(693286680);
                        ComposerKt.sourceInformation($composer3, "CC(Row)P(2,1,3)90@4553L58,91@4616L130:Row.kt#2w3rfo");
                        Alignment.Vertical verticalAlignment$iv2 = Alignment.INSTANCE.getTop();
                        MeasurePolicy measurePolicy$iv5 = RowKt.rowMeasurePolicy(horizontalArrangement$iv2, verticalAlignment$iv2, $composer3, ((54 >> 3) & 14) | ((54 >> 3) & 112));
                        int $changed$iv$iv5 = (54 << 3) & 112;
                        $composer3.startReplaceableGroup(-1323940314);
                        ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv5 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                        CompositionLocalMap localMap$iv$iv5 = $composer3.getCurrentCompositionLocalMap();
                        Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf5 = LayoutKt.modifierMaterializerOf(modifier$iv5);
                        int $changed$iv$iv$iv5 = (($changed$iv$iv5 << 9) & 7168) | 6;
                        if (!($composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        $composer3.startReusableNode();
                        if ($composer3.getInserting()) {
                            $composer3.createNode(constructor5);
                        } else {
                            $composer3.useNode();
                        }
                        Composer $this$Layout_u24lambda_u240$iv$iv5 = Updater.m3276constructorimpl($composer3);
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, measurePolicy$iv5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv5, localMap$iv$iv5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash5 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                        if ($this$Layout_u24lambda_u240$iv$iv5.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv5.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv5))) {
                            $this$Layout_u24lambda_u240$iv$iv5.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv5));
                            $this$Layout_u24lambda_u240$iv$iv5.apply(Integer.valueOf(compositeKeyHash$iv$iv5), setCompositeKeyHash5);
                        }
                        function3ModifierMaterializerOf5.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv5 >> 3) & 112));
                        $composer3.startReplaceableGroup(2058660585);
                        int i9 = ($changed$iv$iv$iv5 >> 9) & 14;
                        ComposerKt.sourceInformationMarkerStart($composer3, -326681643, "C92@4661L9:Row.kt#2w3rfo");
                        int i10 = ((54 >> 6) & 112) | 6;
                        RowScope $this$FileTransferPreview_u24lambda_u2437_u24lambda_u2435 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart($composer3, -97246859, "C492@19328L41,489@19158L437,497@19620L39,501@19855L48,498@19684L417:Components.kt#su8as2");
                        ButtonKt.Button(onAccept, RowScope.weight$default($this$FileTransferPreview_u24lambda_u2437_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(8)), ButtonDefaults.INSTANCE.m1606buttonColorsro_MJ88(com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan(), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ComponentsKt.INSTANCE.m6467getLambda1$app_debug(), $composer3, (($dirty >> 6) & 14) | 805306368, 484);
                        SpacerKt.Spacer(SizeKt.m616width3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(8)), $composer3, 6);
                        ButtonKt.Button(onDecline, RowScope.weight$default($this$FileTransferPreview_u24lambda_u2437_u24lambda_u2435, Modifier.INSTANCE, 1.0f, false, 2, null), false, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(8)), ButtonDefaults.INSTANCE.m1606buttonColorsro_MJ88(ColorKt.Color(871318596), 0L, 0L, 0L, $composer3, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ComponentsKt.INSTANCE.m6468getLambda2$app_debug(), $composer3, (($dirty >> 9) & 14) | 805306368, 484);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        ComposerKt.sourceInformationMarkerEnd($composer3);
                        $composer3.endReplaceableGroup();
                        $composer3.endNode();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                        $composer3.endReplaceableGroup();
                    } else {
                        $composer3.startReplaceableGroup(593029256);
                        ComposerKt.sourceInformation($composer3, "508@20169L82");
                        long jM3783getWhite0d7_KjU = Color.INSTANCE.m3783getWhite0d7_KjU();
                        TextKt.m2464Text4IGK_g("Waiting for recipient...", (Modifier) null, Color.m3744copywmQWz5c(jM3783getWhite0d7_KjU, (14 & 1) != 0 ? Color.m3748getAlphaimpl(jM3783getWhite0d7_KjU) : 0.8f, (14 & 2) != 0 ? Color.m3752getRedimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 4) != 0 ? Color.m3751getGreenimpl(jM3783getWhite0d7_KjU) : 0.0f, (14 & 8) != 0 ? Color.m3749getBlueimpl(jM3783getWhite0d7_KjU) : 0.0f), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3462, 0, 131058);
                        $composer3.endReplaceableGroup();
                    }
                    $composer3.endReplaceableGroup();
                    Unit unit = Unit.INSTANCE;
                    break;
                case 2:
                case 3:
                    $composer3 = $composer4;
                    $composer3.startReplaceableGroup(593262748);
                    ComposerKt.sourceInformation($composer3, "512@20378L806");
                    $composer3.startReplaceableGroup(-483455358);
                    ComposerKt.sourceInformation($composer3, "CC(Column)P(2,3,1)77@3865L61,78@3931L133:Column.kt#2w3rfo");
                    Modifier modifier$iv6 = Modifier.INSTANCE;
                    Arrangement.Vertical verticalArrangement$iv3 = Arrangement.INSTANCE.getTop();
                    Alignment.Horizontal horizontalAlignment$iv3 = Alignment.INSTANCE.getStart();
                    MeasurePolicy measurePolicy$iv6 = ColumnKt.columnMeasurePolicy(verticalArrangement$iv3, horizontalAlignment$iv3, $composer3, ((0 >> 3) & 14) | ((0 >> 3) & 112));
                    int $changed$iv$iv6 = (0 << 3) & 112;
                    $composer3.startReplaceableGroup(-1323940314);
                    ComposerKt.sourceInformation($composer3, "CC(Layout)P(!1,2)78@3182L23,80@3272L420:Layout.kt#80mrfh");
                    int compositeKeyHash$iv$iv6 = ComposablesKt.getCurrentCompositeKeyHash($composer3, 0);
                    CompositionLocalMap localMap$iv$iv6 = $composer3.getCurrentCompositionLocalMap();
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ModifierMaterializerOf6 = LayoutKt.modifierMaterializerOf(modifier$iv6);
                    int $changed$iv$iv$iv6 = (($changed$iv$iv6 << 9) & 7168) | 6;
                    if (!($composer3.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    $composer3.startReusableNode();
                    if ($composer3.getInserting()) {
                        function4 = constructor6;
                        $composer3.createNode(function4);
                    } else {
                        function4 = constructor6;
                        $composer3.useNode();
                    }
                    Composer $this$Layout_u24lambda_u240$iv$iv6 = Updater.m3276constructorimpl($composer3);
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, measurePolicy$iv6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m3283setimpl($this$Layout_u24lambda_u240$iv$iv6, localMap$iv$iv6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash6 = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if ($this$Layout_u24lambda_u240$iv$iv6.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv6.rememberedValue(), Integer.valueOf(compositeKeyHash$iv$iv6))) {
                        $this$Layout_u24lambda_u240$iv$iv6.updateRememberedValue(Integer.valueOf(compositeKeyHash$iv$iv6));
                        $this$Layout_u24lambda_u240$iv$iv6.apply(Integer.valueOf(compositeKeyHash$iv$iv6), setCompositeKeyHash6);
                    }
                    function3ModifierMaterializerOf6.invoke(SkippableUpdater.m3267boximpl(SkippableUpdater.m3268constructorimpl($composer3)), $composer3, Integer.valueOf(($changed$iv$iv$iv6 >> 3) & 112));
                    $composer3.startReplaceableGroup(2058660585);
                    int i11 = ($changed$iv$iv$iv6 >> 9) & 14;
                    ComposerKt.sourceInformationMarkerStart($composer3, 276693656, "C79@3979L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    int i12 = ((0 >> 6) & 112) | 6;
                    ComposerKt.sourceInformationMarkerStart($composer3, -96013555, "C513@20407L390,522@20818L40,523@20879L287:Components.kt#su8as2");
                    ProgressIndicatorKt.m2088LinearProgressIndicator_5eSRE(transfer.getProgress(), ClipKt.clip(SizeKt.m597height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m6094constructorimpl(6)), RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(3))), com.saketh.lanchat.ui.theme.ColorKt.getAccentCyan(), ColorKt.Color(872415231), 0, $composer3, 3456, 16);
                    SpacerKt.Spacer(SizeKt.m597height3ABfNKs(Modifier.INSTANCE, Dp.m6094constructorimpl(4)), $composer3, 6);
                    TextKt.m2464Text4IGK_g(((int) (transfer.getProgress() * 100)) + "% • " + NetworkUtils.INSTANCE.formatFileSize(transfer.getBytesTransferred()), (Modifier) null, isOutgoing ? Color.INSTANCE.m3783getWhite0d7_KjU() : colors.m6553getTextSecondary0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer3, 3072, 0, 131058);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    ComposerKt.sourceInformationMarkerEnd($composer3);
                    $composer3.endReplaceableGroup();
                    $composer3.endNode();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    $composer3.endReplaceableGroup();
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case 4:
                    $composer4.startReplaceableGroup(594126005);
                    ComposerKt.sourceInformation($composer4, "534@21405L48,531@21261L397");
                    ButtonKt.Button(onOpen, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, RoundedCornerShapeKt.m832RoundedCornerShape0680j_4(Dp.m6094constructorimpl(8)), ButtonDefaults.INSTANCE.m1606buttonColorsro_MJ88(ColorKt.Color(1074837889), 0L, 0L, 0L, $composer4, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$ComponentsKt.INSTANCE.m6469getLambda3$app_debug(), $composer4, (($dirty >> 12) & 14) | 805306416, 484);
                    $composer4.endReplaceableGroup();
                    Unit unit3 = Unit.INSTANCE;
                    $composer3 = $composer4;
                    break;
                case 5:
                    $composer4.startReplaceableGroup(594586913);
                    ComposerKt.sourceInformation($composer4, "541@21732L193");
                    String errorMessage = transfer.getErrorMessage();
                    if (errorMessage == null) {
                        errorMessage = "Network error";
                    }
                    TextKt.m2464Text4IGK_g("Transfer failed: " + errorMessage, (Modifier) null, com.saketh.lanchat.ui.theme.ColorKt.getStatusFailed(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3456, 0, 131058);
                    $composer4.endReplaceableGroup();
                    Unit unit4 = Unit.INSTANCE;
                    $composer3 = $composer4;
                    break;
                case 6:
                    $composer4.startReplaceableGroup(594849731);
                    ComposerKt.sourceInformation($composer4, "548@22001L63");
                    TextKt.m2464Text4IGK_g("Transfer declined", (Modifier) null, Color.INSTANCE.m3776getGray0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3462, 0, 131058);
                    $composer4.endReplaceableGroup();
                    Unit unit5 = Unit.INSTANCE;
                    $composer3 = $composer4;
                    break;
                case 7:
                    $composer4.startReplaceableGroup(594988642);
                    ComposerKt.sourceInformation($composer4, "551@22141L64");
                    TextKt.m2464Text4IGK_g("Transfer cancelled", (Modifier) null, Color.INSTANCE.m3776getGray0d7_KjU(), TextUnitKt.getSp(11), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, $composer4, 3462, 0, 131058);
                    $composer4.endReplaceableGroup();
                    Unit unit6 = Unit.INSTANCE;
                    $composer3 = $composer4;
                    break;
                default:
                    $composer4.startReplaceableGroup(-2059129072);
                    $composer4.endReplaceableGroup();
                    throw new NoWhenBranchMatchedException();
            }
            ComposerKt.sourceInformationMarkerEnd($composer3);
            ComposerKt.sourceInformationMarkerEnd($composer4);
            $composer2.endReplaceableGroup();
            $composer2.endNode();
            $composer2.endReplaceableGroup();
            $composer2.endReplaceableGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer4.skipToGroupEnd();
            $composer2 = $composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.saketh.lanchat.ui.components.ComponentsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ComponentsKt.FileTransferPreview$lambda$38(transfer, isOutgoing, onAccept, onDecline, onOpen, $changed, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
