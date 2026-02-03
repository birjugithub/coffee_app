package com.mycoffeeapp.presentation.screens.detailsScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.R
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(navController: NavController){

//    Scaffold() {
//        TopAppBar(
//            title={ Text("Details") },
//            actions = {
//                Icon(
//                    imageVector = Icons.Filled.Favorite, // Use a built-in icon
//                    contentDescription = "Favorite Icon", // For accessibility
//                    tint = MaterialTheme.colorScheme.primary)
//            },
//            navigationIcon = {
////                Icon(
////                    painter = painterResource(id = R.drawable),
////                    contentDescription = "Coffee icon"
////                )
//
//                Icon(
//                    painter = painterResource(com.mycoffeeapp.R.drawable.regular_outline_filter),
//                    contentDescription = "Coffee icon")
//            }
//
//        )
//    }



    TopAppBar(
        title={ Text("Details",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold) },
        actions={
            Icon(painter= painterResource(id= com.mycoffeeapp.R.drawable.regular_outline_heart),
                contentDescription = "Add to Favorites",
                modifier = Modifier.padding(end=12.dp).size(30.dp))
        },
        navigationIcon={
            Icon(painter= painterResource(id= com.mycoffeeapp.R.drawable.regular_outline_arrow_left),
                contentDescription = "Back Button",
                modifier = Modifier.size(45.dp).padding(start=12.dp)
                    .clickable(onClick = {navController.navigateUp()})
            )
        }
    )


}