package com.example.stepcounter.dashboard
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun GoalStepper(
    stepsGoal: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit,
    modifier: Modifier = Modifier,
    largeNumber: Boolean = false,
    onGoalDropped: ((Int) -> Unit)? = null
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Wear Fitness",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(DashboardDimens.widePadding))

        Text(
            text = "Step Goal",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = onDecrease
            ) {
                Text("-")
            }

            Spacer(modifier = Modifier.width(16.dp))

            if (onGoalDropped != null) {
                GoalDropTarget(onGoalDropped = onGoalDropped) {
                    Text(
                        text = "$stepsGoal",
                        style = if (largeNumber) {
                            MaterialTheme.typography.displaySmall
                        } else {
                            MaterialTheme.typography.headlineSmall
                        }
                    )
                }

            } else {
                Text(
                    text = "$stepsGoal",
                    style = if (largeNumber) {
                        MaterialTheme.typography.displaySmall
                    } else {
                        MaterialTheme.typography.headlineSmall
                    }
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = onIncrease
            ) {
                Text("+")
            }
        }
    }
}