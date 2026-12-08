package com.example.practice_4.data.mainScreen.operationCards

import androidx.compose.ui.graphics.Color

val operationsData = Operation(
    title = "Все операции",
    subtitle = "Трат в августе",
    amount = "60 521 ₽",
    categories = listOf(
        Category("Продукты", Color(0xFF4CAF50), 0.4f),
        Category("Развлечения", Color(0xFFFF9800), 0.25f),
        Category("Транспорт", Color(0xFF2196F3), 0.2f),
        Category("Одежда", Color(0xFFE91E63), 0.15f)
    ))