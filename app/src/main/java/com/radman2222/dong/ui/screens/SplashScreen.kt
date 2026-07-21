package com.radman2222.dong.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.radman2222.dong.R
import com.radman2222.dong.viewmodel.DongViewModel
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {

    var logoVisible by remember { mutableStateOf(false) }
    var nameVisible by remember { mutableStateOf(false) }
    var sloganVisible by remember { mutableStateOf(false) }

    val themeMode by viewModel.themeMode.collectAsState()
    val logo = when (themeMode) {
        DongViewModel.ThemeMode.SYSTEM ->
            if (isSystemInDarkTheme())
                R.drawable.dong_logo_dark
            else
                R.drawable.dong_logo_light

        DongViewModel.ThemeMode.DARK ->
            R.drawable.dong_logo_dark

        DongViewModel.ThemeMode.LIGHT ->
            R.drawable.dong_logo_light
    }

    LaunchedEffect(Unit) {

        logoVisible = true

        delay(500)

        nameVisible = true

        delay(500)

        sloganVisible = true

        delay(1500)

        navController.navigate("home") {
            popUpTo("splash") {
                inclusive = true
            }
        }

    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center

    ) {

        AnimatedVisibility(
            visible = logoVisible,
            enter = fadeIn() + slideInVertically(initialOffsetY = { -150 })
        ) {

            Image(
                painter = painterResource(logo),
                contentDescription = "Dong Logo",
                modifier = Modifier.size(170.dp)
            )

        }

        Spacer(Modifier.height(24.dp))

        AnimatedVisibility(
            visible = nameVisible,
            enter = fadeIn()
        ) {
            Text(
                text = "Dong",
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(Modifier.height(12.dp))

        AnimatedVisibility(
            visible = sloganVisible,
            enter = fadeIn()
        ) {
            Text(
                text = "Everyone's share, accurate and simple",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

    }

}