package ua.kpi.its.state

import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.*
import androidx.compose.ui.test.v2.runComposeUiTest
import ua.kpi.its.state.edit.EditScreen
import kotlin.test.Test

class EditScreenTest {

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun displayUITest() = runComposeUiTest {
        setContent {
            EditScreen(onClick = {})
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .assertExists()
            .assertIsDisplayed()

        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .assertExists()
            .assertIsDisplayed()

        onNode(withRole(Role.RadioButton).and(hasText("Developer")))
            .assertExists()
            .assertIsSelected()

        onNode(withRole(Role.RadioButton).and(hasText("Designer")))
            .assertExists()
            .assertIsNotSelected()

        // Кнопка повинна бути неактивною спочатку
        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .assertExists()
            .assertIsNotEnabled()
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun enableButtonWithValidInputTest() = runComposeUiTest {
        setContent {
            EditScreen(onClick = {})
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")

        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        // Кнопка повинна стати активною
        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .assertIsEnabled()
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun efficiencyInputVisibleForDesignerTest() = runComposeUiTest {
        setContent {
            EditScreen(onClick = {})
        }

        onNode(withRole(Role.RadioButton).and(hasText("Designer")))
            .performClick()

        onNodeWithTag(EditScreenTestTag.EfficiencyInput.tag)
            .assertExists()
            .assertIsDisplayed()

        onNodeWithTag(EditScreenTestTag.EfficiencyInput.tag)
            .performTextInput("0.8")

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")

        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        // Кнопка повинна стати активною
        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .assertIsEnabled()
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun navigateToResultScreenDeveloperTest() = runComposeUiTest {
        var resultValue: Double? = null

        setContent {
            EditScreen(onClick = { result ->
                resultValue = result
            })
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")
        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .performClick()

        assert(resultValue != null)
        val expectedBaseSalaryWithExperience = 1000 + 200 // Досвід більше 2 років
        val expectedResult = expectedBaseSalaryWithExperience * 1.0 // Коефіцієнт 1.0 для Developer
        assert(resultValue == expectedResult)
    }

    @OptIn(ExperimentalTestApi::class)
    @Test
    fun navigateToResultScreenDesignerTest() = runComposeUiTest {
        var resultValue: Double? = null

        setContent {
            EditScreen(onClick = { result ->
                resultValue = result
            })
        }

        onNodeWithTag(EditScreenTestTag.BaseSalaryInput.tag)
            .performTextInput("1000")
        onNodeWithTag(EditScreenTestTag.ExperienceInput.tag)
            .performTextInput("3")

        onNode(withRole(Role.RadioButton).and(hasText("Designer")))
            .performClick()

        onNodeWithTag(EditScreenTestTag.EfficiencyInput.tag)
            .performTextInput("0.8")

        onNodeWithTag(EditScreenTestTag.GetSalaryButton.tag)
            .performClick()

        assert(resultValue != null)
        val expectedBaseSalaryWithExperience = 1000 + 200 // Досвід більше 2 років
        val expectedResult = expectedBaseSalaryWithExperience * 0.8 // Коефіцієнт 0.8 для Designer
        assert(resultValue == expectedResult)
    }

    private fun withRole(role: Role) = SemanticsMatcher("${SemanticsProperties.Role.name} contains '$role'") {
        val roleProperty = it.config.getOrNull(SemanticsProperties.Role) ?: false
        roleProperty == role
    }
}