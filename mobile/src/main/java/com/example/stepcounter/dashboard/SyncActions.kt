package com.example.stepcounter.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SyncActions(
    sendStatus: String,
    onSendToWatch: () -> Unit,
    onSaveToFirebase: () -> Unit,
    modifier: Modifier = Modifier,
    showsStatus: Boolean = true
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = onSendToWatch
        ) {
            Text("Send to watch")
        }
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onSaveToFirebase
        ) {
            Text(text = "Send to Firebase")
        }

        if (showsStatus){
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Status: $sendStatus",
            style = MaterialTheme.typography.bodyMedium
        )}
    }
}