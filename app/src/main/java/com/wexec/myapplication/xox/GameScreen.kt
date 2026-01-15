package com.wexec.myapplication.xox

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


data class GameBox(val value: String = "")

@Composable
fun GameScreen(
    navController: NavController,
    innerPadding: PaddingValues,
    gameMode: String
) {

    var playerTurn by remember { mutableStateOf("player1") }
    val scope = rememberCoroutineScope()

    val gameBoxList = remember {
        mutableStateListOf(
            GameBox(), GameBox(), GameBox(),
            GameBox(), GameBox(), GameBox(),
            GameBox(), GameBox(), GameBox()
        )
    }

    Column(
        modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = when (playerTurn) {
                "player1" -> "Sıra: X"
                "player2" -> "Sıra: O"
                else -> "Sıra: Bilgisayar"
            },
            fontSize = 20.sp
        )

        Spacer(modifier = Modifier.height(32.dp))

        Column {
            for (i in 0..2) {
                Row {
                    for (j in 0..2) {
                        val index = i * 3 + j
                        val boxValue = gameBoxList[index].value

                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .padding(4.dp)
                                .background(
                                    color = when (boxValue) {
                                        "X" -> Color(0xFFBBDEFB)
                                        "O" -> Color(0xFFFFCDD2)
                                        else -> Color(0xFFE0E0E0)
                                    },
                                    shape = RoundedCornerShape(12.dp)
                                )
                                .clickable(
                                    enabled = boxValue.isEmpty() && playerTurn != "bilgisayar"
                                ) {
                                    gameBoxList[index] = GameBox("X")
                                    playerTurn = if (gameMode == "duo") "player2" else "bilgisayar"

                                    val winner = checkWinner(gameBoxList)
                                    if (winner != null) {
                                        navController.navigate("result_screen/$winner")
                                        return@clickable
                                    }

                                    if (isDraw(gameBoxList)) {
                                        navController.navigate("result_screen/draw")
                                        return@clickable
                                    }

                                    if (playerTurn == "bilgisayar") {
                                        scope.launch {
                                            delay(800)

                                            val emptyIndex = gameBoxList.indexOfFirst { it.value.isEmpty() }
                                            if (emptyIndex != -1) {
                                                gameBoxList[emptyIndex] = GameBox("O")
                                                playerTurn = "player1"

                                                val aiWinner = checkWinner(gameBoxList)
                                                if (aiWinner != null) {
                                                    navController.navigate("result_screen/$aiWinner")
                                                } else if (isDraw(gameBoxList)) {
                                                    navController.navigate("result_screen/draw")
                                                }
                                            }
                                        }
                                    }
                                }
                            ,
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = boxValue,
                                fontSize = 36.sp,
                                color = Color.Black
                            )
                        }
                    }
                }
            }
        }
    }
}


fun checkWinner(gameBoxList: List<GameBox>): String? {

    val winningCombinations = listOf(
        listOf(0, 1, 2),
        listOf(3, 4, 5),
        listOf(6, 7, 8),
        listOf(0, 3, 6),
        listOf(1, 4, 7),
        listOf(2, 5, 8),
        listOf(0, 4, 8),
        listOf(2, 4, 6)
    )

    for (combination in winningCombinations) {
        val (a, b, c) = combination

        val value = gameBoxList[a].value
        if (
            value.isNotEmpty() &&
            value == gameBoxList[b].value &&
            value == gameBoxList[c].value
        ) {
            return value
        }
    }

    return null
}

fun isDraw(gameBoxList: List<GameBox>): Boolean {
    return gameBoxList.all { it.value.isNotEmpty() }
}
