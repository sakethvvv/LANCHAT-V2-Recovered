package com.saketh.lanchat.data.local.dao;

import android.database.Cursor;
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
import com.saketh.lanchat.data.local.entity.CallLogEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class CallLogDao_Impl implements CallLogDao {
    private final RoomDatabase __db;
    private final SharedSQLiteStatement __preparedStmtOfDelete;
    private final SharedSQLiteStatement __preparedStmtOfFinishInterruptedCalls;
    private final EntityUpsertionAdapter<CallLogEntity> __upsertionAdapterOfCallLogEntity;

    public CallLogDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__preparedStmtOfFinishInterruptedCalls = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE call_logs SET status = CASE WHEN direction = 'INCOMING' THEN 'MISSED' ELSE 'NO_ANSWER' END, endedAt = ? WHERE status IN ('RINGING', 'ACTIVE')";
            }
        };
        this.__preparedStmtOfDelete = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM call_logs WHERE callId = ?";
            }
        };
        this.__upsertionAdapterOfCallLogEntity = new EntityUpsertionAdapter<>(new EntityInsertionAdapter<CallLogEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT INTO `call_logs` (`callId`,`peerDeviceId`,`peerDisplayName`,`direction`,`startedAt`,`answeredAt`,`endedAt`,`durationMillis`,`status`,`bytesSent`,`bytesReceived`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final CallLogEntity entity) {
                statement.bindString(1, entity.getCallId());
                statement.bindString(2, entity.getPeerDeviceId());
                statement.bindString(3, entity.getPeerDisplayName());
                statement.bindString(4, entity.getDirection());
                statement.bindLong(5, entity.getStartedAt());
                if (entity.getAnsweredAt() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindLong(6, entity.getAnsweredAt().longValue());
                }
                if (entity.getEndedAt() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getEndedAt().longValue());
                }
                statement.bindLong(8, entity.getDurationMillis());
                statement.bindString(9, entity.getStatus());
                statement.bindLong(10, entity.getBytesSent());
                statement.bindLong(11, entity.getBytesReceived());
            }
        }, new EntityDeletionOrUpdateAdapter<CallLogEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.4
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE `call_logs` SET `callId` = ?,`peerDeviceId` = ?,`peerDisplayName` = ?,`direction` = ?,`startedAt` = ?,`answeredAt` = ?,`endedAt` = ?,`durationMillis` = ?,`status` = ?,`bytesSent` = ?,`bytesReceived` = ? WHERE `callId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final CallLogEntity entity) {
                statement.bindString(1, entity.getCallId());
                statement.bindString(2, entity.getPeerDeviceId());
                statement.bindString(3, entity.getPeerDisplayName());
                statement.bindString(4, entity.getDirection());
                statement.bindLong(5, entity.getStartedAt());
                if (entity.getAnsweredAt() == null) {
                    statement.bindNull(6);
                } else {
                    statement.bindLong(6, entity.getAnsweredAt().longValue());
                }
                if (entity.getEndedAt() == null) {
                    statement.bindNull(7);
                } else {
                    statement.bindLong(7, entity.getEndedAt().longValue());
                }
                statement.bindLong(8, entity.getDurationMillis());
                statement.bindString(9, entity.getStatus());
                statement.bindLong(10, entity.getBytesSent());
                statement.bindLong(11, entity.getBytesReceived());
                statement.bindString(12, entity.getCallId());
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.CallLogDao
    public Object finishInterruptedCalls(final long endedAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.5
            final /* synthetic */ CallLogDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfFinishInterruptedCalls.acquire();
                _stmt.bindLong(1, endedAt);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfFinishInterruptedCalls.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfFinishInterruptedCalls.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.CallLogDao
    public Object delete(final String callId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.6
            final /* synthetic */ CallLogDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDelete.acquire();
                _stmt.bindString(1, callId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDelete.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDelete.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.CallLogDao
    public Object upsert(final CallLogEntity callLog, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.7
            final /* synthetic */ CallLogDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfCallLogEntity.upsert(callLog);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.CallLogDao
    public Flow<List<CallLogEntity>> getCallHistory() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM call_logs ORDER BY startedAt DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"call_logs"}, new Callable<List<CallLogEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.CallLogDao_Impl.8
            final /* synthetic */ CallLogDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<CallLogEntity> call() throws Exception {
                Long _tmpAnsweredAt;
                Long _tmpEndedAt;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfCallId = CursorUtil.getColumnIndexOrThrow(_cursor, "callId");
                    int _cursorIndexOfPeerDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDeviceId");
                    int _cursorIndexOfPeerDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "peerDisplayName");
                    int _cursorIndexOfDirection = CursorUtil.getColumnIndexOrThrow(_cursor, "direction");
                    int _cursorIndexOfStartedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "startedAt");
                    int _cursorIndexOfAnsweredAt = CursorUtil.getColumnIndexOrThrow(_cursor, "answeredAt");
                    int _cursorIndexOfEndedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "endedAt");
                    int _cursorIndexOfDurationMillis = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMillis");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfBytesSent = CursorUtil.getColumnIndexOrThrow(_cursor, "bytesSent");
                    int _cursorIndexOfBytesReceived = CursorUtil.getColumnIndexOrThrow(_cursor, "bytesReceived");
                    List<CallLogEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpCallId = _cursor.getString(_cursorIndexOfCallId);
                        String _tmpPeerDeviceId = _cursor.getString(_cursorIndexOfPeerDeviceId);
                        String _tmpPeerDisplayName = _cursor.getString(_cursorIndexOfPeerDisplayName);
                        String _tmpDirection = _cursor.getString(_cursorIndexOfDirection);
                        long _tmpStartedAt = _cursor.getLong(_cursorIndexOfStartedAt);
                        if (_cursor.isNull(_cursorIndexOfAnsweredAt)) {
                            _tmpAnsweredAt = null;
                        } else {
                            _tmpAnsweredAt = Long.valueOf(_cursor.getLong(_cursorIndexOfAnsweredAt));
                        }
                        if (_cursor.isNull(_cursorIndexOfEndedAt)) {
                            _tmpEndedAt = null;
                        } else {
                            _tmpEndedAt = Long.valueOf(_cursor.getLong(_cursorIndexOfEndedAt));
                        }
                        long _tmpDurationMillis = _cursor.getLong(_cursorIndexOfDurationMillis);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        long _tmpBytesSent = _cursor.getLong(_cursorIndexOfBytesSent);
                        long _tmpBytesReceived = _cursor.getLong(_cursorIndexOfBytesReceived);
                        CallLogEntity _item = new CallLogEntity(_tmpCallId, _tmpPeerDeviceId, _tmpPeerDisplayName, _tmpDirection, _tmpStartedAt, _tmpAnsweredAt, _tmpEndedAt, _tmpDurationMillis, _tmpStatus, _tmpBytesSent, _tmpBytesReceived);
                        _result.add(_item);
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
