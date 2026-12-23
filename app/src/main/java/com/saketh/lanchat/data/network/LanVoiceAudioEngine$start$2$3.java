package com.saketh.lanchat.data.network;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LanVoiceAudioEngine.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.data.network.LanVoiceAudioEngine$start$2$3", f = "LanVoiceAudioEngine.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, s = {})
final class LanVoiceAudioEngine$start$2$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ LanVoiceAudioEngine this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LanVoiceAudioEngine$start$2$3(LanVoiceAudioEngine lanVoiceAudioEngine, Continuation<? super LanVoiceAudioEngine$start$2$3> continuation) {
        super(2, continuation);
        this.this$0 = lanVoiceAudioEngine;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LanVoiceAudioEngine$start$2$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((LanVoiceAudioEngine$start$2$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0039 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:19:0x005e  */
    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x007e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003a -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            switch(r1) {
                case 0: goto L1d;
                case 1: goto L11;
                default: goto L9;
            }
        L9:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L11:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r9)
            r3 = r8
            r2 = r1
            r1 = r0
            r0 = r9
            goto L40
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            com.saketh.lanchat.data.network.LanVoiceAudioEngine r1 = r8.this$0
            kotlinx.coroutines.channels.Channel r1 = com.saketh.lanchat.data.network.LanVoiceAudioEngine.access$getPlaybackQueue$p(r1)
            kotlinx.coroutines.channels.ChannelIterator r1 = r1.iterator()
            r2 = r8
        L2b:
            r3 = r2
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r2.L$0 = r1
            r4 = 1
            r2.label = r4
            java.lang.Object r3 = r1.hasNext(r3)
            if (r3 != r0) goto L3a
            return r0
        L3a:
            r7 = r0
            r0 = r9
            r9 = r3
            r3 = r2
            r2 = r1
            r1 = r7
        L40:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto La0
            java.lang.Object r9 = r2.next()
            byte[] r9 = (byte[]) r9
            com.saketh.lanchat.data.network.LanVoiceAudioEngine r4 = r3.this$0
            android.media.AudioTrack r4 = com.saketh.lanchat.data.network.LanVoiceAudioEngine.access$getPlayer$p(r4)
            if (r4 != 0) goto L57
            goto La0
        L57:
            int r5 = r4.getPlayState()
            r6 = 3
            if (r5 != r6) goto L9b
            int r5 = r9.length
            r6 = 0
            int r9 = r4.write(r9, r6, r5, r6)
            if (r9 <= 0) goto L7e
            com.saketh.lanchat.data.network.LanVoiceAudioEngine r4 = r3.this$0
            java.util.concurrent.atomic.AtomicLong r4 = com.saketh.lanchat.data.network.LanVoiceAudioEngine.access$getReceivedBytes$p(r4)
            long r5 = (long) r9
            r4.addAndGet(r5)
            com.saketh.lanchat.data.network.LanVoiceAudioEngine r9 = r3.this$0
            java.util.concurrent.atomic.AtomicLong r9 = com.saketh.lanchat.data.network.LanVoiceAudioEngine.access$getReceivedFrames$p(r9)
            long r4 = r9.incrementAndGet()
            kotlin.coroutines.jvm.internal.Boxing.boxLong(r4)
            goto L9a
        L7e:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Speaker write failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "LanVoiceAudio"
            int r4 = android.util.Log.e(r5, r4)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
        L9a:
        L9b:
            r9 = r0
            r0 = r1
            r1 = r2
            r2 = r3
            goto L2b
        La0:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.saketh.lanchat.data.network.LanVoiceAudioEngine$start$2$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
