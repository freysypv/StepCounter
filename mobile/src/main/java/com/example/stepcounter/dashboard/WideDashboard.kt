package com.example.stepcounter.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shared.model.FitnessData

@Composable
fun WideDashboard(
    stepGoal: Int,
    sendStatus: String,
    layoutLabel: String,
    cloudData: FitnessData?,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    onSendToWatch: () -> Unit,
    onSaveToFirebase: () -> Unit,
    onGoalDropped: (Int) -> Unit,
    modifier: Modifier = Modifier,
    extraEditorContent: @Composable () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 40.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {
        Text(
            text = "Layout: $layoutLabel",
            style = MaterialTheme.typography.labelLarge
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            GoalEditorPane(
                stepGoal = stepGoal,
                sendStatus = sendStatus,
                showStatusHere = false,
                onDecrease = onDecrease,
                onIncrease = onIncrease,
                onSendToWatch = onSendToWatch,
                onSaveToFirebase = onSaveToFirebase,
                modifier = Modifier.weight(DashboardDimens.paneWeightEditor),
                onGoalDropped =onGoalDropped,
                extraContent = extraEditorContent,
            )
            VerticalDivider()
            DashboardInfoPane(
                sendStatus = sendStatus,
                cloudData = cloudData,
                modifier = Modifier.weight(DashboardDimens.paneWeightEditor)
            )
        }
    }
}
