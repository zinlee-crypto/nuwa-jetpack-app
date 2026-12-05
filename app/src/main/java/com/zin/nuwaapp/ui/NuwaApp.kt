package com.zin.nuwaapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.zin.nuwaapp.ui.screens.DetailScreen
import com.zin.nuwaapp.ui.screens.HomeScreen
import com.zin.nuwaapp.ui.screens.SettingsScreen

sealed class Screen(val route: String, val label: String) {
    data object Home : Screen("home", "Beranda")
    data object Detail : Screen("detail", "Detail")
    data object Settings : Screen("settings", "Pengaturan")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuwaApp() {
    val navController = rememberNavController()
    val items = listOf(Screen.Home, Screen.Detail, Screen.Settings)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuwa Jetpack App") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                imageVector = when (screen) {
                                    Screen.Home -> Icons.Default.Home
                                    Screen.Detail -> Icons.Default.Info
                                    Screen.Settings -> Icons.Default.Settings
                                },
                                contentDescription = screen.label
                            )
                        },
                        label = { Text(screen.label) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Home.route) { HomeScreen() }
            composable(Screen.Detail.route) { DetailScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}
