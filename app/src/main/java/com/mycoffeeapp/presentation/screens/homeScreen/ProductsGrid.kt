package com.mycoffeeapp.presentation.screens.homeScreen

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mycoffeeapp.presentation.screens.model.Product
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.navigation.NavController

@Composable
fun ProductsGrid(
    product: List<Product>,
    navController: NavController,
    topContent:@Composable ()-> Unit

){

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(vertical = 8.dp)) {
        item{
            topContent()
        }
            items(product.chunked(2)) { rowItem ->

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {


                    // First product (always exists)
                    ProductCard(
                        product = rowItem[0],
                        modifier = Modifier.weight(1f),
                        navController
                    )

                    if (rowItem.size == 2) {
                        // Second product
                        ProductCard(
                            product = rowItem[1],
                            modifier = Modifier.weight(1f),
                            navController
                        )
                    } else {
                        // Empty space to keep grid alignment
                        Spacer(modifier = Modifier.weight(1f))
                    }
            }

        }
    }

}