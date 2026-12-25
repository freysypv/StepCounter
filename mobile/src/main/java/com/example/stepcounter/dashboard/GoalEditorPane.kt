package com.example.stepcounter.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun GoalEditorPane(
    stepGoal: Int,
    sendStatus: String,
    showStatusHere: Boolean,
    onDecrease: () -> Unit = {},
    onIncrease: () -> Unit = {},
    onSendToWatch: () -> Unit = {},
    onSaveToFirebase: () -> Unit = {},
    modifier: Modifier = Modifier,
    extraContent: @Composable () -> Unit = {},
    onGoalDropped: ((Int) -> Unit)? = null
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        GoalStepper(
            stepsGoal = stepGoal,
            onDecrease = onDecrease,
            onIncrease = onIncrease,
            largeNumber = !showStatusHere,
            onGoalDropped = onGoalDropped,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        extraContent()

        SyncActions(
            sendStatus = sendStatus,
            onSendToWatch = onSendToWatch,
            onSaveToFirebase = onSaveToFirebase,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        )

        Spacer(modifier = Modifier.height(16.dp))



        if (showStatusHere && sendStatus.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = sendStatus)
        }
    }
}
