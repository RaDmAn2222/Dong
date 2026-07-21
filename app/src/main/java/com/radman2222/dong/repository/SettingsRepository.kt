package com.radman2222.dong.repository

import com.radman2222.dong.data.preferences.SettingsManager
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.viewmodel.DongViewModel.ThemeMode
import kotlinx.coroutines.flow.Flow

class SettingsRepository(
    private val settingsManager: SettingsManager
) {

    val themeMode: Flow<ThemeMode> =
        settingsManager.themeMode

    val notifications: Flow<Boolean> =
        settingsManager.notifications

    val preferredCurrency: Flow<Currency> =
        settingsManager.preferredCurrency

    val lastNotificationIndex =
        settingsManager.lastNotificationIndex

    suspend fun setThemeMode(
        themeMode: ThemeMode
    ) {
        settingsManager.setThemeMode(themeMode)
    }

    suspend fun setNotifications(
        enabled: Boolean
    ) {
        settingsManager.setNotifications(enabled)
    }

    suspend fun setPreferredCurrency(
        currency: Currency
    ) {
        settingsManager.setPreferredCurrency(currency)
    }

    suspend fun setLastNotificationIndex(index: Int) {
        settingsManager.setLastNotificationIndex(index)
    }
}