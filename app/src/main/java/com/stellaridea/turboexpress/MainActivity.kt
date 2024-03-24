package com.stellaridea.turboexpress

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.stellaridea.turboexpress.navigation.RootNavigationGraph
import com.stellaridea.turboexpress.ui.theme.TurboExpressTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TurboExpressTheme {
                // A surface container using the 'background' color from the theme
                Surface(modifier = Modifier.background(MaterialTheme.colorScheme.background)) {
                    val navController = rememberNavController()
                    //ReportIeeScreen(navController = navController)
                    RootNavigationGraph(navController)
                }
            }
        }
    }
}