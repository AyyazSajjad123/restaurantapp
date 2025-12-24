package com.example.restaurantapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.restaurantapp.presentation.SharedViewModel
import com.example.restaurantapp.presentation.cart.CartScreen
import com.example.restaurantapp.presentation.checkout.CheckoutScreen
import com.example.restaurantapp.presentation.details.DetailScreen
import com.example.restaurantapp.presentation.home.HomeScreen
import com.example.restaurantapp.presentation.login.LoginScreen
import com.example.restaurantapp.presentation.login.SignupScreen
import com.example.restaurantapp.presentation.profile.ProfileScreen // 🔥 Import
import com.example.restaurantapp.presentation.navigation.Screen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    val navController = rememberNavController()
                    val sharedViewModel: SharedViewModel = hiltViewModel()

                    NavHost(navController = navController, startDestination = Screen.Login.route) {

                        composable(Screen.Login.route) {
                            LoginScreen(
                                onLoginSuccess = {
                                    navController.navigate(Screen.Home.route) { popUpTo(Screen.Login.route) { inclusive = true } }
                                },
                                onSignupClick = { navController.navigate(Screen.Signup.route) }
                            )
                        }

                        composable(Screen.Signup.route) {
                            SignupScreen(
                                onSignupSuccess = {
                                    navController.navigate(Screen.Home.route) { popUpTo(Screen.Login.route) { inclusive = true } }
                                },
                                onLoginClick = { navController.popBackStack() }
                            )
                        }

                        // Updated Home Screen
                        composable(Screen.Home.route) {
                            HomeScreen(
                                onProductClick = { item ->
                                    sharedViewModel.addSelectedItem(item)
                                    navController.navigate(Screen.Details.route)
                                },
                                onCartClick = { navController.navigate(Screen.Cart.route) },
                                // 🔥 Naya: Profile par jane ke liye
                                onProfileClick = { navController.navigate(Screen.Profile.route) }
                            )
                        }

                        composable(Screen.Details.route) {
                            DetailScreen(
                                item = sharedViewModel.selectedItem.value,
                                onBackClick = { navController.popBackStack() },
                                onAddToCart = { item -> sharedViewModel.addToCart(item) }
                            )
                        }

                        composable(Screen.Cart.route) {
                            CartScreen(
                                viewModel = sharedViewModel,
                                onBackClick = { navController.popBackStack() },
                                onPlaceOrder = { navController.navigate(Screen.Checkout.route) }
                            )
                        }

                        composable(Screen.Checkout.route) {
                            CheckoutScreen(
                                viewModel = sharedViewModel,
                                onBackClick = { navController.popBackStack() },
                                onOrderSuccess = {
                                    navController.navigate(Screen.Home.route) { popUpTo(Screen.Home.route) { inclusive = true } }
                                }
                            )
                        }

                        // 🔥 Profile Screen Added
                        composable(Screen.Profile.route) {
                            ProfileScreen(
                                onBackClick = { navController.popBackStack() },
                                onLogoutClick = {
                                    // Logout ke baad wapas Login screen par bhej do
                                    navController.navigate(Screen.Login.route) {
                                        popUpTo(Screen.Home.route) { inclusive = true }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}