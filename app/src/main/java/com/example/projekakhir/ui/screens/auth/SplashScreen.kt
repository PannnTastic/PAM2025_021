package com.example.projekakhir.ui.screens.auth

import android.window.SplashScreen
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.projekakhir.R
import com.example.projekakhir.navigation.Routes
import com.example.projekakhir.ui.viewmodel.AuthViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavHostController,
    viewModel: AuthViewModel = hiltViewModel()
){
    var startAnimation by remember { mutableStateOf(false) }
    val animation = animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(durationMillis = 1000),
        label = "splash"
    )

    val isLoggedIn by viewModel.isLoggedIn.collectAsState()
    val userRole by viewModel.userRole.collectAsState()

    LaunchedEffect(key1 = true) {
        startAnimation = true
        delay(2000)

        if (isLoggedIn){
            when(userRole){
                "admin" ->{
                    navController.navigate(Routes.AdminDashboard.route){
                        popUpTo(Routes.Splash.route){
                            inclusive = true
                        }
                    }
                }
                else -> {
                    navController.navigate(Routes.UserHome.route){
                        popUpTo(Routes.Splash.route){
                            inclusive = true
                        }
                    }
                }
            }
        } else {
            navController.navigate(Routes.Login.route){
                popUpTo(Routes.Splash.route){
                    inclusive = true
                }
            }
        }
    }
    Box(
        Modifier.fillMaxSize()
            .background(colorScheme.primary),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(R.drawable.kmti),
                contentDescription = null,
                Modifier.size(150.dp)
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = "KMTI",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onPrimary
            )

            Text(
                text = "Event & Merchandise",
                style = MaterialTheme.typography.bodyLarge,
                color = colorScheme.onPrimary.copy(alpha = 0.8f)
            )

            Spacer(modifier = Modifier.height(32.dp))

            CircularProgressIndicator(
                color = colorScheme.onPrimary,
                modifier = Modifier.size(32.dp)
            )
        }
    }
}