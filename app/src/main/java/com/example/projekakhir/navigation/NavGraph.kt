package com.example.projekakhir.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.projekakhir.ui.screens.admin.AdminDashboardScreen
import com.example.projekakhir.ui.screens.admin.CreateCategoryScreen
import com.example.projekakhir.ui.screens.admin.CreateEventScreen
import com.example.projekakhir.ui.screens.admin.CreateMerchScreen
import com.example.projekakhir.ui.screens.admin.EditCategoryScreen
import com.example.projekakhir.ui.screens.admin.EditEventScreen
import com.example.projekakhir.ui.screens.admin.EditMerchScreen
import com.example.projekakhir.ui.screens.admin.ManageCategoriesScreen
import com.example.projekakhir.ui.screens.admin.ManageEventsScreen
import com.example.projekakhir.ui.screens.admin.ManageMerchScreen
import com.example.projekakhir.ui.screens.admin.ManageTransactionsScreen
import com.example.projekakhir.ui.screens.admin.TransactionDetailScreen
import com.example.projekakhir.ui.screens.auth.LoginScreen
import com.example.projekakhir.ui.screens.auth.RegisterScreen
import com.example.projekakhir.ui.screens.auth.SplashScreen
import com.example.projekakhir.ui.screens.user.CheckoutScreen
import com.example.projekakhir.ui.screens.user.EventDetailScreen
import com.example.projekakhir.ui.screens.user.EventsScreen
import com.example.projekakhir.ui.screens.user.MerchDetailScreen
import com.example.projekakhir.ui.screens.user.MerchScreen
import com.example.projekakhir.ui.screens.user.MyTransactionsScreen
import com.example.projekakhir.ui.screens.user.ProfileScreen
import com.example.projekakhir.ui.screens.user.UserHomeScreen

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.projekakhir.ui.viewmodel.AuthViewModel
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun NavGraph(
    navController : NavHostController,
    startDestination: String = Routes.Splash.route
){
    val authViewModel: AuthViewModel = hiltViewModel()
    val isLoggedIn by authViewModel.isLoggedIn.collectAsState()

    var wasLoggedIn by remember { mutableStateOf(false) }

    LaunchedEffect(isLoggedIn) {
        if (wasLoggedIn && !isLoggedIn) {
            navController.navigate(Routes.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
        wasLoggedIn = isLoggedIn
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ){
        composable(
            Routes.Splash.route
        ){
            SplashScreen(navController)
        }
        composable(
            Routes.Login.route
        ){
            LoginScreen(navController)
        }
        composable(
            Routes.Register.route
        ) {
            RegisterScreen(navController)
        }
        composable(
            Routes.UserHome.route
        ){
            UserHomeScreen(navController)
        }
        composable(
            Routes.Events.route
        ){
            EventsScreen(navController)

        }
        composable(
            Routes.Merch.route
        ){
            MerchScreen(navController)
        }
        composable(
            route = Routes.EventDetail.route,
            arguments = listOf(navArgument("slug"){
                type = NavType.StringType
            })
        ){ backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug") ?:""
            EventDetailScreen(navController,slug)

        }
        composable(
            route = Routes.MerchDetail.route,
            arguments = listOf(navArgument("slug"){
                type = NavType.StringType
            })
        ){ backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug") ?: ""
            MerchDetailScreen(navController,slug)

        }
        composable(
            Routes.Profile.route
        ){
            ProfileScreen(navController)
        }
        composable(
            Routes.MyTransactions.route
        ){
            MyTransactionsScreen(navController)
        }
        composable(
            route = Routes.Checkout.route,
            arguments = listOf(
                navArgument("type"){
                    type = NavType.StringType
                },
                navArgument("slug"){
                    type = NavType.StringType
                }
            )
        ){backStackEntry ->
            val type = backStackEntry.arguments?.getString("type") ?: ""
            val slug = backStackEntry.arguments?.getString("slug") ?: ""
            val size = backStackEntry.savedStateHandle.get<String>("size")
            CheckoutScreen(navController, type = type, slug, selectedSize = size)

        }
        composable(
            Routes.AdminDashboard.route
        ){
            AdminDashboardScreen(navController)
        }
        composable(
            Routes.ManageEvents.route
        ){
            ManageEventsScreen(navController)
        }
        composable(
            Routes.CreateEvents.route
        ){
            CreateEventScreen(navController)
        }
        composable(
            route = Routes.EditEvents.route,
            arguments = listOf(navArgument("slug"){
                type = NavType.StringType
            })
        ){ backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug") ?: ""
            EditEventScreen(navController,slug)

        }
        composable(
            Routes.ManageMerch.route
        ){
            ManageMerchScreen(navController)
        }
        composable(
            Routes.CreateMerch.route
        ){
            CreateMerchScreen(navController)
        }
        composable(
            route = Routes.EditMerch.route,
            arguments = listOf(navArgument("slug"){
                type = NavType.StringType
            })
        ){backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug") ?: ""
            EditMerchScreen(navController,slug)
        }
        composable(
            Routes.ManageTransactions.route
        ){
            ManageTransactionsScreen(navController)
        }
        composable(
            route = Routes.TransactionDetail.route,
            arguments = listOf(navArgument("id"){
                type = NavType.IntType
            })
        ){ backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            TransactionDetailScreen(navController,id)

        }
        composable(
            Routes.ManageCategories.route
        ){
            ManageCategoriesScreen(navController)
        }
        composable(
            Routes.CreateCategory.route
        ){
            CreateCategoryScreen(navController)
        }
        composable(
            route = Routes.EditCategory.route,
            arguments = listOf(navArgument("slug") { type = NavType.StringType })
        ) { backStackEntry ->
            val slug = backStackEntry.arguments?.getString("slug") ?: ""
            EditCategoryScreen(navController,slug)

        }

    }
}