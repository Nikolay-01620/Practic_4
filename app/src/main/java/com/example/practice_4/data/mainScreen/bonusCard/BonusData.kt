package com.example.practice_4.data.mainScreen.bonusCard

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sip

// TODO если это какие-то моковые(тестовые) данные для просмотра экранов и прочего, так и называй их (mockBonusData), что бы отличать нужные переменные, от тестовых
// так же для таких данных можно будет потом завести отдельный модуль, пока что можешь это закинуть в отдельную папку что бы потом можно было проще переносить
val bonusData = Bonus(
    title = "Кэшбэк и бонусы",
    offerCounts = 2,
    partners = listOf(
        Partner(
            name = "Лемана про",
            logo = Icons.Default.Sip
        ),
        Partner(
            name = "Лемана про",
            logo = Icons.Default.Sip
        ),
        Partner(
            name = "Лемана про",
            logo = Icons.Default.Sip
        ),
    )
)