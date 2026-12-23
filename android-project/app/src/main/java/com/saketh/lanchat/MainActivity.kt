package com.saketh.lanchat

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import com.saketh.lanchat.ui.navigation.LanChatNavHost
import com.saketh.lanchat.ui.theme.LanChatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val systemDarkTheme = isSystemInDarkTheme()
            val prefs = getSharedPreferences("lanchat_settings", Context.MODE_PRIVATE)
            val savedTheme = prefs.getString("theme", "system")
            var darkTheme by rememberSaveable {
                mutableStateOf(
                    when (savedTheme) {
                        "dark" -> true
                        "light" -> false
                        else -> systemDarkTheme
                    }
                )
            }
            LanChatTheme(darkTheme = darkTheme) {
                LanChatNavHost(
                    darkTheme = darkTheme,
                    onDarkThemeChange = {
                        darkTheme = it
                        prefs.edit()
                            .putString("theme", if (it) "dark" else "light")
                            .apply()
                    },
                    onSystemThemeChange = {
                        prefs.edit().putString("theme", "system").apply()
                        darkTheme = systemDarkTheme
                    }
                )
            }
        }
    }
}
