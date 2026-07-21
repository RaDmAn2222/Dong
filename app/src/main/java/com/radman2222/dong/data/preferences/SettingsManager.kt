package com.radman2222.dong.data.preferences

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.viewmodel.DongViewModel.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "dong_settings"
)

class SettingsManager(
    private val context: Context
) {

    companion object {

        private val THEME_MODE =
            stringPreferencesKey("theme_mode")

        private val NOTIFICATIONS =
            booleanPreferencesKey("notifications")

        private val PREFERRED_CURRENCY =
            stringPreferencesKey("preferred_currency")

        private val LAST_NOTIFICATION_INDEX =
            intPreferencesKey("last_notification_index")
    }

    val themeMode: Flow<ThemeMode> =
        context.dataStore.data.map { preferences ->

            ThemeMode.valueOf(
                preferences[THEME_MODE]
                    ?: ThemeMode.SYSTEM.name
            )

        }

    val notifications: Flow<Boolean> =
        context.dataStore.data.map { preferences ->

            preferences[NOTIFICATIONS] ?: false

        }

    val preferredCurrency: Flow<Currency> =
        context.dataStore.data.map { preferences ->

            Currency.valueOf(
                preferences[PREFERRED_CURRENCY]
                    ?: Currency.USD.name
            )

        }

    val lastNotificationIndex =
        context.dataStore.data.map {
            it[LAST_NOTIFICATION_INDEX] ?: 0
        }

    suspend fun setThemeMode(
        themeMode: ThemeMode
    ) {

        context.dataStore.edit { preferences ->

            preferences[THEME_MODE] =
                themeMode.name

        }

    }

    suspend fun setNotifications(
        enabled: Boolean
    ) {

        context.dataStore.edit { preferences ->

            preferences[NOTIFICATIONS] =
                enabled

        }

    }

    suspend fun setPreferredCurrency(
        currency: Currency
    ) {

        context.dataStore.edit { preferences ->

            preferences[PREFERRED_CURRENCY] =
                currency.name

        }

    }

    suspend fun setLastNotificationIndex(index: Int) {
        context.dataStore.edit {
            it[LAST_NOTIFICATION_INDEX] = index
        }
    }
}