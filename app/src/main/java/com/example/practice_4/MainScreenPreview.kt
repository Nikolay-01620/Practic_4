import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.practice_4.NavigationBarExample
import com.example.practice_4.screens.MainScreen


@Preview(showBackground = true, name = "Expanded", device = "spec:width=411dp,height=1200dp")
@Composable
fun MainScreenPreview() {
    NavigationBarExample()
}