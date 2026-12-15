package com.wagon.beacon.ui.navigation

/**
 * Top-level destinations shown in the bottom navigation bar.
 * Screen IDs match docs/14-screens.md (S3 Map, S7 Devices, S8 Groups, S11 Settings).
 */
enum class TopLevelDestination(
    val route: String,
    val labelRes: Int,
    val iconDescriptionRes: Int,
) {
    MAP(
        route = "map",
        labelRes = com.wagon.beacon.R.string.nav_map,
        iconDescriptionRes = com.wagon.beacon.R.string.nav_map,
    ),
    DEVICES(
        route = "devices",
        labelRes = com.wagon.beacon.R.string.nav_devices,
        iconDescriptionRes = com.wagon.beacon.R.string.nav_devices,
    ),
    GROUPS(
        route = "groups",
        labelRes = com.wagon.beacon.R.string.nav_groups,
        iconDescriptionRes = com.wagon.beacon.R.string.nav_groups,
    ),
    SETTINGS(
        route = "settings",
        labelRes = com.wagon.beacon.R.string.nav_settings,
        iconDescriptionRes = com.wagon.beacon.R.string.nav_settings,
    ),
}

object Routes {
    const val MAP = "map"
    const val DEVICES = "devices"
    const val GROUPS = "groups"
    const val SETTINGS = "settings"

    val topLevel = listOf(
        TopLevelDestination.MAP,
        TopLevelDestination.DEVICES,
        TopLevelDestination.GROUPS,
        TopLevelDestination.SETTINGS,
    )
}
