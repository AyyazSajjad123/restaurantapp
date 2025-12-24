package com.example.restaurantapp.presentation.home

import com.example.restaurantapp.data.model.FoodItem

data class HomeState(
    val isLoading: Boolean = false,
    val foodItems: List<FoodItem> = emptyList(),
    val error: String = ""
)