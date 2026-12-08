package com.example.practice_4.data.mainScreen.bonusCard

import androidx.compose.ui.graphics.vector.ImageVector

data class Bonus(
    val title: String,
    val offerCounts: Int,
    val partners: List<Partner>
)

data class Partner(
    val name: String,
    val logo: ImageVector
    // TODO Сделай поле [logo] нуллабельным, потому что в реальном проекте может быть такое,
    // что у партнера допустим нет логотипа, или его нет на бэке, в таком случае надо уметь обрабатывать отсутсвие картинки на стороне мобилы
    // в твоем проекте в этом нет прям сильной необходимости, но для практики можно такое провернуть
)