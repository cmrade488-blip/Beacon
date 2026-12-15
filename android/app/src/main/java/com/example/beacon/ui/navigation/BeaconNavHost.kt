package com.example.beacon.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Devices
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Devices
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.beacon.ui.devices.DevicesScreen
import com.example.beacon.ui.groups.GroupsScreen
import com.example.beacon.ui.map.MapScreen
import com.example.beacon.ui.settings.SettingsScreen

private data class NavItem(
    val destination: TopLevelDestination,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val navItems = listOf(
    NavItem(TopLevelDestination.MAP, Icons.Filled.Map, Icons.Outlined.Map),
    NavItem(TopLevelDestination.DEVICES, Icons.Filled.Devices, Icons.Outlined.Devices),
    NavItem(TopLevelDestination.GROUPS, Icons.Filled.Group, Icons.Outlined.Group),
    NavItem(TopLevelDestination.SETTINGS, Icons.Filled.Settings, Icons.Outlined.Settings),
)

@Composable
fun BeaconNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        modifier = modifier,
        bottomBar = {
            NavigationBar {
                navItems.forEach { item ->
                    val selected = currentDestination
                        ?.hierarchy
                        ?.any { it.route == item.destination.route } == true
                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            navController.navigate(item.destination.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                contentDescription = stringResource(item.destination.iconDescriptionRes),
                            )
                        },
                        label = { Text(stringResource(item.destination.labelRes)) },
                    )
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.MAP,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(Routes.MAP) {
                MapScreen(
                    onSosClick = {
                        // TODO(T5.1): navigate to SOS hold-to-confirm flow
                    },
                )
            }
            composable(Routes.DEVICES) { DevicesScreen() }
            composable(Routes.GROUPS) { GroupsScreen() }
            composable(Routes.SETTINGS) { SettingsScreen() }
        }
    }
}
