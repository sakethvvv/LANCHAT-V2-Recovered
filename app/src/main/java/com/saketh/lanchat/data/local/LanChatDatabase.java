package com.saketh.lanchat.data.local;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.saketh.lanchat.data.local.dao.CallLogDao;
import com.saketh.lanchat.data.local.dao.ConversationDao;
import com.saketh.lanchat.data.local.dao.FileTransferDao;
import com.saketh.lanchat.data.local.dao.GroupDao;
import com.saketh.lanchat.data.local.dao.MessageDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LanChatDatabase.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, d2 = {"Lcom/saketh/lanchat/data/local/LanChatDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "conversationDao", "Lcom/saketh/lanchat/data/local/dao/ConversationDao;", "messageDao", "Lcom/saketh/lanchat/data/local/dao/MessageDao;", "fileTransferDao", "Lcom/saketh/lanchat/data/local/dao/FileTransferDao;", "groupDao", "Lcom/saketh/lanchat/data/local/dao/GroupDao;", "callLogDao", "Lcom/saketh/lanchat/data/local/dao/CallLogDao;", "Companion", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class LanChatDatabase extends RoomDatabase {
    public static final int $stable = 0;
    private static volatile LanChatDatabase INSTANCE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final LanChatDatabase$Companion$MIGRATION_1_2$1 MIGRATION_1_2 = new Migration() { // from class: com.saketh.lanchat.data.local.LanChatDatabase$Companion$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS `chat_groups` (`groupId` TEXT NOT NULL, `name` TEXT NOT NULL, `createdByDeviceId` TEXT NOT NULL, `isAdmin` INTEGER NOT NULL, `onlyAdminsCanSend` INTEGER NOT NULL, `lastMessageText` TEXT NOT NULL, `lastMessageTimestamp` INTEGER NOT NULL, `unreadCount` INTEGER NOT NULL, PRIMARY KEY(`groupId`))");
            db.execSQL("CREATE TABLE IF NOT EXISTS `group_members` (`groupId` TEXT NOT NULL, `deviceId` TEXT NOT NULL, `displayName` TEXT NOT NULL, `ipAddress` TEXT NOT NULL, `port` INTEGER NOT NULL, `publicKey` TEXT NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`groupId`, `deviceId`))");
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_group_members_groupId` ON `group_members` (`groupId`)");
            db.execSQL("CREATE TABLE IF NOT EXISTS `group_message_deliveries` (`messageId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `recipientDeviceId` TEXT NOT NULL, `status` TEXT NOT NULL, `lastAttemptAt` INTEGER NOT NULL, PRIMARY KEY(`messageId`, `recipientDeviceId`))");
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_group_message_deliveries_groupId_status` ON `group_message_deliveries` (`groupId`, `status`)");
        }
    };
    private static final LanChatDatabase$Companion$MIGRATION_2_3$1 MIGRATION_2_3 = new Migration() { // from class: com.saketh.lanchat.data.local.LanChatDatabase$Companion$MIGRATION_2_3$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE `conversations` ADD COLUMN `contactStatus` TEXT NOT NULL DEFAULT 'ACCEPTED'");
            db.execSQL("ALTER TABLE `chat_groups` ADD COLUMN `invitationPending` INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE `chat_groups` ADD COLUMN `invitedByDeviceId` TEXT");
            db.execSQL("ALTER TABLE `chat_groups` ADD COLUMN `invitationId` TEXT");
            db.execSQL("ALTER TABLE `chat_groups` ADD COLUMN `invitationDeclined` INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final LanChatDatabase$Companion$MIGRATION_3_4$1 MIGRATION_3_4 = new Migration() { // from class: com.saketh.lanchat.data.local.LanChatDatabase$Companion$MIGRATION_3_4$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE `messages` ADD COLUMN `deletedForEveryone` INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE `messages` ADD COLUMN `hiddenForMe` INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE `messages` ADD COLUMN `deletePending` INTEGER NOT NULL DEFAULT 0");
            db.execSQL("ALTER TABLE `messages` ADD COLUMN `deletionRequestId` TEXT");
        }
    };
    private static final LanChatDatabase$Companion$MIGRATION_4_5$1 MIGRATION_4_5 = new Migration() { // from class: com.saketh.lanchat.data.local.LanChatDatabase$Companion$MIGRATION_4_5$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE `conversations` ADD COLUMN `autoAcceptFiles` INTEGER NOT NULL DEFAULT 0");
        }
    };
    private static final LanChatDatabase$Companion$MIGRATION_5_6$1 MIGRATION_5_6 = new Migration() { // from class: com.saketh.lanchat.data.local.LanChatDatabase$Companion$MIGRATION_5_6$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("CREATE TABLE IF NOT EXISTS `call_logs` (`callId` TEXT NOT NULL, `peerDeviceId` TEXT NOT NULL, `peerDisplayName` TEXT NOT NULL, `direction` TEXT NOT NULL, `startedAt` INTEGER NOT NULL, `answeredAt` INTEGER, `endedAt` INTEGER, `durationMillis` INTEGER NOT NULL, `status` TEXT NOT NULL, `bytesSent` INTEGER NOT NULL, `bytesReceived` INTEGER NOT NULL, PRIMARY KEY(`callId`))");
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_startedAt` ON `call_logs` (`startedAt`)");
            db.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_peerDeviceId` ON `call_logs` (`peerDeviceId`)");
        }
    };

    public abstract CallLogDao callLogDao();

    public abstract ConversationDao conversationDao();

    public abstract FileTransferDao fileTransferDao();

    public abstract GroupDao groupDao();

    public abstract MessageDao messageDao();

    /* JADX INFO: compiled from: LanChatDatabase.kt */
    @Metadata(d1 = {"\u00005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0005\u0005\b\u000b\u000e\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017R\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion;", "", "<init>", "()V", "MIGRATION_1_2", "com/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_1_2$1", "Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_1_2$1;", "MIGRATION_2_3", "com/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_2_3$1", "Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_2_3$1;", "MIGRATION_3_4", "com/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_3_4$1", "Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_3_4$1;", "MIGRATION_4_5", "com/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_4_5$1", "Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_4_5$1;", "MIGRATION_5_6", "com/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_5_6$1", "Lcom/saketh/lanchat/data/local/LanChatDatabase$Companion$MIGRATION_5_6$1;", "INSTANCE", "Lcom/saketh/lanchat/data/local/LanChatDatabase;", "getInstance", "context", "Landroid/content/Context;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LanChatDatabase getInstance(Context context) {
            LanChatDatabase instance;
            Intrinsics.checkNotNullParameter(context, "context");
            LanChatDatabase lanChatDatabase = LanChatDatabase.INSTANCE;
            if (lanChatDatabase != null) {
                return lanChatDatabase;
            }
            synchronized (this) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                instance = (LanChatDatabase) Room.databaseBuilder(applicationContext, LanChatDatabase.class, "lanchat_database.db").addMigrations(LanChatDatabase.MIGRATION_1_2).addMigrations(LanChatDatabase.MIGRATION_2_3).addMigrations(LanChatDatabase.MIGRATION_3_4).addMigrations(LanChatDatabase.MIGRATION_4_5).addMigrations(LanChatDatabase.MIGRATION_5_6).build();
                Companion companion = LanChatDatabase.INSTANCE;
                LanChatDatabase.INSTANCE = instance;
            }
            return instance;
        }
    }
}
