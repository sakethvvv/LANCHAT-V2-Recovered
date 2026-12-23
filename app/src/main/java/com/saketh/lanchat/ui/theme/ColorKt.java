package com.saketh.lanchat.ui.theme;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.TileMode;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: Color.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\b\u000b\"\u0013\u0010\u0000\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0002\u0010\u0003\"\u0013\u0010\u0005\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0006\u0010\u0003\"\u0013\u0010\u0007\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\b\u0010\u0003\"\u0013\u0010\t\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\n\u0010\u0003\"\u0013\u0010\u000b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\f\u0010\u0003\"\u0013\u0010\r\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u000e\u0010\u0003\"\u0013\u0010\u000f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0010\u0010\u0003\"\u0013\u0010\u0011\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0012\u0010\u0003\"\u0013\u0010\u0013\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0014\u0010\u0003\"\u0013\u0010\u0015\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0016\u0010\u0003\"\u0013\u0010\u0017\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u0018\u0010\u0003\"\u0013\u0010\u0019\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001a\u0010\u0003\"\u0013\u0010\u001b\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001c\u0010\u0003\"\u0013\u0010\u001d\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\u001e\u0010\u0003\"\u0013\u0010\u001f\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b \u0010\u0003\"\u0013\u0010!\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b\"\u0010\u0003\"\u0013\u0010#\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b$\u0010\u0003\"\u0013\u0010%\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b&\u0010\u0003\"\u0013\u0010'\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b(\u0010\u0003\"\u0013\u0010)\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b*\u0010\u0003\"\u0013\u0010+\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b,\u0010\u0003\"\u0013\u0010-\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b.\u0010\u0003\"\u0013\u0010/\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b0\u0010\u0003\"\u0013\u00101\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b2\u0010\u0003\"\u0013\u00103\u001a\u00020\u0001¢\u0006\n\n\u0002\u0010\u0004\u001a\u0004\b4\u0010\u0003\"\u0011\u00105\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b7\u00108\"\u0011\u00109\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b:\u00108\"\u0011\u0010;\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b<\u00108\"\u0011\u0010=\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b>\u00108\"\u0011\u0010?\u001a\u000206¢\u0006\b\n\u0000\u001a\u0004\b@\u00108¨\u0006A"}, d2 = {"DarkBackgroundStart", "Landroidx/compose/ui/graphics/Color;", "getDarkBackgroundStart", "()J", "J", "DarkBackgroundEnd", "getDarkBackgroundEnd", "DarkSurfaceGlass", "getDarkSurfaceGlass", "DarkCardGlass", "getDarkCardGlass", "DarkBorderGlass", "getDarkBorderGlass", "DarkTextPrimary", "getDarkTextPrimary", "DarkTextSecondary", "getDarkTextSecondary", "DarkTextMuted", "getDarkTextMuted", "LightBackgroundStart", "getLightBackgroundStart", "LightBackgroundEnd", "getLightBackgroundEnd", "LightSurfaceGlass", "getLightSurfaceGlass", "LightCardGlass", "getLightCardGlass", "LightBorderGlass", "getLightBorderGlass", "LightTextPrimary", "getLightTextPrimary", "LightTextSecondary", "getLightTextSecondary", "LightTextMuted", "getLightTextMuted", "AccentCyan", "getAccentCyan", "AccentBlue", "getAccentBlue", "AccentIndigo", "getAccentIndigo", "AccentViolet", "getAccentViolet", "AccentNeonPurple", "getAccentNeonPurple", "StatusOnline", "getStatusOnline", "StatusOffline", "getStatusOffline", "StatusSending", "getStatusSending", "StatusFailed", "getStatusFailed", "PrimaryGradient", "Landroidx/compose/ui/graphics/Brush;", "getPrimaryGradient", "()Landroidx/compose/ui/graphics/Brush;", "OutgoingBubbleGradient", "getOutgoingBubbleGradient", "CardGlowGradient", "getCardGlowGradient", "GlassHighlightGradient", "getGlassHighlightGradient", "RadarPulseGradient", "getRadarPulseGradient", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ColorKt {
    private static final long DarkBackgroundStart = androidx.compose.ui.graphics.ColorKt.Color(4278652952L);
    private static final long DarkBackgroundEnd = androidx.compose.ui.graphics.ColorKt.Color(4278917927L);
    private static final long DarkSurfaceGlass = androidx.compose.ui.graphics.ColorKt.Color(4061210420L);
    private static final long DarkCardGlass = androidx.compose.ui.graphics.ColorKt.Color(3860213309L);
    private static final long DarkBorderGlass = androidx.compose.ui.graphics.ColorKt.Color(1078357116);
    private static final long DarkTextPrimary = androidx.compose.ui.graphics.ColorKt.Color(4294114044L);
    private static final long DarkTextSecondary = androidx.compose.ui.graphics.ColorKt.Color(4288985798L);
    private static final long DarkTextMuted = androidx.compose.ui.graphics.ColorKt.Color(4286092194L);
    private static final long LightBackgroundStart = androidx.compose.ui.graphics.ColorKt.Color(4293916664L);
    private static final long LightBackgroundEnd = androidx.compose.ui.graphics.ColorKt.Color(4294638845L);
    private static final long LightSurfaceGlass = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    private static final long LightCardGlass = androidx.compose.ui.graphics.ColorKt.Color(4294967295L);
    private static final long LightBorderGlass = androidx.compose.ui.graphics.ColorKt.Color(4291879397L);
    private static final long LightTextPrimary = androidx.compose.ui.graphics.ColorKt.Color(4279248179L);
    private static final long LightTextSecondary = androidx.compose.ui.graphics.ColorKt.Color(4283460216L);
    private static final long LightTextMuted = androidx.compose.ui.graphics.ColorKt.Color(4285959834L);
    private static final long AccentCyan = androidx.compose.ui.graphics.ColorKt.Color(4281980613L);
    private static final long AccentBlue = androidx.compose.ui.graphics.ColorKt.Color(4282228479L);
    private static final long AccentIndigo = androidx.compose.ui.graphics.ColorKt.Color(4280711640L);
    private static final long AccentViolet = androidx.compose.ui.graphics.ColorKt.Color(4282541800L);
    private static final long AccentNeonPurple = androidx.compose.ui.graphics.ColorKt.Color(4284843508L);
    private static final long StatusOnline = androidx.compose.ui.graphics.ColorKt.Color(4279286145L);
    private static final long StatusOffline = androidx.compose.ui.graphics.ColorKt.Color(4284773515L);
    private static final long StatusSending = androidx.compose.ui.graphics.ColorKt.Color(4294286859L);
    private static final long StatusFailed = androidx.compose.ui.graphics.ColorKt.Color(4293870660L);
    private static final Brush PrimaryGradient = Brush.INSTANCE.m3707linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(4281915590L)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(4281506799L)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(4284050667L))}), (14 & 2) != 0 ? Offset.INSTANCE.m3521getZeroF1C5BW0() : 0, (14 & 4) != 0 ? Offset.INSTANCE.m3519getInfiniteF1C5BW0() : 0, (14 & 8) != 0 ? TileMode.INSTANCE.m4118getClamp3opZhB0() : 0);
    private static final Brush OutgoingBubbleGradient = Brush.INSTANCE.m3707linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(4279668423L)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(4282605538L))}), (14 & 2) != 0 ? Offset.INSTANCE.m3521getZeroF1C5BW0() : 0, (14 & 4) != 0 ? Offset.INSTANCE.m3519getInfiniteF1C5BW0() : 0, (14 & 8) != 0 ? TileMode.INSTANCE.m4118getClamp3opZhB0() : 0);
    private static final Brush CardGlowGradient = Brush.INSTANCE.m3707linearGradientmHitzGk((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(641324741)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(440559336))}), (14 & 2) != 0 ? Offset.INSTANCE.m3521getZeroF1C5BW0() : 0, (14 & 4) != 0 ? Offset.INSTANCE.m3519getInfiniteF1C5BW0() : 0, (14 & 8) != 0 ? TileMode.INSTANCE.m4118getClamp3opZhB0() : 0);
    private static final Brush GlassHighlightGradient = Brush.Companion.m3703verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(872415231)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(100663295))}), 0.0f, 0.0f, 0, 14, (Object) null);
    private static final Brush RadarPulseGradient = Brush.INSTANCE.m3709radialGradientP_VxKs((List<Color>) CollectionsKt.listOf((Object[]) new Color[]{Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(1295636165)), Color.m3736boximpl(androidx.compose.ui.graphics.ColorKt.Color(3790533))}), (14 & 2) != 0 ? Offset.INSTANCE.m3520getUnspecifiedF1C5BW0() : 0, (14 & 4) != 0 ? Float.POSITIVE_INFINITY : 0.0f, (14 & 8) != 0 ? TileMode.INSTANCE.m4118getClamp3opZhB0() : 0);

    public static final long getDarkBackgroundStart() {
        return DarkBackgroundStart;
    }

    public static final long getDarkBackgroundEnd() {
        return DarkBackgroundEnd;
    }

    public static final long getDarkSurfaceGlass() {
        return DarkSurfaceGlass;
    }

    public static final long getDarkCardGlass() {
        return DarkCardGlass;
    }

    public static final long getDarkBorderGlass() {
        return DarkBorderGlass;
    }

    public static final long getDarkTextPrimary() {
        return DarkTextPrimary;
    }

    public static final long getDarkTextSecondary() {
        return DarkTextSecondary;
    }

    public static final long getDarkTextMuted() {
        return DarkTextMuted;
    }

    public static final long getLightBackgroundStart() {
        return LightBackgroundStart;
    }

    public static final long getLightBackgroundEnd() {
        return LightBackgroundEnd;
    }

    public static final long getLightSurfaceGlass() {
        return LightSurfaceGlass;
    }

    public static final long getLightCardGlass() {
        return LightCardGlass;
    }

    public static final long getLightBorderGlass() {
        return LightBorderGlass;
    }

    public static final long getLightTextPrimary() {
        return LightTextPrimary;
    }

    public static final long getLightTextSecondary() {
        return LightTextSecondary;
    }

    public static final long getLightTextMuted() {
        return LightTextMuted;
    }

    public static final long getAccentCyan() {
        return AccentCyan;
    }

    public static final long getAccentBlue() {
        return AccentBlue;
    }

    public static final long getAccentIndigo() {
        return AccentIndigo;
    }

    public static final long getAccentViolet() {
        return AccentViolet;
    }

    public static final long getAccentNeonPurple() {
        return AccentNeonPurple;
    }

    public static final long getStatusOnline() {
        return StatusOnline;
    }

    public static final long getStatusOffline() {
        return StatusOffline;
    }

    public static final long getStatusSending() {
        return StatusSending;
    }

    public static final long getStatusFailed() {
        return StatusFailed;
    }

    public static final Brush getPrimaryGradient() {
        return PrimaryGradient;
    }

    public static final Brush getOutgoingBubbleGradient() {
        return OutgoingBubbleGradient;
    }

    public static final Brush getCardGlowGradient() {
        return CardGlowGradient;
    }

    public static final Brush getGlassHighlightGradient() {
        return GlassHighlightGradient;
    }

    public static final Brush getRadarPulseGradient() {
        return RadarPulseGradient;
    }
}
