package ua.kpi.its.state

import androidx.compose.ui.test.*
import androidx.compose.ui.test.v2.runComposeUiTest
import ua.kpi.its.state.result.ResultScreen
import kotlin.test.Test

class ResultScreenTest {
    @OptIn(ExperimentalTestApi::class)
    @Test
    fun displayCorrectTextForValueTest() = runComposeUiTest {
        val value = 1500.0 // Очікується "Middle"

        setContent {
            ResultScreen(value = value, onClick = {})
        }

        // Перевіряємо, що відображається текст "Middle"
        onNodeWithTag(ResultScreenTestTag.ResultText.tag)
            .assertExists()
            .assertTextEquals("Middle")
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun toggleBetweenTextAndNumberTest() = runComposeUiTest {
        val value = 1500.0

        setContent {
            ResultScreen(value = value, onClick = {})
        }

        // Спочатку відображається "Middle"
        onNodeWithTag(ResultScreenTestTag.ResultText.tag)
            .assertTextEquals("Middle")

        onNodeWithTag(ResultScreenTestTag.ResultImage.tag)
            .performClick()

        onNodeWithTag(ResultScreenTestTag.ResultText.tag)
            .assertTextEquals("1500.0")

        onNodeWithTag(ResultScreenTestTag.ResultImage.tag)
            .performClick()

        onNodeWithTag(ResultScreenTestTag.ResultText.tag)
            .assertTextEquals("Middle")
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun returnButtonNavigatesBackTest() = runComposeUiTest {
        var navigateBackCalled = false

        setContent {
            ResultScreen(value = 1500.0, onClick = { navigateBackCalled = true })
        }

        onNodeWithTag(ResultScreenTestTag.ReturnButton.tag)
            .performClick()

        assert(navigateBackCalled)
    }
}