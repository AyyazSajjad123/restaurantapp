package com.example.restaurantapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class RestaurantApp : Application() {
    // Yeh class Hilt ko batati hai ke app start ho gayi hai
    // Iske bina app crash kar jayegi agar @AndroidEntryPoint use kiya toh
}