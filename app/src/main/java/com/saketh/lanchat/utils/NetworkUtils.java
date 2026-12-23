package com.saketh.lanchat.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import androidx.compose.material3.CalendarModelKt;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NetworkUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\r¨\u0006\u0010"}, d2 = {"Lcom/saketh/lanchat/utils/NetworkUtils;", "", "<init>", "()V", "getLocalIpAddress", "", "isWifiConnected", "", "context", "Landroid/content/Context;", "getWifiSsid", "formatFileSize", "bytes", "", "formatTimestamp", "epochMs", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkUtils {
    public static final int $stable = 0;
    public static final NetworkUtils INSTANCE = new NetworkUtils();

    private NetworkUtils() {
    }

    public final String getLocalIpAddress() {
        String host;
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return null;
            }
            Iterator it = CollectionsKt.iterator(networkInterfaces);
            while (it.hasNext()) {
                NetworkInterface intf = (NetworkInterface) it.next();
                if (!intf.isLoopback() && intf.isUp()) {
                    Enumeration<InetAddress> inetAddresses = intf.getInetAddresses();
                    Intrinsics.checkNotNull(inetAddresses);
                    Iterator it2 = CollectionsKt.iterator(inetAddresses);
                    while (it2.hasNext()) {
                        InetAddress addr = (InetAddress) it2.next();
                        if (!addr.isLoopbackAddress() && (addr instanceof Inet4Address) && (host = ((Inet4Address) addr).getHostAddress()) != null && (StringsKt.startsWith$default(host, "192.168.", false, 2, (Object) null) || StringsKt.startsWith$default(host, "10.", false, 2, (Object) null) || StringsKt.startsWith$default(host, "172.", false, 2, (Object) null))) {
                            return host;
                        }
                    }
                }
            }
            Enumeration<NetworkInterface> networkInterfaces2 = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces2 == null) {
                return null;
            }
            Iterator it3 = CollectionsKt.iterator(networkInterfaces2);
            while (it3.hasNext()) {
                NetworkInterface intf2 = (NetworkInterface) it3.next();
                if (!intf2.isLoopback() && intf2.isUp()) {
                    Enumeration<InetAddress> inetAddresses2 = intf2.getInetAddresses();
                    Intrinsics.checkNotNullExpressionValue(inetAddresses2, "getInetAddresses(...)");
                    Iterator it4 = CollectionsKt.iterator(inetAddresses2);
                    while (it4.hasNext()) {
                        InetAddress addr2 = (InetAddress) it4.next();
                        if (!addr2.isLoopbackAddress() && (addr2 instanceof Inet4Address)) {
                            return ((Inet4Address) addr2).getHostAddress();
                        }
                    }
                }
            }
        } catch (Exception e) {
        }
        return null;
    }

    public final boolean isWifiConnected(Context context) {
        Network activeNetwork;
        NetworkCapabilities caps;
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        ConnectivityManager cm = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if (cm == null || (activeNetwork = cm.getActiveNetwork()) == null || (caps = cm.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return caps.hasTransport(1);
    }

    public final String getWifiSsid(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getApplicationContext().getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            WifiInfo info = wifiManager != null ? wifiManager.getConnectionInfo() : null;
            String rawSsid = info != null ? info.getSSID() : null;
            return (rawSsid == null || Intrinsics.areEqual(rawSsid, "<unknown ssid>") || Intrinsics.areEqual(rawSsid, "0x")) ? "Local Wi-Fi Network" : StringsKt.removeSurrounding(rawSsid, (CharSequence) "\"");
        } catch (Exception e) {
            return "Local Wi-Fi Network";
        }
    }

    public final String formatFileSize(long bytes) {
        if (bytes <= 0) {
            return "0 B";
        }
        String[] units = {"B", "KB", "MB", "GB", "TB"};
        int digitGroups = RangesKt.coerceIn((int) (Math.log10(bytes) / Math.log10(1024.0d)), 0, units.length - 1);
        double value = bytes / Math.pow(1024.0d, digitGroups);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%.1f %s", Arrays.copyOf(new Object[]{Double.valueOf(value), units[digitGroups]}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String formatTimestamp(long epochMs) {
        long now = System.currentTimeMillis();
        long diff = now - epochMs;
        Date date = new Date(epochMs);
        if (diff < 60000) {
            return "Just now";
        }
        if (diff < CalendarModelKt.MillisecondsIn24Hours) {
            String str = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(date);
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (diff < 172800000) {
            return "Yesterday " + new SimpleDateFormat("h:mm a", Locale.getDefault()).format(date);
        }
        String str2 = new SimpleDateFormat("MMM d, h:mm a", Locale.getDefault()).format(date);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }
}
