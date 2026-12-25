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
import androidx.compose.ui.res.stringResource
import com.example.stepcounter.R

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
        // String Resources Called by R.
        Button(
            onClick = onSendToWatch
        ) {
            Text(text = stringResource(R.string.send_to_watch))
        }
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onSaveToFirebase
        ) {
            Text(text = stringResource(R.string.save_to_firebase))
        }

        if (showsStatus) {
            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.status_prefix, sendStatus),
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}