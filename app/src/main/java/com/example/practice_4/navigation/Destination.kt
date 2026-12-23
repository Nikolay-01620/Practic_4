package com.example.practice_4.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationCity
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Payment
import androidx.compose.ui.graphics.vector.ImageVector

enum class Destination(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val contentDescription: String
) {
    MainScreen("mainScreen", "Главная", Icons.Filled.Home, "Главная"),
    PaymentsScreen("paymentsScreen", "Платежи", Icons.Filled.Payment, "Платежи"),
    CityScreen("cityScreen", "Город", Icons.Filled.LocationCity, "Город"),
    ChatScreen("chatScreen", "Чат", Icons.Filled.Chat, "Чат"),
    MoreScreen("moreScreen", "Ещё", Icons.Filled.MoreHoriz, "Ещё")
}