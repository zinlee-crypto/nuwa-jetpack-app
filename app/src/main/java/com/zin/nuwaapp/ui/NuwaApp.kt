package com.zin.nuwaapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.zin.nuwaapp.ui.screens.AgentWebScreen
import com.zin.nuwaapp.ui.screens.BaseScreen
import com.zin.nuwaapp.ui.screens.HolderScreen
import com.zin.nuwaapp.ui.screens.SettingsScreen
import com.zin.nuwaapp.ui.theme.HolderBackground
import com.zin.nuwaapp.viewmodel.HolderViewModel

sealed class Screen(val route: String, val label: String) {
    data object Holder : Screen("holder", "Muse Holder")
    data object Base : Screen("base", "ZinBase")
    data object Settings : Screen("settings", "Pengaturan")
    data object Agent : Screen("agent/{accountId}", "Agent") {
        fun createRoute(accountId: Long): String = "agent/$accountId"
    }
    data object Home : Screen("holder", "Beranda")
    data object Detail : Screen("base", "Detail")
}

@Composable
fun NuwaApp(holderViewModel: HolderViewModel = viewModel()) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Holder.route,
        modifier = Modifier.fillMaxSize().background(HolderBackground)
    ) {
        composable(Screen.Holder.route) {
            HolderScreen(
                viewModel = holderViewModel,
                onOpenBase = { navController.navigate(Screen.Base.route) },
                onOpenAgent = { account ->
                    navController.navigate(Screen.Agent.createRoute(account.id))
                },
                onOpenSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        composable(Screen.Base.route) {
            BaseScreen(
                viewModel = holderViewModel,
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            route = Screen.Agent.route,
            arguments = listOf(
                navArgument("accountId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val accountId = backStackEntry.arguments?.getLong("accountId") ?: -1L
            val accounts by holderViewModel.accounts.collectAsState()
            val account = accounts.firstOrNull { it.id == accountId }
            if (account != null) {
                AgentWebScreen(
                    account = account,
                    onBack = { navController.popBackStack() }
                )
            } else {
                LaunchedEffect(accountId) {
                    navController.popBackStack()
                }
            }
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
