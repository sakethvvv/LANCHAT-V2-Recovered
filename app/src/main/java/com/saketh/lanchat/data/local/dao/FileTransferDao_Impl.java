package com.saketh.lanchat.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.core.app.NotificationCompat;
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
import com.saketh.lanchat.data.local.entity.FileTransferEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class FileTransferDao_Impl implements FileTransferDao {
    private final RoomDatabase __db;
    private final SharedSQLiteStatement __preparedStmtOfClearAll;
    private final SharedSQLiteStatement __preparedStmtOfUpdateProgress;
    private final SharedSQLiteStatement __preparedStmtOfUpdateStatus;
    private final EntityUpsertionAdapter<FileTransferEntity> __upsertionAdapterOfFileTransferEntity;

    public FileTransferDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__preparedStmtOfUpdateProgress = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE file_transfers SET bytesTransferred = ?, status = ? WHERE transferId = ?";
            }
        };
        this.__preparedStmtOfUpdateStatus = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE file_transfers SET status = ?, localUri = ?, errorMessage = ? WHERE transferId = ?";
            }
        };
        this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM file_transfers";
            }
        };
        this.__upsertionAdapterOfFileTransferEntity = new EntityUpsertionAdapter<>(new EntityInsertionAdapter<FileTransferEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT INTO `file_transfers` (`transferId`,`conversationId`,`fileName`,`fileSize`,`mimeType`,`sha256`,`localUri`,`isOutgoing`,`bytesTransferred`,`status`,`errorMessage`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, FileTransferEntity fileTransferEntity) {
                supportSQLiteStatement.bindString(1, fileTransferEntity.getTransferId());
                supportSQLiteStatement.bindString(2, fileTransferEntity.getConversationId());
                supportSQLiteStatement.bindString(3, fileTransferEntity.getFileName());
                supportSQLiteStatement.bindLong(4, fileTransferEntity.getFileSize());
                supportSQLiteStatement.bindString(5, fileTransferEntity.getMimeType());
                supportSQLiteStatement.bindString(6, fileTransferEntity.getSha256());
                if (fileTransferEntity.getLocalUri() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, fileTransferEntity.getLocalUri());
                }
                supportSQLiteStatement.bindLong(8, fileTransferEntity.isOutgoing() ? 1L : 0L);
                supportSQLiteStatement.bindLong(9, fileTransferEntity.getBytesTransferred());
                supportSQLiteStatement.bindString(10, fileTransferEntity.getStatus());
                if (fileTransferEntity.getErrorMessage() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, fileTransferEntity.getErrorMessage());
                }
            }
        }, new EntityDeletionOrUpdateAdapter<FileTransferEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.5
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE `file_transfers` SET `transferId` = ?,`conversationId` = ?,`fileName` = ?,`fileSize` = ?,`mimeType` = ?,`sha256` = ?,`localUri` = ?,`isOutgoing` = ?,`bytesTransferred` = ?,`status` = ?,`errorMessage` = ? WHERE `transferId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, FileTransferEntity fileTransferEntity) {
                supportSQLiteStatement.bindString(1, fileTransferEntity.getTransferId());
                supportSQLiteStatement.bindString(2, fileTransferEntity.getConversationId());
                supportSQLiteStatement.bindString(3, fileTransferEntity.getFileName());
                supportSQLiteStatement.bindLong(4, fileTransferEntity.getFileSize());
                supportSQLiteStatement.bindString(5, fileTransferEntity.getMimeType());
                supportSQLiteStatement.bindString(6, fileTransferEntity.getSha256());
                if (fileTransferEntity.getLocalUri() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, fileTransferEntity.getLocalUri());
                }
                supportSQLiteStatement.bindLong(8, fileTransferEntity.isOutgoing() ? 1L : 0L);
                supportSQLiteStatement.bindLong(9, fileTransferEntity.getBytesTransferred());
                supportSQLiteStatement.bindString(10, fileTransferEntity.getStatus());
                if (fileTransferEntity.getErrorMessage() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, fileTransferEntity.getErrorMessage());
                }
                supportSQLiteStatement.bindString(12, fileTransferEntity.getTransferId());
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Object updateProgress(final String transferId, final long bytesTransferred, final String status, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.6
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateProgress.acquire();
                _stmt.bindLong(1, bytesTransferred);
                _stmt.bindString(2, status);
                _stmt.bindString(3, transferId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateProgress.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateProgress.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Object updateStatus(final String transferId, final String status, final String localUri, final String errorMessage, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.7
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateStatus.acquire();
                _stmt.bindString(1, status);
                if (localUri != null) {
                    _stmt.bindString(2, localUri);
                } else {
                    _stmt.bindNull(2);
                }
                if (errorMessage != null) {
                    _stmt.bindString(3, errorMessage);
                } else {
                    _stmt.bindNull(3);
                }
                _stmt.bindString(4, transferId);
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

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Object clearAll(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.8
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = FileTransferDao_Impl.this.__preparedStmtOfClearAll.acquire();
                try {
                    FileTransferDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        FileTransferDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        FileTransferDao_Impl.this.__db.endTransaction();
                        FileTransferDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        FileTransferDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    FileTransferDao_Impl.this.__preparedStmtOfClearAll.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Object upsertTransfer(final FileTransferEntity transfer, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.9
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfFileTransferEntity.upsert(transfer);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Flow<FileTransferEntity> getTransfer(final String transferId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM file_transfers WHERE transferId = ? LIMIT 1", 1);
        _statement.bindString(1, transferId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"file_transfers"}, new Callable<FileTransferEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.10
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FileTransferEntity call() throws Exception {
                FileTransferEntity _result;
                String _tmpLocalUri;
                String _tmpErrorMessage;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "transferId");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
                    int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
                    int _cursorIndexOfMimeType = CursorUtil.getColumnIndexOrThrow(_cursor, "mimeType");
                    int _cursorIndexOfSha256 = CursorUtil.getColumnIndexOrThrow(_cursor, "sha256");
                    int _cursorIndexOfLocalUri = CursorUtil.getColumnIndexOrThrow(_cursor, "localUri");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfBytesTransferred = CursorUtil.getColumnIndexOrThrow(_cursor, "bytesTransferred");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
                    if (_cursor.moveToFirst()) {
                        String _tmpTransferId = _cursor.getString(_cursorIndexOfTransferId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
                        long _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
                        String _tmpMimeType = _cursor.getString(_cursorIndexOfMimeType);
                        String _tmpSha256 = _cursor.getString(_cursorIndexOfSha256);
                        if (_cursor.isNull(_cursorIndexOfLocalUri)) {
                            _tmpLocalUri = null;
                        } else {
                            _tmpLocalUri = _cursor.getString(_cursorIndexOfLocalUri);
                        }
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        long _tmpBytesTransferred = _cursor.getLong(_cursorIndexOfBytesTransferred);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
                            _tmpErrorMessage = null;
                        } else {
                            _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
                        }
                        _result = new FileTransferEntity(_tmpTransferId, _tmpConversationId, _tmpFileName, _tmpFileSize, _tmpMimeType, _tmpSha256, _tmpLocalUri, _tmpIsOutgoing, _tmpBytesTransferred, _tmpStatus, _tmpErrorMessage);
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

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Object getTransferSync(final String transferId, final Continuation<? super FileTransferEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM file_transfers WHERE transferId = ? LIMIT 1", 1);
        _statement.bindString(1, transferId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<FileTransferEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.11
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public FileTransferEntity call() throws Exception {
                FileTransferEntity _result;
                String _tmpLocalUri;
                String _tmpErrorMessage;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "transferId");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
                    int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
                    int _cursorIndexOfMimeType = CursorUtil.getColumnIndexOrThrow(_cursor, "mimeType");
                    int _cursorIndexOfSha256 = CursorUtil.getColumnIndexOrThrow(_cursor, "sha256");
                    int _cursorIndexOfLocalUri = CursorUtil.getColumnIndexOrThrow(_cursor, "localUri");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfBytesTransferred = CursorUtil.getColumnIndexOrThrow(_cursor, "bytesTransferred");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
                    if (_cursor.moveToFirst()) {
                        String _tmpTransferId = _cursor.getString(_cursorIndexOfTransferId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
                        long _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
                        String _tmpMimeType = _cursor.getString(_cursorIndexOfMimeType);
                        String _tmpSha256 = _cursor.getString(_cursorIndexOfSha256);
                        if (_cursor.isNull(_cursorIndexOfLocalUri)) {
                            _tmpLocalUri = null;
                        } else {
                            _tmpLocalUri = _cursor.getString(_cursorIndexOfLocalUri);
                        }
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0;
                        long _tmpBytesTransferred = _cursor.getLong(_cursorIndexOfBytesTransferred);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
                            _tmpErrorMessage = null;
                        } else {
                            _tmpErrorMessage = _cursor.getString(_cursorIndexOfErrorMessage);
                        }
                        _result = new FileTransferEntity(_tmpTransferId, _tmpConversationId, _tmpFileName, _tmpFileSize, _tmpMimeType, _tmpSha256, _tmpLocalUri, _tmpIsOutgoing, _tmpBytesTransferred, _tmpStatus, _tmpErrorMessage);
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

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Flow<List<FileTransferEntity>> getTransfersForConversation(final String conversationId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM file_transfers WHERE conversationId = ? ORDER BY transferId DESC", 1);
        _statement.bindString(1, conversationId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"file_transfers"}, new Callable<List<FileTransferEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.12
            final /* synthetic */ FileTransferDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<FileTransferEntity> call() throws Exception {
                String _tmpLocalUri;
                String _tmpErrorMessage;
                boolean z = false;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfTransferId = CursorUtil.getColumnIndexOrThrow(_cursor, "transferId");
                    int _cursorIndexOfConversationId = CursorUtil.getColumnIndexOrThrow(_cursor, "conversationId");
                    int _cursorIndexOfFileName = CursorUtil.getColumnIndexOrThrow(_cursor, "fileName");
                    int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
                    int _cursorIndexOfMimeType = CursorUtil.getColumnIndexOrThrow(_cursor, "mimeType");
                    int _cursorIndexOfSha256 = CursorUtil.getColumnIndexOrThrow(_cursor, "sha256");
                    int _cursorIndexOfLocalUri = CursorUtil.getColumnIndexOrThrow(_cursor, "localUri");
                    int _cursorIndexOfIsOutgoing = CursorUtil.getColumnIndexOrThrow(_cursor, "isOutgoing");
                    int _cursorIndexOfBytesTransferred = CursorUtil.getColumnIndexOrThrow(_cursor, "bytesTransferred");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfErrorMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "errorMessage");
                    List<FileTransferEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpTransferId = _cursor.getString(_cursorIndexOfTransferId);
                        String _tmpConversationId = _cursor.getString(_cursorIndexOfConversationId);
                        String _tmpFileName = _cursor.getString(_cursorIndexOfFileName);
                        long _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
                        String _tmpMimeType = _cursor.getString(_cursorIndexOfMimeType);
                        String _tmpSha256 = _cursor.getString(_cursorIndexOfSha256);
                        if (_cursor.isNull(_cursorIndexOfLocalUri)) {
                            _tmpLocalUri = null;
                        } else {
                            _tmpLocalUri = _cursor.getString(_cursorIndexOfLocalUri);
                        }
                        int _tmp = _cursor.getInt(_cursorIndexOfIsOutgoing);
                        boolean _tmpIsOutgoing = _tmp != 0 ? true : z;
                        long _tmpBytesTransferred = _cursor.getLong(_cursorIndexOfBytesTransferred);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        if (_cursor.isNull(_cursorIndexOfErrorMessage)) {
                            _tmpErrorMessage = null;
                        } else {
                            String _tmpErrorMessage2 = _cursor.getString(_cursorIndexOfErrorMessage);
                            _tmpErrorMessage = _tmpErrorMessage2;
                        }
                        FileTransferEntity _item = new FileTransferEntity(_tmpTransferId, _tmpConversationId, _tmpFileName, _tmpFileSize, _tmpMimeType, _tmpSha256, _tmpLocalUri, _tmpIsOutgoing, _tmpBytesTransferred, _tmpStatus, _tmpErrorMessage);
                        _result.add(_item);
                        z = false;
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

    @Override // com.saketh.lanchat.data.local.dao.FileTransferDao
    public Flow<Integer> getTotalTransferCount() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM file_transfers", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"file_transfers"}, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.FileTransferDao_Impl.13
            final /* synthetic */ FileTransferDao_Impl this$0;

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
