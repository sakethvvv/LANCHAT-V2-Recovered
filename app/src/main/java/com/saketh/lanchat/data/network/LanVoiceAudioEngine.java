package com.saketh.lanchat.data.network;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.os.Build;
import android.util.Log;
import androidx.autofill.HintConstants;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 B2\u00020\u0001:\u0001BBt\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012[\u0010\u0006\u001aW\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u00101\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\b2\u0006\u00102\u001a\u00020\u0011H\u0086@¢\u0006\u0002\u00103J\u000e\u00104\u001a\u0002052\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0011J\u000e\u00108\u001a\u0002052\u0006\u00109\u001a\u00020\u0011J\u0006\u0010:\u001a\u00020;J\u000e\u0010<\u001a\u000205H\u0086@¢\u0006\u0002\u0010=J\u000e\u0010>\u001a\u000205H\u0082@¢\u0006\u0002\u0010=J\u0010\u0010?\u001a\u0002052\u0006\u00109\u001a\u00020\u0011H\u0002J\b\u0010@\u001a\u000205H\u0002J\b\u0010A\u001a\u000205H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Re\u0010\u0006\u001aW\b\u0001\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0018\u0010\u0015\u001a\n \u0016*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000e0)X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010-\u001a\n \u0016*\u0004\u0018\u00010.0.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/R\u0018\u00100\u001a\n \u0016*\u0004\u0018\u00010.0.X\u0082\u0004¢\u0006\u0004\n\u0002\u0010/¨\u0006C"}, d2 = {"Lcom/saketh/lanchat/data/network/LanVoiceAudioEngine;", "", "context", "Landroid/content/Context;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "sendFrame", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", HintConstants.AUTOFILL_HINT_NAME, "callId", "", "sequence", "", "pcm", "Lkotlin/coroutines/Continuation;", "", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function4;)V", "Lkotlin/jvm/functions/Function4;", "appContext", "kotlin.jvm.PlatformType", "Landroid/content/Context;", "audioManager", "Landroid/media/AudioManager;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "sentBytes", "Ljava/util/concurrent/atomic/AtomicLong;", "receivedBytes", "sentFrames", "receivedFrames", "recorder", "Landroid/media/AudioRecord;", "player", "Landroid/media/AudioTrack;", "captureJob", "Lkotlinx/coroutines/Job;", "playbackJob", "playbackQueue", "Lkotlinx/coroutines/channels/Channel;", "muted", "focusRequest", "Landroid/media/AudioFocusRequest;", "audioFormatIn", "Landroid/media/AudioFormat;", "Landroid/media/AudioFormat;", "audioFormatOut", "start", "speakerOn", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "play", "", "setMuted", "value", "setSpeaker", "enabled", "stats", "Lcom/saketh/lanchat/data/network/LanVoiceAudioStats;", "stop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "stopUnlocked", "setSpeakerRoute", "requestAudioFocus", "abandonAudioFocus", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LanVoiceAudioEngine {
    private static final int FRAME_BYTES = 640;
    private static final int SAMPLE_RATE = 16000;
    private static final String TAG = "LanVoiceAudio";
    private final Context appContext;
    private final AudioFormat audioFormatIn;
    private final AudioFormat audioFormatOut;
    private final AudioManager audioManager;
    private Job captureJob;
    private AudioFocusRequest focusRequest;
    private volatile boolean muted;
    private final Mutex mutex;
    private Job playbackJob;
    private Channel<byte[]> playbackQueue;
    private AudioTrack player;
    private final AtomicLong receivedBytes;
    private final AtomicLong receivedFrames;
    private AudioRecord recorder;
    private final CoroutineScope scope;
    private final Function4<String, Integer, byte[], Continuation<? super Boolean>, Object> sendFrame;
    private final AtomicLong sentBytes;
    private final AtomicLong sentFrames;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.LanVoiceAudioEngine$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.LanVoiceAudioEngine", f = "LanVoiceAudioEngine.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {255, 63, 145}, m = "start", n = {"this", "callId", "$this$withLock_u24default$iv", "speakerOn", "this", "callId", "$this$withLock_u24default$iv", "speakerOn", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "Z$0", "L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LanVoiceAudioEngine.this.start(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.LanVoiceAudioEngine$stop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.LanVoiceAudioEngine", f = "LanVoiceAudioEngine.kt", i = {0, 0, 1}, l = {255, 171}, m = "stop", n = {"this", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C06941 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C06941(Continuation<? super C06941> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LanVoiceAudioEngine.this.stop(this);
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.LanVoiceAudioEngine$stopUnlocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.LanVoiceAudioEngine", f = "LanVoiceAudioEngine.kt", i = {0, 0, 0, 1, 1, 1}, l = {179, 183}, m = "stopUnlocked", n = {"this", "oldRecorder", "oldPlayer", "this", "oldRecorder", "oldPlayer"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    static final class C06951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06951(Continuation<? super C06951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LanVoiceAudioEngine.this.stopUnlocked(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LanVoiceAudioEngine(Context context, CoroutineScope scope, Function4<? super String, ? super Integer, ? super byte[], ? super Continuation<? super Boolean>, ? extends Object> sendFrame) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(sendFrame, "sendFrame");
        this.scope = scope;
        this.sendFrame = sendFrame;
        this.appContext = context.getApplicationContext();
        Object systemService = this.appContext.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.mutex = MutexKt.Mutex$default(false, 1, null);
        this.sentBytes = new AtomicLong(0L);
        this.receivedBytes = new AtomicLong(0L);
        this.sentFrames = new AtomicLong(0L);
        this.receivedFrames = new AtomicLong(0L);
        this.playbackQueue = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);
        this.audioFormatIn = new AudioFormat.Builder().setEncoding(2).setSampleRate(SAMPLE_RATE).setChannelMask(16).build();
        this.audioFormatOut = new AudioFormat.Builder().setEncoding(2).setSampleRate(SAMPLE_RATE).setChannelMask(4).build();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x0159  */
    /* JADX WARN: Code duplicated, block: B:47:0x015f A[PHI: r7
  0x015f: PHI (r7v26 int) = (r7v36 int), (r7v37 int) binds: [B:41:0x0151, B:43:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x0162 A[Catch: Exception -> 0x01e6, all -> 0x022e, TRY_ENTER, TryCatch #5 {Exception -> 0x01e6, blocks: (B:39:0x00ea, B:49:0x0162, B:53:0x0170), top: B:96:0x00ea }] */
    /* JADX WARN: Code duplicated, block: B:51:0x016d  */
    /* JADX WARN: Code duplicated, block: B:52:0x016f  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d6 A[Catch: Exception -> 0x01e4, all -> 0x022e, TryCatch #6 {Exception -> 0x01e4, blocks: (B:55:0x0184, B:56:0x01d6, B:57:0x01e3), top: B:98:0x0160 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x0219 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:74:0x021a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0221  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:90:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object start(String str, boolean z, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        int i;
        LanVoiceAudioEngine lanVoiceAudioEngine;
        String str2;
        boolean z2;
        Mutex mutex;
        int i2;
        Object obj2;
        boolean z3;
        int i3;
        int i4;
        int minBufferSize;
        int minBufferSize2;
        boolean z4;
        AudioRecord audioRecordBuild;
        AudioTrack audioTrackBuild;
        int state;
        int state2;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int i5;
        int i6;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj3 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass2.label) {
            case 0:
                ResultKt.throwOnFailure(obj3);
                Mutex mutex2 = this.mutex;
                obj = null;
                i = 0;
                anonymousClass2.L$0 = this;
                anonymousClass2.L$1 = str;
                anonymousClass2.L$2 = mutex2;
                anonymousClass2.Z$0 = z;
                anonymousClass2.label = 1;
                if (mutex2.lock(null, anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lanVoiceAudioEngine = this;
                str2 = str;
                z2 = z;
                mutex = mutex2;
                i2 = 0;
                try {
                    anonymousClass2.L$0 = lanVoiceAudioEngine;
                    anonymousClass2.L$1 = str2;
                    anonymousClass2.L$2 = mutex;
                    anonymousClass2.Z$0 = z2;
                    anonymousClass2.label = 2;
                    if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lanVoiceAudioEngine.sentBytes.set(0L);
                    lanVoiceAudioEngine.receivedBytes.set(0L);
                    lanVoiceAudioEngine.sentFrames.set(0L);
                    lanVoiceAudioEngine.receivedFrames.set(0L);
                    try {
                        minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, 16, 2);
                        minBufferSize2 = AudioTrack.getMinBufferSize(SAMPLE_RATE, 4, 2);
                        if (minBufferSize > 0 || minBufferSize2 <= 0) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z4) {
                            try {
                                audioRecordBuild = new AudioRecord.Builder().setAudioSource(7).setAudioFormat(lanVoiceAudioEngine.audioFormatIn).setBufferSizeInBytes(Math.max(minBufferSize * 2, 2560)).build();
                                audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAudioFormat(lanVoiceAudioEngine.audioFormatOut).setBufferSizeInBytes(Math.max(minBufferSize2 * 2, 3840)).setTransferMode(1).setPerformanceMode(1).build();
                                Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
                                state = audioRecordBuild.getState();
                                i5 = state;
                                if (state == 1) {
                                    try {
                                        state2 = audioTrackBuild.getState();
                                        i5 = state2;
                                        if (state2 == 1) {
                                            z5 = true;
                                            i3 = state2;
                                        } else {
                                            z5 = false;
                                            i3 = i5;
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        z3 = true;
                                        i3 = 0;
                                        Log.e(TAG, "Unable to start LAN voice audio", e);
                                        anonymousClass2.L$0 = mutex;
                                        anonymousClass2.L$1 = null;
                                        anonymousClass2.L$2 = null;
                                        anonymousClass2.label = 3;
                                        if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        i4 = i2;
                                        obj2 = obj;
                                        i6 = i3;
                                        z8 = i6 == true ? 1 : 0;
                                        z7 = i6;
                                    }
                                } else {
                                    z5 = false;
                                    i3 = i5;
                                }
                                try {
                                    if (!z5) {
                                        throw new IllegalStateException("Could not initialize microphone or speaker.".toString());
                                    }
                                    lanVoiceAudioEngine.requestAudioFocus();
                                    lanVoiceAudioEngine.audioManager.setMode(3);
                                    if (z2) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    lanVoiceAudioEngine.setSpeakerRoute(z6);
                                    lanVoiceAudioEngine.recorder = audioRecordBuild;
                                    lanVoiceAudioEngine.player = audioTrackBuild;
                                    lanVoiceAudioEngine.playbackQueue = ChannelKt.Channel$default(32, BufferOverflow.DROP_OLDEST, null, 4, null);
                                    z7 = 0;
                                    lanVoiceAudioEngine.muted = false;
                                    audioRecordBuild.startRecording();
                                    audioTrackBuild.play();
                                    lanVoiceAudioEngine.playbackJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$3(lanVoiceAudioEngine, null), 2, null);
                                    lanVoiceAudioEngine.captureJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$4(lanVoiceAudioEngine, audioRecordBuild, str2, null), 2, null);
                                    obj2 = obj;
                                    z3 = true;
                                    z8 = true;
                                    if (z8) {
                                        z7 = z3;
                                    }
                                    Boolean boolBoxBoolean = Boxing.boxBoolean(z7);
                                    mutex.unlock(obj2);
                                    return boolBoxBoolean;
                                } catch (Exception e2) {
                                    e = e2;
                                    z3 = true;
                                    Log.e(TAG, "Unable to start LAN voice audio", e);
                                    anonymousClass2.L$0 = mutex;
                                    anonymousClass2.L$1 = null;
                                    anonymousClass2.L$2 = null;
                                    anonymousClass2.label = 3;
                                    if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    i4 = i2;
                                    obj2 = obj;
                                    i6 = i3;
                                    z8 = i6 == true ? 1 : 0;
                                    z7 = i6;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                i3 = 0;
                            }
                            z3 = true;
                        } else {
                            z3 = true;
                            i3 = 0;
                            try {
                                throw new IllegalStateException("This device does not support LAN voice audio.".toString());
                            } catch (Exception e4) {
                                e = e4;
                            }
                        }
                    } catch (Exception e5) {
                        e = e5;
                        z3 = true;
                    }
                    Log.e(TAG, "Unable to start LAN voice audio", e);
                    anonymousClass2.L$0 = mutex;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 3;
                    if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i4 = i2;
                    obj2 = obj;
                    i6 = i3;
                    z8 = i6 == true ? 1 : 0;
                    z7 = i6;
                    if (z8) {
                        z7 = z3;
                    }
                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(z7);
                    mutex.unlock(obj2);
                    return boolBoxBoolean2;
                } catch (Throwable th) {
                    th = th;
                    obj2 = obj;
                    mutex.unlock(obj2);
                    throw th;
                }
            case 1:
                boolean z9 = anonymousClass2.Z$0;
                Mutex mutex3 = (Mutex) anonymousClass2.L$2;
                String str3 = (String) anonymousClass2.L$1;
                LanVoiceAudioEngine lanVoiceAudioEngine2 = (LanVoiceAudioEngine) anonymousClass2.L$0;
                ResultKt.throwOnFailure(obj3);
                lanVoiceAudioEngine = lanVoiceAudioEngine2;
                i = 0;
                str2 = str3;
                obj = null;
                z2 = z9;
                mutex = mutex3;
                i2 = 0;
                anonymousClass2.L$0 = lanVoiceAudioEngine;
                anonymousClass2.L$1 = str2;
                anonymousClass2.L$2 = mutex;
                anonymousClass2.Z$0 = z2;
                anonymousClass2.label = 2;
                if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                lanVoiceAudioEngine.sentBytes.set(0L);
                lanVoiceAudioEngine.receivedBytes.set(0L);
                lanVoiceAudioEngine.sentFrames.set(0L);
                lanVoiceAudioEngine.receivedFrames.set(0L);
                minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, 16, 2);
                minBufferSize2 = AudioTrack.getMinBufferSize(SAMPLE_RATE, 4, 2);
                if (minBufferSize > 0) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                if (z4) {
                    z3 = true;
                    i3 = 0;
                    throw new IllegalStateException("This device does not support LAN voice audio.".toString());
                }
                audioRecordBuild = new AudioRecord.Builder().setAudioSource(7).setAudioFormat(lanVoiceAudioEngine.audioFormatIn).setBufferSizeInBytes(Math.max(minBufferSize * 2, 2560)).build();
                audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAudioFormat(lanVoiceAudioEngine.audioFormatOut).setBufferSizeInBytes(Math.max(minBufferSize2 * 2, 3840)).setTransferMode(1).setPerformanceMode(1).build();
                Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
                state = audioRecordBuild.getState();
                i5 = state;
                if (state == 1) {
                    state2 = audioTrackBuild.getState();
                    i5 = state2;
                    if (state2 == 1) {
                        z5 = true;
                        i3 = state2;
                    } else {
                        z5 = false;
                        i3 = i5;
                    }
                } else {
                    z5 = false;
                    i3 = i5;
                }
                if (!z5) {
                    throw new IllegalStateException("Could not initialize microphone or speaker.".toString());
                }
                lanVoiceAudioEngine.requestAudioFocus();
                lanVoiceAudioEngine.audioManager.setMode(3);
                if (z2) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                lanVoiceAudioEngine.setSpeakerRoute(z6);
                lanVoiceAudioEngine.recorder = audioRecordBuild;
                lanVoiceAudioEngine.player = audioTrackBuild;
                lanVoiceAudioEngine.playbackQueue = ChannelKt.Channel$default(32, BufferOverflow.DROP_OLDEST, null, 4, null);
                z7 = 0;
                lanVoiceAudioEngine.muted = false;
                audioRecordBuild.startRecording();
                audioTrackBuild.play();
                lanVoiceAudioEngine.playbackJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$3(lanVoiceAudioEngine, null), 2, null);
                lanVoiceAudioEngine.captureJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$4(lanVoiceAudioEngine, audioRecordBuild, str2, null), 2, null);
                obj2 = obj;
                z3 = true;
                z8 = true;
                if (z8) {
                    z7 = z3;
                }
                Boolean boolBoxBoolean3 = Boxing.boxBoolean(z7);
                mutex.unlock(obj2);
                return boolBoxBoolean3;
                z3 = true;
                Log.e(TAG, "Unable to start LAN voice audio", e);
                anonymousClass2.L$0 = mutex;
                anonymousClass2.L$1 = null;
                anonymousClass2.L$2 = null;
                anonymousClass2.label = 3;
                if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i4 = i2;
                obj2 = obj;
                i6 = i3;
                z8 = i6 == true ? 1 : 0;
                z7 = i6;
                if (z8) {
                    z7 = z3;
                }
                Boolean boolBoxBoolean4 = Boxing.boxBoolean(z7);
                mutex.unlock(obj2);
                return boolBoxBoolean4;
            case 2:
                z2 = anonymousClass2.Z$0;
                Mutex mutex4 = (Mutex) anonymousClass2.L$2;
                String str4 = (String) anonymousClass2.L$1;
                lanVoiceAudioEngine = (LanVoiceAudioEngine) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    i2 = 0;
                    str2 = str4;
                    i = 0;
                    mutex = mutex4;
                    obj = null;
                    lanVoiceAudioEngine.sentBytes.set(0L);
                    lanVoiceAudioEngine.receivedBytes.set(0L);
                    lanVoiceAudioEngine.sentFrames.set(0L);
                    lanVoiceAudioEngine.receivedFrames.set(0L);
                    minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, 16, 2);
                    minBufferSize2 = AudioTrack.getMinBufferSize(SAMPLE_RATE, 4, 2);
                    if (minBufferSize > 0) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        z3 = true;
                        i3 = 0;
                        throw new IllegalStateException("This device does not support LAN voice audio.".toString());
                    }
                    audioRecordBuild = new AudioRecord.Builder().setAudioSource(7).setAudioFormat(lanVoiceAudioEngine.audioFormatIn).setBufferSizeInBytes(Math.max(minBufferSize * 2, 2560)).build();
                    audioTrackBuild = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setAudioFormat(lanVoiceAudioEngine.audioFormatOut).setBufferSizeInBytes(Math.max(minBufferSize2 * 2, 3840)).setTransferMode(1).setPerformanceMode(1).build();
                    Intrinsics.checkNotNullExpressionValue(audioTrackBuild, "build(...)");
                    state = audioRecordBuild.getState();
                    i5 = state;
                    if (state == 1) {
                        state2 = audioTrackBuild.getState();
                        i5 = state2;
                        if (state2 == 1) {
                            z5 = true;
                            i3 = state2;
                        } else {
                            z5 = false;
                            i3 = i5;
                        }
                    } else {
                        z5 = false;
                        i3 = i5;
                    }
                    if (!z5) {
                        throw new IllegalStateException("Could not initialize microphone or speaker.".toString());
                    }
                    lanVoiceAudioEngine.requestAudioFocus();
                    lanVoiceAudioEngine.audioManager.setMode(3);
                    if (z2) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    lanVoiceAudioEngine.setSpeakerRoute(z6);
                    lanVoiceAudioEngine.recorder = audioRecordBuild;
                    lanVoiceAudioEngine.player = audioTrackBuild;
                    lanVoiceAudioEngine.playbackQueue = ChannelKt.Channel$default(32, BufferOverflow.DROP_OLDEST, null, 4, null);
                    z7 = 0;
                    lanVoiceAudioEngine.muted = false;
                    audioRecordBuild.startRecording();
                    audioTrackBuild.play();
                    lanVoiceAudioEngine.playbackJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$3(lanVoiceAudioEngine, null), 2, null);
                    lanVoiceAudioEngine.captureJob = BuildersKt__Builders_commonKt.launch$default(lanVoiceAudioEngine.scope, Dispatchers.getIO(), null, new LanVoiceAudioEngine$start$2$4(lanVoiceAudioEngine, audioRecordBuild, str2, null), 2, null);
                    obj2 = obj;
                    z3 = true;
                    z8 = true;
                    if (z8) {
                        z7 = z3;
                    }
                    Boolean boolBoxBoolean5 = Boxing.boxBoolean(z7);
                    mutex.unlock(obj2);
                    return boolBoxBoolean5;
                    z3 = true;
                    Log.e(TAG, "Unable to start LAN voice audio", e);
                    anonymousClass2.L$0 = mutex;
                    anonymousClass2.L$1 = null;
                    anonymousClass2.L$2 = null;
                    anonymousClass2.label = 3;
                    if (lanVoiceAudioEngine.stopUnlocked(anonymousClass2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i4 = i2;
                    obj2 = obj;
                    i6 = i3;
                    z8 = i6 == true ? 1 : 0;
                    z7 = i6;
                    if (z8) {
                        z7 = z3;
                    }
                    Boolean boolBoxBoolean6 = Boxing.boxBoolean(z7);
                    mutex.unlock(obj2);
                    return boolBoxBoolean6;
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = null;
                    mutex = mutex4;
                    mutex.unlock(obj2);
                    throw th;
                }
            case 3:
                i4 = 0;
                obj2 = null;
                mutex = (Mutex) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(obj3);
                    z3 = true;
                    i6 = 0;
                    z8 = i6 == true ? 1 : 0;
                    z7 = i6;
                    if (z8) {
                        z7 = z3;
                    }
                    Boolean boolBoxBoolean7 = Boxing.boxBoolean(z7);
                    mutex.unlock(obj2);
                    return boolBoxBoolean7;
                } catch (Throwable th3) {
                    th = th3;
                    mutex.unlock(obj2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void play(byte[] pcm) {
        Intrinsics.checkNotNullParameter(pcm, "pcm");
        AudioTrack audioTrack = this.player;
        boolean z = false;
        if (audioTrack != null && audioTrack.getPlayState() == 3) {
            z = true;
        }
        if (z && ChannelResult.m8081isFailureimpl(this.playbackQueue.mo8061trySendJP2dKIU(pcm))) {
            Log.w(TAG, "Incoming audio frame could not be queued");
        }
    }

    public final void setMuted(boolean value) {
        this.muted = value;
    }

    public final void setSpeaker(boolean enabled) {
        setSpeakerRoute(enabled);
    }

    public final LanVoiceAudioStats stats() {
        return new LanVoiceAudioStats(this.sentBytes.get(), this.receivedBytes.get(), this.sentFrames.get(), this.receivedFrames.get());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object stop(Continuation<? super Unit> continuation) throws Throwable {
        C06941 c06941;
        LanVoiceAudioEngine lanVoiceAudioEngine;
        Object owner$iv;
        Mutex $this$withLock_u24default$iv;
        Mutex $this$withLock_u24default$iv2;
        Mutex $this$withLock_u24default$iv3;
        Throwable th;
        if (continuation instanceof C06941) {
            c06941 = (C06941) continuation;
            if ((c06941.label & Integer.MIN_VALUE) != 0) {
                c06941.label -= Integer.MIN_VALUE;
            } else {
                c06941 = new C06941(continuation);
            }
        } else {
            c06941 = new C06941(continuation);
        }
        Object $result = c06941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        Object owner$iv2 = null;
        switch (c06941.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lanVoiceAudioEngine = this;
                Mutex $this$withLock_u24default$iv4 = lanVoiceAudioEngine.mutex;
                owner$iv = null;
                c06941.L$0 = lanVoiceAudioEngine;
                c06941.L$1 = $this$withLock_u24default$iv4;
                c06941.label = 1;
                if ($this$withLock_u24default$iv4.lock(null, c06941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                $this$withLock_u24default$iv = $this$withLock_u24default$iv4;
                $this$withLock_u24default$iv2 = null;
                try {
                    c06941.L$0 = $this$withLock_u24default$iv;
                    c06941.L$1 = null;
                    c06941.label = 2;
                    if (lanVoiceAudioEngine.stopUnlocked(c06941) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    try {
                        Unit unit = Unit.INSTANCE;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        $this$withLock_u24default$iv3.unlock(owner$iv2);
                        throw th;
                    }
                } catch (Throwable th3) {
                    owner$iv2 = owner$iv;
                    $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                    th = th3;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    throw th;
                }
            case 1:
                $this$withLock_u24default$iv2 = null;
                owner$iv = null;
                $this$withLock_u24default$iv = (Mutex) c06941.L$1;
                lanVoiceAudioEngine = (LanVoiceAudioEngine) c06941.L$0;
                ResultKt.throwOnFailure($result);
                c06941.L$0 = $this$withLock_u24default$iv;
                c06941.L$1 = null;
                c06941.label = 2;
                if (lanVoiceAudioEngine.stopUnlocked(c06941) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                owner$iv2 = owner$iv;
                $this$withLock_u24default$iv3 = $this$withLock_u24default$iv;
                Unit unit2 = Unit.INSTANCE;
                $this$withLock_u24default$iv3.unlock(owner$iv2);
                return unit2;
            case 2:
                $this$withLock_u24default$iv3 = (Mutex) c06941.L$0;
                try {
                    ResultKt.throwOnFailure($result);
                    Unit unit3 = Unit.INSTANCE;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    return unit3;
                } catch (Throwable th4) {
                    th = th4;
                    $this$withLock_u24default$iv3.unlock(owner$iv2);
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba A[Catch: Exception -> 0x00b5, TRY_LEAVE, TryCatch #1 {Exception -> 0x00b5, blocks: (B:40:0x00ad, B:47:0x00ba), top: B:56:0x00ad }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0080 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object stopUnlocked(Continuation<? super Unit> continuation) {
        C06951 c06951;
        LanVoiceAudioEngine lanVoiceAudioEngine;
        AudioRecord oldRecorder;
        AudioTrack oldPlayer;
        Job job;
        Job job2;
        AudioTrack oldPlayer2;
        AudioRecord oldRecorder2;
        LanVoiceAudioEngine lanVoiceAudioEngine2;
        if (continuation instanceof C06951) {
            c06951 = (C06951) continuation;
            if ((c06951.label & Integer.MIN_VALUE) != 0) {
                c06951.label -= Integer.MIN_VALUE;
            } else {
                c06951 = new C06951(continuation);
            }
        } else {
            c06951 = new C06951(continuation);
        }
        Object $result = c06951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch (c06951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                lanVoiceAudioEngine = this;
                oldRecorder = lanVoiceAudioEngine.recorder;
                oldPlayer = lanVoiceAudioEngine.player;
                lanVoiceAudioEngine.recorder = null;
                lanVoiceAudioEngine.player = null;
                SendChannel.DefaultImpls.close$default(lanVoiceAudioEngine.playbackQueue, null, 1, null);
                Job job3 = lanVoiceAudioEngine.playbackJob;
                if (job3 != null) {
                    c06951.L$0 = lanVoiceAudioEngine;
                    c06951.L$1 = oldRecorder;
                    c06951.L$2 = oldPlayer;
                    c06951.label = 1;
                    if (JobKt.cancelAndJoin(job3, c06951) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                lanVoiceAudioEngine.playbackJob = null;
                job = lanVoiceAudioEngine.captureJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (oldRecorder != null) {
                    try {
                        oldRecorder.stop();
                        break;
                    } catch (Exception e) {
                    }
                }
                job2 = lanVoiceAudioEngine.captureJob;
                if (job2 != null) {
                    c06951.L$0 = lanVoiceAudioEngine;
                    c06951.L$1 = oldRecorder;
                    c06951.L$2 = oldPlayer;
                    c06951.label = 2;
                    if (JobKt.cancelAndJoin(job2, c06951) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    oldPlayer2 = oldPlayer;
                    oldRecorder2 = oldRecorder;
                    lanVoiceAudioEngine2 = lanVoiceAudioEngine;
                    lanVoiceAudioEngine = lanVoiceAudioEngine2;
                    oldRecorder = oldRecorder2;
                    oldPlayer = oldPlayer2;
                }
                lanVoiceAudioEngine.captureJob = null;
                if (oldRecorder != null) {
                    try {
                        oldRecorder.release();
                        break;
                    } catch (Exception e2) {
                    }
                }
                if (oldPlayer == null) {
                    z = false;
                    if (z) {
                        oldPlayer.stop();
                    }
                    break;
                } else {
                    try {
                        if (oldPlayer.getPlayState() != 3) {
                            z = false;
                        }
                        if (z) {
                            oldPlayer.stop();
                        }
                        break;
                    } catch (Exception e3) {
                    }
                }
                if (oldPlayer != null) {
                    try {
                        oldPlayer.release();
                        break;
                    } catch (Exception e4) {
                    }
                }
                lanVoiceAudioEngine.setSpeakerRoute(false);
                lanVoiceAudioEngine.audioManager.setMode(0);
                lanVoiceAudioEngine.abandonAudioFocus();
                lanVoiceAudioEngine.muted = false;
                return Unit.INSTANCE;
            case 1:
                oldPlayer = (AudioTrack) c06951.L$2;
                oldRecorder = (AudioRecord) c06951.L$1;
                lanVoiceAudioEngine = (LanVoiceAudioEngine) c06951.L$0;
                ResultKt.throwOnFailure($result);
                lanVoiceAudioEngine.playbackJob = null;
                job = lanVoiceAudioEngine.captureJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                if (oldRecorder != null) {
                    oldRecorder.stop();
                    break;
                }
                job2 = lanVoiceAudioEngine.captureJob;
                if (job2 != null) {
                    c06951.L$0 = lanVoiceAudioEngine;
                    c06951.L$1 = oldRecorder;
                    c06951.L$2 = oldPlayer;
                    c06951.label = 2;
                    if (JobKt.cancelAndJoin(job2, c06951) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    oldPlayer2 = oldPlayer;
                    oldRecorder2 = oldRecorder;
                    lanVoiceAudioEngine2 = lanVoiceAudioEngine;
                    lanVoiceAudioEngine = lanVoiceAudioEngine2;
                    oldRecorder = oldRecorder2;
                    oldPlayer = oldPlayer2;
                }
                lanVoiceAudioEngine.captureJob = null;
                if (oldRecorder != null) {
                    oldRecorder.release();
                    break;
                }
                if (oldPlayer == null) {
                    if (oldPlayer.getPlayState() != 3) {
                        z = false;
                    }
                    if (z) {
                        oldPlayer.stop();
                    }
                    break;
                } else {
                    z = false;
                    if (z) {
                        oldPlayer.stop();
                    }
                    break;
                }
                if (oldPlayer != null) {
                    oldPlayer.release();
                    break;
                }
                lanVoiceAudioEngine.setSpeakerRoute(false);
                lanVoiceAudioEngine.audioManager.setMode(0);
                lanVoiceAudioEngine.abandonAudioFocus();
                lanVoiceAudioEngine.muted = false;
                return Unit.INSTANCE;
            case 2:
                oldPlayer2 = (AudioTrack) c06951.L$2;
                oldRecorder2 = (AudioRecord) c06951.L$1;
                lanVoiceAudioEngine2 = (LanVoiceAudioEngine) c06951.L$0;
                ResultKt.throwOnFailure($result);
                lanVoiceAudioEngine = lanVoiceAudioEngine2;
                oldRecorder = oldRecorder2;
                oldPlayer = oldPlayer2;
                lanVoiceAudioEngine.captureJob = null;
                if (oldRecorder != null) {
                    oldRecorder.release();
                    break;
                }
                if (oldPlayer == null) {
                    if (oldPlayer.getPlayState() != 3) {
                        z = false;
                    }
                    if (z) {
                        oldPlayer.stop();
                    }
                    break;
                } else {
                    z = false;
                    if (z) {
                        oldPlayer.stop();
                    }
                    break;
                }
                if (oldPlayer != null) {
                    oldPlayer.release();
                    break;
                }
                lanVoiceAudioEngine.setSpeakerRoute(false);
                lanVoiceAudioEngine.audioManager.setMode(0);
                lanVoiceAudioEngine.abandonAudioFocus();
                lanVoiceAudioEngine.muted = false;
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void setSpeakerRoute(boolean enabled) {
        Object element$iv;
        AudioDeviceInfo audioDeviceInfo;
        AudioDeviceInfo it;
        if (Build.VERSION.SDK_INT < 31) {
            this.audioManager.setSpeakerphoneOn(enabled);
            return;
        }
        Iterable availableCommunicationDevices = this.audioManager.getAvailableCommunicationDevices();
        Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        Object obj = null;
        if (enabled) {
            Iterable $this$firstOrNull$iv = availableCommunicationDevices;
            for (Object element$iv2 : $this$firstOrNull$iv) {
                AudioDeviceInfo it2 = (AudioDeviceInfo) element$iv2;
                if (it2.getType() == 2) {
                    obj = element$iv2;
                    break;
                }
            }
            audioDeviceInfo = (AudioDeviceInfo) obj;
        } else {
            Iterable $this$firstOrNull$iv2 = availableCommunicationDevices;
            Iterator it3 = $this$firstOrNull$iv2.iterator();
            do {
                if (!it3.hasNext()) {
                    element$iv = null;
                    break;
                } else {
                    element$iv = it3.next();
                    it = (AudioDeviceInfo) element$iv;
                }
            } while (!(it.getType() == 1));
            AudioDeviceInfo audioDeviceInfo2 = (AudioDeviceInfo) element$iv;
            if (audioDeviceInfo2 == null) {
                Iterable $this$firstOrNull$iv3 = availableCommunicationDevices;
                for (Object element$iv3 : $this$firstOrNull$iv3) {
                    AudioDeviceInfo it4 = (AudioDeviceInfo) element$iv3;
                    if (it4.getType() == 2) {
                        obj = element$iv3;
                        break;
                    }
                }
                audioDeviceInfo = (AudioDeviceInfo) obj;
            } else {
                audioDeviceInfo = audioDeviceInfo2;
            }
        }
        AudioDeviceInfo device = audioDeviceInfo;
        if (device == null || this.audioManager.setCommunicationDevice(device)) {
            return;
        }
        Log.w(TAG, "Could not select " + (enabled ? "speaker" : "earpiece") + " audio route");
    }

    private final void requestAudioFocus() {
        AudioFocusRequest request = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.saketh.lanchat.data.network.LanVoiceAudioEngine$$ExternalSyntheticLambda0
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i) {
                LanVoiceAudioEngine.requestAudioFocus$lambda$7(i);
            }
        }).build();
        this.focusRequest = request;
        this.audioManager.requestAudioFocus(request);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAudioFocus$lambda$7(int it) {
    }

    private final void abandonAudioFocus() {
        AudioFocusRequest p0 = this.focusRequest;
        if (p0 != null) {
            this.audioManager.abandonAudioFocusRequest(p0);
        }
        this.focusRequest = null;
    }
}
