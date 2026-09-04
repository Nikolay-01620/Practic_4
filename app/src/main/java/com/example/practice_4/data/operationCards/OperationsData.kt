package com.example.practice_4.data.operationCards

import androidx.compose.ui.graphics.Color

val operationsData = OperationCardsData(
    title = "Все операции",
    subtitle = "Трат в августе",
    amount = "60 521 ₽",
    categories = listOf(
        CategoryData("Продукты", Color(0xFF4CAF50), 0.4f),
        CategoryData("Развлечения", Color(0xFFFF9800), 0.25f),
        CategoryData("Транспорт", Color(0xFF2196F3), 0.2f),
        CategoryData("Одежда", Color(0xFFE91E63), 0.15f)
    ))