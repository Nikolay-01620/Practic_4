package com.example.practice_4.data.mainScreen.operationCards

import androidx.compose.ui.graphics.Color

data class Operation(
    val title: String,
    val subtitle: String,
    val amount: String,
    val categories: List<Category>
)

data class Category(
    val name: String,
    val color: Color,
    val percentage: Float
)
