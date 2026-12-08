package com.example.practice_4.ui.mainScreenDetails.other

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun PromoCard(
    title: String,
    colors: List<Color>,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier
            .height(100.dp)
            .width(100.dp)
            .clip(RoundedCornerShape(20.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth() // TODO Почему не fillMaxSize? -  (тогда прямоугольника белого не будет)
                .background(
                    brush = Brush.verticalGradient(colors = colors)
                )
                .padding(12.dp)
        ) {
            Text(
                modifier = Modifier.align(Alignment.BottomStart),
                text = title,
                color = Color.White,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PromoCardPreview() {
    PromoCard("5 000 $\nза друга", listOf(Color(0xFF8BC34F), Color(0xFF4CAF50)))
}