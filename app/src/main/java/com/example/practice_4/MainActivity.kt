package com.example.practice_4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.practice_4.navigation.NavigationBarExample
import com.example.practice_4.ui.theme.Practice_4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practice_4Theme {
                NavigationBarExample()
            }
        }
    }
}
