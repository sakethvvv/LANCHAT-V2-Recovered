package com.saketh.lanchat.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.autofill.HintConstants;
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
import com.saketh.lanchat.data.local.entity.GroupEntity;
import com.saketh.lanchat.data.local.entity.GroupMemberEntity;
import com.saketh.lanchat.data.local.entity.GroupMessageDeliveryEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes4.dex */
public final class GroupDao_Impl implements GroupDao {
    private final RoomDatabase __db;
    private final EntityInsertionAdapter<GroupMessageDeliveryEntity> __insertionAdapterOfGroupMessageDeliveryEntity;
    private final SharedSQLiteStatement __preparedStmtOfClearMessagePreviews;
    private final SharedSQLiteStatement __preparedStmtOfDeleteDeliveriesForGroup;
    private final SharedSQLiteStatement __preparedStmtOfDeleteGroup;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMember;
    private final SharedSQLiteStatement __preparedStmtOfDeleteMembers;
    private final SharedSQLiteStatement __preparedStmtOfQueueDeletionDeliveries;
    private final SharedSQLiteStatement __preparedStmtOfResetUnread;
    private final SharedSQLiteStatement __preparedStmtOfUpdateDeleteDelivery;
    private final SharedSQLiteStatement __preparedStmtOfUpdateDelivery;
    private final EntityUpsertionAdapter<GroupEntity> __upsertionAdapterOfGroupEntity;
    private final EntityUpsertionAdapter<GroupMemberEntity> __upsertionAdapterOfGroupMemberEntity;

    public GroupDao_Impl(final RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfGroupMessageDeliveryEntity = new EntityInsertionAdapter<GroupMessageDeliveryEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT OR IGNORE INTO `group_message_deliveries` (`messageId`,`groupId`,`recipientDeviceId`,`status`,`lastAttemptAt`) VALUES (?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final GroupMessageDeliveryEntity entity) {
                statement.bindString(1, entity.getMessageId());
                statement.bindString(2, entity.getGroupId());
                statement.bindString(3, entity.getRecipientDeviceId());
                statement.bindString(4, entity.getStatus());
                statement.bindLong(5, entity.getLastAttemptAt());
            }
        };
        this.__preparedStmtOfResetUnread = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.2
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE chat_groups SET unreadCount = 0 WHERE groupId = ?";
            }
        };
        this.__preparedStmtOfDeleteGroup = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.3
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM chat_groups WHERE groupId = ?";
            }
        };
        this.__preparedStmtOfDeleteMembers = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM group_members WHERE groupId = ?";
            }
        };
        this.__preparedStmtOfDeleteDeliveriesForGroup = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM group_message_deliveries WHERE groupId = ?";
            }
        };
        this.__preparedStmtOfQueueDeletionDeliveries = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE group_message_deliveries SET status = 'DELETE_QUEUED', lastAttemptAt = 0 WHERE messageId = ? AND status IN ('QUEUED', 'SENT', 'DELIVERED')";
            }
        };
        this.__preparedStmtOfUpdateDeleteDelivery = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.7
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE group_message_deliveries SET status = ?, lastAttemptAt = ? WHERE messageId = ? AND recipientDeviceId = ? AND status IN ('DELETE_QUEUED', 'DELETE_SENT')";
            }
        };
        this.__preparedStmtOfUpdateDelivery = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.8
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE group_message_deliveries SET status = CASE WHEN status = 'DELIVERED' THEN 'DELIVERED' ELSE ? END, lastAttemptAt = ? WHERE messageId = ? AND recipientDeviceId = ?";
            }
        };
        this.__preparedStmtOfDeleteMember = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.9
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM group_members WHERE groupId = ? AND deviceId = ?";
            }
        };
        this.__preparedStmtOfClearMessagePreviews = new SharedSQLiteStatement(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.10
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE chat_groups SET lastMessageText = '', lastMessageTimestamp = 0, unreadCount = 0";
            }
        };
        this.__upsertionAdapterOfGroupEntity = new EntityUpsertionAdapter<>(new EntityInsertionAdapter<GroupEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.11
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT INTO `chat_groups` (`groupId`,`name`,`createdByDeviceId`,`isAdmin`,`onlyAdminsCanSend`,`lastMessageText`,`lastMessageTimestamp`,`unreadCount`,`invitationPending`,`invitedByDeviceId`,`invitationId`,`invitationDeclined`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, GroupEntity groupEntity) {
                supportSQLiteStatement.bindString(1, groupEntity.getGroupId());
                supportSQLiteStatement.bindString(2, groupEntity.getName());
                supportSQLiteStatement.bindString(3, groupEntity.getCreatedByDeviceId());
                supportSQLiteStatement.bindLong(4, groupEntity.isAdmin() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, groupEntity.getOnlyAdminsCanSend() ? 1L : 0L);
                supportSQLiteStatement.bindString(6, groupEntity.getLastMessageText());
                supportSQLiteStatement.bindLong(7, groupEntity.getLastMessageTimestamp());
                supportSQLiteStatement.bindLong(8, groupEntity.getUnreadCount());
                supportSQLiteStatement.bindLong(9, groupEntity.getInvitationPending() ? 1L : 0L);
                if (groupEntity.getInvitedByDeviceId() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, groupEntity.getInvitedByDeviceId());
                }
                if (groupEntity.getInvitationId() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, groupEntity.getInvitationId());
                }
                supportSQLiteStatement.bindLong(12, groupEntity.getInvitationDeclined() ? 1L : 0L);
            }
        }, new EntityDeletionOrUpdateAdapter<GroupEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.12
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE `chat_groups` SET `groupId` = ?,`name` = ?,`createdByDeviceId` = ?,`isAdmin` = ?,`onlyAdminsCanSend` = ?,`lastMessageText` = ?,`lastMessageTimestamp` = ?,`unreadCount` = ?,`invitationPending` = ?,`invitedByDeviceId` = ?,`invitationId` = ?,`invitationDeclined` = ? WHERE `groupId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, GroupEntity groupEntity) {
                supportSQLiteStatement.bindString(1, groupEntity.getGroupId());
                supportSQLiteStatement.bindString(2, groupEntity.getName());
                supportSQLiteStatement.bindString(3, groupEntity.getCreatedByDeviceId());
                supportSQLiteStatement.bindLong(4, groupEntity.isAdmin() ? 1L : 0L);
                supportSQLiteStatement.bindLong(5, groupEntity.getOnlyAdminsCanSend() ? 1L : 0L);
                supportSQLiteStatement.bindString(6, groupEntity.getLastMessageText());
                supportSQLiteStatement.bindLong(7, groupEntity.getLastMessageTimestamp());
                supportSQLiteStatement.bindLong(8, groupEntity.getUnreadCount());
                supportSQLiteStatement.bindLong(9, groupEntity.getInvitationPending() ? 1L : 0L);
                if (groupEntity.getInvitedByDeviceId() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, groupEntity.getInvitedByDeviceId());
                }
                if (groupEntity.getInvitationId() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, groupEntity.getInvitationId());
                }
                supportSQLiteStatement.bindLong(12, groupEntity.getInvitationDeclined() ? 1L : 0L);
                supportSQLiteStatement.bindString(13, groupEntity.getGroupId());
            }
        });
        this.__upsertionAdapterOfGroupMemberEntity = new EntityUpsertionAdapter<>(new EntityInsertionAdapter<GroupMemberEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.13
            @Override // androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "INSERT INTO `group_members` (`groupId`,`deviceId`,`displayName`,`ipAddress`,`port`,`publicKey`,`role`) VALUES (?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertionAdapter
            public void bind(final SupportSQLiteStatement statement, final GroupMemberEntity entity) {
                statement.bindString(1, entity.getGroupId());
                statement.bindString(2, entity.getDeviceId());
                statement.bindString(3, entity.getDisplayName());
                statement.bindString(4, entity.getIpAddress());
                statement.bindLong(5, entity.getPort());
                statement.bindString(6, entity.getPublicKey());
                statement.bindString(7, entity.getRole());
            }
        }, new EntityDeletionOrUpdateAdapter<GroupMemberEntity>(__db) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.14
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            protected String createQuery() {
                return "UPDATE `group_members` SET `groupId` = ?,`deviceId` = ?,`displayName` = ?,`ipAddress` = ?,`port` = ?,`publicKey` = ?,`role` = ? WHERE `groupId` = ? AND `deviceId` = ?";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(final SupportSQLiteStatement statement, final GroupMemberEntity entity) {
                statement.bindString(1, entity.getGroupId());
                statement.bindString(2, entity.getDeviceId());
                statement.bindString(3, entity.getDisplayName());
                statement.bindString(4, entity.getIpAddress());
                statement.bindLong(5, entity.getPort());
                statement.bindString(6, entity.getPublicKey());
                statement.bindString(7, entity.getRole());
                statement.bindString(8, entity.getGroupId());
                statement.bindString(9, entity.getDeviceId());
            }
        });
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object insertDelivery(final GroupMessageDeliveryEntity delivery, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.15
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__insertionAdapterOfGroupMessageDeliveryEntity.insert(delivery);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object resetUnread(final String groupId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.16
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfResetUnread.acquire();
                _stmt.bindString(1, groupId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfResetUnread.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfResetUnread.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object deleteGroup(final String groupId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.17
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteGroup.acquire();
                _stmt.bindString(1, groupId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteGroup.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteGroup.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object deleteMembers(final String groupId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.18
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteMembers.acquire();
                _stmt.bindString(1, groupId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteMembers.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteMembers.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object deleteDeliveriesForGroup(final String groupId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.19
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteDeliveriesForGroup.acquire();
                _stmt.bindString(1, groupId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteDeliveriesForGroup.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteDeliveriesForGroup.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object queueDeletionDeliveries(final String messageId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.20
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfQueueDeletionDeliveries.acquire();
                _stmt.bindString(1, messageId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfQueueDeletionDeliveries.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfQueueDeletionDeliveries.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object updateDeleteDelivery(final String messageId, final String recipientDeviceId, final String status, final long attemptAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.21
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateDeleteDelivery.acquire();
                _stmt.bindString(1, status);
                _stmt.bindLong(2, attemptAt);
                _stmt.bindString(3, messageId);
                _stmt.bindString(4, recipientDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateDeleteDelivery.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateDeleteDelivery.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object updateDelivery(final String messageId, final String recipientDeviceId, final String status, final long attemptAt, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.22
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfUpdateDelivery.acquire();
                _stmt.bindString(1, status);
                _stmt.bindLong(2, attemptAt);
                _stmt.bindString(3, messageId);
                _stmt.bindString(4, recipientDeviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfUpdateDelivery.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfUpdateDelivery.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object deleteMember(final String groupId, final String deviceId, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.23
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = this.this$0.__preparedStmtOfDeleteMember.acquire();
                _stmt.bindString(1, groupId);
                _stmt.bindString(2, deviceId);
                try {
                    this.this$0.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        this.this$0.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        this.this$0.__db.endTransaction();
                        this.this$0.__preparedStmtOfDeleteMember.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        this.this$0.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    this.this$0.__preparedStmtOfDeleteMember.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object clearMessagePreviews(final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>() { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.24
            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                SupportSQLiteStatement _stmt = GroupDao_Impl.this.__preparedStmtOfClearMessagePreviews.acquire();
                try {
                    GroupDao_Impl.this.__db.beginTransaction();
                    try {
                        _stmt.executeUpdateDelete();
                        GroupDao_Impl.this.__db.setTransactionSuccessful();
                        Unit unit = Unit.INSTANCE;
                        GroupDao_Impl.this.__db.endTransaction();
                        GroupDao_Impl.this.__preparedStmtOfClearMessagePreviews.release(_stmt);
                        return unit;
                    } catch (Throwable th) {
                        GroupDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    GroupDao_Impl.this.__preparedStmtOfClearMessagePreviews.release(_stmt);
                    throw th2;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object upsertGroup(final GroupEntity group, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.25
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfGroupEntity.upsert(group);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object upsertMember(final GroupMemberEntity member, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.26
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfGroupMemberEntity.upsert(member);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object upsertMembers(final List<GroupMemberEntity> members, final Continuation<? super Unit> $completion) {
        return CoroutinesRoom.execute(this.__db, true, new Callable<Unit>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.27
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public Unit call() throws Exception {
                this.this$0.__db.beginTransaction();
                try {
                    this.this$0.__upsertionAdapterOfGroupMemberEntity.upsert((Iterable) members);
                    this.this$0.__db.setTransactionSuccessful();
                    return Unit.INSTANCE;
                } finally {
                    this.this$0.__db.endTransaction();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Flow<List<GroupEntity>> getGroups() {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM chat_groups WHERE invitationDeclined = 0 ORDER BY lastMessageTimestamp DESC", 0);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"chat_groups"}, new Callable<List<GroupEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.28
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<GroupEntity> call() throws Exception {
                String _tmpInvitedByDeviceId;
                String _tmpInvitationId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfCreatedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByDeviceId");
                    int _cursorIndexOfIsAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "isAdmin");
                    int _cursorIndexOfOnlyAdminsCanSend = CursorUtil.getColumnIndexOrThrow(_cursor, "onlyAdminsCanSend");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfInvitationPending = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationPending");
                    int _cursorIndexOfInvitedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitedByDeviceId");
                    int _cursorIndexOfInvitationId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationId");
                    int _cursorIndexOfInvitationDeclined = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationDeclined");
                    List<GroupEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpCreatedByDeviceId = _cursor.getString(_cursorIndexOfCreatedByDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsAdmin);
                        boolean _tmpIsAdmin = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfOnlyAdminsCanSend);
                        boolean _tmpOnlyAdminsCanSend = _tmp_1 != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfInvitationPending);
                        boolean _tmpInvitationPending = _tmp_2 != 0;
                        if (_cursor.isNull(_cursorIndexOfInvitedByDeviceId)) {
                            _tmpInvitedByDeviceId = null;
                        } else {
                            String _tmpInvitedByDeviceId2 = _cursor.getString(_cursorIndexOfInvitedByDeviceId);
                            _tmpInvitedByDeviceId = _tmpInvitedByDeviceId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfInvitationId)) {
                            _tmpInvitationId = null;
                        } else {
                            String _tmpInvitationId2 = _cursor.getString(_cursorIndexOfInvitationId);
                            _tmpInvitationId = _tmpInvitationId2;
                        }
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfInvitationDeclined);
                        boolean _tmpInvitationDeclined = _tmp_3 != 0;
                        GroupEntity _item = new GroupEntity(_tmpGroupId, _tmpName, _tmpCreatedByDeviceId, _tmpIsAdmin, _tmpOnlyAdminsCanSend, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpInvitationPending, _tmpInvitedByDeviceId, _tmpInvitationId, _tmpInvitationDeclined);
                        int _cursorIndexOfGroupId2 = _cursorIndexOfGroupId;
                        _result.add(_item);
                        _cursorIndexOfGroupId = _cursorIndexOfGroupId2;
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

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Flow<GroupEntity> getGroup(final String groupId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM chat_groups WHERE groupId = ? LIMIT 1", 1);
        _statement.bindString(1, groupId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"chat_groups"}, new Callable<GroupEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.29
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public GroupEntity call() throws Exception {
                GroupEntity _result;
                String _tmpInvitedByDeviceId;
                String _tmpInvitationId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfCreatedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByDeviceId");
                    int _cursorIndexOfIsAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "isAdmin");
                    int _cursorIndexOfOnlyAdminsCanSend = CursorUtil.getColumnIndexOrThrow(_cursor, "onlyAdminsCanSend");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfInvitationPending = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationPending");
                    int _cursorIndexOfInvitedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitedByDeviceId");
                    int _cursorIndexOfInvitationId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationId");
                    int _cursorIndexOfInvitationDeclined = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationDeclined");
                    if (_cursor.moveToFirst()) {
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpCreatedByDeviceId = _cursor.getString(_cursorIndexOfCreatedByDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsAdmin);
                        boolean _tmpIsAdmin = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfOnlyAdminsCanSend);
                        boolean _tmpOnlyAdminsCanSend = _tmp_1 != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfInvitationPending);
                        boolean _tmpInvitationPending = _tmp_2 != 0;
                        if (_cursor.isNull(_cursorIndexOfInvitedByDeviceId)) {
                            _tmpInvitedByDeviceId = null;
                        } else {
                            String _tmpInvitedByDeviceId2 = _cursor.getString(_cursorIndexOfInvitedByDeviceId);
                            _tmpInvitedByDeviceId = _tmpInvitedByDeviceId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfInvitationId)) {
                            _tmpInvitationId = null;
                        } else {
                            String _tmpInvitationId2 = _cursor.getString(_cursorIndexOfInvitationId);
                            _tmpInvitationId = _tmpInvitationId2;
                        }
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfInvitationDeclined);
                        boolean _tmpInvitationDeclined = _tmp_3 != 0;
                        _result = new GroupEntity(_tmpGroupId, _tmpName, _tmpCreatedByDeviceId, _tmpIsAdmin, _tmpOnlyAdminsCanSend, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpInvitationPending, _tmpInvitedByDeviceId, _tmpInvitationId, _tmpInvitationDeclined);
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

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object getGroupSync(final String groupId, final Continuation<? super GroupEntity> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM chat_groups WHERE groupId = ? LIMIT 1", 1);
        _statement.bindString(1, groupId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<GroupEntity>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.30
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public GroupEntity call() throws Exception {
                GroupEntity _result;
                String _tmpInvitedByDeviceId;
                String _tmpInvitationId;
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfName = CursorUtil.getColumnIndexOrThrow(_cursor, HintConstants.AUTOFILL_HINT_NAME);
                    int _cursorIndexOfCreatedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "createdByDeviceId");
                    int _cursorIndexOfIsAdmin = CursorUtil.getColumnIndexOrThrow(_cursor, "isAdmin");
                    int _cursorIndexOfOnlyAdminsCanSend = CursorUtil.getColumnIndexOrThrow(_cursor, "onlyAdminsCanSend");
                    int _cursorIndexOfLastMessageText = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageText");
                    int _cursorIndexOfLastMessageTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageTimestamp");
                    int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
                    int _cursorIndexOfInvitationPending = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationPending");
                    int _cursorIndexOfInvitedByDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitedByDeviceId");
                    int _cursorIndexOfInvitationId = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationId");
                    int _cursorIndexOfInvitationDeclined = CursorUtil.getColumnIndexOrThrow(_cursor, "invitationDeclined");
                    if (_cursor.moveToFirst()) {
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpName = _cursor.getString(_cursorIndexOfName);
                        String _tmpCreatedByDeviceId = _cursor.getString(_cursorIndexOfCreatedByDeviceId);
                        int _tmp = _cursor.getInt(_cursorIndexOfIsAdmin);
                        boolean _tmpIsAdmin = _tmp != 0;
                        int _tmp_1 = _cursor.getInt(_cursorIndexOfOnlyAdminsCanSend);
                        boolean _tmpOnlyAdminsCanSend = _tmp_1 != 0;
                        String _tmpLastMessageText = _cursor.getString(_cursorIndexOfLastMessageText);
                        long _tmpLastMessageTimestamp = _cursor.getLong(_cursorIndexOfLastMessageTimestamp);
                        int _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
                        int _tmp_2 = _cursor.getInt(_cursorIndexOfInvitationPending);
                        boolean _tmpInvitationPending = _tmp_2 != 0;
                        if (_cursor.isNull(_cursorIndexOfInvitedByDeviceId)) {
                            _tmpInvitedByDeviceId = null;
                        } else {
                            String _tmpInvitedByDeviceId2 = _cursor.getString(_cursorIndexOfInvitedByDeviceId);
                            _tmpInvitedByDeviceId = _tmpInvitedByDeviceId2;
                        }
                        if (_cursor.isNull(_cursorIndexOfInvitationId)) {
                            _tmpInvitationId = null;
                        } else {
                            String _tmpInvitationId2 = _cursor.getString(_cursorIndexOfInvitationId);
                            _tmpInvitationId = _tmpInvitationId2;
                        }
                        int _tmp_3 = _cursor.getInt(_cursorIndexOfInvitationDeclined);
                        boolean _tmpInvitationDeclined = _tmp_3 != 0;
                        _result = new GroupEntity(_tmpGroupId, _tmpName, _tmpCreatedByDeviceId, _tmpIsAdmin, _tmpOnlyAdminsCanSend, _tmpLastMessageText, _tmpLastMessageTimestamp, _tmpUnreadCount, _tmpInvitationPending, _tmpInvitedByDeviceId, _tmpInvitationId, _tmpInvitationDeclined);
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

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Flow<List<GroupMemberEntity>> getMembers(final String groupId) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM group_members WHERE groupId = ? ORDER BY displayName COLLATE NOCASE", 1);
        _statement.bindString(1, groupId);
        return CoroutinesRoom.createFlow(this.__db, false, new String[]{"group_members"}, new Callable<List<GroupMemberEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.31
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<GroupMemberEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
                    int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
                    int _cursorIndexOfIpAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "ipAddress");
                    int _cursorIndexOfPort = CursorUtil.getColumnIndexOrThrow(_cursor, "port");
                    int _cursorIndexOfPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "publicKey");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
                    List<GroupMemberEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
                        String _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
                        String _tmpIpAddress = _cursor.getString(_cursorIndexOfIpAddress);
                        int _tmpPort = _cursor.getInt(_cursorIndexOfPort);
                        String _tmpPublicKey = _cursor.getString(_cursorIndexOfPublicKey);
                        String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                        GroupMemberEntity _item = new GroupMemberEntity(_tmpGroupId, _tmpDeviceId, _tmpDisplayName, _tmpIpAddress, _tmpPort, _tmpPublicKey, _tmpRole);
                        _result.add(_item);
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

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object getMembersSync(final String groupId, final Continuation<? super List<GroupMemberEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM group_members WHERE groupId = ?", 1);
        _statement.bindString(1, groupId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<GroupMemberEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.32
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<GroupMemberEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceId");
                    int _cursorIndexOfDisplayName = CursorUtil.getColumnIndexOrThrow(_cursor, "displayName");
                    int _cursorIndexOfIpAddress = CursorUtil.getColumnIndexOrThrow(_cursor, "ipAddress");
                    int _cursorIndexOfPort = CursorUtil.getColumnIndexOrThrow(_cursor, "port");
                    int _cursorIndexOfPublicKey = CursorUtil.getColumnIndexOrThrow(_cursor, "publicKey");
                    int _cursorIndexOfRole = CursorUtil.getColumnIndexOrThrow(_cursor, "role");
                    List<GroupMemberEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpDeviceId = _cursor.getString(_cursorIndexOfDeviceId);
                        String _tmpDisplayName = _cursor.getString(_cursorIndexOfDisplayName);
                        String _tmpIpAddress = _cursor.getString(_cursorIndexOfIpAddress);
                        int _tmpPort = _cursor.getInt(_cursorIndexOfPort);
                        String _tmpPublicKey = _cursor.getString(_cursorIndexOfPublicKey);
                        String _tmpRole = _cursor.getString(_cursorIndexOfRole);
                        GroupMemberEntity _item = new GroupMemberEntity(_tmpGroupId, _tmpDeviceId, _tmpDisplayName, _tmpIpAddress, _tmpPort, _tmpPublicKey, _tmpRole);
                        _result.add(_item);
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object getPendingDeliveries(final Continuation<? super List<GroupMessageDeliveryEntity>> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT * FROM group_message_deliveries WHERE status IN ('QUEUED', 'SENT', 'DELETE_QUEUED', 'DELETE_SENT') ORDER BY lastAttemptAt ASC LIMIT 200", 0);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<List<GroupMessageDeliveryEntity>>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.33
            final /* synthetic */ GroupDao_Impl this$0;

            {
                this.this$0 = this;
            }

            @Override // java.util.concurrent.Callable
            public List<GroupMessageDeliveryEntity> call() throws Exception {
                Cursor _cursor = DBUtil.query(this.this$0.__db, _statement, false, null);
                try {
                    int _cursorIndexOfMessageId = CursorUtil.getColumnIndexOrThrow(_cursor, "messageId");
                    int _cursorIndexOfGroupId = CursorUtil.getColumnIndexOrThrow(_cursor, "groupId");
                    int _cursorIndexOfRecipientDeviceId = CursorUtil.getColumnIndexOrThrow(_cursor, "recipientDeviceId");
                    int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, NotificationCompat.CATEGORY_STATUS);
                    int _cursorIndexOfLastAttemptAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastAttemptAt");
                    List<GroupMessageDeliveryEntity> _result = new ArrayList<>(_cursor.getCount());
                    while (_cursor.moveToNext()) {
                        String _tmpMessageId = _cursor.getString(_cursorIndexOfMessageId);
                        String _tmpGroupId = _cursor.getString(_cursorIndexOfGroupId);
                        String _tmpRecipientDeviceId = _cursor.getString(_cursorIndexOfRecipientDeviceId);
                        String _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
                        long _tmpLastAttemptAt = _cursor.getLong(_cursorIndexOfLastAttemptAt);
                        GroupMessageDeliveryEntity _item = new GroupMessageDeliveryEntity(_tmpMessageId, _tmpGroupId, _tmpRecipientDeviceId, _tmpStatus, _tmpLastAttemptAt);
                        _result.add(_item);
                    }
                    _cursor.close();
                    _statement.release();
                    return _result;
                } catch (Throwable th) {
                    _cursor.close();
                    _statement.release();
                    throw th;
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object countPendingDeleteDeliveries(final String messageId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM group_message_deliveries WHERE messageId = ? AND status IN ('DELETE_QUEUED', 'DELETE_SENT')", 1);
        _statement.bindString(1, messageId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.34
            final /* synthetic */ GroupDao_Impl this$0;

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
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object countPendingDeliveries(final String messageId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM group_message_deliveries WHERE messageId = ? AND status IN ('QUEUED', 'SENT')", 1);
        _statement.bindString(1, messageId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.35
            final /* synthetic */ GroupDao_Impl this$0;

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
                    _statement.release();
                }
            }
        }, $completion);
    }

    @Override // com.saketh.lanchat.data.local.dao.GroupDao
    public Object countSentDeliveries(final String messageId, final Continuation<? super Integer> $completion) {
        final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire("SELECT COUNT(*) FROM group_message_deliveries WHERE messageId = ? AND status IN ('SENT', 'DELIVERED')", 1);
        _statement.bindString(1, messageId);
        CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
        return CoroutinesRoom.execute(this.__db, false, _cancellationSignal, new Callable<Integer>(this) { // from class: com.saketh.lanchat.data.local.dao.GroupDao_Impl.36
            final /* synthetic */ GroupDao_Impl this$0;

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
                    _statement.release();
                }
            }
        }, $completion);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
