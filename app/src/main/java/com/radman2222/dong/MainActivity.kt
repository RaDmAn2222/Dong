package com.radman2222.dong

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.radman2222.dong.data.database.DatabaseProvider
import com.radman2222.dong.data.preferences.SettingsManager
import com.radman2222.dong.notifications.NotificationHelper
import com.radman2222.dong.notifications.NotificationScheduler
import com.radman2222.dong.repository.DongRepository
import com.radman2222.dong.repository.SettingsRepository
import com.radman2222.dong.ui.navigation.NavGraph
import com.radman2222.dong.ui.theme.DongTheme
import com.radman2222.dong.viewmodel.DongViewModel
import com.radman2222.dong.viewmodel.DongViewModel.ThemeMode
import com.radman2222.dong.viewmodel.DongViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        NotificationHelper(this).createChannel()

        setContent {
            val db = DatabaseProvider.getDatabase(applicationContext)

            val repository = DongRepository(
                db.groupDao(),
                db.personDao(),
                db.expenseDao(),
                db.expenseParticipantDao()
            )

            val settingsRepository =
                SettingsRepository(
                    SettingsManager(applicationContext)
                )

            val viewModel: DongViewModel = viewModel(factory = DongViewModelFactory(repository, settingsRepository))
            val themeMode by viewModel.themeMode.collectAsState()

            val notifications by viewModel.notifications.collectAsState()
            LaunchedEffect(notifications) {

                if (notifications) {
                    NotificationScheduler.enable(applicationContext)
                } else {
                    NotificationScheduler.disable(applicationContext)
                }
            }

            DongTheme(
                darkTheme = when (themeMode) {
                    ThemeMode.SYSTEM -> isSystemInDarkTheme()
                    ThemeMode.DARK -> true
                    ThemeMode.LIGHT -> false
                }
            ) {
                NavGraph(viewModel)
            }
        }
    }
}