package com.example.minhasdespesas.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector) {
    data object Home : Screen("home", "Início", Icons.Filled.Home)
    data object Ganhos : Screen("ganhos", "Ganhos", Icons.Filled.AccountBalanceWallet)
    data object Gastos : Screen("gastos", "Gastos", Icons.Filled.ShoppingCart)
    data object Sonhos : Screen("sonhos", "Sonhos", Icons.Filled.Star)
}

val bottomNavItems = listOf(Screen.Home, Screen.Ganhos, Screen.Gastos, Screen.Sonhos)
