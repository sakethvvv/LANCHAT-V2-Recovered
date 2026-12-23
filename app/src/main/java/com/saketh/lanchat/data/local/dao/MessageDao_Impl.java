package com.saketh.lanchat.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.core.app.NotificationCompat;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.saketh.lanchat.data.local.entity.MessageEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class MessageDao_Impl implements MessageDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<MessageEntity> __insertionAdapterOfMessageEntity;
    private final EntityInsertionAdapter<MessageEntity> __insertionAdapterOfMessageEntity_1;
    private final SharedSQLiteStatement __preparedStmtOfClearAll;
    private final SharedSQLiteStatement __preparedStmtOfCompleteDeletion;
    private final SharedSQLiteStatement __preparedStmtOfDeleteIncomingMessagesForConversation;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMessageForMe;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMessagesForConversation;
    private final SharedSQLiteStatement __preparedStmtOfFailUnconfirmedOutgoingMessages;
    private final SharedSQLiteStatement __preparedStmtOfHideMessageForMe;
    private final SharedSQLiteStatement __preparedStmtOfMarkDeletedForEveryone;
    private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;
    private final SharedSQLiteStatement __preparedStmtOfUpdateStatusUnlessDelivered;

    public MessageDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfMessageEntity = new EntityInsertionAdapter<MessageEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `messages` (`id`,`conversationId`,`senderDeviceId`,`isOutgoing`,`text`,`timestamp`,`status`,`type`,`fileTransferId`,`deletedForEveryone`,`hiddenForMe`,`deletePending`,`deletionRequestId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, MessageEntity messageEntity) {
                supportSQLiteStatement.bindString(1, messageEntity.getId());
                supportSQLiteStatement.bindString(2, messageEntity.getConversationId());
                supportSQLiteStatement.bindString(3, messageEntity.getSenderDeviceId());
                supportSQLiteStatement.bindLong(4, messageEntity.isOutgoing() ? 1L : 0L);
                supportSQLiteStatement.bindString(5, messageEntity.getText());
                supportSQLiteStatement.bindLong(6, messageEntity.getTimestamp());
                supportSQLiteStatement.bindString(7, messageEntity.getStatus());
                supportSQLiteStatement.bindString(8, messageEntity.getType());
                if (messageEntity.getFileTransferId() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, messageEntity.getFileTransferId());
                }
                supportSQLiteStatement.bindLong(10, messageEntity.getDeletedForEveryone() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, messageEntity.getHiddenForMe() ? 1L : 0L);
                supportSQLiteStatement.bindLong(12, messageEntity.getDeletePending() ? 1L : 0L);
                if (messageEntity.getDeletionRequestId() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, messageEntity.getDeletionRequestId());
                }
            }
        };
        this.__insertionAdapterOfMessageEntity_1 = new EntityInsertionAdapter<MessageEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `messages` (`id`,`conversationId`,`senderDeviceId`,`isOutgoing`,`text`,`timestamp`,`status`,`type`,`fileTransferId`,`deletedForEveryone`,`hiddenForMe`,`deletePending`,`deletionRequestId`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, MessageEntity messageEntity) {
                supportSQLiteStatement.bindString(1, messageEntity.getId());
                supportSQLiteStatement.bindString(2, messageEntity.getConversationId());
                supportSQLiteStatement.bindString(3, messageEntity.getSenderDeviceId());
                supportSQLiteStatement.bindLong(4, messageEntity.isOutgoing() ? 1L : 0L);
                supportSQLiteStatement.bindString(5, messageEntity.getText());
                supportSQLiteStatement.bindLong(6, messageEntity.getTimestamp());
                supportSQLiteStatement.bindString(7, messageEntity.getStatus());
                supportSQLiteStatement.bindString(8, messageEntity.getType());
                if (messageEntity.getFileTransferId() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, messageEntity.getFileTransferId());
                }
                supportSQLiteStatement.bindLong(10, messageEntity.getDeletedForEveryone() ? 1L : 0L);
                supportSQLiteStatement.bindLong(11, messageEntity.getHiddenForMe() ? 1L : 0L);
                supportSQLiteStatement.bindLong(12, messageEntity.getDeletePending() ? 1L : 0L);
                if (messageEntity.getDeletionRequestId() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, messageEntity.getDeletionRequestId());
                }
            }
        };
        this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET status = ? WHERE id = ?";
            }
        };
        this.__preparedStmtOfUpdateStatusUnlessDelivered = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET status = ? WHERE id = ? AND status != 'DELIVERED'";
            }
        };
        this.__preparedStmtOfMarkDeletedForEveryone = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET text = 'This message was deleted', deletedForEveryone = 1, deletePending = ?, deletionRequestId = ? WHERE id = ? AND conversationId = ?";
            }
        };
        this.__preparedStmtOfHideMessageForMe = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET hiddenForMe = 1 WHERE id = ? AND conversationId = ?";
            }
        };
        this.__preparedStmtOfCompleteDeletion = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET deletePending = 0 WHERE id = ? AND deletionRequestId = ?";
            }
        };
        this.__preparedStmtOfDeleteMessageForMe = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages WHERE id = ? AND conversationId = ?";
            }
        };
        this.__preparedStmtOfFailUnconfirmedOutgoingMessages = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE messages SET status = 'FAILED' WHERE conversationId = ? AND isOutgoing = 1 AND status != 'DELIVERED'";
            }
        };
        this.__preparedStmtOfDeleteMessagesForConversation = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages WHERE conversationId = ?";
            }
        };
        this.__preparedStmtOfDeleteIncomingMessagesForConversation = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages WHERE conversationId = ? AND isOutgoing = 0";
            }
        };
        this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.12
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM messages";
            }
        };
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object insertMessage(final MessageEntity message, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.13
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__insertionAdapterOfMessageEntity.insert(message);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object insertMessageIfAbsent(final MessageEntity message, final Continuation<? super Long> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Long>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.14
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Long call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    Long _result = Long.valueOf(this.this$0.__insertionAdapterOfMessageEntity_1.insertAndReturnId(message));
                    this.this$0.__db.setTransactionSuccessful();
                    return _result;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object updateStatus(final String messageId, final String status, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.15
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateStatus.acquire();
                _stmt.bindString(1, status);
                _stmt.bindString(2, messageId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateStatus.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateStatus.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object updateStatusUnlessDelivered(final String messageId, final String status, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.16
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateStatusUnlessDelivered.acquire();
                _stmt.bindString(1, status);
                _stmt.bindString(2, messageId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateStatusUnlessDelivered.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateStatusUnlessDelivered.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object markDeletedForEveryone(final String conversationId, final String messageId, final boolean pending, final String requestId, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.17
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement supportSQLiteStatementAcquire = this.this$0.__preparedStmtOfMarkDeletedForEveryone.acquire();
                supportSQLiteStatementAcquire.bindLong(1, pending ? 1L : 0L);
                if (requestId != null) {
                    supportSQLiteStatementAcquire.bindString(2, requestId);
                } else {
                    supportSQLiteStatementAcquire.bindNull(2);
                }
                supportSQLiteStatementAcquire.bindString(3, messageId);
                supportSQLiteStatementAcquire.bindString(4, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        Integer numValueOf = Integer.valueOf(supportSQLiteStatementAcquire.executeUpdateDelete());
                        this.this$0.__db.setTransactionSuccessful();
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfMarkDeletedForEveryone.release(supportSQLiteStatementAcquire);
                        return numValueOf;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfMarkDeletedForEveryone.release(supportSQLiteStatementAcquire);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object hideMessageForMe(final String conversationId, final String messageId, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.18
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfHideMessageForMe.acquire();
                _stmt.bindString(1, messageId);
                _stmt.bindString(2, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        this.this$0.__db.setTransactionSuccessful();
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfHideMessageForMe.release(_stmt);
                        return _result;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfHideMessageForMe.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object completeDeletion(final String messageId, final String requestId, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.19
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfCompleteDeletion.acquire();
                _stmt.bindString(1, messageId);
                _stmt.bindString(2, requestId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        this.this$0.__db.setTransactionSuccessful();
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfCompleteDeletion.release(_stmt);
                        return _result;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfCompleteDeletion.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object deleteMessageForMe(final String conversationId, final String messageId, final Continuation<? super Integer> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.20
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteMessageForMe.acquire();
                _stmt.bindString(1, messageId);
                _stmt.bindString(2, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        Integer _result = Integer.valueOf(_stmt.executeUpdateDelete());
                        this.this$0.__db.setTransactionSuccessful();
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteMessageForMe.release(_stmt);
                        return _result;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteMessageForMe.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object failUnconfirmedOutgoingMessages(final String conversationId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.21
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfFailUnconfirmedOutgoingMessages.acquire();
                _stmt.bindString(1, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfFailUnconfirmedOutgoingMessages.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfFailUnconfirmedOutgoingMessages.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object deleteMessagesForConversation(final String conversationId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.22
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteMessagesForConversation.acquire();
                _stmt.bindString(1, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteMessagesForConversation.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteMessagesForConversation.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object deleteIncomingMessagesForConversation(final String conversationId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.23
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteIncomingMessagesForConversation.acquire();
                _stmt.bindString(1, conversationId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteIncomingMessagesForConversation.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteIncomingMessagesForConversation.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object clearAll(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.24
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = MessageDao_Impl.this.__preparedStmtOfClearAll.acquire();
                try {
                    MessageDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        MessageDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        MessageDao_Impl.this.__db.endTransaction();
                        MessageDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        MessageDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    MessageDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Flow<List<MessageEntity>> getMessagesForConversation(final String conversationId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE conversationId = ? AND hiddenForMe = 0 ORDER BY timestamp ASC", 1);
        _statement.bindString(1, conversationId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"messages"}, new Callable<List<MessageEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.25
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    List<MessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        String _tmpText = _cursor.getString(_cursorIndexOfText);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        String _tmpType = _cursor.getString(_cursorIndexOfType);
                        if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                            _tmpFileTransferId = null;
                        } else {
                            String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                            _tmpFileTransferId = _tmpFileTransferId2;
                        }
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                        boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                        boolean _tmpHiddenForMe = _tmp_2 != 0;
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                        boolean _tmpDeletePending = _tmp_3 != 0;
                        if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                            _tmpDeletionRequestId = null;
                        } else {
                            String _tmpDeletionRequestId2 = _cursor.getString(_cursorIndexOfDeletionRequestId);
                            _tmpDeletionRequestId = _tmpDeletionRequestId2;
                        }
                        MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        _result.add(_item);
                        _cursorIndexOfId = _cursorIndexOfId2;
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

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object getLatestVisibleMessage(final String conversationId, final Continuation<? super MessageEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE conversationId = ? AND hiddenForMe = 0 ORDER BY timestamp DESC LIMIT 1", 1);
        _statement.bindString(1, conversationId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<MessageEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.26
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MessageEntity call() throws Exception {
                MessageEntity _result;
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        String _tmpText = _cursor.getString(_cursorIndexOfText);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        String _tmpType = _cursor.getString(_cursorIndexOfType);
                        if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                            _tmpFileTransferId = null;
                        } else {
                            String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                            _tmpFileTransferId = _tmpFileTransferId2;
                        }
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                        boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                        boolean _tmpHiddenForMe = _tmp_2 != 0;
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                        boolean _tmpDeletePending = _tmp_3 != 0;
                        if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                            _tmpDeletionRequestId = null;
                        } else {
                            _tmpDeletionRequestId = _cursor.getString(_cursorIndexOfDeletionRequestId);
                        }
                        _result = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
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

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object getMessage(final String messageId, final Continuation<? super MessageEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE id = ? LIMIT 1", 1);
        _statement.bindString(1, messageId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<MessageEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.27
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public MessageEntity call() throws Exception {
                MessageEntity _result;
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    if (_cursor.moveToFirst()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        String _tmpText = _cursor.getString(_cursorIndexOfText);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        String _tmpType = _cursor.getString(_cursorIndexOfType);
                        if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                            _tmpFileTransferId = null;
                        } else {
                            String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                            _tmpFileTransferId = _tmpFileTransferId2;
                        }
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                        boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                        boolean _tmpHiddenForMe = _tmp_2 != 0;
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                        boolean _tmpDeletePending = _tmp_3 != 0;
                        if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                            _tmpDeletionRequestId = null;
                        } else {
                            _tmpDeletionRequestId = _cursor.getString(_cursorIndexOfDeletionRequestId);
                        }
                        _result = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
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

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object getUnconfirmedOutgoingMessages(final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE isOutgoing = 1 AND deletedForEveryone = 0 AND status IN ('QUEUED', 'SENDING', 'SENT', 'FAILED') ORDER BY timestamp ASC LIMIT 100", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.28
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass28 anonymousClass28;
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    try {
                        List<MessageEntity> _result = new ArrayList<>(_cursor.getCount());
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                            String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                            int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                            boolean _tmpIsOutgoing = _tmp != 0;
                            String _tmpText = _cursor.getString(_cursorIndexOfText);
                            long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                            String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                            String _tmpType = _cursor.getString(_cursorIndexOfType);
                            if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                                _tmpFileTransferId = null;
                            } else {
                                String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                                _tmpFileTransferId = _tmpFileTransferId2;
                            }
                            int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                            boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                            int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                            boolean _tmpHiddenForMe = _tmp_2 != 0;
                            int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                            boolean _tmpDeletePending = _tmp_3 != 0;
                            if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                                _tmpDeletionRequestId = null;
                            } else {
                                String _tmpDeletionRequestId2 = _cursor.getString(_cursorIndexOfDeletionRequestId);
                                _tmpDeletionRequestId = _tmpDeletionRequestId2;
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _result.add(_item);
                            _cursorIndexOfId = _cursorIndexOfId2;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass28 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass28 = this;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object getPendingDeletions(final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE isOutgoing = 1 AND deletedForEveryone = 1 AND deletePending = 1 ORDER BY timestamp ASC LIMIT 100", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.29
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass29 anonymousClass29;
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    try {
                        List<MessageEntity> _result = new ArrayList<>(_cursor.getCount());
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                            String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                            int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                            boolean _tmpIsOutgoing = _tmp != 0;
                            String _tmpText = _cursor.getString(_cursorIndexOfText);
                            long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                            String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                            String _tmpType = _cursor.getString(_cursorIndexOfType);
                            if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                                _tmpFileTransferId = null;
                            } else {
                                String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                                _tmpFileTransferId = _tmpFileTransferId2;
                            }
                            int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                            boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                            int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                            boolean _tmpHiddenForMe = _tmp_2 != 0;
                            int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                            boolean _tmpDeletePending = _tmp_3 != 0;
                            if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                                _tmpDeletionRequestId = null;
                            } else {
                                String _tmpDeletionRequestId2 = _cursor.getString(_cursorIndexOfDeletionRequestId);
                                _tmpDeletionRequestId = _tmpDeletionRequestId2;
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _result.add(_item);
                            _cursorIndexOfId = _cursorIndexOfId2;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass29 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass29 = this;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object hasOutgoingMessage(final String conversationId, final Continuation<? super Boolean> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT EXISTS(SELECT 1 FROM messages WHERE conversationId = ? AND isOutgoing = 1 LIMIT 1)", 1);
        _statement.bindString(1, conversationId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Boolean>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.30
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Boolean call() throws Exception {
                Boolean _result;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    if (_cursor.moveToFirst()) {
                        int _tmp = _cursor.getInt(0);
                        _result = Boolean.valueOf(_tmp != 0);
                    } else {
                        _result = false;
                    }
                    return _result;
                } finally {
                    _cursor.close();
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Flow<List<MessageEntity>> searchMessages(final String query) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE text LIKE '%' || ? || '%' ORDER BY timestamp DESC", 1);
        _statement.bindString(1, query);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"messages"}, new Callable<List<MessageEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.31
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    List<MessageEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpId = _cursor.getString(_cursorIndexOfId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        String _tmpText = _cursor.getString(_cursorIndexOfText);
                        long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        String _tmpType = _cursor.getString(_cursorIndexOfType);
                        if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                            _tmpFileTransferId = null;
                        } else {
                            String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                            _tmpFileTransferId = _tmpFileTransferId2;
                        }
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                        boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                        boolean _tmpHiddenForMe = _tmp_2 != 0;
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                        boolean _tmpDeletePending = _tmp_3 != 0;
                        if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                            _tmpDeletionRequestId = null;
                        } else {
                            String _tmpDeletionRequestId2 = _cursor.getString(_cursorIndexOfDeletionRequestId);
                            _tmpDeletionRequestId = _tmpDeletionRequestId2;
                        }
                        MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
                        int _cursorIndexOfId2 = _cursorIndexOfId;
                        _result.add(_item);
                        _cursorIndexOfId = _cursorIndexOfId2;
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

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Object getUnacknowledgedIncomingMessages(final String conversationId, final Continuation<? super List<MessageEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM messages WHERE conversationId = ? AND isOutgoing = 0 AND status != 'DELIVERED'", 1);
        _statement.bindString(1, conversationId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<MessageEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.32
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<MessageEntity> call() throws Exception {
                AnonymousClass32 anonymousClass32;
                String _tmpFileTransferId;
                String _tmpDeletionRequestId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfSenderDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "senderDeviceId");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfText = CursorUtil.getColumnIndexOrThrow(_cursor, "text");
                    int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
                    int _cursorIndexOfFileTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "fileTransferId");
                    int _cursorIndexOfDeletedForEveryone = CursorUtil.getColumnIndexOrThrow(_cursor, "deletedForEveryone");
                    int _cursorIndexOfHiddenForMe = CursorUtil.getColumnIndexOrThrow(_cursor, "hiddenForMe");
                    int _cursorIndexOfDeletePending = CursorUtil.getColumnIndexOrThrow(_cursor, "deletePending");
                    int _cursorIndexOfDeletionRequestId = CursorUtil.getColumnIndexOrThrow(_cursor, "deletionRequestId");
                    try {
                        List<MessageEntity> _result = new ArrayList<>(_cursor.getCount());
                        while (_cursor.moveToNext()) {
                            String _tmpId = _cursor.getString(_cursorIndexOfId);
                            String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                            String _tmpSenderDeviceId = _cursor.getString(_cursorIndexOfSenderDeviceId);
                            int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                            boolean _tmpIsOutgoing = _tmp != 0;
                            String _tmpText = _cursor.getString(_cursorIndexOfText);
                            long _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
                            String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                            String _tmpType = _cursor.getString(_cursorIndexOfType);
                            if (_cursor.isNull(_cursorIndexOfFileTransferId)) {
                                _tmpFileTransferId = null;
                            } else {
                                String _tmpFileTransferId2 = _cursor.getString(_cursorIndexOfFileTransferId);
                                _tmpFileTransferId = _tmpFileTransferId2;
                            }
                            int _tmp_1 = _cursor.getInt(_cursorIndexOfDeletedForEveryone);
                            boolean _tmpDeletedForEveryone = _tmp_1 != 0;
                            int _tmp_2 = _cursor.getInt(_cursorIndexOfHiddenForMe);
                            boolean _tmpHiddenForMe = _tmp_2 != 0;
                            int _tmp_3 = _cursor.getInt(_cursorIndexOfDeletePending);
                            boolean _tmpDeletePending = _tmp_3 != 0;
                            if (_cursor.isNull(_cursorIndexOfDeletionRequestId)) {
                                _tmpDeletionRequestId = null;
                            } else {
                                String _tmpDeletionRequestId2 = _cursor.getString(_cursorIndexOfDeletionRequestId);
                                _tmpDeletionRequestId = _tmpDeletionRequestId2;
                            }
                            MessageEntity _item = new MessageEntity(_tmpId, _tmpConversationId, _tmpSenderDeviceId, _tmpIsOutgoing, _tmpText, _tmpTimestamp, _tmpStatus, _tmpType, _tmpFileTransferId, _tmpDeletedForEveryone, _tmpHiddenForMe, _tmpDeletePending, _tmpDeletionRequestId);
                            int _cursorIndexOfId2 = _cursorIndexOfId;
                            _result.add(_item);
                            _cursorIndexOfId = _cursorIndexOfId2;
                        }
                        _cursor.close();
                        _statement.release();
                        return _result;
                    } catch (Throwable th) {
                        th = th;
                        anonymousClass32 = this;
                        _cursor.close();
                        _statement.release();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    anonymousClass32 = this;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.MessageDao
    public Flow<Integer> getTotalMessageCount() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM messages", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"messages"}, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.MessageDao_Impl.33
            final /* synthetic */ MessageDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                Integer _result;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    if (_cursor.moveToFirst()) {
                        int _tmp = _cursor.getInt(0);
                        _result = Integer.valueOf(_tmp);
                    } else {
                        _result = 0;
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

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
