package com.wexec.myapplication.xox

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ResultScreen(navController: NavController, innerPadding: PaddingValues, winner: String = "") {

    Column(
        modifier = Modifier.padding(
            innerPadding
        ),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(text = if(winner == "draw") "Berabere!" else ("Kazanan: $winner"), fontWeight = FontWeight.Black, fontSize = 32.sp)
        Button(onClick = {
            navController.navigate("menu_screen"){
                popUpTo("menu_screen"){
                    inclusive = true
                }
            }
        }) {
            Text(text = "Tamam")
        }
    }


}
