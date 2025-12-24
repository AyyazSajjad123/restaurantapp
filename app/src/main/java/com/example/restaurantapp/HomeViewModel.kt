package com.example.restaurantapp.presentation.home

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.restaurantapp.common.Resource
import com.example.restaurantapp.domain.repository.RestaurantRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject
import androidx.hilt.navigation.compose.hiltViewModel

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: RestaurantRepository
) : ViewModel() {

    // UI State ko hold karne wala variable
    private val _state = mutableStateOf(HomeState())
    val state: State<HomeState> = _state

    init {
        getMenu()
    }

    private fun getMenu() {
        // Coroutine shuru karte hain
        // Yahan hum Repository function ko call kar rahe hain jo humne Phase 2 mein banaya tha
        repository.getMenu().onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _state.value = HomeState(foodItems = result.data ?: emptyList())
                }
                is Resource.Error -> {
                    _state.value = HomeState(error = result.message ?: "An unexpected error occurred")
                }
                is Resource.Loading -> {
                    _state.value = HomeState(isLoading = true)
                }
            }
        }.launchIn(viewModelScope)
    }
}