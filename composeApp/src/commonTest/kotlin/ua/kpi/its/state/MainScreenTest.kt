package ua.kpi.its.state

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import ua.kpi.its.state.main.EditRoute
import ua.kpi.its.state.main.MainScreen
import ua.kpi.its.state.main.ResultRoute
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

class MainScreenTest {
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun navigationWorksCorrectlyTest() = runComposeUiTest {
        val backStack = NavBackStack<NavKey>(EditRoute)

        setContent {
            MainScreen(backStack = backStack)
        }

        runOnIdle {
            assertEquals(EditRoute, backStack.last())
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")

        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .performClick()

        waitForIdle()

        runOnIdle {
            assertIs<ResultRoute>(backStack.last())
        }

        val expectedText = "Middle"

        onNodeWithTag(ResultScreenTestTag.ResultText.tag)
            .assertExists()
            .assertTextEquals(expectedText)
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun navigationBackToEditScreenTest() = runComposeUiTest {
        val backStack = NavBackStack<NavKey>(EditRoute)

        setContent {
            MainScreen(backStack = backStack)
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")

        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .performClick()

        waitForIdle()

        onNodeWithTag(ResultScreenTestTag.ReturnButton.tag)
            .performClick()

        waitForIdle()

        runOnIdle {
            assertEquals(EditRoute, backStack.last())
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .assertExists()
            .assertTextEquals("1000")
    }
}
