
package ua.kpi.its.state.edit

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.testTag
import org.jetbrains.compose.resources.stringResource
import ua.kpi.its.state.EditScreenTestTag
import ua.kpi.its.state.resources.Res
import ua.kpi.its.state.resources.base_salary
import ua.kpi.its.state.resources.developer
import ua.kpi.its.state.resources.designer
import ua.kpi.its.state.resources.efficiency
import ua.kpi.its.state.resources.enter_value
import ua.kpi.its.state.resources.experience
import ua.kpi.its.state.resources.get_salary
import ua.kpi.its.state.resources.invalid_efficiency

@Composable
fun EditScreen(
    onClick: (Double) -> Unit,
    modifier: Modifier = Modifier,
) {
    var baseSalary by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var efficiency by remember { mutableStateOf("") }
    var isDesigner by remember { mutableStateOf(false) }

    val baseSalaryValue = baseSalary.toDoubleOrNull()
    val experienceValue = experience.toIntOrNull()
    val efficiencyValue = efficiency.replace(',', '.').toDoubleOrNull()

    val efficiencyValid = !isDesigner ||
            (efficiency.isNotBlank() &&
                    efficiencyValue != null &&
                    efficiencyValue in 0.0..1.0)

    val formValid = baseSalary.isNotBlank() &&
            baseSalaryValue != null &&
            experience.isNotBlank() &&
            experienceValue != null &&
            efficiencyValid

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(Res.string.get_salary),
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = baseSalary,
            onValueChange = { value ->
                baseSalary = value.filter { it.isDigit() }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag(EditScreenTestTag.BaseSalaryInput.tag),
            label = { Text(stringResource(Res.string.base_salary)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = baseSalary.isBlank()
        )

        OutlinedTextField(
            value = experience,
            onValueChange = { value ->
                experience = value.filter { it.isDigit() }
            },
            modifier = Modifier
                .fillMaxWidth()
                .testTag(EditScreenTestTag.ExperienceInput.tag),
            label = { Text(stringResource(Res.string.experience)) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            isError = experience.isBlank()
        )

        Text(
            text = stringResource(Res.string.developer),
            style = MaterialTheme.typography.titleMedium
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { isDesigner = false },
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = !isDesigner,
                onClick = { isDesigner = false }
            )
            Text(stringResource(Res.string.developer))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { isDesigner = true },
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isDesigner,
                onClick = { isDesigner = true }
            )
            Text(stringResource(Res.string.designer))
        }

        AnimatedVisibility(visible = isDesigner) {
            OutlinedTextField(
                value = efficiency,
                onValueChange = { value ->
                    val filtered = value.filter {
                        it.isDigit() || it == '.' || it == ','
                    }
                    val separators = filtered.count { it == '.' || it == ',' }

                    if (separators <= 1) {
                        efficiency = filtered
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag(EditScreenTestTag.EfficiencyInput.tag),
                label = { Text(stringResource(Res.string.efficiency)) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true,
                isError = !efficiencyValid,
                supportingText = {
                    if (!efficiencyValid) {
                        Text(
                            if (efficiency.isBlank()) {
                                stringResource(Res.string.enter_value)
                            } else {
                                stringResource(Res.string.invalid_efficiency)
                            }
                        )
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val base = baseSalaryValue ?: return@Button
                val years = experienceValue ?: return@Button

                var salary = when {
                    years > 5 -> base * 1.2 + 500.0
                    years > 2 -> base + 200.0
                    else -> base
                }

                if (isDesigner) {
                    salary *= efficiencyValue ?: return@Button
                }

                onClick(salary)
            },
            enabled = formValid,
            modifier = Modifier
                .fillMaxWidth()
                .testTag(EditScreenTestTag.GetSalaryButton.tag)
        ) {
            Text(stringResource(Res.string.get_salary))
        }
    }
}

@Preview
@Composable
fun EditScreenPreview() {
    MaterialTheme {
        Surface {
            EditScreen({})
        }
    }
}
