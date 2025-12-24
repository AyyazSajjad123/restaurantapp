package com.example.restaurantapp.di

import com.example.restaurantapp.data.repository.AuthRepositoryImpl
import com.example.restaurantapp.data.repository.RestaurantRepositoryImpl
import com.example.restaurantapp.domain.repository.AuthRepository
import com.example.restaurantapp.domain.repository.RestaurantRepository
import com.google.firebase.auth.FirebaseAuth // 🔥 Import
import com.google.firebase.firestore.FirebaseFirestore
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideFirestore(): FirebaseFirestore {
        return FirebaseFirestore.getInstance()
    }

    // 🔥 1. FirebaseAuth Provider
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()
    }

    @Provides
    @Singleton
    fun provideRestaurantRepository(firestore: FirebaseFirestore): RestaurantRepository {
        return RestaurantRepositoryImpl(firestore)
    }

    // 🔥 2. AuthRepository Provider
    @Provides
    @Singleton
    fun provideAuthRepository(auth: FirebaseAuth): AuthRepository {
        return AuthRepositoryImpl(auth)
    }
}