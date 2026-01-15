package com.wexec.myapplication.lazy_column_row

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LazyRowExample() {

    val fruits = listOf("Elma", "Muz", "Çilek", "Portakal", "Kivi", "Üzüm")

    Scaffold { innerPadding ->
        LazyRow(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                Text(
                    text = "Meyve Listesi:",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(end = 16.dp)
                )
            }

            items(fruits) { fruit ->
                Box(
                    modifier = Modifier
                        .size(width = 100.dp, height = 80.dp)
                        .background(Color(0xFFFFF9C4))
                        .clickable {
                            // item click işlemleri
                        },
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(
                        text = fruit,
                        fontSize = 16.sp
                    )
                }
            }
            itemsIndexed(fruits) { index, fruit ->
                Box(
                    modifier = Modifier
                        .size(width = 120.dp, height = 80.dp)
                        .background(Color(0xFFB2DFDB))
                        .clickable {

                        },
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(
                        text = "${index + 1}. $fruit",
                        fontSize = 16.sp
                    )
                }
            }
        }
    }

}
