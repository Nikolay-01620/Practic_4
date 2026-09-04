package com.example.practice_4.mainScreen

import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice_4.data.operationCards.CategoryData
import com.example.practice_4.data.operationCards.OperationCardsData
import com.example.practice_4.data.operationCards.operationsData

@Composable
fun OperationCards(data: OperationCardsData) {

    Card() {
        Text(text = data.title)
        Text(text = data.subtitle)
        Text(text = data.amount)
    }
}


@Preview
@Composable
fun OperationCardsPreview() {
    OperationCards(operationsData)
}