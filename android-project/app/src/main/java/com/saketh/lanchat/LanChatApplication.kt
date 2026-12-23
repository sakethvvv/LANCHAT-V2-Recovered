package com.saketh.lanchat

import android.app.Application
import com.saketh.lanchat.database.LanChatDatabase
import com.saketh.lanchat.data.repository.MessageRepository
import com.saketh.lanchat.network.LanChatNetworkRuntime

class LanChatApplication : Application() {
    lateinit var database: LanChatDatabase
        private set

    lateinit var networkRuntime: LanChatNetworkRuntime
        private set

    override fun onCreate() {
        super.onCreate()
        database = LanChatDatabase.create(this)
        networkRuntime = LanChatNetworkRuntime(
            this,
            MessageRepository(database),
            database.fileTransferDao(),
            database.groupDao(),
            database.messageDao()
        ).also(LanChatNetworkRuntime::start)
    }

    override fun onTerminate() {
        if (::networkRuntime.isInitialized) {
            networkRuntime.close()
        }
        if (::database.isInitialized) {
            database.close()
        }
        super.onTerminate()
    }
}
