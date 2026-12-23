package com.saketh.lanchat.ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Type.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Typography", "Landroidx/compose/material3/Typography;", "getTypography", "()Landroidx/compose/material3/Typography;", "app_debug"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TypeKt {
    private static final Typography Typography;

    static {
        GenericFontFamily sansSerif = FontFamily.INSTANCE.getSansSerif();
        FontWeight bold = FontWeight.INSTANCE.getBold();
        GenericFontFamily genericFontFamily = sansSerif;
        TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(32), bold, (FontStyle) null, (FontSynthesis) null, genericFontFamily, (String) null, TextUnitKt.getSp(-0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(40), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null);
        GenericFontFamily sansSerif2 = FontFamily.INSTANCE.getSansSerif();
        FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
        GenericFontFamily genericFontFamily2 = sansSerif2;
        TextStyle textStyle2 = new TextStyle(0L, TextUnitKt.getSp(22), semiBold, (FontStyle) null, (FontSynthesis) null, genericFontFamily2, (String) null, TextUnitKt.getSp(0), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(28), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null);
        GenericFontFamily sansSerif3 = FontFamily.INSTANCE.getSansSerif();
        FontWeight semiBold2 = FontWeight.INSTANCE.getSemiBold();
        GenericFontFamily genericFontFamily3 = sansSerif3;
        TextStyle textStyle3 = new TextStyle(0L, TextUnitKt.getSp(17), semiBold2, (FontStyle) null, (FontSynthesis) null, genericFontFamily3, (String) null, TextUnitKt.getSp(0.15d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null);
        GenericFontFamily sansSerif4 = FontFamily.INSTANCE.getSansSerif();
        FontWeight normal = FontWeight.INSTANCE.getNormal();
        GenericFontFamily genericFontFamily4 = sansSerif4;
        TextStyle textStyle4 = new TextStyle(0L, TextUnitKt.getSp(15), normal, (FontStyle) null, (FontSynthesis) null, genericFontFamily4, (String) null, TextUnitKt.getSp(0.15d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(22), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null);
        GenericFontFamily sansSerif5 = FontFamily.INSTANCE.getSansSerif();
        FontWeight normal2 = FontWeight.INSTANCE.getNormal();
        GenericFontFamily genericFontFamily5 = sansSerif5;
        TextStyle textStyle5 = new TextStyle(0L, TextUnitKt.getSp(13), normal2, (FontStyle) null, (FontSynthesis) null, genericFontFamily5, (String) null, TextUnitKt.getSp(0.25d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null);
        GenericFontFamily sansSerif6 = FontFamily.INSTANCE.getSansSerif();
        FontWeight medium = FontWeight.INSTANCE.getMedium();
        GenericFontFamily genericFontFamily6 = sansSerif6;
        Typography = new Typography(textStyle, null, null, null, null, null, textStyle2, textStyle3, null, textStyle4, textStyle5, null, null, null, new TextStyle(0L, TextUnitKt.getSp(11), medium, (FontStyle) null, (FontSynthesis) null, genericFontFamily6, (String) null, TextUnitKt.getSp(0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(16), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null), 14654, null);
    }

    public static final Typography getTypography() {
        return Typography;
    }
}
