package com.saketh.lanchat.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.EntityUpsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.saketh.lanchat.data.local.entity.ConversationEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class ConversationDao_Impl implements ConversationDao {
    private final RoomDatabase __db;
    private final SharedSQLiteStatement __preparedStmtOfClearAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteConversation;
    private final SharedSQLiteStatement __preparedStmtOfResetUnreadCount;
    private final SharedSQLiteStatement __preparedStmtOfUpdateOnlineStatus;
    private final SharedSQLiteStatement __preparedStmtOfUpdateVerification;
    private final EntityUpsertionAdapter<ConversationEntity> __upsertionAdapterOfConversationEntity;

    public ConversationDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__preparedStmtOfUpdateOnlineStatus = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE conversations SET isOnline = ? WHERE peerDeviceId = ?";
            }
        };
        this.__preparedStmtOfUpdateVerification = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE conversations SET isVerified = ? WHERE peerDeviceId = ?";
            }
        };
        this.__preparedStmtOfResetUnreadCount = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE conversations SET unreadCount = 0 WHERE peerDeviceId = ?";
            }
        };
        this.__preparedStmtOfDeleteConversation = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM conversations WHERE peerDeviceId = ?";
            }
        };
        this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM conversations";
            }
        };
        this.__upsertionAdapterOfConversationEntity = new EntityUpsertionAdapter<>(new EntityInsertionAdapter<ConversationEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT INTO `conversations` (`peerDeviceId`,`peerDisplayName`,`peerIp`,`peerPort`,`peerPublicKey`,`isVerified`,`lastMessageText`,`lastMessageTimestamp`,`unreadCount`,`isOnline`,`contactStatus`,`autoAcceptFiles`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ConversationEntity conversationEntity) {
                supportSQLiteStatement.bindString(1, conversationEntity.getPeerDeviceId());
                supportSQLiteStatement.bindString(2, conversationEntity.getPeerDisplayName());
                supportSQLiteStatement.bindString(3, conversationEntity.getPeerIp());
                supportSQLiteStatement.bindLong(4, conversationEntity.getPeerPort());
                supportSQLiteStatement.bindString(5, conversationEntity.getPeerPublicKey());
                supportSQLiteStatement.bindLong(6, conversationEntity.isVerified() ? 1L : 0L);
                supportSQLiteStatement.bindString(7, conversationEntity.getLastMessageText());
                supportSQLiteStatement.bindLong(8, conversationEntity.getLastMessageTimestamp());
                supportSQLiteStatement.bindLong(9, conversationEntity.getUnreadCount());
                supportSQLiteStatement.bindLong(10, conversationEntity.isOnline() ? 1L : 0L);
                supportSQLiteStatement.bindString(11, conversationEntity.getContactStatus());
                supportSQLiteStatement.bindLong(12, conversationEntity.getAutoAcceptFiles() ? 1L : 0L);
            }
        }, new EntityDeletionOrUpdateAdapter<ConversationEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.7
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE `conversations` SET `peerDeviceId` = ?,`peerDisplayName` = ?,`peerIp` = ?,`peerPort` = ?,`peerPublicKey` = ?,`isVerified` = ?,`lastMessageText` = ?,`lastMessageTimestamp` = ?,`unreadCount` = ?,`isOnline` = ?,`contactStatus` = ?,`autoAcceptFiles` = ? WHERE `peerDeviceId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, ConversationEntity conversationEntity) {
                supportSQLiteStatement.bindString(1, conversationEntity.getPeerDeviceId());
                supportSQLiteStatement.bindString(2, conversationEntity.getPeerDisplayName());
                supportSQLiteStatement.bindString(3, conversationEntity.getPeerIp());
                supportSQLiteStatement.bindLong(4, conversationEntity.getPeerPort());
                supportSQLiteStatement.bindString(5, conversationEntity.getPeerPublicKey());
                supportSQLiteStatement.bindLong(6, conversationEntity.isVerified() ? 1L : 0L);
                supportSQLiteStatement.bindString(7, conversationEntity.getLastMessageText());
                supportSQLiteStatement.bindLong(8, conversationEntity.getLastMessageTimestamp());
                supportSQLiteStatement.bindLong(9, conversationEntity.getUnreadCount());
                supportSQLiteStatement.bindLong(10, conversationEntity.isOnline() ? 1L : 0L);
                supportSQLiteStatement.bindString(11, conversationEntity.getContactStatus());
                supportSQLiteStatement.bindLong(12, conversationEntity.getAutoAcceptFiles() ? 1L : 0L);
                supportSQLiteStatement.bindString(13, conversationEntity.getPeerDeviceId());
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object updateOnlineStatus(final String peerDeviceId, final boolean isOnline, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.8
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = this.this$0.__preparedStmtOfUpdateOnlineStatus.acquire();
                supportSQLiteStatementAcquire.bindLong(1, isOnline ? 1L : 0L);
                supportSQLiteStatementAcquire.bindString(2, peerDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateOnlineStatus.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateOnlineStatus.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object updateVerification(final String peerDeviceId, final boolean isVerified, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.9
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = this.this$0.__preparedStmtOfUpdateVerification.acquire();
                supportSQLiteStatementAcquire.bindLong(1, isVerified ? 1L : 0L);
                supportSQLiteStatementAcquire.bindString(2, peerDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        supportSQLiteStatementAcquire.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateVerification.release(supportSQLiteStatementAcquire);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateVerification.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object resetUnreadCount(final String peerDeviceId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.10
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfResetUnreadCount.acquire();
                _stmt.bindString(1, peerDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfResetUnreadCount.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfResetUnreadCount.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object deleteConversation(final String peerDeviceId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.11
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteConversation.acquire();
                _stmt.bindString(1, peerDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteConversation.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteConversation.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object clearAll(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.12
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = ConversationDao_Impl.this.__preparedStmtOfClearAll.acquire();
                try {
                    ConversationDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        ConversationDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        ConversationDao_Impl.this.__db.endTransaction();
                        ConversationDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        ConversationDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    ConversationDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object upsertConversation(final ConversationEntity conversation, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.13
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfConversationEntity.upsert(conversation);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Flow<List<ConversationEntity>> getAllConversations() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM conversations WHERE contactStatus = 'ACCEPTED' ORDER BY lastMessageTimestamp DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"conversations"}, new Callable<List<ConversationEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.14
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<ConversationEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfPeerDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDeviceId");
                    int _cursorIndexOfPeerDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDisplayName");
                    int _cursorIndexOfPeerIp = CursorUtil.getColumnIndexOrThrow(_cursor, "peerIp");
                    int _cursorIndexOfPeerPort = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPort");
                    int _cursorIndexOfPeerPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPublicKey");
                    int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
                    int _cursorIndexOfContactStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "contactStatus");
                    int _cursorIndexOfAutoAcceptFiles = CursorUtil.getColumnIndexOrThrow(_cursor, "autoAcceptFiles");
                    List<ConversationEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpPeerDeviceId = _cursor.getString(_cursorIndexOfPeerDeviceId);
                        String _tmpPeerDisplayName = _cursor.getString(_cursorIndexOfPeerDisplayName);
                        String _tmpPeerIp = _cursor.getString(_cursorIndexOfPeerIp);
                        int _tmpPeerPort = _cursor.getInt(_cursorIndexOfPeerPort);
                        String _tmpPeerPublicKey = _cursor.getString(_cursorIndexOfPeerPublicKey);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
                        boolean _tmpIsVerified = _tmp != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline);
                        boolean _tmpIsOnline = _tmp_1 != 0;
                        String _tmpContactStatus = _cursor.getString(_cursorIndexOfContactStatus);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfAutoAcceptFiles);
                        boolean _tmpAutoAcceptFiles = _tmp_2 != 0;
                        ConversationEntity _item = new ConversationEntity(_tmpPeerDeviceId, _tmpPeerDisplayName, _tmpPeerIp, _tmpPeerPort, _tmpPeerPublicKey, _tmpIsVerified, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpIsOnline, _tmpContactStatus, _tmpAutoAcceptFiles);
                        int _cursorIndexOfPeerDeviceId2 = _cursorIndexOfPeerDeviceId;
                        _result.add(_item);
                        _cursorIndexOfPeerDeviceId = _cursorIndexOfPeerDeviceId2;
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Flow<List<ConversationEntity>> getContactRequests() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM conversations WHERE contactStatus IN ('REQUESTED', 'PENDING') ORDER BY lastMessageTimestamp DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"conversations"}, new Callable<List<ConversationEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.15
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<ConversationEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfPeerDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDeviceId");
                    int _cursorIndexOfPeerDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDisplayName");
                    int _cursorIndexOfPeerIp = CursorUtil.getColumnIndexOrThrow(_cursor, "peerIp");
                    int _cursorIndexOfPeerPort = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPort");
                    int _cursorIndexOfPeerPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPublicKey");
                    int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
                    int _cursorIndexOfContactStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "contactStatus");
                    int _cursorIndexOfAutoAcceptFiles = CursorUtil.getColumnIndexOrThrow(_cursor, "autoAcceptFiles");
                    List<ConversationEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpPeerDeviceId = _cursor.getString(_cursorIndexOfPeerDeviceId);
                        String _tmpPeerDisplayName = _cursor.getString(_cursorIndexOfPeerDisplayName);
                        String _tmpPeerIp = _cursor.getString(_cursorIndexOfPeerIp);
                        int _tmpPeerPort = _cursor.getInt(_cursorIndexOfPeerPort);
                        String _tmpPeerPublicKey = _cursor.getString(_cursorIndexOfPeerPublicKey);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
                        boolean _tmpIsVerified = _tmp != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline);
                        boolean _tmpIsOnline = _tmp_1 != 0;
                        String _tmpContactStatus = _cursor.getString(_cursorIndexOfContactStatus);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfAutoAcceptFiles);
                        boolean _tmpAutoAcceptFiles = _tmp_2 != 0;
                        ConversationEntity _item = new ConversationEntity(_tmpPeerDeviceId, _tmpPeerDisplayName, _tmpPeerIp, _tmpPeerPort, _tmpPeerPublicKey, _tmpIsVerified, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpIsOnline, _tmpContactStatus, _tmpAutoAcceptFiles);
                        int _cursorIndexOfPeerDeviceId2 = _cursorIndexOfPeerDeviceId;
                        _result.add(_item);
                        _cursorIndexOfPeerDeviceId = _cursorIndexOfPeerDeviceId2;
                    }
                    _cursor.close();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    throw th;
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Flow<ConversationEntity> getConversation(final String peerDeviceId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM conversations WHERE peerDeviceId = ? LIMIT 1", 1);
        _statement.bindString(1, peerDeviceId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"conversations"}, new Callable<ConversationEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.16
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ConversationEntity call() throws Exception {
                ConversationEntity _result;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfPeerDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDeviceId");
                    int _cursorIndexOfPeerDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDisplayName");
                    int _cursorIndexOfPeerIp = CursorUtil.getColumnIndexOrThrow(_cursor, "peerIp");
                    int _cursorIndexOfPeerPort = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPort");
                    int _cursorIndexOfPeerPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPublicKey");
                    int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
                    int _cursorIndexOfContactStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "contactStatus");
                    int _cursorIndexOfAutoAcceptFiles = CursorUtil.getColumnIndexOrThrow(_cursor, "autoAcceptFiles");
                    if (_cursor.moveToFirst()) {
                        String _tmpPeerDeviceId = _cursor.getString(_cursorIndexOfPeerDeviceId);
                        String _tmpPeerDisplayName = _cursor.getString(_cursorIndexOfPeerDisplayName);
                        String _tmpPeerIp = _cursor.getString(_cursorIndexOfPeerIp);
                        int _tmpPeerPort = _cursor.getInt(_cursorIndexOfPeerPort);
                        String _tmpPeerPublicKey = _cursor.getString(_cursorIndexOfPeerPublicKey);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
                        boolean _tmpIsVerified = _tmp != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline);
                        boolean _tmpIsOnline = _tmp_1 != 0;
                        String _tmpContactStatus = _cursor.getString(_cursorIndexOfContactStatus);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfAutoAcceptFiles);
                        boolean _tmpAutoAcceptFiles = _tmp_2 != 0;
                        _result = new ConversationEntity(_tmpPeerDeviceId, _tmpPeerDisplayName, _tmpPeerIp, _tmpPeerPort, _tmpPeerPublicKey, _tmpIsVerified, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpIsOnline, _tmpContactStatus, _tmpAutoAcceptFiles);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                }
            }

            protected void finalize() {
                _statement.release();
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.ConversationDao
    public Object getConversationSync(final String peerDeviceId, final Continuation<? super ConversationEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM conversations WHERE peerDeviceId = ? LIMIT 1", 1);
        _statement.bindString(1, peerDeviceId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<ConversationEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.ConversationDao_Impl.17
            final /* synthetic */ ConversationDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public ConversationEntity call() throws Exception {
                ConversationEntity _result;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfPeerDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDeviceId");
                    int _cursorIndexOfPeerDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDisplayName");
                    int _cursorIndexOfPeerIp = CursorUtil.getColumnIndexOrThrow(_cursor, "peerIp");
                    int _cursorIndexOfPeerPort = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPort");
                    int _cursorIndexOfPeerPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "peerPublicKey");
                    int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
                    int _cursorIndexOfContactStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "contactStatus");
                    int _cursorIndexOfAutoAcceptFiles = CursorUtil.getColumnIndexOrThrow(_cursor, "autoAcceptFiles");
                    if (_cursor.moveToFirst()) {
                        String _tmpPeerDeviceId = _cursor.getString(_cursorIndexOfPeerDeviceId);
                        String _tmpPeerDisplayName = _cursor.getString(_cursorIndexOfPeerDisplayName);
                        String _tmpPeerIp = _cursor.getString(_cursorIndexOfPeerIp);
                        int _tmpPeerPort = _cursor.getInt(_cursorIndexOfPeerPort);
                        String _tmpPeerPublicKey = _cursor.getString(_cursorIndexOfPeerPublicKey);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
                        boolean _tmpIsVerified = _tmp != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfIsOnline);
                        boolean _tmpIsOnline = _tmp_1 != 0;
                        String _tmpContactStatus = _cursor.getString(_cursorIndexOfContactStatus);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfAutoAcceptFiles);
                        boolean _tmpAutoAcceptFiles = _tmp_2 != 0;
                        _result = new ConversationEntity(_tmpPeerDeviceId, _tmpPeerDisplayName, _tmpPeerIp, _tmpPeerPort, _tmpPeerPublicKey, _tmpIsVerified, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpIsOnline, _tmpContactStatus, _tmpAutoAcceptFiles);
                    } else {
                        _result = null;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
