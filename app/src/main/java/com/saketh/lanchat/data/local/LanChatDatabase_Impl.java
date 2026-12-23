package com.saketh.lanchat.data.local;

import androidx.autofill.HintConstants;
import androidx.core.app.NotificationCompat;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.saketh.lanchat.data.local.dao.CallLogDao;
import com.saketh.lanchat.data.local.dao.CallLogDao_Impl;
import com.saketh.lanchat.data.local.dao.ConversationDao;
import com.saketh.lanchat.data.local.dao.ConversationDao_Impl;
import com.saketh.lanchat.data.local.dao.FileTransferDao;
import com.saketh.lanchat.data.local.dao.FileTransferDao_Impl;
import com.saketh.lanchat.data.local.dao.GroupDao;
import com.saketh.lanchat.data.local.dao.GroupDao_Impl;
import com.saketh.lanchat.data.local.dao.MessageDao;
import com.saketh.lanchat.data.local.dao.MessageDao_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public final class LanChatDatabase_Impl extends LanChatDatabase {
    private volatile CallLogDao _callLogDao;
    private volatile ConversationDao _conversationDao;
    private volatile FileTransferDao _fileTransferDao;
    private volatile GroupDao _groupDao;
    private volatile MessageDao _messageDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(final DatabaseConfiguration config) {
        SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(6) { // from class: com.saketh.lanchat.data.local.LanChatDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `conversations` (`peerDeviceId` TEXT NOT NULL, `peerDisplayName` TEXT NOT NULL, `peerIp` TEXT NOT NULL, `peerPort` INTEGER NOT NULL, `peerPublicKey` TEXT NOT NULL, `isVerified` INTEGER NOT NULL, `lastMessageText` TEXT NOT NULL, `lastMessageTimestamp` INTEGER NOT NULL, `unreadCount` INTEGER NOT NULL, `isOnline` INTEGER NOT NULL, `contactStatus` TEXT NOT NULL DEFAULT 'ACCEPTED', `autoAcceptFiles` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`peerDeviceId`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `messages` (`id` TEXT NOT NULL, `conversationId` TEXT NOT NULL, `senderDeviceId` TEXT NOT NULL, `isOutgoing` INTEGER NOT NULL, `text` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `status` TEXT NOT NULL, `type` TEXT NOT NULL, `fileTransferId` TEXT, `deletedForEveryone` INTEGER NOT NULL DEFAULT 0, `hiddenForMe` INTEGER NOT NULL DEFAULT 0, `deletePending` INTEGER NOT NULL DEFAULT 0, `deletionRequestId` TEXT, PRIMARY KEY(`id`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_conversationId` ON `messages` (`conversationId`)");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_timestamp` ON `messages` (`timestamp`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `file_transfers` (`transferId` TEXT NOT NULL, `conversationId` TEXT NOT NULL, `fileName` TEXT NOT NULL, `fileSize` INTEGER NOT NULL, `mimeType` TEXT NOT NULL, `sha256` TEXT NOT NULL, `localUri` TEXT, `isOutgoing` INTEGER NOT NULL, `bytesTransferred` INTEGER NOT NULL, `status` TEXT NOT NULL, `errorMessage` TEXT, PRIMARY KEY(`transferId`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_file_transfers_conversationId` ON `file_transfers` (`conversationId`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `chat_groups` (`groupId` TEXT NOT NULL, `name` TEXT NOT NULL, `createdByDeviceId` TEXT NOT NULL, `isAdmin` INTEGER NOT NULL, `onlyAdminsCanSend` INTEGER NOT NULL, `lastMessageText` TEXT NOT NULL, `lastMessageTimestamp` INTEGER NOT NULL, `unreadCount` INTEGER NOT NULL, `invitationPending` INTEGER NOT NULL DEFAULT 0, `invitedByDeviceId` TEXT, `invitationId` TEXT, `invitationDeclined` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`groupId`))");
                db.execSQL("CREATE TABLE IF NOT EXISTS `group_members` (`groupId` TEXT NOT NULL, `deviceId` TEXT NOT NULL, `displayName` TEXT NOT NULL, `ipAddress` TEXT NOT NULL, `port` INTEGER NOT NULL, `publicKey` TEXT NOT NULL, `role` TEXT NOT NULL, PRIMARY KEY(`groupId`, `deviceId`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_group_members_groupId` ON `group_members` (`groupId`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `group_message_deliveries` (`messageId` TEXT NOT NULL, `groupId` TEXT NOT NULL, `recipientDeviceId` TEXT NOT NULL, `status` TEXT NOT NULL, `lastAttemptAt` INTEGER NOT NULL, PRIMARY KEY(`messageId`, `recipientDeviceId`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_group_message_deliveries_groupId_status` ON `group_message_deliveries` (`groupId`, `status`)");
                db.execSQL("CREATE TABLE IF NOT EXISTS `call_logs` (`callId` TEXT NOT NULL, `peerDeviceId` TEXT NOT NULL, `peerDisplayName` TEXT NOT NULL, `direction` TEXT NOT NULL, `startedAt` INTEGER NOT NULL, `answeredAt` INTEGER, `endedAt` INTEGER, `durationMillis` INTEGER NOT NULL, `status` TEXT NOT NULL, `bytesSent` INTEGER NOT NULL, `bytesReceived` INTEGER NOT NULL, PRIMARY KEY(`callId`))");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_startedAt` ON `call_logs` (`startedAt`)");
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_peerDeviceId` ON `call_logs` (`peerDeviceId`)");
                db.execSQL(RoomMasterTable.CREATE_QUERY);
                db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '44ab7ef6c8175c4a46bd52875abba9a5')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(final SupportSQLiteDatabase db) {
                db.execSQL("DROP TABLE IF EXISTS `conversations`");
                db.execSQL("DROP TABLE IF EXISTS `messages`");
                db.execSQL("DROP TABLE IF EXISTS `file_transfers`");
                db.execSQL("DROP TABLE IF EXISTS `chat_groups`");
                db.execSQL("DROP TABLE IF EXISTS `group_members`");
                db.execSQL("DROP TABLE IF EXISTS `group_message_deliveries`");
                db.execSQL("DROP TABLE IF EXISTS `call_logs`");
                List<? extends RoomDatabase.Callback> _callbacks = LanChatDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onDestructiveMigration(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onCreate(final SupportSQLiteDatabase db) {
                List<? extends RoomDatabase.Callback> _callbacks = LanChatDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onCreate(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(final SupportSQLiteDatabase db) {
                LanChatDatabase_Impl.this.mDatabase = db;
                LanChatDatabase_Impl.this.internalInitInvalidationTracker(db);
                List<? extends RoomDatabase.Callback> _callbacks = LanChatDatabase_Impl.this.mCallbacks;
                if (_callbacks != null) {
                    for (RoomDatabase.Callback _callback : _callbacks) {
                        _callback.onOpen(db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(final SupportSQLiteDatabase db) {
                DBUtil.dropFtsSyncTriggers(db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(final SupportSQLiteDatabase db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public RoomOpenHelper.ValidationResult onValidateSchema(final SupportSQLiteDatabase db) {
                HashMap<String, TableInfo.Column> _columnsConversations = new HashMap<>(12);
                _columnsConversations.put("peerDeviceId", new TableInfo.Column("peerDeviceId", "TEXT", true, 1, null, 1));
                _columnsConversations.put("peerDisplayName", new TableInfo.Column("peerDisplayName", "TEXT", true, 0, null, 1));
                _columnsConversations.put("peerIp", new TableInfo.Column("peerIp", "TEXT", true, 0, null, 1));
                _columnsConversations.put("peerPort", new TableInfo.Column("peerPort", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("peerPublicKey", new TableInfo.Column("peerPublicKey", "TEXT", true, 0, null, 1));
                _columnsConversations.put("isVerified", new TableInfo.Column("isVerified", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("lastMessageText", new TableInfo.Column("lastMessageText", "TEXT", true, 0, null, 1));
                _columnsConversations.put("lastMessageTimestamp", new TableInfo.Column("lastMessageTimestamp", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("unreadCount", new TableInfo.Column("unreadCount", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("isOnline", new TableInfo.Column("isOnline", "INTEGER", true, 0, null, 1));
                _columnsConversations.put("contactStatus", new TableInfo.Column("contactStatus", "TEXT", true, 0, "'ACCEPTED'", 1));
                _columnsConversations.put("autoAcceptFiles", new TableInfo.Column("autoAcceptFiles", "INTEGER", true, 0, "0", 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysConversations = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesConversations = new HashSet<>(0);
                TableInfo _infoConversations = new TableInfo("conversations", _columnsConversations, _foreignKeysConversations, _indicesConversations);
                TableInfo _existingConversations = TableInfo.read(db, "conversations");
                if (!_infoConversations.equals(_existingConversations)) {
                    return new RoomOpenHelper.ValidationResult(false, "conversations(com.saketh.lanchat.data.local.entity.ConversationEntity).\n Expected:\n" + _infoConversations + "\n Found:\n" + _existingConversations);
                }
                HashMap<String, TableInfo.Column> _columnsMessages = new HashMap<>(13);
                _columnsMessages.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                _columnsMessages.put("conversationId", new TableInfo.Column("conversationId", "TEXT", true, 0, null, 1));
                _columnsMessages.put("senderDeviceId", new TableInfo.Column("senderDeviceId", "TEXT", true, 0, null, 1));
                _columnsMessages.put("isOutgoing", new TableInfo.Column("isOutgoing", "INTEGER", true, 0, null, 1));
                _columnsMessages.put("text", new TableInfo.Column("text", "TEXT", true, 0, null, 1));
                _columnsMessages.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, 1));
                _columnsMessages.put(NotificationCompat.CATEGORY_STATUS, new TableInfo.Column(NotificationCompat.CATEGORY_STATUS, "TEXT", true, 0, null, 1));
                _columnsMessages.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                _columnsMessages.put("fileTransferId", new TableInfo.Column("fileTransferId", "TEXT", false, 0, null, 1));
                _columnsMessages.put("deletedForEveryone", new TableInfo.Column("deletedForEveryone", "INTEGER", true, 0, "0", 1));
                _columnsMessages.put("hiddenForMe", new TableInfo.Column("hiddenForMe", "INTEGER", true, 0, "0", 1));
                _columnsMessages.put("deletePending", new TableInfo.Column("deletePending", "INTEGER", true, 0, "0", 1));
                _columnsMessages.put("deletionRequestId", new TableInfo.Column("deletionRequestId", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysMessages = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesMessages = new HashSet<>(2);
                _indicesMessages.add(new TableInfo.Index("index_messages_conversationId", false, Arrays.asList("conversationId"), Arrays.asList("ASC")));
                _indicesMessages.add(new TableInfo.Index("index_messages_timestamp", false, Arrays.asList("timestamp"), Arrays.asList("ASC")));
                TableInfo _infoMessages = new TableInfo("messages", _columnsMessages, _foreignKeysMessages, _indicesMessages);
                TableInfo _existingMessages = TableInfo.read(db, "messages");
                if (!_infoMessages.equals(_existingMessages)) {
                    return new RoomOpenHelper.ValidationResult(false, "messages(com.saketh.lanchat.data.local.entity.MessageEntity).\n Expected:\n" + _infoMessages + "\n Found:\n" + _existingMessages);
                }
                HashMap<String, TableInfo.Column> _columnsFileTransfers = new HashMap<>(11);
                _columnsFileTransfers.put("transferId", new TableInfo.Column("transferId", "TEXT", true, 1, null, 1));
                _columnsFileTransfers.put("conversationId", new TableInfo.Column("conversationId", "TEXT", true, 0, null, 1));
                _columnsFileTransfers.put("fileName", new TableInfo.Column("fileName", "TEXT", true, 0, null, 1));
                _columnsFileTransfers.put("fileSize", new TableInfo.Column("fileSize", "INTEGER", true, 0, null, 1));
                _columnsFileTransfers.put("mimeType", new TableInfo.Column("mimeType", "TEXT", true, 0, null, 1));
                _columnsFileTransfers.put("sha256", new TableInfo.Column("sha256", "TEXT", true, 0, null, 1));
                _columnsFileTransfers.put("localUri", new TableInfo.Column("localUri", "TEXT", false, 0, null, 1));
                _columnsFileTransfers.put("isOutgoing", new TableInfo.Column("isOutgoing", "INTEGER", true, 0, null, 1));
                _columnsFileTransfers.put("bytesTransferred", new TableInfo.Column("bytesTransferred", "INTEGER", true, 0, null, 1));
                _columnsFileTransfers.put(NotificationCompat.CATEGORY_STATUS, new TableInfo.Column(NotificationCompat.CATEGORY_STATUS, "TEXT", true, 0, null, 1));
                _columnsFileTransfers.put("errorMessage", new TableInfo.Column("errorMessage", "TEXT", false, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysFileTransfers = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesFileTransfers = new HashSet<>(1);
                _indicesFileTransfers.add(new TableInfo.Index("index_file_transfers_conversationId", false, Arrays.asList("conversationId"), Arrays.asList("ASC")));
                TableInfo _infoFileTransfers = new TableInfo("file_transfers", _columnsFileTransfers, _foreignKeysFileTransfers, _indicesFileTransfers);
                TableInfo _existingFileTransfers = TableInfo.read(db, "file_transfers");
                if (!_infoFileTransfers.equals(_existingFileTransfers)) {
                    return new RoomOpenHelper.ValidationResult(false, "file_transfers(com.saketh.lanchat.data.local.entity.FileTransferEntity).\n Expected:\n" + _infoFileTransfers + "\n Found:\n" + _existingFileTransfers);
                }
                HashMap<String, TableInfo.Column> _columnsChatGroups = new HashMap<>(12);
                _columnsChatGroups.put("groupId", new TableInfo.Column("groupId", "TEXT", true, 1, null, 1));
                _columnsChatGroups.put(HintConstants.AUTOFILL_HINT_NAME, new TableInfo.Column(HintConstants.AUTOFILL_HINT_NAME, "TEXT", true, 0, null, 1));
                _columnsChatGroups.put("createdByDeviceId", new TableInfo.Column("createdByDeviceId", "TEXT", true, 0, null, 1));
                _columnsChatGroups.put("isAdmin", new TableInfo.Column("isAdmin", "INTEGER", true, 0, null, 1));
                _columnsChatGroups.put("onlyAdminsCanSend", new TableInfo.Column("onlyAdminsCanSend", "INTEGER", true, 0, null, 1));
                _columnsChatGroups.put("lastMessageText", new TableInfo.Column("lastMessageText", "TEXT", true, 0, null, 1));
                _columnsChatGroups.put("lastMessageTimestamp", new TableInfo.Column("lastMessageTimestamp", "INTEGER", true, 0, null, 1));
                _columnsChatGroups.put("unreadCount", new TableInfo.Column("unreadCount", "INTEGER", true, 0, null, 1));
                _columnsChatGroups.put("invitationPending", new TableInfo.Column("invitationPending", "INTEGER", true, 0, "0", 1));
                _columnsChatGroups.put("invitedByDeviceId", new TableInfo.Column("invitedByDeviceId", "TEXT", false, 0, null, 1));
                _columnsChatGroups.put("invitationId", new TableInfo.Column("invitationId", "TEXT", false, 0, null, 1));
                _columnsChatGroups.put("invitationDeclined", new TableInfo.Column("invitationDeclined", "INTEGER", true, 0, "0", 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysChatGroups = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesChatGroups = new HashSet<>(0);
                TableInfo _infoChatGroups = new TableInfo("chat_groups", _columnsChatGroups, _foreignKeysChatGroups, _indicesChatGroups);
                TableInfo _existingChatGroups = TableInfo.read(db, "chat_groups");
                if (!_infoChatGroups.equals(_existingChatGroups)) {
                    return new RoomOpenHelper.ValidationResult(false, "chat_groups(com.saketh.lanchat.data.local.entity.GroupEntity).\n Expected:\n" + _infoChatGroups + "\n Found:\n" + _existingChatGroups);
                }
                HashMap<String, TableInfo.Column> _columnsGroupMembers = new HashMap<>(7);
                _columnsGroupMembers.put("groupId", new TableInfo.Column("groupId", "TEXT", true, 1, null, 1));
                _columnsGroupMembers.put("deviceId", new TableInfo.Column("deviceId", "TEXT", true, 2, null, 1));
                _columnsGroupMembers.put("displayName", new TableInfo.Column("displayName", "TEXT", true, 0, null, 1));
                _columnsGroupMembers.put("ipAddress", new TableInfo.Column("ipAddress", "TEXT", true, 0, null, 1));
                _columnsGroupMembers.put("port", new TableInfo.Column("port", "INTEGER", true, 0, null, 1));
                _columnsGroupMembers.put("publicKey", new TableInfo.Column("publicKey", "TEXT", true, 0, null, 1));
                _columnsGroupMembers.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysGroupMembers = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesGroupMembers = new HashSet<>(1);
                _indicesGroupMembers.add(new TableInfo.Index("index_group_members_groupId", false, Arrays.asList("groupId"), Arrays.asList("ASC")));
                TableInfo _infoGroupMembers = new TableInfo("group_members", _columnsGroupMembers, _foreignKeysGroupMembers, _indicesGroupMembers);
                TableInfo _existingGroupMembers = TableInfo.read(db, "group_members");
                if (!_infoGroupMembers.equals(_existingGroupMembers)) {
                    return new RoomOpenHelper.ValidationResult(false, "group_members(com.saketh.lanchat.data.local.entity.GroupMemberEntity).\n Expected:\n" + _infoGroupMembers + "\n Found:\n" + _existingGroupMembers);
                }
                HashMap<String, TableInfo.Column> _columnsGroupMessageDeliveries = new HashMap<>(5);
                _columnsGroupMessageDeliveries.put("messageId", new TableInfo.Column("messageId", "TEXT", true, 1, null, 1));
                _columnsGroupMessageDeliveries.put("groupId", new TableInfo.Column("groupId", "TEXT", true, 0, null, 1));
                _columnsGroupMessageDeliveries.put("recipientDeviceId", new TableInfo.Column("recipientDeviceId", "TEXT", true, 2, null, 1));
                _columnsGroupMessageDeliveries.put(NotificationCompat.CATEGORY_STATUS, new TableInfo.Column(NotificationCompat.CATEGORY_STATUS, "TEXT", true, 0, null, 1));
                _columnsGroupMessageDeliveries.put("lastAttemptAt", new TableInfo.Column("lastAttemptAt", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysGroupMessageDeliveries = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesGroupMessageDeliveries = new HashSet<>(1);
                _indicesGroupMessageDeliveries.add(new TableInfo.Index("index_group_message_deliveries_groupId_status", false, Arrays.asList("groupId", NotificationCompat.CATEGORY_STATUS), Arrays.asList("ASC", "ASC")));
                TableInfo _infoGroupMessageDeliveries = new TableInfo("group_message_deliveries", _columnsGroupMessageDeliveries, _foreignKeysGroupMessageDeliveries, _indicesGroupMessageDeliveries);
                TableInfo _existingGroupMessageDeliveries = TableInfo.read(db, "group_message_deliveries");
                if (!_infoGroupMessageDeliveries.equals(_existingGroupMessageDeliveries)) {
                    return new RoomOpenHelper.ValidationResult(false, "group_message_deliveries(com.saketh.lanchat.data.local.entity.GroupMessageDeliveryEntity).\n Expected:\n" + _infoGroupMessageDeliveries + "\n Found:\n" + _existingGroupMessageDeliveries);
                }
                HashMap<String, TableInfo.Column> _columnsCallLogs = new HashMap<>(11);
                _columnsCallLogs.put("callId", new TableInfo.Column("callId", "TEXT", true, 1, null, 1));
                _columnsCallLogs.put("peerDeviceId", new TableInfo.Column("peerDeviceId", "TEXT", true, 0, null, 1));
                _columnsCallLogs.put("peerDisplayName", new TableInfo.Column("peerDisplayName", "TEXT", true, 0, null, 1));
                _columnsCallLogs.put("direction", new TableInfo.Column("direction", "TEXT", true, 0, null, 1));
                _columnsCallLogs.put("startedAt", new TableInfo.Column("startedAt", "INTEGER", true, 0, null, 1));
                _columnsCallLogs.put("answeredAt", new TableInfo.Column("answeredAt", "INTEGER", false, 0, null, 1));
                _columnsCallLogs.put("endedAt", new TableInfo.Column("endedAt", "INTEGER", false, 0, null, 1));
                _columnsCallLogs.put("durationMillis", new TableInfo.Column("durationMillis", "INTEGER", true, 0, null, 1));
                _columnsCallLogs.put(NotificationCompat.CATEGORY_STATUS, new TableInfo.Column(NotificationCompat.CATEGORY_STATUS, "TEXT", true, 0, null, 1));
                _columnsCallLogs.put("bytesSent", new TableInfo.Column("bytesSent", "INTEGER", true, 0, null, 1));
                _columnsCallLogs.put("bytesReceived", new TableInfo.Column("bytesReceived", "INTEGER", true, 0, null, 1));
                HashSet<TableInfo.ForeignKey> _foreignKeysCallLogs = new HashSet<>(0);
                HashSet<TableInfo.Index> _indicesCallLogs = new HashSet<>(2);
                _indicesCallLogs.add(new TableInfo.Index("index_call_logs_startedAt", false, Arrays.asList("startedAt"), Arrays.asList("ASC")));
                _indicesCallLogs.add(new TableInfo.Index("index_call_logs_peerDeviceId", false, Arrays.asList("peerDeviceId"), Arrays.asList("ASC")));
                TableInfo _infoCallLogs = new TableInfo("call_logs", _columnsCallLogs, _foreignKeysCallLogs, _indicesCallLogs);
                TableInfo _existingCallLogs = TableInfo.read(db, "call_logs");
                if (!_infoCallLogs.equals(_existingCallLogs)) {
                    return new RoomOpenHelper.ValidationResult(false, "call_logs(com.saketh.lanchat.data.local.entity.CallLogEntity).\n Expected:\n" + _infoCallLogs + "\n Found:\n" + _existingCallLogs);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "44ab7ef6c8175c4a46bd52875abba9a5", "8da6cdc281a7b61aac85c5e7fc0c1e3a");
        SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
        SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
        return _helper;
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        HashMap<String, String> _shadowTablesMap = new HashMap<>(0);
        HashMap<String, Set<String>> _viewTables = new HashMap<>(0);
        return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "conversations", "messages", "file_transfers", "chat_groups", "group_members", "group_message_deliveries", "call_logs");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            _db.execSQL("DELETE FROM `conversations`");
            _db.execSQL("DELETE FROM `messages`");
            _db.execSQL("DELETE FROM `file_transfers`");
            _db.execSQL("DELETE FROM `chat_groups`");
            _db.execSQL("DELETE FROM `group_members`");
            _db.execSQL("DELETE FROM `group_message_deliveries`");
            _db.execSQL("DELETE FROM `call_logs`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            _db.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!_db.inTransaction()) {
                _db.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<>();
        _typeConvertersMap.put(ConversationDao.class, ConversationDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(MessageDao.class, MessageDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(FileTransferDao.class, FileTransferDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(GroupDao.class, GroupDao_Impl.getRequiredConverters());
        _typeConvertersMap.put(CallLogDao.class, CallLogDao_Impl.getRequiredConverters());
        return _typeConvertersMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<>();
        return _autoMigrationSpecsSet;
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
        List<Migration> _autoMigrations = new ArrayList<>();
        return _autoMigrations;
    }

    @Override // com.saketh.lanchat.data.local.LanChatDatabase
    public ConversationDao conversationDao() {
        ConversationDao conversationDao;
        if (this._conversationDao != null) {
            return this._conversationDao;
        }
        synchronized (this) {
            if (this._conversationDao == null) {
                this._conversationDao = new ConversationDao_Impl(this);
            }
            conversationDao = this._conversationDao;
        }
        return conversationDao;
    }

    @Override // com.saketh.lanchat.data.local.LanChatDatabase
    public MessageDao messageDao() {
        MessageDao messageDao;
        if (this._messageDao != null) {
            return this._messageDao;
        }
        synchronized (this) {
            if (this._messageDao == null) {
                this._messageDao = new MessageDao_Impl(this);
            }
            messageDao = this._messageDao;
        }
        return messageDao;
    }

    @Override // com.saketh.lanchat.data.local.LanChatDatabase
    public FileTransferDao fileTransferDao() {
        FileTransferDao fileTransferDao;
        if (this._fileTransferDao != null) {
            return this._fileTransferDao;
        }
        synchronized (this) {
            if (this._fileTransferDao == null) {
                this._fileTransferDao = new FileTransferDao_Impl(this);
            }
            fileTransferDao = this._fileTransferDao;
        }
        return fileTransferDao;
    }

    @Override // com.saketh.lanchat.data.local.LanChatDatabase
    public GroupDao groupDao() {
        GroupDao groupDao;
        if (this._groupDao != null) {
            return this._groupDao;
        }
        synchronized (this) {
            if (this._groupDao == null) {
                this._groupDao = new GroupDao_Impl(this);
            }
            groupDao = this._groupDao;
        }
        return groupDao;
    }

    @Override // com.saketh.lanchat.data.local.LanChatDatabase
    public CallLogDao callLogDao() {
        CallLogDao callLogDao;
        if (this._callLogDao != null) {
            return this._callLogDao;
        }
        synchronized (this) {
            if (this._callLogDao == null) {
                this._callLogDao = new CallLogDao_Impl(this);
            }
            callLogDao = this._callLogDao;
        }
        return callLogDao;
    }
}
