package com.saketh.lanchat;

import android.app.Application;
import com.saketh.lanchat.data.local.LanChatDatabase;
import com.saketh.lanchat.data.network.ConnectionManager;
import com.saketh.lanchat.data.network.NsdDiscoveryManager;
import com.saketh.lanchat.data.repository.LanChatRepository;
import com.saketh.lanchat.filetransfer.FileTransferManager;
import com.saketh.lanchat.security.CryptoManager;
import com.saketh.lanchat.settings.UserPreferencesRepository;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: LanChatApp.kt */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010,\u001a\u00020-H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\u001f\u0010 R\u001b\u0010\"\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b+\u0010\r\u001a\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/saketh/lanchat/LanChatApp;", "Landroid/app/Application;", "<init>", "()V", "appScope", "Lkotlinx/coroutines/CoroutineScope;", "getAppScope", "()Lkotlinx/coroutines/CoroutineScope;", "database", "Lcom/saketh/lanchat/data/local/LanChatDatabase;", "getDatabase", "()Lcom/saketh/lanchat/data/local/LanChatDatabase;", "database$delegate", "Lkotlin/Lazy;", "cryptoManager", "Lcom/saketh/lanchat/security/CryptoManager;", "getCryptoManager", "()Lcom/saketh/lanchat/security/CryptoManager;", "cryptoManager$delegate", "userPreferences", "Lcom/saketh/lanchat/settings/UserPreferencesRepository;", "getUserPreferences", "()Lcom/saketh/lanchat/settings/UserPreferencesRepository;", "userPreferences$delegate", "connectionManager", "Lcom/saketh/lanchat/data/network/ConnectionManager;", "getConnectionManager", "()Lcom/saketh/lanchat/data/network/ConnectionManager;", "connectionManager$delegate", "discoveryManager", "Lcom/saketh/lanchat/data/network/NsdDiscoveryManager;", "getDiscoveryManager", "()Lcom/saketh/lanchat/data/network/NsdDiscoveryManager;", "discoveryManager$delegate", "fileTransferManager", "Lcom/saketh/lanchat/filetransfer/FileTransferManager;", "getFileTransferManager", "()Lcom/saketh/lanchat/filetransfer/FileTransferManager;", "fileTransferManager$delegate", "repository", "Lcom/saketh/lanchat/data/repository/LanChatRepository;", "getRepository", "()Lcom/saketh/lanchat/data/repository/LanChatRepository;", "repository$delegate", "onCreate", "", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LanChatApp extends Application {
    public static final int $stable = 8;
    private final CoroutineScope appScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));

    /* JADX INFO: renamed from: database$delegate, reason: from kotlin metadata */
    private final Lazy database = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.database_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: cryptoManager$delegate, reason: from kotlin metadata */
    private final Lazy cryptoManager = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.cryptoManager_delegate$lambda$1(this.f$0);
        }
    });

    /* JADX INFO: renamed from: userPreferences$delegate, reason: from kotlin metadata */
    private final Lazy userPreferences = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.userPreferences_delegate$lambda$2(this.f$0);
        }
    });

    /* JADX INFO: renamed from: connectionManager$delegate, reason: from kotlin metadata */
    private final Lazy connectionManager = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.connectionManager_delegate$lambda$3(this.f$0);
        }
    });

    /* JADX INFO: renamed from: discoveryManager$delegate, reason: from kotlin metadata */
    private final Lazy discoveryManager = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.discoveryManager_delegate$lambda$4(this.f$0);
        }
    });

    /* JADX INFO: renamed from: fileTransferManager$delegate, reason: from kotlin metadata */
    private final Lazy fileTransferManager = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.fileTransferManager_delegate$lambda$5(this.f$0);
        }
    });

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    private final Lazy repository = LazyKt.lazy(new Function0() { // from class: com.saketh.lanchat.LanChatApp$$ExternalSyntheticLambda6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return LanChatApp.repository_delegate$lambda$6(this.f$0);
        }
    });

    public final CoroutineScope getAppScope() {
        return this.appScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LanChatDatabase database_delegate$lambda$0(LanChatApp this$0) {
        return LanChatDatabase.INSTANCE.getInstance(this$0);
    }

    public final LanChatDatabase getDatabase() {
        return (LanChatDatabase) this.database.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CryptoManager cryptoManager_delegate$lambda$1(LanChatApp this$0) {
        return new CryptoManager(this$0);
    }

    public final CryptoManager getCryptoManager() {
        return (CryptoManager) this.cryptoManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UserPreferencesRepository userPreferences_delegate$lambda$2(LanChatApp this$0) {
        return new UserPreferencesRepository(this$0);
    }

    public final UserPreferencesRepository getUserPreferences() {
        return (UserPreferencesRepository) this.userPreferences.getValue();
    }

    public final ConnectionManager getConnectionManager() {
        return (ConnectionManager) this.connectionManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConnectionManager connectionManager_delegate$lambda$3(LanChatApp this$0) {
        return new ConnectionManager(this$0, this$0.getCryptoManager(), this$0.appScope);
    }

    public final NsdDiscoveryManager getDiscoveryManager() {
        return (NsdDiscoveryManager) this.discoveryManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NsdDiscoveryManager discoveryManager_delegate$lambda$4(LanChatApp this$0) {
        return new NsdDiscoveryManager(this$0, this$0.appScope);
    }

    public final FileTransferManager getFileTransferManager() {
        return (FileTransferManager) this.fileTransferManager.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FileTransferManager fileTransferManager_delegate$lambda$5(LanChatApp this$0) {
        return new FileTransferManager(this$0, this$0.getConnectionManager(), this$0.getDatabase().fileTransferDao(), this$0.getCryptoManager(), this$0.appScope);
    }

    public final LanChatRepository getRepository() {
        return (LanChatRepository) this.repository.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LanChatRepository repository_delegate$lambda$6(LanChatApp this$0) {
        return new LanChatRepository(this$0, this$0.getDatabase().conversationDao(), this$0.getDatabase().messageDao(), this$0.getDatabase().fileTransferDao(), this$0.getDatabase().groupDao(), this$0.getDatabase().callLogDao(), this$0.getConnectionManager(), this$0.getDiscoveryManager(), this$0.getFileTransferManager(), this$0.getCryptoManager(), this$0.getUserPreferences(), this$0.appScope);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
    }
}
