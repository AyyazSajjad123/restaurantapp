package com.example.restaurantapp.domain.repository

import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    suspend fun login(email: String, pass: String): Result<Boolean>
    suspend fun signup(email: String, pass: String): Result<Boolean>
    fun getCurrentUser(): FirebaseUser?
    fun logout()
}