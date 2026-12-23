package com.saketh.lanchat.ui.navigation

import android.net.Uri
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.saketh.lanchat.ui.screens.ChatScreen
import com.saketh.lanchat.ui.screens.NearbyDevicesScreen
import com.saketh.lanchat.ui.screens.ConversationListScreen
import com.saketh.lanchat.ui.screens.CallHistoryScreen
import com.saketh.lanchat.ui.screens.GroupsScreen
import com.saketh.lanchat.ui.screens.SettingsScreen
import com.saketh.lanchat.ui.screens.AboutScreen
import com.saketh.lanchat.viewmodel.ChatViewModel
import com.saketh.lanchat.viewmodel.NearbyDevicesViewModel
import com.saketh.lanchat.viewmodel.ConversationListViewModel

@Composable
fun LanChatNavHost(
    darkTheme: Boolean,
    onDarkThemeChange: (Boolean) -> Unit,
    onSystemThemeChange: () -> Unit
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = ROUTE_CONVERSATIONS,
        enterTransition = { fadeIn(tween(180)) + slideInHorizontally(tween(220)) { it / 16 } },
        exitTransition = { fadeOut(tween(130)) + slideOutHorizontally(tween(180)) { -it / 20 } },
        popEnterTransition = { fadeIn(tween(180)) + slideInHorizontally(tween(220)) { -it / 16 } },
        popExitTransition = { fadeOut(tween(130)) + slideOutHorizontally(tween(180)) { it / 20 } }
    ) {
        composable(ROUTE_CONVERSATIONS) {
            val viewModel: ConversationListViewModel = viewModel()
            ConversationListScreen(
                viewModel = viewModel,
                darkTheme = darkTheme,
                onOpenNearby = { navController.navigate(ROUTE_NEARBY) },
                onOpenCalls = { navController.navigate(ROUTE_CALLS) },
                onOpenGroups = { navController.navigate(ROUTE_GROUPS) },
                onOpenSettings = { navController.navigate(ROUTE_SETTINGS) },
                onOpenConversation = { peerDeviceId ->
                    navController.navigate("$ROUTE_CHAT/${Uri.encode(peerDeviceId)}")
                }
            )
        }
        composable(ROUTE_SETTINGS) {
            SettingsScreen(
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                onSystemThemeChange = onSystemThemeChange,
                onBack = { navController.popBackStack() },
                onOpenAbout = { navController.navigate(ROUTE_ABOUT) }
            )
        }
        composable(ROUTE_ABOUT) {
            AboutScreen(
                darkTheme = darkTheme,
                onBack = { navController.popBackStack() }
            )
        }
        composable(ROUTE_CALLS) {
            CallHistoryScreen(
                darkTheme = darkTheme,
                onBack = { navController.popBackStack() }
            )
        }
        composable(ROUTE_GROUPS) {
            GroupsScreen(
                darkTheme = darkTheme,
                onBack = { navController.popBackStack() }
            )
        }
        composable(ROUTE_NEARBY) {
            val viewModel: NearbyDevicesViewModel = viewModel()
            NearbyDevicesScreen(
                viewModel = viewModel,
                darkTheme = darkTheme,
                onDarkThemeChange = onDarkThemeChange,
                onOpenChat = { peerDeviceId ->
                    navController.navigate("$ROUTE_CHAT/${Uri.encode(peerDeviceId)}")
                }
            )
        }
        composable(
            route = "$ROUTE_CHAT/{$ARG_PEER_DEVICE_ID}",
            arguments = listOf(
                navArgument(ARG_PEER_DEVICE_ID) { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val peerDeviceId = backStackEntry.arguments
                ?.getString(ARG_PEER_DEVICE_ID)
                ?: return@composable
            val viewModel: ChatViewModel = viewModel()
            ChatScreen(
                peerDeviceId = peerDeviceId,
                viewModel = viewModel,
                darkTheme = darkTheme,
                onBack = { navController.popBackStack() }
            )
        }
    }
}

private const val ROUTE_NEARBY = "nearby"
private const val ROUTE_CHAT = "chat"
private const val ROUTE_CONVERSATIONS = "conversations"
private const val ROUTE_SETTINGS = "settings"
private const val ROUTE_ABOUT = "about"
private const val ROUTE_CALLS = "calls"
private const val ROUTE_GROUPS = "groups"
private const val ARG_PEER_DEVICE_ID = "peerDeviceId"
