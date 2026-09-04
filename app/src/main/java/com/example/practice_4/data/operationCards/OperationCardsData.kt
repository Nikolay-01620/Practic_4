package com.example.practice_4.data.operationCards

import androidx.compose.ui.graphics.Color

data class OperationCardsData(
    val title: String,
    val subtitle: String,
    val amount: String,
    val categories: List<CategoryData>
)


data class CategoryData(
    val name: String,
    val color: Color,
    val percentage: Float
)
