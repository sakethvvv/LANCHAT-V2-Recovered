package com.saketh.lanchat.notifications;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build;
import androidx.compose.animation.core.AnimationConstants;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import com.saketh.lanchat.MainActivity;
import com.saketh.lanchat.R;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LanChatAlerts.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fJ\u001e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u001a\u001a\u00020\u00112\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000fJ\b\u0010\u001b\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0002J\b\u0010\u001e\u001a\u00020\u0016H\u0002J\f\u0010\u001f\u001a\u00020 *\u00020\u0003H\u0002R\u0018\u0010\u0006\u001a\n \u0007*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/saketh/lanchat/notifications/LanChatAlerts;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "notificationManager", "Landroidx/core/app/NotificationManagerCompat;", "lock", "ringtone", "Landroid/media/Ringtone;", "ringingCallId", "", "showMessage", "", "peerId", "peerName", "message", "appVisible", "", "clearMessage", "showIncomingCall", "callId", "stopIncomingCall", "startRingtoneLocked", "stopRingtoneLocked", "createChannels", "canNotify", "launchIntent", "Landroid/content/Intent;", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LanChatAlerts {
    private static final String CALL_CHANNEL_ID = "lanchat_calls_v1";
    private static final int CALL_NOTIFICATION_ID = 202610;
    private static final String MESSAGE_CHANNEL_ID = "lanchat_messages_v1";
    private final Context appContext;
    private final Object lock;
    private final NotificationManagerCompat notificationManager;
    private String ringingCallId;
    private Ringtone ringtone;
    public static final int $stable = 8;

    public LanChatAlerts(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.appContext = context.getApplicationContext();
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.appContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(...)");
        this.notificationManager = notificationManagerCompatFrom;
        this.lock = new Object();
        createChannels();
    }

    public final void showMessage(String peerId, String peerName, String message, boolean appVisible) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        Intrinsics.checkNotNullParameter(peerName, "peerName");
        Intrinsics.checkNotNullParameter(message, "message");
        if (appVisible || !canNotify()) {
            return;
        }
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        Intent launchIntent = launchIntent(appContext);
        PendingIntent pendingIntent = PendingIntent.getActivity(this.appContext, peerId.hashCode(), launchIntent, 201326592);
        String str = message;
        if (StringsKt.isBlank(str)) {
            str = "Sent you a message";
        }
        String safeBody = StringsKt.take(str, AnimationConstants.DefaultDurationMillis);
        NotificationCompat.Builder smallIcon = new NotificationCompat.Builder(this.appContext, MESSAGE_CHANNEL_ID).setSmallIcon(R.mipmap.ic_launcher);
        String str2 = peerName;
        if (StringsKt.isBlank(str2)) {
            str2 = "New message";
        }
        Notification notification = smallIcon.setContentTitle(str2).setContentText(safeBody).setStyle(new NotificationCompat.BigTextStyle().bigText(safeBody)).setCategory(NotificationCompat.CATEGORY_MESSAGE).setPriority(0).setAutoCancel(true).setContentIntent(pendingIntent).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            LanChatAlerts $this$showMessage_u24lambda_u242 = this;
            $this$showMessage_u24lambda_u242.notificationManager.notify(peerId.hashCode(), notification);
            Result.m6558constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void clearMessage(String peerId) {
        Intrinsics.checkNotNullParameter(peerId, "peerId");
        try {
            Result.Companion companion = Result.INSTANCE;
            LanChatAlerts $this$clearMessage_u24lambda_u243 = this;
            $this$clearMessage_u24lambda_u243.notificationManager.cancel(peerId.hashCode());
            Result.m6558constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void showIncomingCall(String callId, String peerName, boolean appVisible) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(peerName, "peerName");
        synchronized (this.lock) {
            if (!Intrinsics.areEqual(this.ringingCallId, callId)) {
                stopRingtoneLocked();
                this.ringingCallId = callId;
                startRingtoneLocked();
            }
            Unit unit = Unit.INSTANCE;
        }
        if (appVisible || !canNotify()) {
            try {
                Result.Companion companion = Result.INSTANCE;
                LanChatAlerts $this$showIncomingCall_u24lambda_u245 = this;
                $this$showIncomingCall_u24lambda_u245.notificationManager.cancel(CALL_NOTIFICATION_ID);
                Result.m6558constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m6558constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Context context = this.appContext;
        Context appContext = this.appContext;
        Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
        PendingIntent pendingIntent = PendingIntent.getActivity(context, CALL_NOTIFICATION_ID, launchIntent(appContext), 201326592);
        NotificationCompat.Builder contentTitle = new NotificationCompat.Builder(this.appContext, CALL_CHANNEL_ID).setSmallIcon(R.mipmap.ic_launcher).setContentTitle("Incoming LANCHAT call");
        String str = peerName;
        if (StringsKt.isBlank(str)) {
            str = "A contact";
        }
        Notification notification = contentTitle.setContentText(((Object) str) + " is calling").setCategory(NotificationCompat.CATEGORY_CALL).setPriority(2).setOngoing(true).setAutoCancel(false).setContentIntent(pendingIntent).build();
        Intrinsics.checkNotNullExpressionValue(notification, "build(...)");
        try {
            Result.Companion companion3 = Result.INSTANCE;
            LanChatAlerts $this$showIncomingCall_u24lambda_u247 = this;
            $this$showIncomingCall_u24lambda_u247.notificationManager.notify(CALL_NOTIFICATION_ID, notification);
            Result.m6558constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m6558constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static /* synthetic */ void stopIncomingCall$default(LanChatAlerts lanChatAlerts, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        lanChatAlerts.stopIncomingCall(str);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x000e A[Catch: all -> 0x0034, TryCatch #0 {, blocks: (B:6:0x0006, B:9:0x0011, B:8:0x000e), top: B:19:0x0006 }] */
    public final void stopIncomingCall(String callId) {
        synchronized (this.lock) {
            if (callId != null) {
                if (Intrinsics.areEqual(this.ringingCallId, callId)) {
                    stopRingtoneLocked();
                }
                Unit unit = Unit.INSTANCE;
            } else {
                stopRingtoneLocked();
                Unit unit2 = Unit.INSTANCE;
            }
            throw th;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LanChatAlerts $this$stopIncomingCall_u24lambda_u249 = this;
            $this$stopIncomingCall_u24lambda_u249.notificationManager.cancel(CALL_NOTIFICATION_ID);
            Result.m6558constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void startRingtoneLocked() {
        Object objM6558constructorimpl;
        Uri uri = RingtoneManager.getDefaultUri(1);
        if (uri == null && (uri = RingtoneManager.getDefaultUri(2)) == null) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            LanChatAlerts $this$startRingtoneLocked_u24lambda_u2411 = this;
            Ringtone $this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410 = RingtoneManager.getRingtone($this$startRingtoneLocked_u24lambda_u2411.appContext, uri);
            if ($this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410 == null) {
                $this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410 = null;
            } else {
                $this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410.setAudioAttributes(new AudioAttributes.Builder().setUsage(6).setContentType(4).build());
                if (Build.VERSION.SDK_INT >= 28) {
                    $this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410.setLooping(true);
                }
                $this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410.play();
            }
            objM6558constructorimpl = Result.m6558constructorimpl($this$startRingtoneLocked_u24lambda_u2411_u24lambda_u2410);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM6558constructorimpl = Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
        this.ringtone = (Ringtone) (Result.m6564isFailureimpl(objM6558constructorimpl) ? null : objM6558constructorimpl);
    }

    private final void stopRingtoneLocked() {
        Unit unit;
        try {
            Result.Companion companion = Result.INSTANCE;
            LanChatAlerts $this$stopRingtoneLocked_u24lambda_u2412 = this;
            Ringtone ringtone = $this$stopRingtoneLocked_u24lambda_u2412.ringtone;
            if (ringtone != null) {
                ringtone.stop();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m6558constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m6558constructorimpl(ResultKt.createFailure(th));
        }
        this.ringtone = null;
        this.ringingCallId = null;
    }

    private final void createChannels() {
        NotificationManager manager = (NotificationManager) this.appContext.getSystemService(NotificationManager.class);
        if (manager == null) {
            return;
        }
        Uri notificationSound = RingtoneManager.getDefaultUri(2);
        AudioAttributes notificationAttributes = new AudioAttributes.Builder().setUsage(5).setContentType(4).build();
        NotificationChannel $this$createChannels_u24lambda_u2413 = new NotificationChannel(MESSAGE_CHANNEL_ID, "Messages", 3);
        $this$createChannels_u24lambda_u2413.setDescription("Alerts for new LANCHAT messages");
        $this$createChannels_u24lambda_u2413.setSound(notificationSound, notificationAttributes);
        manager.createNotificationChannel($this$createChannels_u24lambda_u2413);
        NotificationChannel $this$createChannels_u24lambda_u2414 = new NotificationChannel(CALL_CHANNEL_ID, "Incoming calls", 4);
        $this$createChannels_u24lambda_u2414.setDescription("Incoming LAN voice calls");
        $this$createChannels_u24lambda_u2414.setSound(null, null);
        $this$createChannels_u24lambda_u2414.setLockscreenVisibility(1);
        manager.createNotificationChannel($this$createChannels_u24lambda_u2414);
    }

    private final boolean canNotify() {
        return (Build.VERSION.SDK_INT < 33 || ContextCompat.checkSelfPermission(this.appContext, "android.permission.POST_NOTIFICATIONS") == 0) && this.notificationManager.areNotificationsEnabled();
    }

    private final Intent launchIntent(Context $this$launchIntent) {
        Intent intentAddFlags;
        Intent launchIntentForPackage = $this$launchIntent.getPackageManager().getLaunchIntentForPackage($this$launchIntent.getPackageName());
        if (launchIntentForPackage != null && (intentAddFlags = launchIntentForPackage.addFlags(335544320)) != null) {
            return intentAddFlags;
        }
        Intent intentAddFlags2 = new Intent($this$launchIntent, (Class<?>) MainActivity.class).addFlags(268435456);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags2, "addFlags(...)");
        return intentAddFlags2;
    }
}
