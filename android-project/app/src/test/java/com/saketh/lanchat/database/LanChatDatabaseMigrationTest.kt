package com.saketh.lanchat.database

import android.database.sqlite.SQLiteDatabase
import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config
import java.util.UUID

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class LanChatDatabaseMigrationTest {
    @Test
    fun migrationFromVersionSixAddsReconnectDefaultAndPreservesData() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val name = "lanchat-v6-migration-${UUID.randomUUID()}.db"
        val seedName = "lanchat-v6-seed-${UUID.randomUUID()}.db"
        createVersionSixDatabase(context, seedName)
        val databaseFile = context.getDatabasePath(seedName)

        val database = Room.databaseBuilder(context, LanChatDatabase::class.java, seedName)
            .addMigrations(LanChatDatabase.MIGRATION_6_7, LanChatDatabase.MIGRATION_7_8)
            .setJournalMode(RoomDatabase.JournalMode.TRUNCATE)
            .build()
        try {
            val conversation = database.conversationDao().getConversation("device-v6")
            assertNotNull(conversation)
            assertEquals("V6 peer", conversation?.peerDisplayName)
            assertEquals(false, conversation?.autoReconnect)
            assertEquals("v6-message", database.messageDao().getMessage("v6-message")?.id)
        } finally {
            database.close()
            context.deleteDatabase(seedName)
        }
    }

    @Test
    fun migrationPreservesConversationsAndAddsPersistentMessages() = runBlocking {
        val context = RuntimeEnvironment.getApplication()
        val name = "lanchat-migration-${UUID.randomUUID()}.db"
        createVersionOneDatabase(context, name)

        val database = Room.databaseBuilder(
            context,
            LanChatDatabase::class.java,
            name
        )
            .addMigrations(
                LanChatDatabase.MIGRATION_1_2,
                LanChatDatabase.MIGRATION_2_3,
                LanChatDatabase.MIGRATION_3_4,
                LanChatDatabase.MIGRATION_4_5,
                LanChatDatabase.MIGRATION_5_6,
                LanChatDatabase.MIGRATION_6_7,
                LanChatDatabase.MIGRATION_7_8
            )
            .setJournalMode(RoomDatabase.JournalMode.TRUNCATE)
            .build()
        try {
            val conversation = database.conversationDao().getConversation("device-b")
            assertNotNull(conversation)
            assertEquals("Existing peer", conversation?.peerDisplayName)
            assertEquals(false, conversation?.autoReconnect)

            database.messageDao().insertIfAbsent(
                com.saketh.lanchat.database.entities.MessageEntity(
                    id = "stored-message",
                    conversationId = "device-b",
                    senderDeviceId = "device-a",
                    isOutgoing = true,
                    text = "survives reopen",
                    timestamp = 10L,
                    status = "QUEUED",
                    type = "TEXT"
                )
            )
        } finally {
            database.close()
        }

        val reopened = Room.databaseBuilder(
            context,
            LanChatDatabase::class.java,
            name
        )
            .addMigrations(
                LanChatDatabase.MIGRATION_1_2,
                LanChatDatabase.MIGRATION_2_3,
                LanChatDatabase.MIGRATION_3_4,
                LanChatDatabase.MIGRATION_4_5,
                LanChatDatabase.MIGRATION_5_6,
                LanChatDatabase.MIGRATION_6_7,
                LanChatDatabase.MIGRATION_7_8
            )
            .setJournalMode(RoomDatabase.JournalMode.TRUNCATE)
            .build()
        try {
            val stored = reopened.messageDao().getMessage("stored-message")
            assertEquals("survives reopen", stored?.text)
            assertEquals("Existing peer", reopened.conversationDao()
                .getConversation("device-b")?.peerDisplayName)
        } finally {
            reopened.close()
            context.deleteDatabase(name)
        }
    }

    private fun createVersionOneDatabase(context: Context, name: String) {
        val database = context.openOrCreateDatabase(name, Context.MODE_PRIVATE, null)
        try {
            database.execSQL(
                """
                CREATE TABLE `conversations` (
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
                    `contactStatus` TEXT NOT NULL DEFAULT 'ACCEPTED',
                    `autoAcceptFiles` INTEGER NOT NULL DEFAULT 0,
                    PRIMARY KEY(`peerDeviceId`)
                )
                """.trimIndent()
            )
            database.execSQL(
                """
                INSERT INTO conversations VALUES (
                    'device-b', 'Existing peer', '192.168.1.8', 8888,
                    'public-key', 0, 'old preview', 20, 2, 0, 'ACCEPTED', 0
                )
                """.trimIndent()
            )
            database.version = 1
        } finally {
            database.close()
        }
    }

    private fun createVersionSixDatabase(context: Context, name: String) {
        val file = context.getDatabasePath(name).also { it.parentFile?.mkdirs() }
        val database = SQLiteDatabase.openOrCreateDatabase(file, null)
        try {
            database.execSQL(
                """
                CREATE TABLE `conversations` (
                    `peerDeviceId` TEXT NOT NULL, `peerDisplayName` TEXT NOT NULL,
                    `peerIp` TEXT NOT NULL, `peerPort` INTEGER NOT NULL,
                    `peerPublicKey` TEXT NOT NULL, `isVerified` INTEGER NOT NULL,
                    `lastMessageText` TEXT NOT NULL, `lastMessageTimestamp` INTEGER NOT NULL,
                    `unreadCount` INTEGER NOT NULL, `isOnline` INTEGER NOT NULL,
                    `contactStatus` TEXT NOT NULL DEFAULT 'ACCEPTED',
                    `autoAcceptFiles` INTEGER NOT NULL DEFAULT 0,
                    PRIMARY KEY(`peerDeviceId`)
                )
                """.trimIndent()
            )
            database.execSQL(
                """CREATE TABLE `messages` (
                    `id` TEXT NOT NULL, `conversationId` TEXT NOT NULL,
                    `senderDeviceId` TEXT NOT NULL, `isOutgoing` INTEGER NOT NULL,
                    `text` TEXT NOT NULL, `timestamp` INTEGER NOT NULL,
                    `status` TEXT NOT NULL, `type` TEXT NOT NULL, `fileTransferId` TEXT,
                    `deletedForEveryone` INTEGER NOT NULL DEFAULT 0,
                    `hiddenForMe` INTEGER NOT NULL DEFAULT 0,
                    `deletePending` INTEGER NOT NULL DEFAULT 0, `deletionRequestId` TEXT,
                    PRIMARY KEY(`id`)
                )""".trimIndent()
            )
            database.execSQL("CREATE INDEX `index_messages_conversationId` ON `messages` (`conversationId`)")
            database.execSQL("CREATE INDEX `index_messages_timestamp` ON `messages` (`timestamp`)")
            database.execSQL(
                """CREATE TABLE `file_transfers` (
                    `transferId` TEXT NOT NULL, `conversationId` TEXT NOT NULL,
                    `fileName` TEXT NOT NULL, `fileSize` INTEGER NOT NULL,
                    `mimeType` TEXT NOT NULL, `sha256` TEXT NOT NULL, `localUri` TEXT,
                    `isOutgoing` INTEGER NOT NULL, `bytesTransferred` INTEGER NOT NULL,
                    `status` TEXT NOT NULL, `errorMessage` TEXT, PRIMARY KEY(`transferId`)
                )""".trimIndent()
            )
            database.execSQL("CREATE INDEX `index_file_transfers_conversationId` ON `file_transfers` (`conversationId`)")
            database.execSQL(
                """CREATE TABLE `call_logs` (
                    `callId` TEXT NOT NULL, `peerDeviceId` TEXT NOT NULL,
                    `peerDisplayName` TEXT NOT NULL, `direction` TEXT NOT NULL,
                    `startedAt` INTEGER NOT NULL, `answeredAt` INTEGER, `endedAt` INTEGER,
                    `durationMillis` INTEGER NOT NULL DEFAULT 0, `status` TEXT NOT NULL,
                    `bytesSent` INTEGER NOT NULL DEFAULT 0, `bytesReceived` INTEGER NOT NULL DEFAULT 0,
                    PRIMARY KEY(`callId`)
                )""".trimIndent()
            )
            database.execSQL("CREATE INDEX `index_call_logs_startedAt` ON `call_logs` (`startedAt`)")
            database.execSQL("CREATE INDEX `index_call_logs_peerDeviceId` ON `call_logs` (`peerDeviceId`)")
            database.execSQL(
                """CREATE TABLE `chat_groups` (
                    `groupId` TEXT NOT NULL, `name` TEXT NOT NULL,
                    `createdByDeviceId` TEXT NOT NULL, `isAdmin` INTEGER NOT NULL,
                    `onlyAdminsCanSend` INTEGER NOT NULL, `lastMessageText` TEXT NOT NULL,
                    `lastMessageTimestamp` INTEGER NOT NULL, `unreadCount` INTEGER NOT NULL,
                    `invitationPending` INTEGER NOT NULL, `invitedByDeviceId` TEXT,
                    `invitationId` TEXT, `invitationDeclined` INTEGER NOT NULL,
                    PRIMARY KEY(`groupId`)
                )""".trimIndent()
            )
            database.execSQL(
                """CREATE TABLE `group_members` (
                    `groupId` TEXT NOT NULL, `deviceId` TEXT NOT NULL,
                    `displayName` TEXT NOT NULL, `ipAddress` TEXT NOT NULL,
                    `port` INTEGER NOT NULL, `publicKey` TEXT NOT NULL,
                    `role` TEXT NOT NULL, PRIMARY KEY(`groupId`, `deviceId`)
                )""".trimIndent()
            )
            database.execSQL("CREATE INDEX `index_group_members_groupId` ON `group_members` (`groupId`)")
            database.execSQL(
                """CREATE TABLE `group_message_deliveries` (
                    `messageId` TEXT NOT NULL, `groupId` TEXT NOT NULL,
                    `recipientDeviceId` TEXT NOT NULL, `status` TEXT NOT NULL DEFAULT 'QUEUED',
                    `lastAttemptAt` INTEGER NOT NULL DEFAULT 0,
                    PRIMARY KEY(`messageId`, `recipientDeviceId`)
                )""".trimIndent()
            )
            database.execSQL(
                "CREATE INDEX `index_group_message_deliveries_groupId_status` " +
                    "ON `group_message_deliveries` (`groupId`, `status`)"
            )
            database.execSQL(
                """CREATE TABLE `room_master_table` (
                    `id` INTEGER PRIMARY KEY, `identity_hash` TEXT
                )""".trimIndent()
            )
            database.execSQL("INSERT INTO room_master_table VALUES (42, 'v6-test-hash')")
            database.execSQL(
                "INSERT INTO conversations VALUES ('device-v6', 'V6 peer', '192.168.1.9', 8888, 'key', 0, 'saved', 7, 0, 1, 'ACCEPTED', 0)"
            )
            database.execSQL(
                "INSERT INTO messages VALUES ('v6-message', 'device-v6', 'device-v6', 1, 'queued body', 8, 'QUEUED', 'TEXT', NULL, 0, 0, 0, NULL)"
            )
            database.version = 6
        } finally {
            database.close()
        }
    }
}
