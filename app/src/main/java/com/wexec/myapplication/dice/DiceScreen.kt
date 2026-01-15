package com.wexec.myapplication.dice

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

@Composable
fun DiceScreen() {
    var dice1 by remember { mutableIntStateOf(
        randomDice()
    ) }
    var dice2 by remember { mutableIntStateOf(
        randomDice()
    ) }
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .clickable(
                    onClick = {
                        dice1 = randomDice()
                        dice2 = randomDice()
                    }
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            val dice1Text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color.Blue,
                        background = Color.Yellow,
                    )
                ) {
                    append("Dice 1: ${dice1}")
                }
            }
            val dice2Text = buildAnnotatedString {
                withStyle(
                    style = SpanStyle(
                        color = Color.Blue,
                        background = Color.Red,
                    )
                ) {
                    append("Dice 2: ${dice2}")
                }
            }

            Row {
                Text(text = dice1Text)
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = dice2Text)
            }

        }
    }
}

fun randomDice(): Int {
    return (1..6).random()
}