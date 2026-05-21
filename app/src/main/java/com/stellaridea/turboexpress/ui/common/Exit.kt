package com.stellaridea.turboexpress.ui.common

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import com.stellaridea.turboexpress.navigation.GraphRoot
import com.stellaridea.turboexpress.ui.screen.login.SingUpViewModel

@Composable
fun Exit(navController: NavHostController, viewModel: SingUpViewModel = androidx.lifecycle.viewmodel.compose.viewModel()){
    viewModel.signOut {
        navController.navigate(GraphRoot.LOGIN){
            popUpTo(navController.graph.startDestinationId)
            launchSingleTop = true
        }
    }
}