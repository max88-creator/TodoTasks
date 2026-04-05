package com.max_grank.sterzvezda_application.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.max_grank.sterzvezda_application.data.models.Priority
import com.max_grank.sterzvezda_application.ui.theme.LARGE_PADDING
import com.max_grank.sterzvezda_application.ui.theme.PRIORITY_INDICATOR_SIZE
import com.max_grank.sterzvezda_application.ui.theme.Typography

@Composable
fun PriorityItem(priority: Priority) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Canvas(
            modifier = Modifier
                .size(PRIORITY_INDICATOR_SIZE)) {
            drawCircle(color = priority.color)
        }
        Text(
            modifier = Modifier
                .padding(start = LARGE_PADDING),
            text = priority.name,
            style = Typography.bodyMedium,
            color = Color.Black
        )
    }
}

@Composable
@Preview
fun PriorityPreview() {
    PriorityItem(priority = Priority.LOW)
}