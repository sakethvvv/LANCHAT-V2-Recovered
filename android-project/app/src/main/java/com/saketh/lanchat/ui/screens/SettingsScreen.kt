package com.saketh.lanchat.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.Surface
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.room.withTransaction
import kotlinx.coroutines.launch
import com.saketh.lanchat.LanChatApplication
import com.saketh.lanchat.ui.components.GlassCard
import com.saketh.lanchat.ui.components.GlassIconButton
import com.saketh.lanchat.ui.components.GlassTextField
import com.saketh.lanchat.ui.components.GlassTopBar
import com.saketh.lanchat.ui.theme.LanChatColors

@Composable
fun SettingsScreen(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onSystemThemeChange: () -> Unit,
    onBack: () -> Unit,
    onOpenAbout: () -> Unit
) {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences(PREFS, Context.MODE_PRIVATE) }
    val app = context.applicationContext as LanChatApplication
    val coroutineScope = rememberCoroutineScope()
    val runtimeState by app.networkRuntime.state.collectAsState()
    var storedMessages by remember { mutableStateOf(0) }
    var fileTransfers by remember { mutableStateOf(0) }
    LaunchedEffect(app) {
        app.database.messageDao().observeTotalCount().collect { storedMessages = it }
    }
    LaunchedEffect(app) {
        app.database.fileTransferDao().observeTotalCount().collect { fileTransfers = it }
    }
    var displayName by remember {
        mutableStateOf(
            runtimeState.localDisplayName
                ?: prefs.getString(KEY_DISPLAY_NAME, "LANCHAT device").orEmpty()
        )
    }
    val background = if (darkTheme) {
        listOf(LanChatColors.DarkBackground, LanChatColors.DarkBackgroundGlow)
    } else {
        listOf(LanChatColors.LightBackground, LanChatColors.LightBackgroundGlow)
    }

    Scaffold(containerColor = Color.Transparent) { padding ->
        androidx.compose.foundation.lazy.LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.linearGradient(background))
                .padding(padding)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                GlassTopBar(
                    title = "Settings",
                    leadingContent = {
                        GlassIconButton(contentDescription = "Back", onClick = onBack) {
                            Text("‹", style = MaterialTheme.typography.headlineMedium)
                        }
                    }
                )
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Appearance", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(10.dp))
                    AppearanceChoice("Dark Glass", darkTheme, onDarkThemeChange, true)
                    AppearanceChoice("Light Glass", !darkTheme, onDarkThemeChange, false)
                    androidx.compose.material3.TextButton(
                        onClick = onSystemThemeChange
                    ) { Text("System Default") }
                }
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Identity", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(10.dp))
                    Text(
                        "Device display name",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Spacer(Modifier.height(6.dp))
                    GlassTextField(
                        value = displayName,
                        onValueChange = { displayName = it.take(18) },
                        placeholder = "Display name"
                    )
                    Spacer(Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        androidx.compose.material3.Button(
                            onClick = {
                                prefs.edit()
                                    .putString(KEY_DISPLAY_NAME, displayName)
                                    .apply()
                                app.networkRuntime.updateLocalDisplayName(displayName)
                            },
                            enabled = displayName.isNotBlank()
                        ) {
                            Text("Save")
                        }
                    }
                    Text(
                        "Device ID: ${runtimeState.localDeviceId ?: "Unavailable"}",
                        modifier = Modifier.padding(top = 10.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Data and storage", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(10.dp))
                    StorageRow("Stored messages", storedMessages.toString())
                    StorageRow("File transfers", fileTransfers.toString())
                    Spacer(Modifier.height(10.dp))
                    androidx.compose.material3.OutlinedButton(
                        onClick = {
                            coroutineScope.launch {
                                app.database.withTransaction {
                                    app.database.messageDao().clearAll()
                                    app.database.conversationDao().clearAll()
                                    app.database.fileTransferDao().clearAll()
                                    app.database.callLogDao().clearAll()
                                    app.database.groupDao().clearAll()
                                    app.database.groupDao().clearMembers()
                                    app.database.groupDao().clearDeliveries()
                                }
                            }
                        },
                        enabled = storedMessages > 0 || fileTransfers > 0
                    ) {
                        Text("Clear all messages and history")
                    }
                }
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    TextButton(onClick = onOpenAbout) {
                        Text("LANCHAT information")
                    }
                }
            }
            item {
                GlassCard(modifier = Modifier.fillMaxWidth()) {
                    Text("About the developer", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.height(12.dp))
                    Text("Saketh Vedullapalli", style = MaterialTheme.typography.titleLarge)
                    Text(
                        "Developer of LANCHAT",
                        modifier = Modifier.padding(top = 3.dp),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Surface(
                        modifier = Modifier.padding(top = 12.dp),
                        onClick = {
                            runCatching {
                                context.startActivity(android.content.Intent(android.content.Intent.ACTION_SENDTO).apply {
                                    data = android.net.Uri.parse("mailto:sakethvedullapalli@gmail.com")
                                })
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                    ) {
                        Text(
                            "@  sakethvedullapalli@gmail.com",
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 11.dp),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Text(
                        "LANCHAT V2  Â·  Version 1.0.0 (1)",
                        modifier = Modifier.padding(top = 14.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
private fun AppearanceChoice(
    label: String,
    selected: Boolean,
    onChange: (Boolean) -> Unit,
    darkValue: Boolean
) {
    androidx.compose.material3.Surface(
        onClick = { onChange(darkValue) },
        modifier = Modifier.fillMaxWidth(),
        color = if (selected) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
        } else {
            Color.Transparent
        }
    ) {
        Row(
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.titleMedium
            )
            if (selected) Text("\u2713", color = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun StorageRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp)
    ) {
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private const val PREFS = "lanchat_settings"
private const val KEY_DISPLAY_NAME = "display_name"
