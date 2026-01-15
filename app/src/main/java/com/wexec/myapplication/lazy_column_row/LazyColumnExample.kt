package com.wexec.myapplication.lazy_column_row

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
fun LazyColumnExample() {

    val names = listOf(
        "Ahmet",
        "Mehmet",
        "Ayşe",
        "Fatma",
        "Ali",
        "Zeynep"
    )
    Scaffold { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item {
                Text(
                    text = "Kullanıcı Listesi",
                    fontSize = 22.sp,
                    modifier = Modifier.padding(bottom = 8.dp)
                )
            }
            items(names) { name ->
                Text(
                    text = name,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(12.dp)
                )
            }

            itemsIndexed(names) { index, name ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFE3F2FD))
                        .padding(12.dp)
                        .clickable {

                        }
                ) {
                    Text(
                        text = "${index + 1}.",
                        fontSize = 16.sp,
                        modifier = Modifier.padding(end = 8.dp)
                    )

                    Text(
                        text = name,
                        fontSize = 16.sp
                    )
                }
            }
        }
    }


}
