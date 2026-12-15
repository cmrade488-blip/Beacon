package com.example.beacon.ui.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.beacon.ui.theme.BeaconTheme
import org.junit.Rule
import org.junit.Test

/**
 * Smoke test for T0.7 navigation shell.
 * Verifies bottom bar destinations are reachable.
 */
class BeaconNavHostTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun bottomBar_navigatesToAllDestinations() {
        composeRule.setContent {
            BeaconTheme {
                BeaconNavHost()
            }
        }

        // Map is start destination
        composeRule.onNodeWithText("Map").assertIsDisplayed()
        composeRule.onNodeWithText("Live satellite map will appear here (Phase 3).").assertIsDisplayed()

        composeRule.onNodeWithText("Devices").performClick()
        composeRule.onNodeWithText("Your devices will be listed here (Phase 1).").assertIsDisplayed()

        composeRule.onNodeWithText("Groups").performClick()
        composeRule.onNodeWithText("Trusted groups and invites will appear here (Phase 4).").assertIsDisplayed()

        composeRule.onNodeWithText("Settings").performClick()
        composeRule.onNodeWithText("Sharing, notifications and privacy controls (later phases).").assertIsDisplayed()

        // Return to Map
        composeRule.onNodeWithText("Map").performClick()
        composeRule.onNodeWithText("Live satellite map will appear here (Phase 3).").assertIsDisplayed()
    }

    @Test
    fun mapTab_isSelectedOnLaunch() {
        composeRule.setContent {
            BeaconTheme {
                BeaconNavHost()
            }
        }

        // The bottom bar label "Map" for the selected item
        composeRule.onNodeWithText("Map").assertIsSelected()
    }
}
