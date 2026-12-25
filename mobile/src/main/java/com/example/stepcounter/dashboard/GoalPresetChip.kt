package com.example.stepcounter.dashboard

import android.content.ClipData
import android.view.View
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.draganddrop.dragAndDropSource
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draganddrop.DragAndDropTransferData
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalFoundationApi::class)

@Composable
fun GoalPresetChip(
    value: Int,
    modifier: Modifier = Modifier
) {
    Text(
        text = value.toString(),
        style = MaterialTheme.typography.labelLarge,
        modifier = modifier
            .background(
                color = MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(8.dp)
            )
            .padding(horizontal = 12.dp, vertical = 6.dp)
            .dragAndDropSource {
                startTransfer(
                    DragAndDropTransferData(
                        clipData = ClipData.newPlainText("stepGoal", value.toString()),
                        flags = View.DRAG_FLAG_GLOBAL
                    )
                )
            }
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp),

            )
            .padding(horizontal = 16.dp,
                vertical = 8.dp)
    )
}