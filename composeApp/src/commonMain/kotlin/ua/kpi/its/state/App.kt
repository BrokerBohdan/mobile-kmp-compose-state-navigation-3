package ua.kpi.its.state

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import ua.kpi.its.state.main.MainScreen

private val AppColorScheme = lightColorScheme(
    primary = Color(0xFF3949AB),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFDDE1FF),
    onPrimaryContainer = Color(0xFF101B62),

    secondary = Color(0xFF625B71),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE8DEF8),
    onSecondaryContainer = Color(0xFF1E192B),

    tertiary = Color(0xFF7D5260),
    onTertiary = Color(0xFFFFFFFF),

    background = Color(0xFFF8F7FF),
    onBackground = Color(0xFF191A20),

    surface = Color(0xFFF8F7FF),
    onSurface = Color(0xFF191A20),

    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF)
)

@Composable
fun App() {
    MaterialTheme(
        colorScheme = AppColorScheme
    ) {

        /**
         * ***********************************************************************
         * ***********************************************************************
         * *************** NO NEED TO EDIT AFTER THIS POINT **********************
         * ***********************************************************************
         * ***********************************************************************
         */
        MainScreen()
    }
}