package com.mycoffeeapp.presentation.screens.detailsScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mycoffeeapp.R
import com.mycoffeeapp.presentation.screens.model.Product
import com.mycoffeeapp.presentation.theme.IvoryWhite
import com.mycoffeeapp.presentation.theme.LightGray

@Composable
fun ProductDetailsContent(product: Product?, innterPadding: PaddingValues) {

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp).padding(innterPadding)
    ) {

        Image(painter = painterResource(product?.imageRes ?: R.drawable.default_bean ),
            contentDescription = product?.name,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )

        Spacer(modifier= Modifier.height(30.dp))

        product?.name?.let {
            Text(text=it,
                fontSize=24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }

        Spacer(modifier= Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text("Ice / Hot",
                fontSize=16.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )

            Icon(painter= painterResource(id= R.drawable.default_bean),
                contentDescription = "Bean",
                modifier = Modifier.background(
                    color= IvoryWhite,
                    shape = RoundedCornerShape(10.dp)
                )
                    .size(3.dp)
                    .padding(6.dp)
            )


        }


        Spacer(modifier= Modifier.height(24.dp))

        HorizontalDivider(color = Color.LightGray.copy(alpha = 0.5f))

        Spacer(modifier= Modifier.height(24.dp))


        product?.name?.let {
            Text(it,
                fontSize=24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }


        Spacer(modifier= Modifier.height(30.dp))

        product?.description?.let {
            Text(
                it,
                fontSize=16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(modifier= Modifier.height(60.dp))


        Text(
            "Size",
            fontSize=16.sp,
            fontWeight = FontWeight.Medium
        )


        Spacer(modifier= Modifier.height(12.dp))

        var selectedSizeText by remember { mutableStateOf("M") }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(30.dp)
        ) {

            listOf("S","M","L").forEach {size->

                SelectSizeChip(
                    sizeText = size,
                    selected = selectedSizeText==size,
                    onClick={selectedSizeText==size},
                    Modifier.weight(1f)
                        .height(4.dp)
                )
            }

        }

    }

}