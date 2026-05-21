package com.stellaridea.turboexpress

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.stellaridea.turboexpress.navigation.RootNavigationGraph
import com.stellaridea.turboexpress.ui.theme.TurboExpressTheme

class MainActivity : ComponentActivity() {
    val viewModel = AppViewModel()
    val appState = viewModel.appState.value
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TurboExpressTheme (darkTheme = appState.darkState){
                // A surface container using the 'background' color from the theme
                    val navController = rememberNavController()
                    //ReportIeeScreen(navController = navController)
                    RootNavigationGraph(navController)
            }
        }
    }
}