package com.example.stepcounter.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shared.model.FitnessData

@Composable
fun DashboardInfoPane(
    sendStatus: String,
    cloudData: FitnessData?,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Cloud document",
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = "fitnessData / demo_user",
                style = MaterialTheme.typography.bodySmall
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (cloudData == null) {
                Text(text = "No document yet. Tap save to Firebase on phone or tablet.")
            } else {
                Text(text = "Daily Goal: ${cloudData.dailyGoal}")
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = "Steps: ${cloudData.steps}")
            }

            Spacer(modifier = Modifier.weight(1f))

            if (sendStatus.isNotBlank()) {
                Text(
                    text = "Status: $sendStatus",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
