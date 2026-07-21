package com.radman2222.dong.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.radman2222.dong.ui.components.BottomBar
import com.radman2222.dong.ui.components.SettingsItem
import com.radman2222.dong.viewmodel.DongViewModel
import com.radman2222.dong.R
import com.radman2222.dong.ui.navigation.Routes

data class Setting(
    val title: String,
    val subtitle: String,
    val type: SettingType,
    val icon: Int
)

enum class SettingType {
    CURRENCY,
    THEME_MODE,
    NOTIFICATIONS,
    ABOUT
}

@Composable
fun SettingsScreen(
    navController: NavController,
    viewModel: DongViewModel = viewModel()
) {

    val themeMode by viewModel.themeMode.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val preferredCurrency by viewModel.preferredCurrency.collectAsState()

    val settings = listOf(

        Setting(
            "Default Currency",
            preferredCurrency.name,
            SettingType.CURRENCY,
            R.drawable.ic_circle_euro
        ),

        Setting(
            "Theme",
            when (themeMode.name) {
                "SYSTEM" -> "System"
                "LIGHT" -> "Light"
                "DARK" -> "Dark"
                else -> "System"
            },
            SettingType.THEME_MODE,
            R.drawable.ic_moon
        ),

        Setting(
            "Notifications",
            "Manage reminders",
            SettingType.NOTIFICATIONS,
            R.drawable.ic_bell
        ),

        Setting(
            "About Dong",
            "Version 1.0",
            SettingType.ABOUT,
            R.drawable.ic_info
        )

    )

    Scaffold(

        bottomBar = {

            BottomBar(navController)

        },

        containerColor = MaterialTheme.colorScheme.background

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            item {

                Spacer(modifier = Modifier.height(16.dp))

            }

            item {

                Text(
                    text = "Settings",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary
                )

            }

            item {

                Text(
                    text = "Customize your experience",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

            item {

                Spacer(modifier = Modifier.height(8.dp))

            }

            items(settings) { setting ->

                when (setting.type) {

                    SettingType.THEME_MODE -> {

                        SettingsItem(
                            setting = setting,
                            onClick = {
                                navController.navigate(Routes.Theme)
                            }
                        )

                    }

                    SettingType.NOTIFICATIONS -> {

                        SettingsItem(
                            setting = setting,
                            checked = notifications,
                            onCheckedChange = {
                                viewModel.setNotifications(it)
                            }
                        )

                    }

                    else -> {

                        SettingsItem(
                            setting = setting,
                            onClick = {

                                when (setting.type) {

                                    SettingType.CURRENCY ->
                                        navController.navigate(Routes.Currency)


                                    SettingType.ABOUT ->
                                        navController.navigate(Routes.About)

                                    else -> {}
                                }

                            }
                        )

                    }

                }
            }

            item {

                HorizontalDivider(
                    modifier = Modifier.padding(vertical = 8.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )

            }

            item {

                Column(
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {

                    Text(
                        text = "Dong",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Text(
                        text = "Developed by RaDmAn2222",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

            }

            item {

                Spacer(modifier = Modifier.height(90.dp))

            }

        }

    }

}