package com.wexec.myapplication.viewmodelexample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun ViewModelExampleScreen(viewModel: ViewModelExample) {
    val name by viewModel.name.observeAsState("")
    val surName by viewModel.surname.observeAsState("")

    Column (
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ){
        MyText("$name $surName")
        MyTextField(name, onNameChanged = {
            viewModel.setName(it)
        })
        MyTextField(surName, onNameChanged = {
            viewModel.setSurname(it)
        })
    }
}

@Composable
fun MyText(name:String){
    Text(text = "Hello $name")
}

@Composable
fun MyTextField(name:String,onNameChanged :(String)->Unit){
    TextField(
        value =name,
        onValueChange = {
            onNameChanged(it)
        },
        modifier = Modifier.fillMaxWidth()
    )
}