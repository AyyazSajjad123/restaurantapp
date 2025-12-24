package com.example.restaurantapp.presentation.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person // Icon Import
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.restaurantapp.data.model.FoodItem
import com.example.restaurantapp.presentation.components.FoodItemCard

@OptIn(ExperimentalMaterial3Api::class) // TopAppBar ke liye zaroori
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    onProductClick: (FoodItem) -> Unit,
    onCartClick: () -> Unit,
    onProfileClick: () -> Unit // 🔥 Naya Parameter
) {
    val state = viewModel.state.value

    Scaffold(
        // 🔥 Top Bar Add kiya hai
        topBar = {
            TopAppBar(
                title = { Text("Menu") },
                actions = {
                    IconButton(onClick = onProfileClick) {
                        Icon(Icons.Default.Person, contentDescription = "Profile")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCartClick) {
                Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "Go to Cart")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // ... Baaki code same hai ...
            if (state.foodItems.isNotEmpty()) {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(state.foodItems) { item ->
                        FoodItemCard(
                            item = item,
                            onItemClick = { clickedItem -> onProductClick(clickedItem) }
                        )
                    }
                }
            } else if (!state.isLoading && state.error.isBlank()) {
                Column(modifier = Modifier.align(Alignment.Center)) {
                    Text("No items found!", style = MaterialTheme.typography.headlineSmall)
                }
            }
            if(state.error.isNotBlank()) {
                Text(text = state.error, color = MaterialTheme.colorScheme.error, modifier = Modifier.align(Alignment.Center))
            }
            if(state.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
        }
    }
}