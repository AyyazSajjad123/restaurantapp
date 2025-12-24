package com.example.restaurantapp.presentation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.restaurantapp.data.model.FoodItem
import com.example.restaurantapp.data.model.Order
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class SharedViewModel @Inject constructor(
    private val firestore: FirebaseFirestore // 🔥 Firestore inject kiya
) : ViewModel() {

    var selectedItem = mutableStateOf<FoodItem?>(null)
        private set

    var cartItems = mutableStateListOf<FoodItem>()
        private set

    fun addSelectedItem(item: FoodItem) {
        selectedItem.value = item
    }

    fun addToCart(item: FoodItem) {
        cartItems.add(item)
    }

    fun getTotalPrice(): Double {
        return cartItems.sumOf { it.price }
    }

    // 🚀 Order Place karne ka function
    fun placeOrder(address: String, phone: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        val newOrder = Order(
            items = cartItems.toList(),
            totalPrice = getTotalPrice(),
            address = address,
            phone = phone,
            timestamp = System.currentTimeMillis()
        )

        firestore.collection("orders")
            .add(newOrder)
            .addOnSuccessListener {
                cartItems.clear() // Order ho gaya, cart khali karo
                onSuccess()
            }
            .addOnFailureListener { e ->
                onError(e.message ?: "Order failed")
            }
    }
}