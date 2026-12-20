package com.example.practice_4.ui.mainScreenDetails

import MiniBankCard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CurrencyRuble
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practice_4.ui.theme.Blue


@Composable
fun AccountCard() {
    Card(
        modifier = Modifier.shadow(
            elevation = 8.dp,
            shape = RoundedCornerShape(16.dp),
            clip = false,
        ), colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                IconRuble()
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(text = "514,70 р", fontWeight = FontWeight.Bold)
                    Text(text = "Black")
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = " \uD83D\uDC51 0 р", modifier = Modifier
                        .align(Alignment.Top)
                )
            }
            MiniBankCard("6159", modifier = Modifier.padding(horizontal = 52.dp))
        }
    }
}

@Composable
fun MiniBankCards(modifier: Modifier) {
    Row() {

    }
}

data class DebitCardData(
    val lastFourDigits: String,
    val paymentSystem: String
)

@Composable
fun IconRuble() {
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(Blue)
            .padding(8.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color.White,
                            Color.White,
                            Color.White,
                            Blue
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.CurrencyRuble,
                contentDescription = null,
                tint = Blue,
                modifier = Modifier.size(15.dp),

                )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AccountCardPreview() {
    AccountCard()
}