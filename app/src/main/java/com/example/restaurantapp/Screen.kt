package com.example.restaurantapp.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login_screen")
    object Home : Screen("home_screen")
    object Details : Screen("detail_screen")
    object Cart : Screen("cart_screen")
    object Checkout : Screen("checkout_screen")
    object Signup : Screen("signup_screen")

    // 👇 Naya Rasta
    object Profile : Screen("profile_screen")
}