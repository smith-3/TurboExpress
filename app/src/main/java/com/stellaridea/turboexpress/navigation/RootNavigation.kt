package com.stellaridea.turboexpress.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.google.firebase.auth.FirebaseAuth
import com.stellaridea.turboexpress.ui.screen.login.SingUpScreen
import com.stellaridea.turboexpress.ui.screen.maps.MapsScreen
import com.stellaridea.turboexpress.ui.common.Exit

@Composable
fun RootNavigationGraph(navController: NavHostController) {
    val currentUser = FirebaseAuth.getInstance().currentUser
    val startDestination = if (currentUser == null) GraphRoot.LOGIN else GraphRoot.HOME

    NavHost(
        navController = navController,
        route = GraphRoot.ROOT,
        startDestination = GraphRoot.LOGIN
    ) {
        homeNav(navController)
        composable(route = GraphRoot.LOGIN) {
            SingUpScreen(navController)
        }
    }
}

fun NavGraphBuilder.homeNav(navController: NavHostController) {
    navigation(
        startDestination = Graph.HOME,
        route = GraphRoot.HOME
    ) {
        composable(route = Graph.PROFILE) {
            MapsScreen()
        }
        composable(route = Graph.HOME) {
            MapsScreen()
        }
        composable(route = Graph.PDF_TYPE_SELECTION) {
            SingUpScreen(navController)
        }
        composable(route = Graph.REPORT_IEE) {
            SingUpScreen(navController = navController)
        }
        composable(route = Graph.MORE_OPTIONS) {
            //MoreOptionsScreen(navController)
        }
        composable(route = Graph.RECENT_PDFS) {
            //RecentPDFsScreen(navController)
        }

        composable(route = Graph.SEARCH_DOCUMENT) {
            //CameraScreen(navController)
        }
        composable(route = Graph.PDF_CREATE) {
            SingUpScreen(navController = navController)
        }
        composable(route = Graph.EXIT) {
            Exit(navController)
        }
    }

}

object GraphRoot {
    const val ROOT = "root"
    const val LOGIN = "loginRoot"
    const val HOME = "homeRoot"
    const val PROFILE = "profileRoot"
}

object Graph {
    const val EXIT = "exitGraph"
    const val AUTHENTICATION = "authGraph"
    const val PRESENTATION = "presentation"
    const val HOME = "homeGraph"
    const val LOGIN = "login"
    const val PDF_CREATE = "register"
    const val GOOGLE_LOGIN = "googleLogin"
    const val REPORT_IEE = "reportIee"
    const val PDF_TYPE_SELECTION = "pdfTypeSelection"
    const val DOCUMENT_GENERATOR = "documentGenerator"
    const val MORE_OPTIONS = "moreOptions"
    const val RECENT_PDFS = "recentPDFs"
    const val PROFILE = "profile"
    const val HELP = "help"
    const val ABOUT = "about"
    const val PREFERENCES = "preferences"
    const val CAMERA = "camera"
    const val SEARCH_DOCUMENT = "searchDocument"
    const val GALLERY = "galleryImage"
}
