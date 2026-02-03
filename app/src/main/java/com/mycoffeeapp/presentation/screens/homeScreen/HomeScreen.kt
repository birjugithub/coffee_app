package com.mycoffeeapp.presentation.screens.homeScreen

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.mycoffeeapp.R // Replace with your package's R import
import com.mycoffeeapp.presentation.screens.model.Product

import com.mycoffeeapp.presentation.ui_components.MyBottomNavBar

@Composable
fun HomeScreen(navController: NavController) {

    val location = "New Delhi Laxmi Nagar"
    val activity = (LocalContext.current as? Activity)


    BackHandler(enabled = true) {
        // This block will be executed when the user presses the back button
        activity?.finish()
    }

    Scaffold(
        bottomBar = { MyBottomNavBar() }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f / 3f)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF303030),
                            Color(0xFF1F1F1F),
                            Color(0xFF121212)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp)
                .padding(innerPadding)
        ) {


            val products=listOf(
                Product(id=1,"Epresso","Strong and Rich",20.0,R.drawable.coffee_2),
                Product(id=2,"Latte","Smooth and creamy",30.0,R.drawable.coffee_3),
                Product(id=3,"Cappuccino","With chocolate",20.0,R.drawable.coffee_1),
                Product(id=4,"Mocha","With cocoa flavor",100.0,R.drawable.coffee_4),
                Product(id=4,"Macchiato","Bold and milky",20.0,R.drawable.coffee_5),
                Product(id=5,"Flate White","Velvety",250.0,R.drawable.coffee_6),
                Product(id=6,"Iced Mocha","Strong and Rich",40.0,R.drawable.coffee_4),
                Product(id=7,"Epresso","Refreshing and Rich",200.0,R.drawable.coffee_1)
            )


            ProductsGrid(products,navController){
                Text(
                    text = "Location",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = location,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                    Icon(
                        imageVector = Icons.Default.KeyboardArrowDown,
                        contentDescription = "Change Location"
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))


                MySearchBar()

                Spacer(modifier = Modifier.height(20.dp))

//            Image(
////                painter = painterResource(R.drawable.banner_1),
//                painter = painterResource(R.drawable.banner),
//                contentDescription = "A meaningful description of your image",
//
//            )


                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(16.dp))
                ) {
                    Image(
                        painter = painterResource(R.drawable.banner_1),
                        contentDescription = null,
                        modifier = Modifier.matchParentSize(),
                        contentScale = ContentScale.Crop
                    )

                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(Color.Transparent, Color.Black.copy(alpha = 0.5f))
                                )
                            )
                    )
                }


                Spacer(modifier = Modifier.height(16.dp))

                HomeScreenCategories()

            }

        }

    }

}