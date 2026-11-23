package com.example.practice_4.data.bonusCard

import android.graphics.drawable.Icon
import android.media.Image
import androidx.compose.ui.graphics.painter.Painter

data class BonusCardData(
    val title: String,
    val offerCounts: Int,
    val partners: List<PartnerData>
)


data class PartnerData(
    val name: String,
    val logo: Painter
)