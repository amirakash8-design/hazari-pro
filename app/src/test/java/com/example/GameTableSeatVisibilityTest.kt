package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w800dp-h360dp-land")
class GameTableSeatVisibilityTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun landscapeTable_arrangingTimer_doesNotOverlapAnyOpponentBadge() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("guest_login_button").performScrollTo().performClick()
        composeRule.waitForIdle()

        composeRule.onNodeWithTag("start_free_game_button").performScrollTo().performClick()
        composeRule.waitForIdle()

        val topBounds = composeRule.onNodeWithTag("seat_badge_top").assertIsDisplayed().fetchSemanticsNode().boundsInRoot
        val leftBounds = composeRule.onNodeWithTag("seat_badge_left").assertIsDisplayed().fetchSemanticsNode().boundsInRoot
        val rightBounds = composeRule.onNodeWithTag("seat_badge_right").assertIsDisplayed().fetchSemanticsNode().boundsInRoot
        val timerBounds = composeRule.onNodeWithTag("arranging_timer").assertIsDisplayed().fetchSemanticsNode().boundsInRoot

        assertTrue(
            "Expected seat_badge_top (${topBounds.bottom}) to be above arranging_timer (${timerBounds.top})",
            topBounds.bottom <= timerBounds.top
        )
        assertTrue(
            "Expected seat_badge_left (${leftBounds.right}) to be left of arranging_timer (${timerBounds.left})",
            leftBounds.right <= timerBounds.left
        )
        assertTrue(
            "Expected arranging_timer (${timerBounds.right}) to be left of seat_badge_right (${rightBounds.left})",
            timerBounds.right <= rightBounds.left
        )
    }
}
