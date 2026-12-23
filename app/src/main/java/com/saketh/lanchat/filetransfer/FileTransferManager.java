package com.saketh.lanchat.filetransfer;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import androidx.autofill.HintConstants;
import com.saketh.lanchat.data.local.dao.FileTransferDao;
import com.saketh.lanchat.data.local.entity.FileTransferEntity;
import com.saketh.lanchat.data.network.ConnectionManager;
import com.saketh.lanchat.data.network.NetworkPacket;
import com.saketh.lanchat.domain.model.FileTransfer;
import com.saketh.lanchat.domain.model.FileTransferStatus;
import com.saketh.lanchat.security.CryptoManager;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.scheduling.WorkQueueKt;

/* JADX INFO: compiled from: FileTransferManager.kt */
/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 )2\u00020\u0001:\u0002)*B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0010J\u001a\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00170\u00132\u0006\u0010\u0018\u001a\u00020\u0010J(\u0010\u0019\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u001e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010 J\u001e\u0010!\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010 J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010J\u000e\u0010#\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0010J\u0010\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001cH\u0002J\f\u0010'\u001a\u00020\u0014*\u00020(H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/saketh/lanchat/filetransfer/FileTransferManager;", "", "context", "Landroid/content/Context;", "connectionManager", "Lcom/saketh/lanchat/data/network/ConnectionManager;", "fileTransferDao", "Lcom/saketh/lanchat/data/local/dao/FileTransferDao;", "cryptoManager", "Lcom/saketh/lanchat/security/CryptoManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lcom/saketh/lanchat/data/network/ConnectionManager;Lcom/saketh/lanchat/data/local/dao/FileTransferDao;Lcom/saketh/lanchat/security/CryptoManager;Lkotlinx/coroutines/CoroutineScope;)V", "outgoingJobs", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lkotlinx/coroutines/Job;", "getTransferFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/saketh/lanchat/domain/model/FileTransfer;", "transferId", "getTransfersForConversation", "", "conversationId", "startOutgoingTransfer", "peerDeviceId", "fileUri", "Landroid/net/Uri;", "(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acceptIncomingTransfer", "", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rejectIncomingTransfer", "startSendingChunks", "cancelTransfer", "getUriMetadata", "Lcom/saketh/lanchat/filetransfer/FileTransferManager$UriMetadata;", "uri", "toDomain", "Lcom/saketh/lanchat/data/local/entity/FileTransferEntity;", "Companion", "UriMetadata", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FileTransferManager {
    private static final int CHUNK_SIZE = 262144;
    private static final long PROGRESS_PERSIST_INTERVAL = 4194304;
    private static final String TAG = "FileTransferManager";
    private final ConnectionManager connectionManager;
    private final Context context;
    private final CryptoManager cryptoManager;
    private final FileTransferDao fileTransferDao;
    private final ConcurrentHashMap<String, Job> outgoingJobs;
    private final CoroutineScope scope;
    public static final int $stable = 8;

    public FileTransferManager(Context context, ConnectionManager connectionManager, FileTransferDao fileTransferDao, CryptoManager cryptoManager, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connectionManager, "connectionManager");
        Intrinsics.checkNotNullParameter(fileTransferDao, "fileTransferDao");
        Intrinsics.checkNotNullParameter(cryptoManager, "cryptoManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.connectionManager = connectionManager;
        this.fileTransferDao = fileTransferDao;
        this.cryptoManager = cryptoManager;
        this.scope = scope;
        this.outgoingJobs = new ConcurrentHashMap<>();
    }

    public final Flow<FileTransfer> getTransferFlow(String transferId) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        final Flow<FileTransferEntity> transfer = this.fileTransferDao.getTransfer(transferId);
        return new Flow<FileTransfer>() { // from class: com.saketh.lanchat.filetransfer.FileTransferManager$getTransferFlow$$inlined$map$1

            /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$getTransferFlow$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ FileTransferManager this$0;

                /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$getTransferFlow$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$getTransferFlow$$inlined$map$1$2", f = "FileTransferManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, FileTransferManager fileTransferManager) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = fileTransferManager;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            FileTransferEntity it = (FileTransferEntity) value;
                            FileTransfer domain = it != null ? this.this$0.toDomain(it) : null;
                            anonymousClass1.label = 1;
                            if (flowCollector.emit(domain, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super FileTransfer> flowCollector, Continuation $completion) {
                Object objCollect = transfer.collect(new AnonymousClass2(flowCollector, this), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    public final Flow<List<FileTransfer>> getTransfersForConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        final Flow<List<FileTransferEntity>> transfersForConversation = this.fileTransferDao.getTransfersForConversation(conversationId);
        return (Flow) new Flow<List<? extends FileTransfer>>() { // from class: com.saketh.lanchat.filetransfer.FileTransferManager$getTransfersForConversation$$inlined$map$1

            /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$getTransfersForConversation$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1", "kotlinx/coroutines/flow/FlowKt__TransformKt$map$$inlined$unsafeTransform$1$2"}, k = 3, mv = {2, 0, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;
                final /* synthetic */ FileTransferManager this$0;

                /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$getTransfersForConversation$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$getTransfersForConversation$$inlined$map$1$2", f = "FileTransferManager.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector, FileTransferManager fileTransferManager) {
                    this.$this_unsafeFlow = flowCollector;
                    this.this$0 = fileTransferManager;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0018  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object value, Continuation $completion) {
                    AnonymousClass1 anonymousClass1;
                    if ($completion instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) $completion;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1($completion);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1($completion);
                    }
                    Object $result = anonymousClass1.result;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (anonymousClass1.label) {
                        case 0:
                            ResultKt.throwOnFailure($result);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Iterable list = (List) value;
                            Iterable $this$map$iv = list;
                            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                            for (Object item$iv$iv : $this$map$iv) {
                                FileTransferEntity it = (FileTransferEntity) item$iv$iv;
                                destination$iv$iv.add(this.this$0.toDomain(it));
                            }
                            anonymousClass1.label = 1;
                            if (flowCollector.emit((List) destination$iv$iv, anonymousClass1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            break;
                            break;
                        case 1:
                            ResultKt.throwOnFailure($result);
                            break;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends FileTransfer>> flowCollector, Continuation $completion) {
                Object objCollect = transfersForConversation.collect(new AnonymousClass2(flowCollector, this), $completion);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        };
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$startOutgoingTransfer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileTransferManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/saketh/lanchat/domain/model/FileTransfer;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$startOutgoingTransfer$2", f = "FileTransferManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 2, 2, 3}, l = {82, 95, 97, 100}, m = "invokeSuspend", n = {"metadata", "transferId", "sha256", "entity", "fileSize", "transferId", "entity", "transferId", "entity", "entity"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C07462 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super FileTransfer>, Object> {
        final /* synthetic */ String $conversationId;
        final /* synthetic */ Uri $fileUri;
        final /* synthetic */ String $peerDeviceId;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07462(Uri uri, String str, String str2, Continuation<? super C07462> continuation) {
            super(2, continuation);
            this.$fileUri = uri;
            this.$conversationId = str;
            this.$peerDeviceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileTransferManager.this.new C07462(this.$fileUri, this.$conversationId, this.$peerDeviceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super FileTransfer> continuation) {
            return ((C07462) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:33:0x015b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:34:0x015c  */
        /* JADX WARN: Code duplicated, block: B:37:0x0166 A[Catch: Exception -> 0x01b7, TRY_LEAVE, TryCatch #2 {Exception -> 0x01b7, blocks: (B:47:0x01ac, B:51:0x01b2, B:35:0x015e, B:37:0x0166), top: B:73:0x015e }] */
        /* JADX WARN: Code duplicated, block: B:39:0x0187 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:40:0x0188  */
        /* JADX WARN: Code duplicated, block: B:42:0x018d  */
        /* JADX WARN: Code duplicated, block: B:45:0x01a7 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:46:0x01a8  */
        /* JADX WARN: Code duplicated, block: B:49:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:50:0x01b1  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object $result;
            FileTransferEntity entity;
            String sha256;
            String transferId;
            UriMetadata metadata;
            long j;
            Object objSendPacket;
            Object $result2;
            Object $result3;
            boolean sent;
            Object $result4;
            FileTransferEntity entity2;
            String transferId2;
            FileTransferManager fileTransferManager;
            Object transferSync;
            FileTransferManager fileTransferManager2;
            FileTransferEntity entity3;
            Object $result5;
            FileTransferEntity fileTransferEntity;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        $result = obj;
                        UriMetadata metadata2 = FileTransferManager.this.getUriMetadata(this.$fileUri);
                        String transferId3 = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(transferId3, "toString(...)");
                        InputStream inputStreamOpenInputStream = FileTransferManager.this.context.getContentResolver().openInputStream(this.$fileUri);
                        if (inputStreamOpenInputStream != null) {
                            InputStream inputStream = inputStreamOpenInputStream;
                            try {
                                InputStream it = inputStream;
                                Pair<String, Long> pairCalculateSha256AndSize = FileTransferManager.this.cryptoManager.calculateSha256AndSize(it, NetworkPacket.MAX_FILE_SIZE_BYTES);
                                CloseableKt.closeFinally(inputStream, null);
                                if (pairCalculateSha256AndSize != null) {
                                    String sha257 = pairCalculateSha256AndSize.component1();
                                    long fileSize = pairCalculateSha256AndSize.component2().longValue();
                                    if (fileSize > NetworkPacket.MAX_FILE_SIZE_BYTES) {
                                        throw new IllegalArgumentException("LANCHAT supports files up to 2 GB");
                                    }
                                    FileTransferEntity entity4 = new FileTransferEntity(transferId3, this.$conversationId, metadata2.getName(), fileSize, metadata2.getMimeType(), sha257, this.$fileUri.toString(), true, 0L, "OFFERED", null, 1024, null);
                                    this.L$0 = metadata2;
                                    this.L$1 = transferId3;
                                    this.L$2 = sha257;
                                    this.L$3 = entity4;
                                    this.J$0 = fileSize;
                                    this.label = 1;
                                    if (FileTransferManager.this.fileTransferDao.upsertTransfer(entity4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    entity = entity4;
                                    sha256 = sha257;
                                    transferId = transferId3;
                                    metadata = metadata2;
                                    j = fileSize;
                                    NetworkPacket.FileOffer offer = new NetworkPacket.FileOffer(transferId, FileTransferManager.this.connectionManager.getMyDeviceId(), FileTransferManager.this.connectionManager.getMyDeviceId(), metadata.getName(), j, metadata.getMimeType(), sha256);
                                    this.L$0 = transferId;
                                    this.L$1 = entity;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.label = 2;
                                    objSendPacket = FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, offer, this);
                                    if (objSendPacket == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    $result2 = $result;
                                    $result3 = objSendPacket;
                                    try {
                                        sent = ((Boolean) $result3).booleanValue();
                                        if (sent) {
                                            $result4 = $result2;
                                            entity2 = entity;
                                        } else {
                                            this.L$0 = transferId;
                                            this.L$1 = entity;
                                            this.label = 3;
                                            if (FileTransferManager.this.fileTransferDao.updateStatus(transferId, "FAILED", this.$fileUri.toString(), "Peer disconnected", this) == coroutine_suspended) {
                                                return coroutine_suspended;
                                            }
                                            $result4 = $result2;
                                            entity2 = entity;
                                            transferId2 = transferId;
                                            transferId = transferId2;
                                        }
                                        fileTransferManager = FileTransferManager.this;
                                        this.L$0 = entity2;
                                        this.L$1 = fileTransferManager;
                                        this.label = 4;
                                        transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(transferId, this);
                                        if (transferSync == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        fileTransferManager2 = fileTransferManager;
                                        entity3 = entity2;
                                        $result2 = $result4;
                                        $result5 = transferSync;
                                        fileTransferEntity = (FileTransferEntity) $result5;
                                        if (fileTransferEntity != null) {
                                            entity3 = fileTransferEntity;
                                        }
                                        return fileTransferManager2.toDomain(entity3);
                                    } catch (Exception e) {
                                        e = e;
                                        Log.e(FileTransferManager.TAG, "Error initiating file transfer: " + e.getMessage());
                                        return null;
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    CloseableKt.closeFinally(inputStream, th);
                                    throw th2;
                                }
                            }
                        }
                        throw new IllegalStateException("Cannot open the selected file");
                    case 1:
                        $result = obj;
                        long fileSize2 = this.J$0;
                        FileTransferEntity entity5 = (FileTransferEntity) this.L$3;
                        String sha258 = (String) this.L$2;
                        String transferId4 = (String) this.L$1;
                        UriMetadata metadata3 = (UriMetadata) this.L$0;
                        ResultKt.throwOnFailure($result);
                        entity = entity5;
                        sha256 = sha258;
                        transferId = transferId4;
                        metadata = metadata3;
                        j = fileSize2;
                        NetworkPacket.FileOffer offer2 = new NetworkPacket.FileOffer(transferId, FileTransferManager.this.connectionManager.getMyDeviceId(), FileTransferManager.this.connectionManager.getMyDeviceId(), metadata.getName(), j, metadata.getMimeType(), sha256);
                        this.L$0 = transferId;
                        this.L$1 = entity;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 2;
                        objSendPacket = FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, offer2, this);
                        if (objSendPacket == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result2 = $result;
                        $result3 = objSendPacket;
                        sent = ((Boolean) $result3).booleanValue();
                        if (sent) {
                            this.L$0 = transferId;
                            this.L$1 = entity;
                            this.label = 3;
                            if (FileTransferManager.this.fileTransferDao.updateStatus(transferId, "FAILED", this.$fileUri.toString(), "Peer disconnected", this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result4 = $result2;
                            entity2 = entity;
                            transferId2 = transferId;
                            transferId = transferId2;
                        } else {
                            $result4 = $result2;
                            entity2 = entity;
                        }
                        fileTransferManager = FileTransferManager.this;
                        this.L$0 = entity2;
                        this.L$1 = fileTransferManager;
                        this.label = 4;
                        transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(transferId, this);
                        if (transferSync == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fileTransferManager2 = fileTransferManager;
                        entity3 = entity2;
                        $result2 = $result4;
                        $result5 = transferSync;
                        fileTransferEntity = (FileTransferEntity) $result5;
                        if (fileTransferEntity != null) {
                            entity3 = fileTransferEntity;
                        }
                        return fileTransferManager2.toDomain(entity3);
                    case 2:
                        $result3 = obj;
                        FileTransferEntity entity6 = (FileTransferEntity) this.L$1;
                        String transferId5 = (String) this.L$0;
                        ResultKt.throwOnFailure($result3);
                        entity = entity6;
                        transferId = transferId5;
                        $result2 = $result3;
                        sent = ((Boolean) $result3).booleanValue();
                        if (sent) {
                            this.L$0 = transferId;
                            this.L$1 = entity;
                            this.label = 3;
                            if (FileTransferManager.this.fileTransferDao.updateStatus(transferId, "FAILED", this.$fileUri.toString(), "Peer disconnected", this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            $result4 = $result2;
                            entity2 = entity;
                            transferId2 = transferId;
                            transferId = transferId2;
                        } else {
                            $result4 = $result2;
                            entity2 = entity;
                        }
                        fileTransferManager = FileTransferManager.this;
                        this.L$0 = entity2;
                        this.L$1 = fileTransferManager;
                        this.label = 4;
                        transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(transferId, this);
                        if (transferSync == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fileTransferManager2 = fileTransferManager;
                        entity3 = entity2;
                        $result2 = $result4;
                        $result5 = transferSync;
                        fileTransferEntity = (FileTransferEntity) $result5;
                        if (fileTransferEntity != null) {
                            entity3 = fileTransferEntity;
                        }
                        return fileTransferManager2.toDomain(entity3);
                    case 3:
                        $result4 = obj;
                        entity2 = (FileTransferEntity) this.L$1;
                        transferId2 = (String) this.L$0;
                        ResultKt.throwOnFailure($result4);
                        transferId = transferId2;
                        fileTransferManager = FileTransferManager.this;
                        this.L$0 = entity2;
                        this.L$1 = fileTransferManager;
                        this.label = 4;
                        transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(transferId, this);
                        if (transferSync == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        fileTransferManager2 = fileTransferManager;
                        entity3 = entity2;
                        $result2 = $result4;
                        $result5 = transferSync;
                        fileTransferEntity = (FileTransferEntity) $result5;
                        if (fileTransferEntity != null) {
                            entity3 = fileTransferEntity;
                        }
                        return fileTransferManager2.toDomain(entity3);
                    case 4:
                        $result5 = obj;
                        fileTransferManager2 = (FileTransferManager) this.L$1;
                        FileTransferEntity entity7 = (FileTransferEntity) this.L$0;
                        ResultKt.throwOnFailure($result5);
                        entity3 = entity7;
                        $result2 = $result5;
                        fileTransferEntity = (FileTransferEntity) $result5;
                        if (fileTransferEntity != null) {
                            entity3 = fileTransferEntity;
                        }
                        return fileTransferManager2.toDomain(entity3);
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Exception e2) {
                e = e2;
                Log.e(FileTransferManager.TAG, "Error initiating file transfer: " + e.getMessage());
                return null;
            }
        }
    }

    public final Object startOutgoingTransfer(String conversationId, String peerDeviceId, Uri fileUri, Continuation<? super FileTransfer> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C07462(fileUri, conversationId, peerDeviceId, null), continuation);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$acceptIncomingTransfer$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileTransferManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$acceptIncomingTransfer$2", f = "FileTransferManager.kt", i = {1, 2}, l = {108, 109, 116, 117}, m = "invokeSuspend", n = {"transfer", "transfer"}, s = {"L$0", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $peerDeviceId;
        final /* synthetic */ String $transferId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$transferId = str;
            this.$peerDeviceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileTransferManager.this.new AnonymousClass2(this.$transferId, this.$peerDeviceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:16:0x004d  */
        /* JADX WARN: Code duplicated, block: B:18:0x0050  */
        /* JADX WARN: Code duplicated, block: B:20:0x006d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x006e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0095 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:25:0x0096  */
        /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:30:0x00c2 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            FileTransferEntity transfer;
            FileTransferEntity transfer2;
            Object objSendPacket;
            Object $result2;
            FileTransferEntity transfer3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(this.$transferId, this);
                    if (transferSync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = transferSync;
                    transfer = (FileTransferEntity) $result;
                    if (transfer == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = transfer;
                    this.label = 2;
                    if (FileTransferDao.DefaultImpls.updateStatus$default(FileTransferManager.this.fileTransferDao, this.$transferId, "ACCEPTED", null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    transfer2 = transfer;
                    $result = $result;
                    NetworkPacket.FileResponse response = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, true);
                    this.L$0 = transfer2;
                    this.label = 3;
                    objSendPacket = FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response, this);
                    if (objSendPacket == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FileTransferEntity fileTransferEntity = transfer2;
                    $result2 = $result;
                    $result = objSendPacket;
                    transfer3 = fileTransferEntity;
                    if (!((Boolean) $result).booleanValue()) {
                        this.L$0 = null;
                        this.label = 4;
                        if (FileTransferManager.this.fileTransferDao.updateStatus(this.$transferId, "FAILED", transfer3.getLocalUri(), "Could not reach the sender", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = $result2;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    transfer = (FileTransferEntity) $result;
                    if (transfer == null) {
                        return Unit.INSTANCE;
                    }
                    this.L$0 = transfer;
                    this.label = 2;
                    if (FileTransferDao.DefaultImpls.updateStatus$default(FileTransferManager.this.fileTransferDao, this.$transferId, "ACCEPTED", null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    transfer2 = transfer;
                    $result = $result;
                    NetworkPacket.FileResponse response2 = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, true);
                    this.L$0 = transfer2;
                    this.label = 3;
                    objSendPacket = FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response2, this);
                    if (objSendPacket == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FileTransferEntity fileTransferEntity2 = transfer2;
                    $result2 = $result;
                    $result = objSendPacket;
                    transfer3 = fileTransferEntity2;
                    if (!((Boolean) $result).booleanValue()) {
                        this.L$0 = null;
                        this.label = 4;
                        if (FileTransferManager.this.fileTransferDao.updateStatus(this.$transferId, "FAILED", transfer3.getLocalUri(), "Could not reach the sender", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = $result2;
                    }
                    return Unit.INSTANCE;
                case 2:
                    transfer2 = (FileTransferEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    NetworkPacket.FileResponse response3 = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, true);
                    this.L$0 = transfer2;
                    this.label = 3;
                    objSendPacket = FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response3, this);
                    if (objSendPacket == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    FileTransferEntity fileTransferEntity3 = transfer2;
                    $result2 = $result;
                    $result = objSendPacket;
                    transfer3 = fileTransferEntity3;
                    if (!((Boolean) $result).booleanValue()) {
                        this.L$0 = null;
                        this.label = 4;
                        if (FileTransferManager.this.fileTransferDao.updateStatus(this.$transferId, "FAILED", transfer3.getLocalUri(), "Could not reach the sender", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = $result2;
                    }
                    return Unit.INSTANCE;
                case 3:
                    FileTransferEntity transfer4 = (FileTransferEntity) this.L$0;
                    ResultKt.throwOnFailure($result);
                    transfer3 = transfer4;
                    $result2 = $result;
                    if (!((Boolean) $result).booleanValue()) {
                        this.L$0 = null;
                        this.label = 4;
                        if (FileTransferManager.this.fileTransferDao.updateStatus(this.$transferId, "FAILED", transfer3.getLocalUri(), "Could not reach the sender", this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        $result = $result2;
                    }
                    return Unit.INSTANCE;
                case 4:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object acceptIncomingTransfer(String peerDeviceId, String transferId, Continuation<? super Unit> continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(transferId, peerDeviceId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$rejectIncomingTransfer$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileTransferManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$rejectIncomingTransfer$2", f = "FileTransferManager.kt", i = {}, l = {WorkQueueKt.MASK, 128, 135}, m = "invokeSuspend", n = {}, s = {})
    static final class C07452 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $peerDeviceId;
        final /* synthetic */ String $transferId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C07452(String str, String str2, Continuation<? super C07452> continuation) {
            super(2, continuation);
            this.$transferId = str;
            this.$peerDeviceId = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileTransferManager.this.new C07452(this.$transferId, this.$peerDeviceId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C07452) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003e  */
        /* JADX WARN: Code duplicated, block: B:17:0x0041  */
        /* JADX WARN: Code duplicated, block: B:19:0x005c A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:20:0x005d  */
        /* JADX WARN: Code duplicated, block: B:23:0x0080 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            NetworkPacket.FileResponse response;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    Object transferSync = FileTransferManager.this.fileTransferDao.getTransferSync(this.$transferId, this);
                    if (transferSync == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    $result = transferSync;
                    if (((FileTransferEntity) $result) == null) {
                        return Unit.INSTANCE;
                    }
                    this.label = 2;
                    if (FileTransferDao.DefaultImpls.updateStatus$default(FileTransferManager.this.fileTransferDao, this.$transferId, "REJECTED", null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, false);
                    this.label = 3;
                    if (FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    if (((FileTransferEntity) $result) == null) {
                        return Unit.INSTANCE;
                    }
                    this.label = 2;
                    if (FileTransferDao.DefaultImpls.updateStatus$default(FileTransferManager.this.fileTransferDao, this.$transferId, "REJECTED", null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, false);
                    this.label = 3;
                    if (FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    response = new NetworkPacket.FileResponse(this.$transferId, this.$peerDeviceId, false);
                    this.label = 3;
                    if (FileTransferManager.this.connectionManager.sendPacket(this.$peerDeviceId, response, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                case 3:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object rejectIncomingTransfer(String peerDeviceId, String transferId, Continuation<? super Unit> continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C07452(transferId, peerDeviceId, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void startSendingChunks(String peerDeviceId, String transferId) {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Job job = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new FileTransferManager$startSendingChunks$job$1(this, transferId, peerDeviceId, null), 2, null);
        this.outgoingJobs.put(transferId, job);
    }

    public final void cancelTransfer(String transferId) {
        Intrinsics.checkNotNullParameter(transferId, "transferId");
        Job job = this.outgoingJobs.get(transferId);
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.outgoingJobs.remove(transferId);
        BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new AnonymousClass1(transferId, null), 2, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.filetransfer.FileTransferManager$cancelTransfer$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileTransferManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.filetransfer.FileTransferManager$cancelTransfer$1", f = "FileTransferManager.kt", i = {}, l = {215}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $transferId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$transferId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileTransferManager.this.new AnonymousClass1(this.$transferId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (FileTransferDao.DefaultImpls.updateStatus$default(FileTransferManager.this.fileTransferDao, this.$transferId, "CANCELLED", null, null, this, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UriMetadata getUriMetadata(Uri uri) {
        String str = "file_" + System.currentTimeMillis();
        String mimeType = this.context.getContentResolver().getType(uri);
        if (mimeType == null) {
            mimeType = "application/octet-stream";
        }
        Cursor cursorQuery = this.context.getContentResolver().query(uri, null, null, null, null);
        if (cursorQuery != null) {
            Cursor cursor = cursorQuery;
            try {
                Cursor cursor2 = cursor;
                int nameIndex = cursor2.getColumnIndex("_display_name");
                if (cursor2.moveToFirst() && nameIndex != -1) {
                    String string = cursor2.getString(nameIndex);
                    if (string == null) {
                        string = str;
                    }
                    str = string;
                }
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        }
        return new UriMetadata(str, mimeType);
    }

    /* JADX INFO: compiled from: FileTransferManager.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/saketh/lanchat/filetransfer/FileTransferManager$UriMetadata;", "", HintConstants.AUTOFILL_HINT_NAME, "", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getMimeType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final /* data */ class UriMetadata {
        private final String mimeType;
        private final String name;

        public static /* synthetic */ UriMetadata copy$default(UriMetadata uriMetadata, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = uriMetadata.name;
            }
            if ((i & 2) != 0) {
                str2 = uriMetadata.mimeType;
            }
            return uriMetadata.copy(str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        public final UriMetadata copy(String name, String mimeType) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return new UriMetadata(name, mimeType);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UriMetadata)) {
                return false;
            }
            UriMetadata uriMetadata = (UriMetadata) other;
            return Intrinsics.areEqual(this.name, uriMetadata.name) && Intrinsics.areEqual(this.mimeType, uriMetadata.mimeType);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.mimeType.hashCode();
        }

        public String toString() {
            return "UriMetadata(name=" + this.name + ", mimeType=" + this.mimeType + ")";
        }

        public UriMetadata(String name, String mimeType) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            this.name = name;
            this.mimeType = mimeType;
        }

        public final String getMimeType() {
            return this.mimeType;
        }

        public final String getName() {
            return this.name;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FileTransfer toDomain(FileTransferEntity $this$toDomain) {
        FileTransferStatus fileTransferStatus;
        String transferId = $this$toDomain.getTransferId();
        String conversationId = $this$toDomain.getConversationId();
        String fileName = $this$toDomain.getFileName();
        long fileSize = $this$toDomain.getFileSize();
        String mimeType = $this$toDomain.getMimeType();
        String sha256 = $this$toDomain.getSha256();
        String localUri = $this$toDomain.getLocalUri();
        boolean zIsOutgoing = $this$toDomain.isOutgoing();
        long bytesTransferred = $this$toDomain.getBytesTransferred();
        FileTransferStatus[] fileTransferStatusArrValues = FileTransferStatus.values();
        int $i$f$firstOrNull = 0;
        int length = fileTransferStatusArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                fileTransferStatus = null;
                break;
            }
            fileTransferStatus = fileTransferStatusArrValues[i];
            FileTransferStatus[] fileTransferStatusArr = fileTransferStatusArrValues;
            int $i$f$firstOrNull2 = $i$f$firstOrNull;
            if (Intrinsics.areEqual(fileTransferStatus.name(), $this$toDomain.getStatus())) {
                break;
            }
            i++;
            fileTransferStatusArrValues = fileTransferStatusArr;
            $i$f$firstOrNull = $i$f$firstOrNull2;
        }
        return new FileTransfer(transferId, conversationId, fileName, fileSize, mimeType, sha256, localUri, zIsOutgoing, bytesTransferred, fileTransferStatus == null ? FileTransferStatus.FAILED : fileTransferStatus, $this$toDomain.getErrorMessage());
    }
}
