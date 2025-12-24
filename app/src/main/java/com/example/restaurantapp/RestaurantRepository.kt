package com.example.restaurantapp.domain.repository

import com.example.restaurantapp.common.Resource
import com.example.restaurantapp.data.model.FoodItem
import kotlinx.coroutines.flow.Flow

interface RestaurantRepository {
    // Note: Yahan se "suspend" hata diya gaya hai
    fun getMenu(): Flow<Resource<List<FoodItem>>>

    suspend fun addFoodItem(item: FoodItem): Resource<Boolean>

    interface RestaurantRepository {
        suspend fun getMenuItems(): List<FoodItem>
    }
}

