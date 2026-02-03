package com.mycoffeeapp.presentation.screens.detailsScreen

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.mycoffeeapp.R
import com.mycoffeeapp.presentation.screens.model.Product

@Composable
fun DetailsScreen(productId:Int,navController: NavController) {

    val products = listOf(
        Product(id = 1, "Epresso", "Strong and Rich", 20.0, R.drawable.coffee_2),
        Product(id = 2, "Latte", "Smooth and creamy", 30.0, R.drawable.coffee_3),
        Product(id = 3, "Cappuccino", "With chocolate", 20.0, R.drawable.coffee_1),
        Product(id = 4, "Mocha", "With cocoa flavor", 100.0, R.drawable.coffee_4),
        Product(id = 4, "Macchiato", "Bold and milky", 20.0, R.drawable.coffee_5),
        Product(id = 5, "Flate White", "Velvety", 250.0, R.drawable.coffee_6),
        Product(id = 6, "Iced Mocha", "Strong and Rich", 40.0, R.drawable.coffee_4),
        Product(id = 7, "Epresso", "Refreshing and Rich", 200.0, R.drawable.coffee_1)
    )

    var selectedProduct = products.find { it.id==productId }

    if (selectedProduct==null){
        //Text(text="Product not found!",color=Color.RED)
        Text(text = "Product not found!")
    }

    Scaffold(
        topBar = { TopAppBar(navController) },
        bottomBar = { DetailsScreenBottomBar() }) { innerPadding ->

        LazyColumn() {

            item {
                ProductDetailsContent(selectedProduct,innerPadding)
            }
        }

    }


}