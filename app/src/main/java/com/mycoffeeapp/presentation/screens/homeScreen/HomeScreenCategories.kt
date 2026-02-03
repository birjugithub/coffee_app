package com.mycoffeeapp.presentation.screens.homeScreen

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun HomeScreenCategories() {

    val categories = listOf(
        "All Coffee",
        "Macchiato",
        "Latte",
        "Americano",
        "Snacks",
        "Desserts"
    )

    var selectedCategory by remember {
        mutableStateOf(categories.first())
    }

    LazyRow(
        modifier = Modifier.padding(bottom = 5.dp)
    ) {
        items(categories) { category ->
            CategoryChip(
                text = category,
                isSelected = category==selectedCategory,
                onSelected = {selectedCategory==category}
            )
        }
    }
}
