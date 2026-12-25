package com.example.stepcounter.dashboard

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.shared.model.FitnessData

@Preview(
    name = "Compact Phone",
    widthDp = 360,
    heightDp = 800,
    showBackground = true
)
@Composable
private fun CompactDashboardPreview() {
    MaterialTheme {
        Surface {
            CompactDashboard(
                stepGoal = 1000,
                sendStatus = "Not sent",
                layoutLabel = "Compact",
                onDecrease = {},
                onIncrease = {},
                onSendToWatch = {},
                onSaveToFirebase = {}
            )
        }
    }
}

@Preview(
    name = "Tablet landscape (Light)",
    widthDp = 1280,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_NO,
    showBackground = true
)
@Preview(
    name = "Tablet landscape (Dark)",
    widthDp = 1280,
    heightDp = 800,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Composable
private fun WideDashboardPreview() {
    val colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
    MaterialTheme(colorScheme = colorScheme) {
        Surface {
            WideDashboard(
                stepGoal = 10000,
                sendStatus = "Not sent",
                layoutLabel = WindowWidthSizeClass.Expanded.label,
                cloudData = FitnessData(
                    dailyGoal = 10000,
                    steps = 6420,
                    heartRate = 72
                ),
                onDecrease = {},
                onIncrease = {},
                onSendToWatch = {},
                onSaveToFirebase = {},
                onGoalDropped = {},
                extraEditorContent = { GoalPresetRow() }
            )
        }
    }
}
