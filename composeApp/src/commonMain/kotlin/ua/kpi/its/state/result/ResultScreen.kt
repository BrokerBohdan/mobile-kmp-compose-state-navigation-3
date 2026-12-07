
package ua.kpi.its.state.result

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.stringResource
import ua.kpi.its.state.ResultScreenTestTag
import ua.kpi.its.state.resources.Res
import ua.kpi.its.state.resources.junior
import ua.kpi.its.state.resources.middle
import ua.kpi.its.state.resources.oligarch
import ua.kpi.its.state.resources.return_button
import ua.kpi.its.state.resources.senior
import ua.kpi.its.state.resources.tap_image

@Composable
fun ResultScreen(
    value: Double,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showSalary by remember { mutableStateOf(false) }

    val level = when {
        value <= 1000.0 -> stringResource(Res.string.junior)
        value <= 2000.0 -> stringResource(Res.string.middle)
        value <= 3000.0 -> stringResource(Res.string.senior)
        else -> stringResource(Res.string.oligarch)
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AnimatedContent(
            targetState = showSalary,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            label = "salaryResult"
        ) { showAmount ->
            Text(
                text = if (showAmount) {
                    "Зарплатня: ${"%.2f".format(value)}"
                } else {
                    level
                },
                modifier = Modifier.testTag(ResultScreenTestTag.ResultText.tag),
                style = MaterialTheme.typography.headlineMedium
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "💰",
            modifier = Modifier
                .clickable { showSalary = !showSalary }
                .testTag(ResultScreenTestTag.ResultImage.tag),
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(Res.string.tap_image),
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = onClick,
            modifier = Modifier.testTag(ResultScreenTestTag.ReturnButton.tag)
        ) {
            Text(stringResource(Res.string.return_button))
        }
    }
}

@Preview
@Composable
fun FinalScreenPreview() {
    MaterialTheme {
        Surface {
            ResultScreen(value = 1000.0, {})
        }
    }
}
