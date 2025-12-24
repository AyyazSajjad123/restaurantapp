package com.example.restaurantapp.data.model

data class Order(
    val orderId: String = "",
    val items: List<FoodItem> = emptyList(),
    val totalPrice: Double = 0.0,
    val address: String = "",
    val phone: String = "",
    val status: String = "Pending", // Pending, Cooked, Delivered
    val timestamp: Long = System.currentTimeMillis()
)