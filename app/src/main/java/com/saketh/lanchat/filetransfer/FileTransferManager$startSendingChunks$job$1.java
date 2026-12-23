package com.saketh.lanchat.filetransfer;

import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FileTransferManager.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$startSendingChunks$job$1", f = "FileTransferManager.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 4, 4, 4, 4, 4, 4, 4, 5}, l = {140, 148, 174, 176, 182, 193, 195, 197, ComposerKt.providerValuesKey}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "entity", "uri", "$this$launch", "entity", "stream", "buffer", "bytesRead", "chunkIndex", "totalTransferred", "lastPersistedProgress", "$this$launch", "entity", "stream", "buffer", "bytesRead", "chunkIndex", "totalTransferred", "entity"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$6", "L$7", "L$8", "J$0", "J$1", "J$2", "L$0", "L$1", "L$6", "L$7", "L$8", "J$0", "J$1", "L$0"})
final class FileTransferManager$startSendingChunks$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $peerDeviceId;
    final /* synthetic */ String $transferId;
    long J$0;
    long J$1;
    long J$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    final /* synthetic */ FileTransferManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileTransferManager$startSendingChunks$job$1(FileTransferManager fileTransferManager, String str, String str2, Continuation<? super FileTransferManager$startSendingChunks$job$1> continuation) {
        super(2, continuation);
        this.this$0 = fileTransferManager;
        this.$transferId = str;
        this.$peerDeviceId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FileTransferManager$startSendingChunks$job$1 fileTransferManager$startSendingChunks$job$1 = new FileTransferManager$startSendingChunks$job$1(this.this$0, this.$transferId, this.$peerDeviceId, continuation);
        fileTransferManager$startSendingChunks$job$1.L$0 = obj;
        return fileTransferManager$startSendingChunks$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FileTransferManager$startSendingChunks$job$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:105:0x030f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0322 A[Catch: all -> 0x03b6, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x03b6, blocks: (B:100:0x02db, B:109:0x0322), top: B:215:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:116:0x033c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0390 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:123:0x0391  */
    /* JADX WARN: Code duplicated, block: B:136:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:205:0x0359 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x0333 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x02e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x021b A[Catch: all -> 0x04ce, TRY_LEAVE, TryCatch #18 {all -> 0x04ce, blocks: (B:71:0x0215, B:73:0x021b), top: B:226:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x022e A[Catch: all -> 0x03f1, TryCatch #5 {all -> 0x03f1, blocks: (B:75:0x0229, B:77:0x022e, B:81:0x0241, B:83:0x024f, B:87:0x0265, B:91:0x0276, B:80:0x0236), top: B:210:0x0229 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0234  */
    /* JADX WARN: Code duplicated, block: B:80:0x0236 A[Catch: all -> 0x03f1, TryCatch #5 {all -> 0x03f1, blocks: (B:75:0x0229, B:77:0x022e, B:81:0x0241, B:83:0x024f, B:87:0x0265, B:91:0x0276, B:80:0x0236), top: B:210:0x0229 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x024f A[Catch: all -> 0x03f1, TryCatch #5 {all -> 0x03f1, blocks: (B:75:0x0229, B:77:0x022e, B:81:0x0241, B:83:0x024f, B:87:0x0265, B:91:0x0276, B:80:0x0236), top: B:210:0x0229 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0262  */
    /* JADX WARN: Code duplicated, block: B:86:0x0264  */
    /* JADX WARN: Code duplicated, block: B:89:0x0271  */
    /* JADX WARN: Code duplicated, block: B:90:0x0274  */
    /* JADX WARN: Code duplicated, block: B:98:0x02c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:99:0x02c9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00d0: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY] A[D('$result' java.lang.Object)]), block:B:31:0x00cf */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v42 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v63 */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r4v76 */
    /* JADX WARN: Type inference failed for: r4v77 */
    /* JADX WARN: Type inference failed for: r4v78 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:116:0x033c -> B:226:0x0215). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0391 -> B:124:0x03a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r37) {
        /*
            Method dump skipped, instruction units count: 1462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.saketh.lanchat.filetransfer.FileTransferManager$startSendingChunks$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
