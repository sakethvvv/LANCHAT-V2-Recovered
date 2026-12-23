package com.saketh.lanchat.data.network;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import androidx.autofill.HintConstants;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.content.FileProvider;
import com.saketh.lanchat.domain.model.FileTransfer;
import com.saketh.lanchat.domain.model.FileTransferStatus;
import com.saketh.lanchat.domain.model.Message;
import com.saketh.lanchat.domain.model.MessageStatus;
import com.saketh.lanchat.domain.model.MessageType;
import com.saketh.lanchat.domain.model.Peer;
import com.saketh.lanchat.security.CryptoManager;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: ConnectionManager.kt */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000®\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 ¥\u00012\u00020\u0001:\u0004¥\u0001¦\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010h\u001a\u00020i2\u0006\u0010j\u001a\u00020\u00152\u0006\u0010k\u001a\u00020\u00152\u0006\u0010l\u001a\u00020\u0018J\u0006\u0010m\u001a\u00020iJ\u0016\u0010n\u001a\u00020i2\u0006\u0010o\u001a\u00020pH\u0082@¢\u0006\u0002\u0010qJ\u0016\u0010r\u001a\u00020\u00102\u0006\u0010s\u001a\u00020tH\u0086@¢\u0006\u0002\u0010uJ\u0016\u0010v\u001a\u00020i2\u0006\u0010w\u001a\u00020\u001eH\u0082@¢\u0006\u0002\u0010xJ\u0016\u0010y\u001a\u00020i2\u0006\u0010z\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010{J\u001f\u0010|\u001a\u00020i2\u0006\u0010}\u001a\u00020\u001e2\u0006\u0010~\u001a\u00020\u007fH\u0082@¢\u0006\u0003\u0010\u0080\u0001J\"\u0010\u0081\u0001\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00152\b\u0010\u0082\u0001\u001a\u00030\u0083\u0001H\u0082@¢\u0006\u0003\u0010\u0084\u0001J\"\u0010\u0085\u0001\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00152\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0082@¢\u0006\u0003\u0010\u0088\u0001J\u0012\u0010\u0089\u0001\u001a\u00020`2\u0007\u0010\u008a\u0001\u001a\u00020UH\u0002J\u001b\u0010\u008b\u0001\u001a\u00020\u00152\u0007\u0010\u008c\u0001\u001a\u00020\u00152\u0007\u0010\u008d\u0001\u001a\u00020\u0015H\u0002J\u001b\u0010\u008e\u0001\u001a\u00020d2\u0007\u0010\u008f\u0001\u001a\u00020d2\u0007\u0010\u008c\u0001\u001a\u00020\u0015H\u0002J\u0012\u0010\u0090\u0001\u001a\u00020i2\u0007\u0010\u0091\u0001\u001a\u00020bH\u0002J\u0012\u0010\u0092\u0001\u001a\u00020i2\u0007\u0010\u0093\u0001\u001a\u00020\u0015H\u0002J \u0010\u0094\u0001\u001a\u00020\u00102\u0006\u0010z\u001a\u00020\u00152\u0006\u0010~\u001a\u00020\u007fH\u0086@¢\u0006\u0003\u0010\u0095\u0001J\u0013\u0010\u0096\u0001\u001a\u00020\u00182\b\u0010\u0097\u0001\u001a\u00030\u0098\u0001H\u0002J!\u0010\u0099\u0001\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00152\u0007\u0010\u009a\u0001\u001a\u00020\u0015H\u0086@¢\u0006\u0003\u0010\u009b\u0001J5\u0010\u009c\u0001\u001a\u00020i2\u0006\u0010z\u001a\u00020\u00152\u0007\u0010\u009d\u0001\u001a\u00020\u00152\u0007\u0010\u009a\u0001\u001a\u00020\u00152\t\b\u0002\u0010\u009e\u0001\u001a\u00020\u0010H\u0086@¢\u0006\u0003\u0010\u009f\u0001J\u0011\u0010 \u0001\u001a\u0004\u0018\u00010\u00152\u0006\u0010z\u001a\u00020\u0015J\u0011\u0010¡\u0001\u001a\u0004\u0018\u00010t2\u0006\u0010z\u001a\u00020\u0015J\u0011\u0010¢\u0001\u001a\u00020i2\u0006\u0010}\u001a\u00020\u001eH\u0002J\u000f\u0010£\u0001\u001a\u00020\u00102\u0006\u0010z\u001a\u00020\u0015J\t\u0010¤\u0001\u001a\u00020iH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0019\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020 0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020#0%¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R \u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020*0)0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010+\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020*0)0%¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R \u0010-\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020/0)0.X\u0082\u0004¢\u0006\u0002\n\u0000R#\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020/0)01¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R \u00104\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002050)0.X\u0082\u0004¢\u0006\u0002\n\u0000R#\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002050)01¢\u0006\b\n\u0000\u001a\u0004\b7\u00103R \u00108\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002090)0.X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010:\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002090)01¢\u0006\b\n\u0000\u001a\u0004\b;\u00103R \u0010<\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020=0)0.X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010>\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020=0)01¢\u0006\b\n\u0000\u001a\u0004\b?\u00103R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020A0%¢\u0006\b\n\u0000\u001a\u0004\bC\u0010'R \u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020E0)0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010F\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020E0)0%¢\u0006\b\n\u0000\u001a\u0004\bG\u0010'R \u0010H\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020I0)0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010J\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020I0)0%¢\u0006\b\n\u0000\u001a\u0004\bK\u0010'R \u0010L\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020M0)0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010N\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020M0)0%¢\u0006\b\n\u0000\u001a\u0004\bO\u0010'R \u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020Q0)0\"X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010R\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020Q0)0%¢\u0006\b\n\u0000\u001a\u0004\bS\u0010'R\u0014\u0010T\u001a\b\u0012\u0004\u0012\u00020U0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010V\u001a\b\u0012\u0004\u0012\u00020U0%¢\u0006\b\n\u0000\u001a\u0004\bW\u0010'R\u0014\u0010X\u001a\b\u0012\u0004\u0012\u00020U0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010Y\u001a\b\u0012\u0004\u0012\u00020U0%¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010'R \u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\\0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010]\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\\0\u0012¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u0013R\u001a\u0010_\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020`0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010a\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020b0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020d0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020U0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020g0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006§\u0001"}, d2 = {"Lcom/saketh/lanchat/data/network/ConnectionManager;", "", "context", "Landroid/content/Context;", "cryptoManager", "Lcom/saketh/lanchat/security/CryptoManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Landroid/content/Context;Lcom/saketh/lanchat/security/CryptoManager;Lkotlinx/coroutines/CoroutineScope;)V", "serverSocket", "Ljava/net/ServerSocket;", "serverJob", "Lkotlinx/coroutines/Job;", "_isServerRunning", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "isServerRunning", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "myDeviceId", "", "myDisplayName", "myListeningPort", "", "localDeviceId", "getLocalDeviceId", "()Ljava/lang/String;", "activeConnections", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/saketh/lanchat/data/network/ConnectionManager$PeerSocketConnection;", "peerConnectLocks", "Lkotlinx/coroutines/sync/Mutex;", "_incomingMessages", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/saketh/lanchat/domain/model/Message;", "incomingMessages", "Lkotlinx/coroutines/flow/SharedFlow;", "getIncomingMessages", "()Lkotlinx/coroutines/flow/SharedFlow;", "_messageAcks", "Lkotlin/Pair;", "Lcom/saketh/lanchat/domain/model/MessageStatus;", "messageAcks", "getMessageAcks", "incomingMessageDeletionEvents", "Lkotlinx/coroutines/channels/Channel;", "Lcom/saketh/lanchat/data/network/NetworkPacket$DeleteMessage;", "incomingMessageDeletions", "Lkotlinx/coroutines/flow/Flow;", "getIncomingMessageDeletions", "()Lkotlinx/coroutines/flow/Flow;", "messageDeletionAckEvents", "Lcom/saketh/lanchat/data/network/NetworkPacket$MessageDeleteAck;", "messageDeletionAcks", "getMessageDeletionAcks", "voiceCallSignalEvents", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceCallSignal;", "voiceCallSignals", "getVoiceCallSignals", "voiceAudioFrameEvents", "Lcom/saketh/lanchat/data/network/NetworkPacket$VoiceAudioFrame;", "voiceAudioFrames", "getVoiceAudioFrames", "_incomingGroupInvites", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupInvite;", "incomingGroupInvites", "getIncomingGroupInvites", "_incomingGroupMessages", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupMessage;", "incomingGroupMessages", "getIncomingGroupMessages", "_groupMessageAcks", "Lcom/saketh/lanchat/data/network/NetworkPacket$GroupAck;", "groupMessageAcks", "getGroupMessageAcks", "_incomingContactRequests", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactRequest;", "incomingContactRequests", "getIncomingContactRequests", "_contactDecisions", "Lcom/saketh/lanchat/data/network/NetworkPacket$ContactDecision;", "contactDecisions", "getContactDecisions", "_incomingFileOffers", "Lcom/saketh/lanchat/domain/model/FileTransfer;", "incomingFileOffers", "getIncomingFileOffers", "_fileTransferUpdates", "fileTransferUpdates", "getFileTransferUpdates", "_peerConnectionStates", "", "peerConnectionStates", "getPeerConnectionStates", "activeIncomingFiles", "Ljava/io/OutputStream;", "incomingFileUris", "Landroid/net/Uri;", "legacyIncomingFiles", "Ljava/io/File;", "incomingFileTransfers", "incomingChunkIndices", "", "startServer", "", "deviceId", "displayName", "port", "stopServer", "handleIncomingSocket", "socket", "Ljava/net/Socket;", "(Ljava/net/Socket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connectToPeer", "peer", "Lcom/saketh/lanchat/domain/model/Peer;", "(Lcom/saketh/lanchat/domain/model/Peer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "listenToConnection", "conn", "(Lcom/saketh/lanchat/data/network/ConnectionManager$PeerSocketConnection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "failIncomingTransfersFromPeer", "peerDeviceId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePacket", "connection", "packet", "Lcom/saketh/lanchat/data/network/NetworkPacket;", "(Lcom/saketh/lanchat/data/network/ConnectionManager$PeerSocketConnection;Lcom/saketh/lanchat/data/network/NetworkPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleIncomingFileChunk", "chunk", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk;", "(Ljava/lang/String;Lcom/saketh/lanchat/data/network/NetworkPacket$FileChunk;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleIncomingFileComplete", "complete", "Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete;", "(Ljava/lang/String;Lcom/saketh/lanchat/data/network/NetworkPacket$FileComplete;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openIncomingDestination", "transfer", "uniqueDownloadName", HintConstants.AUTOFILL_HINT_NAME, "relativePath", "uniqueLegacyDownload", "directory", "publishIncomingDestination", "uri", "discardIncomingDestination", "transferId", "sendPacket", "(Ljava/lang/String;Lcom/saketh/lanchat/data/network/NetworkPacket;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFrameLength", "input", "Ljava/io/DataInputStream;", "acknowledgeMessage", "messageId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acknowledgeGroupMessage", "groupId", "accepted", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPeerDisplayName", "getConnectedPeer", "replaceConnection", "isPeerConnected", "updateConnectionStates", "Companion", "PeerSocketConnection", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConnectionManager {
    private static final long FILE_PROGRESS_PUBLISH_BYTES = 4194304;
    private static final int HANDSHAKE_TIMEOUT_MS = 15000;
    private static final long HEARTBEAT_INTERVAL_MS = 30000;
    private static final long HEARTBEAT_TIMEOUT_MS = 95000;
    private static final int MAX_FRAME_BYTES = 1048576;
    private static final String TAG = "ConnectionManager";
    private final MutableSharedFlow<Pair<String, NetworkPacket.ContactDecision>> _contactDecisions;
    private final MutableSharedFlow<FileTransfer> _fileTransferUpdates;
    private final MutableSharedFlow<Pair<String, NetworkPacket.GroupAck>> _groupMessageAcks;
    private final MutableSharedFlow<Pair<String, NetworkPacket.ContactRequest>> _incomingContactRequests;
    private final MutableSharedFlow<FileTransfer> _incomingFileOffers;
    private final MutableSharedFlow<NetworkPacket.GroupInvite> _incomingGroupInvites;
    private final MutableSharedFlow<Pair<String, NetworkPacket.GroupMessage>> _incomingGroupMessages;
    private final MutableSharedFlow<Message> _incomingMessages;
    private final MutableStateFlow<Boolean> _isServerRunning;
    private final MutableSharedFlow<Pair<String, MessageStatus>> _messageAcks;
    private final MutableStateFlow<Map<String, Boolean>> _peerConnectionStates;
    private final ConcurrentHashMap<String, PeerSocketConnection> activeConnections;
    private final ConcurrentHashMap<String, OutputStream> activeIncomingFiles;
    private final SharedFlow<Pair<String, NetworkPacket.ContactDecision>> contactDecisions;
    private final Context context;
    private final CryptoManager cryptoManager;
    private final SharedFlow<FileTransfer> fileTransferUpdates;
    private final SharedFlow<Pair<String, NetworkPacket.GroupAck>> groupMessageAcks;
    private final ConcurrentHashMap<String, Long> incomingChunkIndices;
    private final SharedFlow<Pair<String, NetworkPacket.ContactRequest>> incomingContactRequests;
    private final SharedFlow<FileTransfer> incomingFileOffers;
    private final ConcurrentHashMap<String, FileTransfer> incomingFileTransfers;
    private final ConcurrentHashMap<String, Uri> incomingFileUris;
    private final SharedFlow<NetworkPacket.GroupInvite> incomingGroupInvites;
    private final SharedFlow<Pair<String, NetworkPacket.GroupMessage>> incomingGroupMessages;
    private final Channel<Pair<String, NetworkPacket.DeleteMessage>> incomingMessageDeletionEvents;
    private final Flow<Pair<String, NetworkPacket.DeleteMessage>> incomingMessageDeletions;
    private final SharedFlow<Message> incomingMessages;
    private final StateFlow<Boolean> isServerRunning;
    private final ConcurrentHashMap<String, File> legacyIncomingFiles;
    private final SharedFlow<Pair<String, MessageStatus>> messageAcks;
    private final Channel<Pair<String, NetworkPacket.MessageDeleteAck>> messageDeletionAckEvents;
    private final Flow<Pair<String, NetworkPacket.MessageDeleteAck>> messageDeletionAcks;
    private String myDeviceId;
    private String myDisplayName;
    private int myListeningPort;
    private final ConcurrentHashMap<String, Mutex> peerConnectLocks;
    private final StateFlow<Map<String, Boolean>> peerConnectionStates;
    private final CoroutineScope scope;
    private Job serverJob;
    private ServerSocket serverSocket;
    private final Channel<Pair<String, NetworkPacket.VoiceAudioFrame>> voiceAudioFrameEvents;
    private final Flow<Pair<String, NetworkPacket.VoiceAudioFrame>> voiceAudioFrames;
    private final Channel<Pair<String, NetworkPacket.VoiceCallSignal>> voiceCallSignalEvents;
    private final Flow<Pair<String, NetworkPacket.VoiceCallSignal>> voiceCallSignals;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$failIncomingTransfersFromPeer$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager", f = "ConnectionManager.kt", i = {0}, l = {399}, m = "failIncomingTransfersFromPeer", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectionManager.this.failIncomingTransfersFromPeer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$handleIncomingFileComplete$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager", f = "ConnectionManager.kt", i = {0, 0, 0}, l = {623, 633}, m = "handleIncomingFileComplete", n = {"this", "complete", "transfer"}, s = {"L$0", "L$1", "L$2"})
    static final class C06891 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06891(Continuation<? super C06891> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectionManager.this.handleIncomingFileComplete(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$listenToConnection$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager", f = "ConnectionManager.kt", i = {0, 0, 0, 1, 1, 2, 2, 3, 3}, l = {379, 386, 386, 386}, m = "listenToConnection", n = {"this", "conn", "heartbeatJob", "this", "conn", "this", "conn", "this", "conn"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    static final class C06911 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C06911(Continuation<? super C06911> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectionManager.this.listenToConnection(null, this);
        }
    }

    public ConnectionManager(Context context, CryptoManager cryptoManager, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cryptoManager, "cryptoManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.context = context;
        this.cryptoManager = cryptoManager;
        this.scope = scope;
        this._isServerRunning = StateFlowKt.MutableStateFlow(false);
        this.isServerRunning = FlowKt.asStateFlow(this._isServerRunning);
        this.myDeviceId = "";
        this.myDisplayName = "";
        this.myListeningPort = 8888;
        this.activeConnections = new ConcurrentHashMap<>();
        this.peerConnectLocks = new ConcurrentHashMap<>();
        this._incomingMessages = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.incomingMessages = FlowKt.asSharedFlow(this._incomingMessages);
        this._messageAcks = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.messageAcks = FlowKt.asSharedFlow(this._messageAcks);
        this.incomingMessageDeletionEvents = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.incomingMessageDeletions = FlowKt.receiveAsFlow(this.incomingMessageDeletionEvents);
        this.messageDeletionAckEvents = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.messageDeletionAcks = FlowKt.receiveAsFlow(this.messageDeletionAckEvents);
        this.voiceCallSignalEvents = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.voiceCallSignals = FlowKt.receiveAsFlow(this.voiceCallSignalEvents);
        this.voiceAudioFrameEvents = ChannelKt.Channel$default(8, BufferOverflow.DROP_OLDEST, null, 4, null);
        this.voiceAudioFrames = FlowKt.receiveAsFlow(this.voiceAudioFrameEvents);
        this._incomingGroupInvites = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.incomingGroupInvites = FlowKt.asSharedFlow(this._incomingGroupInvites);
        this._incomingGroupMessages = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.incomingGroupMessages = FlowKt.asSharedFlow(this._incomingGroupMessages);
        this._groupMessageAcks = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.groupMessageAcks = FlowKt.asSharedFlow(this._groupMessageAcks);
        this._incomingContactRequests = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.incomingContactRequests = FlowKt.asSharedFlow(this._incomingContactRequests);
        this._contactDecisions = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.contactDecisions = FlowKt.asSharedFlow(this._contactDecisions);
        this._incomingFileOffers = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.incomingFileOffers = FlowKt.asSharedFlow(this._incomingFileOffers);
        this._fileTransferUpdates = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.fileTransferUpdates = FlowKt.asSharedFlow(this._fileTransferUpdates);
        this._peerConnectionStates = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.peerConnectionStates = FlowKt.asStateFlow(this._peerConnectionStates);
        this.activeIncomingFiles = new ConcurrentHashMap<>();
        this.incomingFileUris = new ConcurrentHashMap<>();
        this.legacyIncomingFiles = new ConcurrentHashMap<>();
        this.incomingFileTransfers = new ConcurrentHashMap<>();
        this.incomingChunkIndices = new ConcurrentHashMap<>();
    }

    public final StateFlow<Boolean> isServerRunning() {
        return this.isServerRunning;
    }

    /* JADX INFO: renamed from: getLocalDeviceId, reason: from getter */
    public final String getMyDeviceId() {
        return this.myDeviceId;
    }

    public final SharedFlow<Message> getIncomingMessages() {
        return this.incomingMessages;
    }

    public final SharedFlow<Pair<String, MessageStatus>> getMessageAcks() {
        return this.messageAcks;
    }

    public final Flow<Pair<String, NetworkPacket.DeleteMessage>> getIncomingMessageDeletions() {
        return this.incomingMessageDeletions;
    }

    public final Flow<Pair<String, NetworkPacket.MessageDeleteAck>> getMessageDeletionAcks() {
        return this.messageDeletionAcks;
    }

    public final Flow<Pair<String, NetworkPacket.VoiceCallSignal>> getVoiceCallSignals() {
        return this.voiceCallSignals;
    }

    public final Flow<Pair<String, NetworkPacket.VoiceAudioFrame>> getVoiceAudioFrames() {
        return this.voiceAudioFrames;
    }

    public final SharedFlow<NetworkPacket.GroupInvite> getIncomingGroupInvites() {
        return this.incomingGroupInvites;
    }

    public final SharedFlow<Pair<String, NetworkPacket.GroupMessage>> getIncomingGroupMessages() {
        return this.incomingGroupMessages;
    }

    public final SharedFlow<Pair<String, NetworkPacket.GroupAck>> getGroupMessageAcks() {
        return this.groupMessageAcks;
    }

    public final SharedFlow<Pair<String, NetworkPacket.ContactRequest>> getIncomingContactRequests() {
        return this.incomingContactRequests;
    }

    public final SharedFlow<Pair<String, NetworkPacket.ContactDecision>> getContactDecisions() {
        return this.contactDecisions;
    }

    public final SharedFlow<FileTransfer> getIncomingFileOffers() {
        return this.incomingFileOffers;
    }

    public final SharedFlow<FileTransfer> getFileTransferUpdates() {
        return this.fileTransferUpdates;
    }

    public final StateFlow<Map<String, Boolean>> getPeerConnectionStates() {
        return this.peerConnectionStates;
    }

    public final synchronized void startServer(String deviceId, String displayName, int port) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.myDeviceId = deviceId;
        this.myDisplayName = displayName;
        this.myListeningPort = port;
        Job job = this.serverJob;
        boolean z = false;
        if (job != null && job.isActive()) {
            z = true;
        }
        if (z) {
            return;
        }
        this.serverJob = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new C06931(port, null), 2, null);
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$startServer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$startServer$1", f = "ConnectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C06931 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $port;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06931(int i, Continuation<? super C06931> continuation) {
            super(2, continuation);
            this.$port = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06931 c06931 = ConnectionManager.this.new C06931(this.$port, continuation);
            c06931.L$0 = obj;
            return c06931;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06931) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:35:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
        /* JADX WARN: Code duplicated, block: B:53:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 10, insn: 0x00df: MOVE (r2 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('openedServer' java.net.ServerSocket)]), block:B:39:0x00df */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            ServerSocket openedServer;
            Exception e;
            ServerSocket openedServer2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope $this$launch = (CoroutineScope) this.L$0;
                    ServerSocket openedServer3 = null;
                    try {
                        try {
                            ServerSocket $this$invokeSuspend_u24lambda_u240 = new ServerSocket();
                            int i = this.$port;
                            $this$invokeSuspend_u24lambda_u240.setReuseAddress(true);
                            $this$invokeSuspend_u24lambda_u240.bind(new InetSocketAddress(i));
                            openedServer = $this$invokeSuspend_u24lambda_u240;
                            try {
                                ConnectionManager.this.serverSocket = openedServer;
                                ConnectionManager.this._isServerRunning.setValue(Boxing.boxBoolean(true));
                                Log.i(ConnectionManager.TAG, "TCP Server listening on port " + this.$port);
                                while (CoroutineScopeKt.isActive($this$launch)) {
                                    Socket clientSocket = openedServer.accept();
                                    BuildersKt__Builders_commonKt.launch$default($this$launch, Dispatchers.getIO(), null, new AnonymousClass2(ConnectionManager.this, clientSocket, null), 2, null);
                                }
                                try {
                                    openedServer.close();
                                    break;
                                } catch (Exception e2) {
                                }
                                if (ConnectionManager.this.serverSocket == openedServer) {
                                    ConnectionManager.this.serverSocket = null;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                if (CoroutineScopeKt.isActive($this$launch)) {
                                    Log.e(ConnectionManager.TAG, "Server socket error: " + e.getMessage());
                                }
                                if (openedServer != null) {
                                    try {
                                        openedServer.close();
                                        break;
                                    } catch (Exception e4) {
                                    }
                                }
                                if (ConnectionManager.this.serverSocket == openedServer) {
                                    ConnectionManager.this.serverSocket = null;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            openedServer3 = openedServer2;
                            if (openedServer3 != null) {
                                try {
                                    openedServer3.close();
                                    break;
                                } catch (Exception e5) {
                                }
                            }
                            if (ConnectionManager.this.serverSocket == openedServer3) {
                                ConnectionManager.this.serverSocket = null;
                            }
                            ConnectionManager.this._isServerRunning.setValue(Boxing.boxBoolean(false));
                            throw th;
                        }
                    } catch (Exception e6) {
                        openedServer = null;
                        e = e6;
                    } catch (Throwable th2) {
                        th = th2;
                        if (openedServer3 != null) {
                            openedServer3.close();
                            break;
                        }
                        if (ConnectionManager.this.serverSocket == openedServer3) {
                            ConnectionManager.this.serverSocket = null;
                        }
                        ConnectionManager.this._isServerRunning.setValue(Boxing.boxBoolean(false));
                        throw th;
                    }
                    ConnectionManager.this._isServerRunning.setValue(Boxing.boxBoolean(false));
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$startServer$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ConnectionManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$startServer$1$2", f = "ConnectionManager.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Socket $clientSocket;
            int label;
            final /* synthetic */ ConnectionManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ConnectionManager connectionManager, Socket socket, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = connectionManager;
                this.$clientSocket = socket;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, this.$clientSocket, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object $result) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        ConnectionManager connectionManager = this.this$0;
                        Socket socket = this.$clientSocket;
                        Intrinsics.checkNotNull(socket);
                        this.label = 1;
                        if (connectionManager.handleIncomingSocket(socket, this) == coroutine_suspended) {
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
    }

    public final void stopServer() {
        try {
            ServerSocket serverSocket = this.serverSocket;
            if (serverSocket != null) {
                serverSocket.close();
            }
        } catch (Exception e) {
        }
        Job job = this.serverJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this._isServerRunning.setValue(false);
        Iterable iterableValues = this.activeConnections.values();
        Intrinsics.checkNotNullExpressionValue(iterableValues, "<get-values>(...)");
        Iterable $this$forEach$iv = iterableValues;
        for (Object element$iv : $this$forEach$iv) {
            PeerSocketConnection it = (PeerSocketConnection) element$iv;
            it.close();
        }
        this.activeConnections.clear();
        updateConnectionStates();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.saketh.lanchat.data.network.ConnectionManager] */
    public final Object handleIncomingSocket(Socket socket, Continuation<? super Unit> continuation) {
        String str = this;
        str = TAG;
        try {
            socket.setSoTimeout(HANDSHAKE_TIMEOUT_MS);
            DataInputStream dis = new DataInputStream(socket.getInputStream());
            DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            int length = str.readFrameLength(dis);
            dis.readByte();
            byte[] payloadBytes = new byte[length];
            dis.readFully(payloadBytes);
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            String jsonString = new String(payloadBytes, UTF_8);
            NetworkPacket packet = NetworkPacket.INSTANCE.parse(jsonString);
            try {
                if (packet instanceof NetworkPacket.Handshake) {
                    String peerDeviceId = ((NetworkPacket.Handshake) packet).getDeviceId();
                    String peerDisplayName = ((NetworkPacket.Handshake) packet).getDisplayName();
                    String peerPublicKey = ((NetworkPacket.Handshake) packet).getPublicKey();
                    str.cryptoManager.deriveSessionKey(peerDeviceId, peerPublicKey);
                    NetworkPacket.HandshakeAck ack = new NetworkPacket.HandshakeAck(str.myDeviceId, str.myDisplayName, str.cryptoManager.getMyPublicKeyBase64(), true);
                    String string = ack.toJson().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    Charset UTF_9 = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                    byte[] ackBytes = string.getBytes(UTF_9);
                    Intrinsics.checkNotNullExpressionValue(ackBytes, "getBytes(...)");
                    dos.writeInt(ackBytes.length);
                    dos.writeByte(0);
                    dos.write(ackBytes);
                    dos.flush();
                    String hostAddress = socket.getInetAddress().getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    PeerSocketConnection connection = new PeerSocketConnection(peerDeviceId, peerDisplayName, hostAddress, ((NetworkPacket.Handshake) packet).getPort(), peerPublicKey, false, socket, dis, dos);
                    socket.setTcpNoDelay(true);
                    socket.setKeepAlive(true);
                    socket.setSoTimeout(0);
                    str.replaceConnection(connection);
                    Log.i(TAG, "Accepted connection from peer: " + peerDisplayName + " (" + peerDeviceId + ")");
                    if (str.activeConnections.get(peerDeviceId) == connection) {
                        BuildersKt__Builders_commonKt.launch$default(str.scope, Dispatchers.getIO(), null, new C06902(connection, null), 2, null);
                    }
                    if (str.myDeviceId.compareTo(peerDeviceId) > 0) {
                        BuildersKt__Builders_commonKt.launch$default(str.scope, Dispatchers.getIO(), null, new AnonymousClass3(peerDeviceId, peerDisplayName, socket, packet, peerPublicKey, null), 2, null);
                    }
                    return Unit.INSTANCE;
                }
                socket.close();
            } catch (Exception e) {
                e = e;
                Log.e(str, "Error handling incoming socket: " + e.getMessage());
                try {
                    socket.close();
                } catch (Exception e2) {
                }
            }
        } catch (Exception e3) {
            e = e3;
            str = TAG;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$handleIncomingSocket$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$handleIncomingSocket$2", f = "ConnectionManager.kt", i = {}, l = {234}, m = "invokeSuspend", n = {}, s = {})
    static final class C06902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PeerSocketConnection $connection;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06902(PeerSocketConnection peerSocketConnection, Continuation<? super C06902> continuation) {
            super(2, continuation);
            this.$connection = peerSocketConnection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionManager.this.new C06902(this.$connection, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C06902) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    this.label = 1;
                    if (ConnectionManager.this.listenToConnection(this.$connection, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$handleIncomingSocket$3, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$handleIncomingSocket$3", f = "ConnectionManager.kt", i = {}, l = {242}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ NetworkPacket $packet;
        final /* synthetic */ String $peerDeviceId;
        final /* synthetic */ String $peerDisplayName;
        final /* synthetic */ String $peerPublicKey;
        final /* synthetic */ Socket $socket;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, String str2, Socket socket, NetworkPacket networkPacket, String str3, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$peerDeviceId = str;
            this.$peerDisplayName = str2;
            this.$socket = socket;
            this.$packet = networkPacket;
            this.$peerPublicKey = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionManager.this.new AnonymousClass3(this.$peerDeviceId, this.$peerDisplayName, this.$socket, this.$packet, this.$peerPublicKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ConnectionManager connectionManager = ConnectionManager.this;
                    String str = this.$peerDeviceId;
                    String str2 = this.$peerDisplayName;
                    String hostAddress = this.$socket.getInetAddress().getHostAddress();
                    if (hostAddress == null) {
                        hostAddress = "";
                    }
                    this.label = 1;
                    if (connectionManager.connectToPeer(new Peer(str, str2, hostAddress, ((NetworkPacket.Handshake) this.$packet).getPort(), this.$peerPublicKey, false, false, 0L, 224, null), this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$connectToPeer$2, reason: invalid class name */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$connectToPeer$2", f = "ConnectionManager.kt", i = {0}, l = {854}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Peer $peer;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Peer peer, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$peer = peer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionManager.this.new AnonymousClass2(this.$peer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:40:0x01ee  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object $result) {
            ConnectionManager connectionManager;
            Mutex $this$withLock_u24default$iv;
            Object owner$iv;
            Peer peer;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            boolean z = true;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    ConcurrentHashMap concurrentHashMap = ConnectionManager.this.peerConnectLocks;
                    String deviceId = this.$peer.getDeviceId();
                    final Function1 function1 = new Function1() { // from class: com.saketh.lanchat.data.network.ConnectionManager$connectToPeer$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ConnectionManager.AnonymousClass2.invokeSuspend$lambda$0((String) obj);
                        }
                    };
                    Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(deviceId, new Function() { // from class: com.saketh.lanchat.data.network.ConnectionManager$connectToPeer$2$$ExternalSyntheticLambda1
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return ConnectionManager.AnonymousClass2.invokeSuspend$lambda$1(function1, obj);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(objComputeIfAbsent, "computeIfAbsent(...)");
                    Mutex lock = (Mutex) objComputeIfAbsent;
                    connectionManager = ConnectionManager.this;
                    Peer peer2 = this.$peer;
                    $this$withLock_u24default$iv = lock;
                    this.L$0 = $this$withLock_u24default$iv;
                    this.L$1 = connectionManager;
                    this.L$2 = peer2;
                    this.label = 1;
                    if ($this$withLock_u24default$iv.lock(null, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    owner$iv = null;
                    peer = peer2;
                    break;
                    break;
                case 1:
                    peer = (Peer) this.L$2;
                    connectionManager = (ConnectionManager) this.L$1;
                    owner$iv = null;
                    $this$withLock_u24default$iv = (Mutex) this.L$0;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            try {
                PeerSocketConnection current = (PeerSocketConnection) connectionManager.activeConnections.get(peer.getDeviceId());
                boolean preferOutgoing = connectionManager.myDeviceId.compareTo(peer.getDeviceId()) > 0;
                if (!(current != null && current.isConnected()) || current.getIsOutgoing() != preferOutgoing) {
                    if (preferOutgoing) {
                        Socket socket = null;
                        try {
                            Socket socket2 = new Socket();
                            socket2.connect(new InetSocketAddress(peer.getIpAddress(), peer.getPort()), 5000);
                            socket2.setSoTimeout(ConnectionManager.HANDSHAKE_TIMEOUT_MS);
                            DataOutputStream dos = new DataOutputStream(socket2.getOutputStream());
                            DataInputStream dis = new DataInputStream(socket2.getInputStream());
                            NetworkPacket.Handshake handshake = new NetworkPacket.Handshake(connectionManager.myDeviceId, connectionManager.myDisplayName, connectionManager.cryptoManager.getMyPublicKeyBase64(), connectionManager.myListeningPort, 0, 16, null);
                            String string = handshake.toJson().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            byte[] handshakeBytes = string.getBytes(UTF_8);
                            Intrinsics.checkNotNullExpressionValue(handshakeBytes, "getBytes(...)");
                            dos.writeInt(handshakeBytes.length);
                            dos.writeByte(0);
                            dos.write(handshakeBytes);
                            dos.flush();
                            int length = connectionManager.readFrameLength(dis);
                            dis.readByte();
                            byte[] payloadBytes = new byte[length];
                            dis.readFully(payloadBytes);
                            Charset UTF_9 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                            String jsonString = new String(payloadBytes, UTF_9);
                            NetworkPacket ackPacket = NetworkPacket.INSTANCE.parse(jsonString);
                            if ((ackPacket instanceof NetworkPacket.HandshakeAck) && ((NetworkPacket.HandshakeAck) ackPacket).getAccepted()) {
                                connectionManager.cryptoManager.deriveSessionKey(peer.getDeviceId(), ((NetworkPacket.HandshakeAck) ackPacket).getPublicKey());
                                PeerSocketConnection connection = new PeerSocketConnection(peer.getDeviceId(), ((NetworkPacket.HandshakeAck) ackPacket).getDisplayName(), peer.getIpAddress(), peer.getPort(), ((NetworkPacket.HandshakeAck) ackPacket).getPublicKey(), true, socket2, dis, dos);
                                socket2.setTcpNoDelay(true);
                                socket2.setKeepAlive(true);
                                socket2.setSoTimeout(0);
                                connectionManager.replaceConnection(connection);
                                if (connectionManager.activeConnections.get(peer.getDeviceId()) == connection) {
                                    BuildersKt__Builders_commonKt.launch$default(connectionManager.scope, Dispatchers.getIO(), null, new ConnectionManager$connectToPeer$2$1$1(connectionManager, connection, null), 2, null);
                                }
                                PeerSocketConnection peerSocketConnection = (PeerSocketConnection) connectionManager.activeConnections.get(peer.getDeviceId());
                                if (peerSocketConnection != null) {
                                    z = true;
                                    if (!peerSocketConnection.isConnected()) {
                                        z = false;
                                    }
                                } else {
                                    z = false;
                                }
                            } else {
                                socket2.close();
                                z = false;
                            }
                        } catch (Exception e) {
                            if (0 != 0) {
                                try {
                                    socket.close();
                                } catch (Exception e2) {
                                }
                            }
                            Log.e(ConnectionManager.TAG, "Failed to connect to peer " + peer.getDisplayName() + " (" + peer.getIpAddress() + ":" + peer.getPort() + "): " + e.getMessage());
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                Boolean boolBoxBoolean = Boxing.boxBoolean(z);
                $this$withLock_u24default$iv.unlock(owner$iv);
                return boolBoxBoolean;
            } catch (Throwable th) {
                $this$withLock_u24default$iv.unlock(owner$iv);
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Mutex invokeSuspend$lambda$0(String it) {
            return MutexKt.Mutex$default(false, 1, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Mutex invokeSuspend$lambda$1(Function1 $tmp0, Object p0) {
            return (Mutex) $tmp0.invoke(p0);
        }
    }

    public final Object connectToPeer(Peer peer, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(peer, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00b4 A[Catch: all -> 0x0130, Exception -> 0x0138, TryCatch #0 {all -> 0x0130, blocks: (B:23:0x00ae, B:25:0x00b4, B:27:0x00d0, B:29:0x00dd, B:32:0x00f4, B:47:0x0139), top: B:65:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d0 A[Catch: all -> 0x0130, Exception -> 0x0138, TryCatch #0 {all -> 0x0130, blocks: (B:23:0x00ae, B:25:0x00b4, B:27:0x00d0, B:29:0x00dd, B:32:0x00f4, B:47:0x0139), top: B:65:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:38:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:39:0x011f  */
    /* JADX WARN: Code duplicated, block: B:42:0x012c A[PHI: r5
  0x012c: PHI (r5v13 com.saketh.lanchat.data.network.ConnectionManager) = (r5v21 com.saketh.lanchat.data.network.ConnectionManager), (r5v22 com.saketh.lanchat.data.network.ConnectionManager) binds: [B:41:0x012a, B:53:0x0189] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x017d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0131: MOVE (r16 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY] A[D('heartbeatJob' kotlinx.coroutines.Job)]), block:B:45:0x0131 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0134: MOVE (r5 I:??[OBJECT, ARRAY] A[D('this' com.saketh.lanchat.data.network.ConnectionManager)]) = (r8 I:??[OBJECT, ARRAY] A[D('conn' com.saketh.lanchat.data.network.ConnectionManager$PeerSocketConnection)]), block:B:45:0x0131 */
    public final Object listenToConnection(PeerSocketConnection peerSocketConnection, Continuation<? super Unit> continuation) throws Throwable {
        C06911 c06911;
        Job job;
        ConnectionManager connectionManager;
        PeerSocketConnection peerSocketConnection2;
        PeerSocketConnection peerSocketConnection3;
        Job job2;
        ConnectionManager connectionManager2;
        PeerSocketConnection peerSocketConnection4;
        Job jobLaunch$default;
        ConnectionManager connectionManager3;
        Exception e;
        String peerDeviceId;
        PeerSocketConnection peerSocketConnection5;
        String peerDeviceId2;
        PeerSocketConnection peerSocketConnection6;
        byte b;
        byte[] bArrDecrypt;
        NetworkPacket networkPacket;
        ConnectionManager connectionManager4;
        boolean zRemove;
        ConnectionManager connectionManager5;
        ConnectionManager connectionManager6;
        boolean zRemove2;
        if (continuation instanceof C06911) {
            c06911 = (C06911) continuation;
            if ((c06911.label & Integer.MIN_VALUE) != 0) {
                c06911.label -= Integer.MIN_VALUE;
            } else {
                c06911 = new C06911(continuation);
            }
        } else {
            c06911 = new C06911(continuation);
        }
        C06911 c06912 = c06911;
        Object obj = c06912.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c06912.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    peerSocketConnection4 = peerSocketConnection;
                    jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(this.scope, Dispatchers.getIO(), null, new ConnectionManager$listenToConnection$heartbeatJob$1(peerSocketConnection4, this, null), 2, null);
                    connectionManager3 = this;
                    while (peerSocketConnection4.isConnected()) {
                        try {
                            int frameLength = connectionManager3.readFrameLength(peerSocketConnection4.getDis());
                            b = peerSocketConnection4.getDis().readByte();
                            bArrDecrypt = new byte[frameLength];
                            peerSocketConnection4.getDis().readFully(bArrDecrypt);
                            if (b == 1) {
                                bArrDecrypt = connectionManager3.cryptoManager.decrypt(peerSocketConnection4.getPeerDeviceId(), bArrDecrypt);
                            }
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            networkPacket = NetworkPacket.INSTANCE.parse(new String(bArrDecrypt, UTF_8));
                            if (networkPacket == null) {
                                c06912.L$0 = connectionManager3;
                                c06912.L$1 = peerSocketConnection4;
                                c06912.L$2 = jobLaunch$default;
                                c06912.label = 1;
                                if (connectionManager3.handlePacket(peerSocketConnection4, networkPacket, c06912) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                            Log.w(TAG, "Connection closed with " + peerSocketConnection4.getPeerDeviceId() + ": " + e.getMessage());
                            Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                            peerSocketConnection4.close();
                            peerDeviceId = peerSocketConnection4.getPeerDeviceId();
                            c06912.L$0 = connectionManager3;
                            c06912.L$1 = peerSocketConnection4;
                            c06912.L$2 = null;
                            c06912.label = 3;
                            if (connectionManager3.failIncomingTransfersFromPeer(peerDeviceId, c06912) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            peerSocketConnection5 = peerSocketConnection4;
                            connectionManager6 = connectionManager3;
                            zRemove2 = connectionManager6.activeConnections.remove(peerSocketConnection5.getPeerDeviceId(), peerSocketConnection5);
                            connectionManager5 = connectionManager6;
                            if (zRemove2) {
                                connectionManager5.updateConnectionStates();
                            }
                        }
                        break;
                    }
                    Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                    peerSocketConnection4.close();
                    peerDeviceId2 = peerSocketConnection4.getPeerDeviceId();
                    c06912.L$0 = connectionManager3;
                    c06912.L$1 = peerSocketConnection4;
                    c06912.L$2 = null;
                    c06912.label = 2;
                    if (connectionManager3.failIncomingTransfersFromPeer(peerDeviceId2, c06912) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    peerSocketConnection6 = peerSocketConnection4;
                    connectionManager4 = connectionManager3;
                    zRemove = connectionManager4.activeConnections.remove(peerSocketConnection6.getPeerDeviceId(), peerSocketConnection6);
                    connectionManager5 = connectionManager4;
                    if (zRemove) {
                        connectionManager5.updateConnectionStates();
                    }
                    return Unit.INSTANCE;
                case 1:
                    job2 = (Job) c06912.L$2;
                    PeerSocketConnection peerSocketConnection7 = (PeerSocketConnection) c06912.L$1;
                    ConnectionManager connectionManager7 = (ConnectionManager) c06912.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        connectionManager3 = connectionManager7;
                        jobLaunch$default = job2;
                        peerSocketConnection4 = peerSocketConnection7;
                        while (peerSocketConnection4.isConnected()) {
                            int frameLength2 = connectionManager3.readFrameLength(peerSocketConnection4.getDis());
                            b = peerSocketConnection4.getDis().readByte();
                            bArrDecrypt = new byte[frameLength2];
                            peerSocketConnection4.getDis().readFully(bArrDecrypt);
                            if (b == 1) {
                                bArrDecrypt = connectionManager3.cryptoManager.decrypt(peerSocketConnection4.getPeerDeviceId(), bArrDecrypt);
                            }
                            Charset UTF_9 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_9, "UTF_8");
                            networkPacket = NetworkPacket.INSTANCE.parse(new String(bArrDecrypt, UTF_9));
                            if (networkPacket == null) {
                                c06912.L$0 = connectionManager3;
                                c06912.L$1 = peerSocketConnection4;
                                c06912.L$2 = jobLaunch$default;
                                c06912.label = 1;
                                if (connectionManager3.handlePacket(peerSocketConnection4, networkPacket, c06912) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            break;
                        }
                        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                        peerSocketConnection4.close();
                        peerDeviceId2 = peerSocketConnection4.getPeerDeviceId();
                        c06912.L$0 = connectionManager3;
                        c06912.L$1 = peerSocketConnection4;
                        c06912.L$2 = null;
                        c06912.label = 2;
                        if (connectionManager3.failIncomingTransfersFromPeer(peerDeviceId2, c06912) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        peerSocketConnection6 = peerSocketConnection4;
                        connectionManager4 = connectionManager3;
                        zRemove = connectionManager4.activeConnections.remove(peerSocketConnection6.getPeerDeviceId(), peerSocketConnection6);
                        connectionManager5 = connectionManager4;
                        if (zRemove) {
                            connectionManager5.updateConnectionStates();
                        }
                        return Unit.INSTANCE;
                    } catch (Exception e3) {
                        e = e3;
                        coroutine_suspended = coroutine_suspended;
                        connectionManager3 = connectionManager7;
                        jobLaunch$default = job2;
                        peerSocketConnection4 = peerSocketConnection7;
                        Log.w(TAG, "Connection closed with " + peerSocketConnection4.getPeerDeviceId() + ": " + e.getMessage());
                        Job.DefaultImpls.cancel$default(jobLaunch$default, (CancellationException) null, 1, (Object) null);
                        peerSocketConnection4.close();
                        peerDeviceId = peerSocketConnection4.getPeerDeviceId();
                        c06912.L$0 = connectionManager3;
                        c06912.L$1 = peerSocketConnection4;
                        c06912.L$2 = null;
                        c06912.label = 3;
                        if (connectionManager3.failIncomingTransfersFromPeer(peerDeviceId, c06912) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        peerSocketConnection5 = peerSocketConnection4;
                        connectionManager6 = connectionManager3;
                        zRemove2 = connectionManager6.activeConnections.remove(peerSocketConnection5.getPeerDeviceId(), peerSocketConnection5);
                        connectionManager5 = connectionManager6;
                        if (zRemove2) {
                            connectionManager5.updateConnectionStates();
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        peerSocketConnection3 = peerSocketConnection7;
                        connectionManager = connectionManager7;
                        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                        peerSocketConnection3.close();
                        String peerDeviceId3 = peerSocketConnection3.getPeerDeviceId();
                        c06912.L$0 = connectionManager;
                        c06912.L$1 = peerSocketConnection3;
                        c06912.L$2 = th;
                        c06912.label = 4;
                        if (connectionManager.failIncomingTransfersFromPeer(peerDeviceId3, c06912) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        connectionManager2 = connectionManager;
                        if (connectionManager2.activeConnections.remove(peerSocketConnection3.getPeerDeviceId(), peerSocketConnection3)) {
                            connectionManager2.updateConnectionStates();
                        }
                        throw th;
                    }
                case 2:
                    peerSocketConnection6 = (PeerSocketConnection) c06912.L$1;
                    ConnectionManager connectionManager8 = (ConnectionManager) c06912.L$0;
                    ResultKt.throwOnFailure(obj);
                    connectionManager4 = connectionManager8;
                    zRemove = connectionManager4.activeConnections.remove(peerSocketConnection6.getPeerDeviceId(), peerSocketConnection6);
                    connectionManager5 = connectionManager4;
                    if (zRemove) {
                        connectionManager5.updateConnectionStates();
                    }
                    return Unit.INSTANCE;
                case 3:
                    peerSocketConnection5 = (PeerSocketConnection) c06912.L$1;
                    ConnectionManager connectionManager9 = (ConnectionManager) c06912.L$0;
                    ResultKt.throwOnFailure(obj);
                    connectionManager6 = connectionManager9;
                    zRemove2 = connectionManager6.activeConnections.remove(peerSocketConnection5.getPeerDeviceId(), peerSocketConnection5);
                    connectionManager5 = connectionManager6;
                    if (zRemove2) {
                        connectionManager5.updateConnectionStates();
                    }
                    return Unit.INSTANCE;
                case 4:
                    th = (Throwable) c06912.L$2;
                    peerSocketConnection3 = (PeerSocketConnection) c06912.L$1;
                    ConnectionManager connectionManager10 = (ConnectionManager) c06912.L$0;
                    ResultKt.throwOnFailure(obj);
                    connectionManager2 = connectionManager10;
                    if (connectionManager2.activeConnections.remove(peerSocketConnection3.getPeerDeviceId(), peerSocketConnection3)) {
                        connectionManager2.updateConnectionStates();
                    }
                    throw th;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th2) {
            th = th2;
            connectionManager = coroutine_suspended;
            peerSocketConnection3 = peerSocketConnection2;
            job2 = job;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:26:0x00b8 A[Catch: Exception -> 0x00bc, TRY_LEAVE, TryCatch #0 {Exception -> 0x00bc, blocks: (B:24:0x00aa, B:26:0x00b8), top: B:37:0x00aa }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[LOOP:0: B:20:0x008f->B:41:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00f9 -> B:33:0x0102). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object failIncomingTransfersFromPeer(java.lang.String r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.saketh.lanchat.data.network.ConnectionManager.failIncomingTransfersFromPeer(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handlePacket(PeerSocketConnection connection, NetworkPacket packet, Continuation<? super Unit> continuation) throws IOException {
        boolean localMemberIncluded;
        boolean adminIsMember;
        String peerDeviceId = connection.getPeerDeviceId();
        if (packet instanceof NetworkPacket.ChatMessage) {
            Message message = new Message(((NetworkPacket.ChatMessage) packet).getMessageId(), peerDeviceId, peerDeviceId, false, ((NetworkPacket.ChatMessage) packet).getText(), ((NetworkPacket.ChatMessage) packet).getTimestamp(), MessageStatus.DELIVERED, MessageType.TEXT, null, false, false, 1792, null);
            Object objEmit = this._incomingMessages.emit(message, continuation);
            return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
        }
        if (packet instanceof NetworkPacket.MessageAck) {
            Object objEmit2 = this._messageAcks.emit(new Pair<>(((NetworkPacket.MessageAck) packet).getMessageId(), MessageStatus.DELIVERED), continuation);
            return objEmit2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit2 : Unit.INSTANCE;
        }
        if (packet instanceof NetworkPacket.DeleteMessage) {
            if (Intrinsics.areEqual(((NetworkPacket.DeleteMessage) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objSend = this.incomingMessageDeletionEvents.send(TuplesKt.to(peerDeviceId, packet), continuation);
                return objSend == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
            }
        } else if (packet instanceof NetworkPacket.MessageDeleteAck) {
            if (Intrinsics.areEqual(((NetworkPacket.MessageDeleteAck) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objSend2 = this.messageDeletionAckEvents.send(TuplesKt.to(peerDeviceId, packet), continuation);
                return objSend2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend2 : Unit.INSTANCE;
            }
        } else if (packet instanceof NetworkPacket.VoiceCallSignal) {
            if (Intrinsics.areEqual(((NetworkPacket.VoiceCallSignal) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objSend3 = this.voiceCallSignalEvents.send(TuplesKt.to(peerDeviceId, packet), continuation);
                return objSend3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSend3 : Unit.INSTANCE;
            }
        } else if (packet instanceof NetworkPacket.VoiceAudioFrame) {
            if (Intrinsics.areEqual(((NetworkPacket.VoiceAudioFrame) packet).getSenderDeviceId(), peerDeviceId)) {
                this.voiceAudioFrameEvents.mo8061trySendJP2dKIU(TuplesKt.to(peerDeviceId, packet));
            }
        } else if (packet instanceof NetworkPacket.ContactRequest) {
            if (Intrinsics.areEqual(((NetworkPacket.ContactRequest) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objEmit3 = this._incomingContactRequests.emit(TuplesKt.to(peerDeviceId, packet), continuation);
                return objEmit3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit3 : Unit.INSTANCE;
            }
            Boxing.boxInt(Log.w(TAG, "Ignoring contact request with a mismatched sender identity"));
        } else if (packet instanceof NetworkPacket.ContactDecision) {
            if (Intrinsics.areEqual(((NetworkPacket.ContactDecision) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objEmit4 = this._contactDecisions.emit(TuplesKt.to(peerDeviceId, packet), continuation);
                return objEmit4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit4 : Unit.INSTANCE;
            }
        } else if (packet instanceof NetworkPacket.FileOffer) {
            if (Intrinsics.areEqual(((NetworkPacket.FileOffer) packet).getSenderDeviceId(), peerDeviceId)) {
                long fileSize = ((NetworkPacket.FileOffer) packet).getFileSize();
                if (0 <= fileSize && fileSize < 2147483649L) {
                    FileTransfer transfer = new FileTransfer(((NetworkPacket.FileOffer) packet).getTransferId(), peerDeviceId, ((NetworkPacket.FileOffer) packet).getFileName(), ((NetworkPacket.FileOffer) packet).getFileSize(), ((NetworkPacket.FileOffer) packet).getMimeType(), ((NetworkPacket.FileOffer) packet).getSha256(), null, false, 0L, FileTransferStatus.OFFERED, null, 1088, null);
                    this.incomingFileTransfers.put(transfer.getTransferId(), transfer);
                    Object objEmit5 = this._incomingFileOffers.emit(transfer, continuation);
                    return objEmit5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit5 : Unit.INSTANCE;
                }
            }
            if (Intrinsics.areEqual(((NetworkPacket.FileOffer) packet).getSenderDeviceId(), peerDeviceId)) {
                Object objSendPacket = sendPacket(peerDeviceId, new NetworkPacket.FileResponse(((NetworkPacket.FileOffer) packet).getTransferId(), peerDeviceId, false), continuation);
                return objSendPacket == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendPacket : Unit.INSTANCE;
            }
            Boxing.boxInt(Log.w(TAG, "Ignoring file offer with a mismatched sender identity"));
        } else {
            if (packet instanceof NetworkPacket.FileResponse) {
                FileTransferStatus status = ((NetworkPacket.FileResponse) packet).getAccepted() ? FileTransferStatus.ACCEPTED : FileTransferStatus.REJECTED;
                Object objEmit6 = this._fileTransferUpdates.emit(new FileTransfer(((NetworkPacket.FileResponse) packet).getTransferId(), peerDeviceId, "", 0L, "", "", null, true, 0L, status, null, 1344, null), continuation);
                return objEmit6 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit6 : Unit.INSTANCE;
            }
            if (packet instanceof NetworkPacket.FileChunk) {
                Object objHandleIncomingFileChunk = handleIncomingFileChunk(peerDeviceId, (NetworkPacket.FileChunk) packet, continuation);
                return objHandleIncomingFileChunk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleIncomingFileChunk : Unit.INSTANCE;
            }
            if (packet instanceof NetworkPacket.FileComplete) {
                Object objHandleIncomingFileComplete = handleIncomingFileComplete(peerDeviceId, (NetworkPacket.FileComplete) packet, continuation);
                return objHandleIncomingFileComplete == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objHandleIncomingFileComplete : Unit.INSTANCE;
            }
            if (packet instanceof NetworkPacket.Ping) {
                Object objSendPacket2 = sendPacket(peerDeviceId, NetworkPacket.Pong.INSTANCE, continuation);
                return objSendPacket2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendPacket2 : Unit.INSTANCE;
            }
            if (packet instanceof NetworkPacket.Pong) {
                connection.setLastPongAt(System.currentTimeMillis());
            } else if (packet instanceof NetworkPacket.GroupInvite) {
                Iterable $this$any$iv = ((NetworkPacket.GroupInvite) packet).getMembers();
                if (!($this$any$iv instanceof Collection) || !((Collection) $this$any$iv).isEmpty()) {
                    Iterator it = $this$any$iv.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            localMemberIncluded = false;
                            break;
                        }
                        Object element$iv = it.next();
                        if (Intrinsics.areEqual(((NetworkPacket.GroupMemberPayload) element$iv).getDeviceId(), this.myDeviceId)) {
                            localMemberIncluded = true;
                            break;
                        }
                    }
                } else {
                    localMemberIncluded = false;
                }
                Iterable $this$any$iv2 = ((NetworkPacket.GroupInvite) packet).getMembers();
                if (!($this$any$iv2 instanceof Collection) || !((Collection) $this$any$iv2).isEmpty()) {
                    Iterator it2 = $this$any$iv2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            adminIsMember = false;
                            break;
                        }
                        Object element$iv2 = it2.next();
                        NetworkPacket.GroupMemberPayload it3 = (NetworkPacket.GroupMemberPayload) element$iv2;
                        if (Intrinsics.areEqual(it3.getDeviceId(), peerDeviceId) && Intrinsics.areEqual(it3.getRole(), "ADMIN")) {
                            adminIsMember = true;
                            break;
                        }
                    }
                } else {
                    adminIsMember = false;
                }
                if (Intrinsics.areEqual(((NetworkPacket.GroupInvite) packet).getAdminDeviceId(), peerDeviceId) && localMemberIncluded && adminIsMember) {
                    Object objEmit7 = this._incomingGroupInvites.emit(packet, continuation);
                    return objEmit7 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit7 : Unit.INSTANCE;
                }
                Boxing.boxInt(Log.w(TAG, "Ignoring invalid group invite from " + peerDeviceId));
            } else {
                boolean localMemberIncluded2 = packet instanceof NetworkPacket.GroupMessage;
                if (localMemberIncluded2) {
                    if (Intrinsics.areEqual(((NetworkPacket.GroupMessage) packet).getSenderDeviceId(), peerDeviceId)) {
                        Object objEmit8 = this._incomingGroupMessages.emit(TuplesKt.to(peerDeviceId, packet), continuation);
                        return objEmit8 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit8 : Unit.INSTANCE;
                    }
                } else if (packet instanceof NetworkPacket.GroupAck) {
                    if (Intrinsics.areEqual(((NetworkPacket.GroupAck) packet).getSenderDeviceId(), peerDeviceId)) {
                        Object objEmit9 = this._groupMessageAcks.emit(TuplesKt.to(peerDeviceId, packet), continuation);
                        return objEmit9 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit9 : Unit.INSTANCE;
                    }
                } else if (packet instanceof NetworkPacket.Disconnect) {
                    connection.close();
                    if (this.activeConnections.remove(peerDeviceId, connection)) {
                        updateConnectionStates();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleIncomingFileChunk(String peerDeviceId, NetworkPacket.FileChunk chunk, Continuation<? super Unit> continuation) throws IOException {
        OutputStream outputStreamPutIfAbsent;
        FileTransfer transfer = this.incomingFileTransfers.get(chunk.getTransferId());
        if (transfer != null && Intrinsics.areEqual(transfer.getConversationId(), peerDeviceId)) {
            byte[] chunkBytes = Base64.decode(chunk.getChunkBase64(), 2);
            Long l = this.incomingChunkIndices.get(chunk.getTransferId());
            long expectedIndex = l != null ? l.longValue() : 0L;
            if (chunk.getChunkIndex() == expectedIndex) {
                Intrinsics.checkNotNull(chunkBytes);
                if (!(chunkBytes.length == 0) && chunkBytes.length <= 262144 && transfer.getBytesTransferred() + ((long) chunkBytes.length) <= transfer.getFileSize()) {
                    ConcurrentMap $this$getOrPut$iv = this.activeIncomingFiles;
                    String transferId = chunk.getTransferId();
                    OutputStream outputStreamOpenIncomingDestination = $this$getOrPut$iv.get(transferId);
                    if (outputStreamOpenIncomingDestination == null && (outputStreamPutIfAbsent = $this$getOrPut$iv.putIfAbsent(transferId, (outputStreamOpenIncomingDestination = openIncomingDestination(transfer)))) != null) {
                        outputStreamOpenIncomingDestination = outputStreamPutIfAbsent;
                    }
                    OutputStream outputStream = outputStreamOpenIncomingDestination;
                    outputStream.write(chunkBytes);
                    long updatedBytes = transfer.getBytesTransferred() + ((long) chunkBytes.length);
                    FileTransfer updatedTransfer = transfer.copy((FrameMetricsAggregator.EVERY_DURATION & 1) != 0 ? transfer.transferId : null, (FrameMetricsAggregator.EVERY_DURATION & 2) != 0 ? transfer.conversationId : null, (FrameMetricsAggregator.EVERY_DURATION & 4) != 0 ? transfer.fileName : null, (FrameMetricsAggregator.EVERY_DURATION & 8) != 0 ? transfer.fileSize : 0L, (FrameMetricsAggregator.EVERY_DURATION & 16) != 0 ? transfer.mimeType : null, (FrameMetricsAggregator.EVERY_DURATION & 32) != 0 ? transfer.sha256 : null, (FrameMetricsAggregator.EVERY_DURATION & 64) != 0 ? transfer.localUri : null, (FrameMetricsAggregator.EVERY_DURATION & 128) != 0 ? transfer.isOutgoing : false, (FrameMetricsAggregator.EVERY_DURATION & 256) != 0 ? transfer.bytesTransferred : updatedBytes, (FrameMetricsAggregator.EVERY_DURATION & 512) != 0 ? transfer.status : FileTransferStatus.TRANSFERRING, (FrameMetricsAggregator.EVERY_DURATION & 1024) != 0 ? transfer.errorMessage : null);
                    this.incomingFileTransfers.put(chunk.getTransferId(), updatedTransfer);
                    this.incomingChunkIndices.put(chunk.getTransferId(), Boxing.boxLong(expectedIndex + 1));
                    if (updatedBytes != transfer.getFileSize() && updatedBytes % FILE_PROGRESS_PUBLISH_BYTES >= chunkBytes.length) {
                        return Unit.INSTANCE;
                    }
                    Object objEmit = this._fileTransferUpdates.emit(updatedTransfer, continuation);
                    return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                }
            }
            throw new IllegalArgumentException("Invalid file chunk sequence or size");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object handleIncomingFileComplete(String peerDeviceId, NetworkPacket.FileComplete complete, Continuation<? super Unit> continuation) {
        C06891 c06891;
        FileTransfer transfer;
        if (continuation instanceof C06891) {
            c06891 = (C06891) continuation;
            if ((c06891.label & Integer.MIN_VALUE) != 0) {
                c06891.label -= Integer.MIN_VALUE;
            } else {
                c06891 = new C06891(continuation);
            }
        } else {
            c06891 = new C06891(continuation);
        }
        C06891 c06892 = c06891;
        Object $result = c06892.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c06892.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    transfer = this.incomingFileTransfers.get(complete.getTransferId());
                    if (transfer != null && Intrinsics.areEqual(transfer.getConversationId(), peerDeviceId)) {
                        OutputStream outputStream = this.activeIncomingFiles.get(complete.getTransferId());
                        if (outputStream != null) {
                            outputStream.flush();
                        }
                        OutputStream outputStream2 = this.activeIncomingFiles.get(complete.getTransferId());
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                        this.activeIncomingFiles.remove(complete.getTransferId());
                        Uri destinationUri = this.incomingFileUris.get(complete.getTransferId());
                        if (destinationUri == null) {
                            ConnectionManager $this$handleIncomingFileComplete_u24lambda_u246 = this;
                            $this$handleIncomingFileComplete_u24lambda_u246.openIncomingDestination(transfer).close();
                            Uri uri = $this$handleIncomingFileComplete_u24lambda_u246.incomingFileUris.get(complete.getTransferId());
                            if (uri == null) {
                                throw new IllegalStateException("The Downloads file could not be created");
                            }
                            destinationUri = uri;
                        }
                        InputStream inputStreamOpenInputStream = this.context.getContentResolver().openInputStream(destinationUri);
                        if (inputStreamOpenInputStream != null) {
                            InputStream inputStream = inputStreamOpenInputStream;
                            try {
                                InputStream it = inputStream;
                                String calculatedSha = this.cryptoManager.calculateSha256(it);
                                CloseableKt.closeFinally(inputStream, null);
                                if (calculatedSha != null) {
                                    boolean isValid = complete.getSuccess() && StringsKt.equals(complete.getSha256(), transfer.getSha256(), true) && StringsKt.equals(calculatedSha, transfer.getSha256(), true);
                                    FileTransferStatus fileTransferStatus = isValid ? FileTransferStatus.COMPLETED : FileTransferStatus.FAILED;
                                    if (isValid) {
                                        publishIncomingDestination(destinationUri);
                                    } else {
                                        discardIncomingDestination(complete.getTransferId());
                                    }
                                    FileTransfer finalTransfer = transfer.copy((FrameMetricsAggregator.EVERY_DURATION & 1) != 0 ? transfer.transferId : null, (FrameMetricsAggregator.EVERY_DURATION & 2) != 0 ? transfer.conversationId : null, (FrameMetricsAggregator.EVERY_DURATION & 4) != 0 ? transfer.fileName : null, (FrameMetricsAggregator.EVERY_DURATION & 8) != 0 ? transfer.fileSize : 0L, (FrameMetricsAggregator.EVERY_DURATION & 16) != 0 ? transfer.mimeType : null, (FrameMetricsAggregator.EVERY_DURATION & 32) != 0 ? transfer.sha256 : null, (FrameMetricsAggregator.EVERY_DURATION & 64) != 0 ? transfer.localUri : isValid ? destinationUri.toString() : null, (FrameMetricsAggregator.EVERY_DURATION & 128) != 0 ? transfer.isOutgoing : false, (FrameMetricsAggregator.EVERY_DURATION & 256) != 0 ? transfer.bytesTransferred : 0L, (FrameMetricsAggregator.EVERY_DURATION & 512) != 0 ? transfer.status : fileTransferStatus, (FrameMetricsAggregator.EVERY_DURATION & 1024) != 0 ? transfer.errorMessage : !isValid ? "Integrity check failed: checksum mismatch" : null);
                                    this.incomingFileUris.remove(complete.getTransferId());
                                    this.legacyIncomingFiles.remove(complete.getTransferId());
                                    this.incomingFileTransfers.remove(complete.getTransferId());
                                    this.incomingChunkIndices.remove(complete.getTransferId());
                                    MutableSharedFlow<FileTransfer> mutableSharedFlow = this._fileTransferUpdates;
                                    c06892.L$0 = this;
                                    c06892.L$1 = complete;
                                    c06892.L$2 = transfer;
                                    c06892.label = 1;
                                    if (mutableSharedFlow.emit(finalTransfer, c06892) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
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
                        throw new IllegalStateException("The saved file could not be read");
                    }
                    return Unit.INSTANCE;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                case 2:
                    ResultKt.throwOnFailure($result);
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            try {
                OutputStream outputStreamRemove = this.activeIncomingFiles.remove(complete.getTransferId());
                if (outputStreamRemove != null) {
                    outputStreamRemove.close();
                }
            } catch (Exception e2) {
            }
            discardIncomingDestination(complete.getTransferId());
            this.incomingFileTransfers.remove(complete.getTransferId());
            this.incomingChunkIndices.remove(complete.getTransferId());
            FileTransfer failedTransfer = transfer.copy((FrameMetricsAggregator.EVERY_DURATION & 1) != 0 ? transfer.transferId : null, (FrameMetricsAggregator.EVERY_DURATION & 2) != 0 ? transfer.conversationId : null, (FrameMetricsAggregator.EVERY_DURATION & 4) != 0 ? transfer.fileName : null, (FrameMetricsAggregator.EVERY_DURATION & 8) != 0 ? transfer.fileSize : 0L, (FrameMetricsAggregator.EVERY_DURATION & 16) != 0 ? transfer.mimeType : null, (FrameMetricsAggregator.EVERY_DURATION & 32) != 0 ? transfer.sha256 : null, (FrameMetricsAggregator.EVERY_DURATION & 64) != 0 ? transfer.localUri : null, (FrameMetricsAggregator.EVERY_DURATION & 128) != 0 ? transfer.isOutgoing : false, (FrameMetricsAggregator.EVERY_DURATION & 256) != 0 ? transfer.bytesTransferred : 0L, (FrameMetricsAggregator.EVERY_DURATION & 512) != 0 ? transfer.status : FileTransferStatus.FAILED, (FrameMetricsAggregator.EVERY_DURATION & 1024) != 0 ? transfer.errorMessage : e.getMessage());
            MutableSharedFlow<FileTransfer> mutableSharedFlow2 = this._fileTransferUpdates;
            c06892.L$0 = null;
            c06892.L$1 = null;
            c06892.L$2 = null;
            c06892.label = 2;
            if (mutableSharedFlow2.emit(failedTransfer, c06892) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    private final OutputStream openIncomingDestination(FileTransfer transfer) throws FileNotFoundException {
        String strReplace = new Regex("[\\\\/:*?\"<>|]").replace(StringsKt.substringAfterLast$default(StringsKt.substringAfterLast$default(transfer.getFileName(), '/', (String) null, 2, (Object) null), '\\', (String) null, 2, (Object) null), "_");
        if (StringsKt.isBlank(strReplace)) {
            strReplace = "received_file_" + StringsKt.take(transfer.getTransferId(), 8);
        }
        String safeName = strReplace;
        if (Build.VERSION.SDK_INT >= 29) {
            String relativePath = Environment.DIRECTORY_DOWNLOADS + "/LANCHAT";
            String displayName = uniqueDownloadName(safeName, relativePath);
            ContentValues values = new ContentValues();
            values.put("_display_name", displayName);
            String mimeType = transfer.getMimeType();
            if (StringsKt.isBlank(mimeType)) {
                mimeType = "application/octet-stream";
            }
            values.put("mime_type", mimeType);
            values.put("relative_path", relativePath);
            values.put("is_pending", (Integer) 1);
            Uri uri = this.context.getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values);
            if (uri == null) {
                throw new IllegalStateException("Could not create a file in Downloads/LANCHAT");
            }
            this.incomingFileUris.put(transfer.getTransferId(), uri);
            OutputStream outputStreamOpenOutputStream = this.context.getContentResolver().openOutputStream(uri, "w");
            if (outputStreamOpenOutputStream != null) {
                return outputStreamOpenOutputStream;
            }
            throw new IllegalStateException("Could not write the file in Downloads/LANCHAT");
        }
        if (this.context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            throw new SecurityException("Storage permission is required to save this file in Downloads");
        }
        File directory = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), "LANCHAT");
        if (!directory.exists() && !directory.mkdirs()) {
            throw new IllegalStateException("Could not create the LANCHAT folder in Downloads");
        }
        File file = uniqueLegacyDownload(directory, safeName);
        this.legacyIncomingFiles.put(transfer.getTransferId(), file);
        this.incomingFileUris.put(transfer.getTransferId(), FileProvider.getUriForFile(this.context, this.context.getPackageName() + ".provider", file));
        return new FileOutputStream(file, false);
    }

    private final String uniqueDownloadName(String name, String relativePath) {
        String base = StringsKt.substringBeforeLast(name, '.', name);
        String it = StringsKt.substringAfterLast(name, '.', "");
        if (!(!StringsKt.isBlank(it))) {
            it = null;
        }
        String it2 = it != null ? "." + it : null;
        String extension = it2 != null ? it2 : "";
        int suffix = 1;
        String candidate = name;
        while (true) {
            boolean z = false;
            Cursor cursorQuery = this.context.getContentResolver().query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, new String[]{"_display_name"}, "_display_name=? AND relative_path=?", new String[]{candidate, relativePath}, null);
            if (cursorQuery != null) {
                Cursor it3 = cursorQuery;
                try {
                    boolean zMoveToFirst = it3.moveToFirst();
                    CloseableKt.closeFinally(it3, null);
                    if (zMoveToFirst) {
                        z = true;
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(it3, th);
                        throw th2;
                    }
                }
            }
            if (!z) {
                return candidate;
            }
            candidate = base + " (" + suffix + ")" + extension;
            suffix++;
        }
    }

    private final File uniqueLegacyDownload(File directory, String name) {
        String base = StringsKt.substringBeforeLast(name, '.', name);
        String it = StringsKt.substringAfterLast(name, '.', "");
        if (!(!StringsKt.isBlank(it))) {
            it = null;
        }
        String it2 = it != null ? "." + it : null;
        String extension = it2 != null ? it2 : "";
        File candidate = new File(directory, name);
        int suffix = 1;
        while (candidate.exists()) {
            candidate = new File(directory, base + " (" + suffix + ")" + extension);
            suffix++;
        }
        return candidate;
    }

    private final void publishIncomingDestination(Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentResolver contentResolver = this.context.getContentResolver();
            ContentValues $this$publishIncomingDestination_u24lambda_u2416 = new ContentValues();
            $this$publishIncomingDestination_u24lambda_u2416.put("is_pending", (Integer) 0);
            Unit unit = Unit.INSTANCE;
            contentResolver.update(uri, $this$publishIncomingDestination_u24lambda_u2416, null, null);
        }
    }

    private final void discardIncomingDestination(String transferId) {
        Uri uri = this.incomingFileUris.remove(transferId);
        if (Build.VERSION.SDK_INT >= 29 && uri != null) {
            try {
                this.context.getContentResolver().delete(uri, null, null);
            } catch (Exception e) {
            }
        }
        File file = this.legacyIncomingFiles.remove(transferId);
        if (file != null) {
            try {
                if (file.exists()) {
                    file.delete();
                }
            } catch (Exception e2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.saketh.lanchat.data.network.ConnectionManager$sendPacket$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.saketh.lanchat.data.network.ConnectionManager$sendPacket$2", f = "ConnectionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C06922 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ NetworkPacket $packet;
        final /* synthetic */ String $peerDeviceId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C06922(String str, NetworkPacket networkPacket, Continuation<? super C06922> continuation) {
            super(2, continuation);
            this.$peerDeviceId = str;
            this.$packet = networkPacket;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConnectionManager.this.new C06922(this.$peerDeviceId, this.$packet, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((C06922) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    PeerSocketConnection conn = (PeerSocketConnection) ConnectionManager.this.activeConnections.get(this.$peerDeviceId);
                    if (conn != null && ConnectionManager.this.activeConnections.get(this.$peerDeviceId) == conn) {
                        try {
                            String string = this.$packet.toJson().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            Charset UTF_8 = StandardCharsets.UTF_8;
                            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                            byte[] plainBytes = string.getBytes(UTF_8);
                            Intrinsics.checkNotNullExpressionValue(plainBytes, "getBytes(...)");
                            byte[] cipherBytes = ConnectionManager.this.cryptoManager.encrypt(this.$peerDeviceId, plainBytes);
                            if (cipherBytes.length > 1048576) {
                                throw new IllegalArgumentException("Packet exceeds the safe frame limit");
                            }
                            synchronized (conn) {
                                conn.getDos().writeInt(cipherBytes.length);
                                conn.getDos().writeByte(1);
                                conn.getDos().write(cipherBytes);
                                conn.getDos().flush();
                                Unit unit = Unit.INSTANCE;
                            }
                            return Boxing.boxBoolean(true);
                        } catch (Exception e) {
                            Log.e(ConnectionManager.TAG, "Error sending packet to " + this.$peerDeviceId + ": " + e.getMessage());
                            conn.close();
                            if (ConnectionManager.this.activeConnections.remove(this.$peerDeviceId, conn)) {
                                ConnectionManager.this.updateConnectionStates();
                            }
                            return Boxing.boxBoolean(false);
                        }
                    }
                    return Boxing.boxBoolean(false);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    public final Object sendPacket(String peerDeviceId, NetworkPacket packet, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C06922(peerDeviceId, packet, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readFrameLength(DataInputStream input) throws IOException {
        int length = input.readInt();
        boolean z = false;
        if (1 <= length && length < 1048577) {
            z = true;
        }
        if (!z) {
            throw new IllegalArgumentException(("Invalid packet frame length: " + length).toString());
        }
        return length;
    }

    public final Object acknowledgeMessage(String peerDeviceId, String messageId, Continuation<? super Unit> continuation) {
        Object objSendPacket = sendPacket(peerDeviceId, new NetworkPacket.MessageAck(messageId, peerDeviceId, "DELIVERED"), continuation);
        return objSendPacket == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendPacket : Unit.INSTANCE;
    }

    public static /* synthetic */ Object acknowledgeGroupMessage$default(ConnectionManager connectionManager, String str, String str2, String str3, boolean z, Continuation continuation, int i, Object obj) {
        boolean z2;
        if ((i & 8) == 0) {
            z2 = z;
        } else {
            z2 = true;
        }
        return connectionManager.acknowledgeGroupMessage(str, str2, str3, z2, continuation);
    }

    public final Object acknowledgeGroupMessage(String peerDeviceId, String groupId, String messageId, boolean accepted, Continuation<? super Unit> continuation) {
        Object objSendPacket = sendPacket(peerDeviceId, new NetworkPacket.GroupAck(groupId, messageId, this.myDeviceId, accepted), continuation);
        return objSendPacket == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objSendPacket : Unit.INSTANCE;
    }

    public final String getPeerDisplayName(String peerDeviceId) {
        String it;
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        PeerSocketConnection peerSocketConnection = this.activeConnections.get(peerDeviceId);
        if (peerSocketConnection == null || (it = peerSocketConnection.getPeerDisplayName()) == null || !(!StringsKt.isBlank(it))) {
            return null;
        }
        return it;
    }

    public final Peer getConnectedPeer(String peerDeviceId) {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        PeerSocketConnection connection = this.activeConnections.get(peerDeviceId);
        if (connection != null) {
            return new Peer(connection.getPeerDeviceId(), connection.getPeerDisplayName(), connection.getPeerIp(), connection.getPeerPort(), connection.getPeerPublicKey(), connection.isConnected(), false, 0L, 192, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void replaceConnection(PeerSocketConnection connection) {
        String peerId = connection.getPeerDeviceId();
        PeerSocketConnection current = this.activeConnections.get(peerId);
        boolean currentIsPreferred = true;
        boolean preferOutgoing = this.myDeviceId.compareTo(peerId) > 0;
        boolean candidateIsPreferred = connection.getIsOutgoing() == preferOutgoing;
        if (current == null || current.getIsOutgoing() != preferOutgoing) {
            currentIsPreferred = false;
        }
        if (current == null || (candidateIsPreferred && !currentIsPreferred)) {
            this.activeConnections.put(peerId, connection);
            updateConnectionStates();
            if (current != connection && current != null) {
                current.close();
            }
        } else {
            connection.close();
        }
    }

    public final boolean isPeerConnected(String peerDeviceId) {
        Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
        PeerSocketConnection peerSocketConnection = this.activeConnections.get(peerDeviceId);
        return peerSocketConnection != null && peerSocketConnection.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateConnectionStates() {
        MutableStateFlow<Map<String, Boolean>> mutableStateFlow = this._peerConnectionStates;
        ConcurrentHashMap<String, PeerSocketConnection> concurrentHashMap = this.activeConnections;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(concurrentHashMap.size()));
        for (Object obj : concurrentHashMap.entrySet()) {
            linkedHashMap.put(((Map.Entry) obj).getKey(), Boolean.valueOf(((PeerSocketConnection) ((Map.Entry) obj).getValue()).isConnected()));
        }
        mutableStateFlow.setValue(linkedHashMap);
    }

    /* JADX INFO: compiled from: ConnectionManager.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010(\u001a\u00020)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u001a\u0010!\u001a\u00020\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010'\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b'\u0010\u001a¨\u0006*"}, d2 = {"Lcom/saketh/lanchat/data/network/ConnectionManager$PeerSocketConnection;", "", "peerDeviceId", "", "peerDisplayName", "peerIp", "peerPort", "", "peerPublicKey", "isOutgoing", "", "socket", "Ljava/net/Socket;", "dis", "Ljava/io/DataInputStream;", "dos", "Ljava/io/DataOutputStream;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/net/Socket;Ljava/io/DataInputStream;Ljava/io/DataOutputStream;)V", "getPeerDeviceId", "()Ljava/lang/String;", "getPeerDisplayName", "getPeerIp", "getPeerPort", "()I", "getPeerPublicKey", "()Z", "getSocket", "()Ljava/net/Socket;", "getDis", "()Ljava/io/DataInputStream;", "getDos", "()Ljava/io/DataOutputStream;", "lastPongAt", "", "getLastPongAt", "()J", "setLastPongAt", "(J)V", "isConnected", "close", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PeerSocketConnection {
        public static final int $stable = 8;
        private final DataInputStream dis;
        private final DataOutputStream dos;
        private final boolean isOutgoing;
        private volatile long lastPongAt;
        private final String peerDeviceId;
        private final String peerDisplayName;
        private final String peerIp;
        private final int peerPort;
        private final String peerPublicKey;
        private final Socket socket;

        public PeerSocketConnection(String peerDeviceId, String peerDisplayName, String peerIp, int peerPort, String peerPublicKey, boolean isOutgoing, Socket socket, DataInputStream dis, DataOutputStream dos) {
            Intrinsics.checkNotNullParameter(peerDeviceId, "peerDeviceId");
            Intrinsics.checkNotNullParameter(peerDisplayName, "peerDisplayName");
            Intrinsics.checkNotNullParameter(peerIp, "peerIp");
            Intrinsics.checkNotNullParameter(peerPublicKey, "peerPublicKey");
            Intrinsics.checkNotNullParameter(socket, "socket");
            Intrinsics.checkNotNullParameter(dis, "dis");
            Intrinsics.checkNotNullParameter(dos, "dos");
            this.peerDeviceId = peerDeviceId;
            this.peerDisplayName = peerDisplayName;
            this.peerIp = peerIp;
            this.peerPort = peerPort;
            this.peerPublicKey = peerPublicKey;
            this.isOutgoing = isOutgoing;
            this.socket = socket;
            this.dis = dis;
            this.dos = dos;
            this.lastPongAt = System.currentTimeMillis();
        }

        public final String getPeerDeviceId() {
            return this.peerDeviceId;
        }

        public final String getPeerDisplayName() {
            return this.peerDisplayName;
        }

        public final String getPeerIp() {
            return this.peerIp;
        }

        public final int getPeerPort() {
            return this.peerPort;
        }

        public final String getPeerPublicKey() {
            return this.peerPublicKey;
        }

        /* JADX INFO: renamed from: isOutgoing, reason: from getter */
        public final boolean getIsOutgoing() {
            return this.isOutgoing;
        }

        public final Socket getSocket() {
            return this.socket;
        }

        public final DataInputStream getDis() {
            return this.dis;
        }

        public final DataOutputStream getDos() {
            return this.dos;
        }

        public final long getLastPongAt() {
            return this.lastPongAt;
        }

        public final void setLastPongAt(long j) {
            this.lastPongAt = j;
        }

        public final boolean isConnected() {
            return !this.socket.isClosed() && this.socket.isConnected();
        }

        public final void close() {
            try {
                this.socket.close();
            } catch (Exception e) {
            }
        }
    }
}
