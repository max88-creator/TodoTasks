package com.max_grank.sterzvezda_application.data.models

import androidx.compose.ui.graphics.Color
import com.max_grank.sterzvezda_application.ui.theme.HighPriorityColor
import com.max_grank.sterzvezda_application.ui.theme.LowPriorityColor
import com.max_grank.sterzvezda_application.ui.theme.MediumPriorityColor
import com.max_grank.sterzvezda_application.ui.theme.NonePriorityColor

enum class Priority(val color: Color) {

    HIGH(HighPriorityColor),
    MEDIUM(MediumPriorityColor),
    LOW(LowPriorityColor),
    NONE(NonePriorityColor)
}