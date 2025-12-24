package com.example.restaurantapp.data.repository

import com.example.restaurantapp.common.Resource
import com.example.restaurantapp.data.model.FoodItem
import com.example.restaurantapp.domain.repository.RestaurantRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class RestaurantRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : RestaurantRepository {

    // Note: Yahan bhi "suspend" hata diya hai
    override fun getMenu(): Flow<Resource<List<FoodItem>>> = callbackFlow {
        trySend(Resource.Loading())
        val listener = firestore.collection("menu_items")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    trySend(Resource.Error("Error: ${error.message}"))
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val items = snapshot.toObjects(FoodItem::class.java)
                    trySend(Resource.Success(items))
                }
            }
        awaitClose { listener.remove() }
    }

    override suspend fun addFoodItem(item: FoodItem): Resource<Boolean> {
        return try {
            val docRef = firestore.collection("menu_items").document()
            val itemWithId = item.copy(id = docRef.id)
            docRef.set(itemWithId).await()
            Resource.Success(true)
        } catch (e: Exception) {
            Resource.Error(e.message ?: "Failed")
        }
    }
}