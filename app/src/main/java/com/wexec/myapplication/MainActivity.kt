package com.wexec.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.wexec.myapplication.dice.DiceScreen
import com.wexec.myapplication.halfiyatlari.HalScreen
import com.wexec.myapplication.halfiyatlari.HalViewModel
import com.wexec.myapplication.halfiyatlari.RetrofitInstance
import com.wexec.myapplication.lazy_column_row.LazyColumnExample
import com.wexec.myapplication.trakyalogin.SetupAuthNavGraph
import com.wexec.myapplication.ui.theme.MyApplicationTheme
import com.wexec.myapplication.viewmodelexample.ViewModelExample
import com.wexec.myapplication.viewmodelexample.ViewModelExampleScreen
import com.wexec.myapplication.xox.SetupXoxNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                //SetupAuthNavGraph(rememberNavController())
                //DiceScreen()
                //SetupXoxNavGraph(rememberNavController())
                //LazyColumnExample()
                //LazyRowExample()

                /*
                val viewModel = ViewModelProvider(this)[ViewModelExample::class.java]
                ViewModelExampleScreen(viewModel)
                */

                val factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return HalViewModel(RetrofitInstance.retrofit) as T
                    }
                }

                val viewModel: HalViewModel = viewModel(factory = factory)

                HalScreen(viewModel)



            }
        }
    }
}
