// Данные для карт
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.unit.sp


@Composable
fun DebitCard() {

}


@Composable
fun MiniBankCard(
    lastDigits: String,       // Например "6159"
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .width(32.dp)      // Ширина как на скрине
            .height(20.dp)     // Высота как на скрине
            .clip(RoundedCornerShape(3.dp)) // Скругление углов
            .background(
                Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF1A1A1C), // Темнее слева
                        Color(0xFF2C2C2E)  // Светлее справа
                    )
                )
            )
            // Тонкая рамка для четкости границ
            .border(
                width = 0.3.dp,
                color = Color(0xFF3A3A3C),
                shape = RoundedCornerShape(3.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 2.dp, end = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            Text(
                text = lastDigits,
                color = Color.White,
                fontSize = 5.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "МИР",
                color = Color.White,
                fontSize = 4.sp, // Очень маленький шрифт
                fontWeight = FontWeight.ExtraBold,
            )
        }
    }
}

@Preview
@Composable
fun MiniBankCardPreview() {
    MiniBankCard("5600")
}