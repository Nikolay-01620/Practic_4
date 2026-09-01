package com.example.practice_4.mainScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.data.cardsData

@Composable
fun PromotionalCards() {
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(
            items = cardsData,
            key = { it.id }
        ) { cardData ->
            PromoCard(
                title = cardData.title,
                colors = cardData.colors,
                modifier = Modifier.width(160.dp)
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
fun PromotionalCardsPreview() {
    PromotionalCards()
}