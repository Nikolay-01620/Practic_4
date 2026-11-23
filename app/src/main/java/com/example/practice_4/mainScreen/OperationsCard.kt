package com.example.practice_4.mainScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.data.operationCards.Operation
import com.example.practice_4.data.operationCards.operationsData

@Composable
fun Card(data: Operation) {

    Card {
        Text(text = data.title)
        Text(text = data.subtitle)
        Text(text = data.amount)
    }
}

@Preview
@Composable
fun CardPreview() {
    Card(operationsData)
}