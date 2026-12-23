package com.saketh.lanchat.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.saketh.lanchat.database.dao.ConversationDao
import com.saketh.lanchat.database.dao.MessageDao
import com.saketh.lanchat.database.dao.FileTransferDao
import com.saketh.lanchat.database.dao.CallLogDao
import com.saketh.lanchat.database.dao.GroupDao
import com.saketh.lanchat.database.entities.ConversationEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.database.entities.FileTransferEntity
import com.saketh.lanchat.database.entities.CallLogEntity
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.GroupMessageDeliveryEntity

@Database(
    entities = [
        ConversationEntity::class,
        MessageEntity::class,
        FileTransferEntity::class,
        CallLogEntity::class,
        GroupEntity::class,
        GroupMemberEntity::class,
        GroupMessageDeliveryEntity::class
    ],
    version = 8,
    exportSchema = true
)
abstract class LanChatDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao
    abstract fun messageDao(): MessageDao
    abstract fun fileTransferDao(): FileTransferDao
    abstract fun callLogDao(): CallLogDao
    abstract fun groupDao(): GroupDao

    companion object {
        const val DATABASE_NAME = "lanchat_database.db"

        val MIGRATION_1_2: Migration = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `messages` (
                        `id` TEXT NOT NULL,
                        `conversationId` TEXT NOT NULL,
                        `senderDeviceId` TEXT NOT NULL,
                        `isOutgoing` INTEGER NOT NULL,
                        `text` TEXT NOT NULL,
                        `timestamp` INTEGER NOT NULL,
                        `status` TEXT NOT NULL,
                        `type` TEXT NOT NULL,
                        `fileTransferId` TEXT,
                        `deletedForEveryone` INTEGER NOT NULL DEFAULT 0,
                        `hiddenForMe` INTEGER NOT NULL DEFAULT 0,
                        `deletePending` INTEGER NOT NULL DEFAULT 0,
                        `deletionRequestId` TEXT,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_messages_conversationId` " +
                        "ON `messages` (`conversationId`)"
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_messages_timestamp` " +
                        "ON `messages` (`timestamp`)"
                )
            }
        }

        val MIGRATION_2_3: Migration = object : Migration(2, 3) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `chat_groups` (
                        `groupId` TEXT NOT NULL,
                        `name` TEXT NOT NULL,
                        `createdByDeviceId` TEXT NOT NULL,
                        `isAdmin` INTEGER NOT NULL,
                        `onlyAdminsCanSend` INTEGER NOT NULL DEFAULT 1,
                        `lastMessageText` TEXT NOT NULL DEFAULT '',
                        `lastMessageTimestamp` INTEGER NOT NULL,
                        `unreadCount` INTEGER NOT NULL DEFAULT 0,
                        `invitationPending` INTEGER NOT NULL DEFAULT 0,
                        `invitedByDeviceId` TEXT,
                        `invitationId` TEXT,
                        `invitationDeclined` INTEGER NOT NULL DEFAULT 0,
                        PRIMARY KEY(`groupId`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `group_members` (
                        `groupId` TEXT NOT NULL,
                        `deviceId` TEXT NOT NULL,
                        `displayName` TEXT NOT NULL,
                        `ipAddress` TEXT NOT NULL,
                        `port` INTEGER NOT NULL,
                        `publicKey` TEXT NOT NULL,
                        `role` TEXT NOT NULL,
                        PRIMARY KEY(`groupId`, `deviceId`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_group_members_groupId` ON `group_members` (`groupId`)"
                )
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `group_message_deliveries` (
                        `messageId` TEXT NOT NULL,
                        `groupId` TEXT NOT NULL,
                        `recipientDeviceId` TEXT NOT NULL,
                        `status` TEXT NOT NULL DEFAULT 'QUEUED',
                        `lastAttemptAt` INTEGER NOT NULL DEFAULT 0,
                        PRIMARY KEY(`messageId`, `recipientDeviceId`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_group_message_deliveries_groupId_status` " +
                        "ON `group_message_deliveries` (`groupId`, `status`)"
                )
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `file_transfers` (
                        `transferId` TEXT NOT NULL,
                        `conversationId` TEXT NOT NULL,
                        `fileName` TEXT NOT NULL,
                        `fileSize` INTEGER NOT NULL,
                        `mimeType` TEXT NOT NULL,
                        `sha256` TEXT NOT NULL,
                        `localUri` TEXT,
                        `isOutgoing` INTEGER NOT NULL,
                        `bytesTransferred` INTEGER NOT NULL DEFAULT 0,
                        `status` TEXT NOT NULL,
                        `errorMessage` TEXT,
                        PRIMARY KEY(`transferId`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_file_transfers_conversationId` " +
                        "ON `file_transfers` (`conversationId`)"
                )
            }
        }

        val MIGRATION_3_4: Migration = object : Migration(3, 4) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // Message deletion columns are already part of the rebuilt Phase F v2 schema.
            }
        }

        val MIGRATION_4_5: Migration = object : Migration(4, 5) {
            override fun migrate(database: SupportSQLiteDatabase) {
                // Auto-accept files is already part of the rebuilt Phase F v2 conversations table.
            }
        }

        val MIGRATION_5_6: Migration = object : Migration(5, 6) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `call_logs` (
                        `callId` TEXT NOT NULL,
                        `peerDeviceId` TEXT NOT NULL,
                        `peerDisplayName` TEXT NOT NULL,
                        `direction` TEXT NOT NULL,
                        `startedAt` INTEGER NOT NULL,
                        `answeredAt` INTEGER,
                        `endedAt` INTEGER,
                        `durationMillis` INTEGER NOT NULL DEFAULT 0,
                        `status` TEXT NOT NULL,
                        `bytesSent` INTEGER NOT NULL DEFAULT 0,
                        `bytesReceived` INTEGER NOT NULL DEFAULT 0,
                        PRIMARY KEY(`callId`)
                    )
                    """.trimIndent()
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_call_logs_startedAt` ON `call_logs` (`startedAt`)"
                )
                database.execSQL(
                    "CREATE INDEX IF NOT EXISTS `index_call_logs_peerDeviceId` ON `call_logs` (`peerDeviceId`)"
                )
            }
        }

        val MIGRATION_6_7: Migration = object : Migration(6, 7) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "ALTER TABLE `conversations` ADD COLUMN `autoReconnect` INTEGER NOT NULL DEFAULT 0"
                )
            }
        }

        val MIGRATION_7_8: Migration = object : Migration(7, 8) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL("""
                    CREATE TABLE `conversations_new` (
                        `peerDeviceId` TEXT NOT NULL,
                        `peerDisplayName` TEXT NOT NULL,
                        `peerIp` TEXT NOT NULL,
                        `peerPort` INTEGER NOT NULL,
                        `peerPublicKey` TEXT NOT NULL,
                        `isVerified` INTEGER NOT NULL,
                        `lastMessageText` TEXT NOT NULL,
                        `lastMessageTimestamp` INTEGER NOT NULL,
                        `unreadCount` INTEGER NOT NULL,
                        `isOnline` INTEGER NOT NULL,
                        `contactStatus` TEXT NOT NULL DEFAULT 'NONE',
                        `autoAcceptFiles` INTEGER NOT NULL DEFAULT 0,
                        `autoReconnect` INTEGER NOT NULL DEFAULT 0,
                        PRIMARY KEY(`peerDeviceId`)
                    )
                """.trimIndent())
                database.execSQL("""
                    INSERT INTO `conversations_new` (
                        `peerDeviceId`, `peerDisplayName`, `peerIp`, `peerPort`,
                        `peerPublicKey`, `isVerified`, `lastMessageText`,
                        `lastMessageTimestamp`, `unreadCount`, `isOnline`,
                        `contactStatus`, `autoAcceptFiles`, `autoReconnect`
                    ) SELECT
                        `peerDeviceId`, `peerDisplayName`, `peerIp`, `peerPort`,
                        `peerPublicKey`, `isVerified`, `lastMessageText`,
                        `lastMessageTimestamp`, `unreadCount`, `isOnline`,
                        `contactStatus`, `autoAcceptFiles`, `autoReconnect`
                    FROM `conversations`
                """.trimIndent())
                database.execSQL("DROP TABLE `conversations`")
                database.execSQL("ALTER TABLE `conversations_new` RENAME TO `conversations`")
                database.execSQL("UPDATE `conversations` SET `contactStatus` = 'NONE' WHERE `contactStatus` = 'ACCEPTED'")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_conversationId` ON `messages` (`conversationId`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_messages_timestamp` ON `messages` (`timestamp`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_file_transfers_conversationId` ON `file_transfers` (`conversationId`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_startedAt` ON `call_logs` (`startedAt`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_call_logs_peerDeviceId` ON `call_logs` (`peerDeviceId`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_group_members_groupId` ON `group_members` (`groupId`)")
                database.execSQL("CREATE INDEX IF NOT EXISTS `index_group_message_deliveries_groupId_status` ON `group_message_deliveries` (`groupId`, `status`)")
            }
        }

        fun create(context: Context): LanChatDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                LanChatDatabase::class.java,
                DATABASE_NAME
            )
                .addMigrations(
                    MIGRATION_1_2,
                    MIGRATION_2_3,
                    MIGRATION_3_4,
                    MIGRATION_4_5,
                    MIGRATION_5_6,
                    MIGRATION_6_7,
                    MIGRATION_7_8
                )
                .build()
    }
}
