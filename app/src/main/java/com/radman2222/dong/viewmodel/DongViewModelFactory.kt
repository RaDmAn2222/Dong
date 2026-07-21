package com.radman2222.dong.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.radman2222.dong.repository.DongRepository
import com.radman2222.dong.repository.SettingsRepository

class DongViewModelFactory(
    private val repository: DongRepository,
    private val settingsRepository: SettingsRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(
        modelClass: Class<T>
    ): T {

        if (modelClass.isAssignableFrom(DongViewModel::class.java)) {
            return DongViewModel(
                repository,
                settingsRepository
            ) as T
        }

        throw IllegalArgumentException("Unknown ViewModel")
    }
}