package com.example.practice_4.data.bonusCard

import androidx.compose.ui.graphics.vector.ImageVector

data class Bonus(
    val title: String,
    val offerCounts: Int,
    val partners: List<Partner>
)


data class Partner(
    val name: String,
    val logo: ImageVector
)