package com.example.practice_4.ui.mainScreenDetails

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.ui.theme.Blue
import com.example.practice_4.ui.theme.Gray


@Composable
fun QuickActions() {
    Card(
        modifier = Modifier
            .width(72.dp)
            .height(50.dp),
        onClick = {},
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Gray),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)

    ) {
        Icon(
            Icons.Default.SwapHoriz,
            contentDescription = null,
        )

    }
}


@Preview
@Composable
fun QuickActionsPreview() {
    QuickActions()
}