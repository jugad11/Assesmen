package com.juan00005.letsgoldd.ui.profile

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.juan00005.letsgoldd.data.pref.UserPreferences
import com.juan00005.letsgoldd.data.pref.UserSession
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProfileViewModel(application: Application) : AndroidViewModel(application) {
    private val userPreferences = UserPreferences(application)

    val userSession: StateFlow<UserSession?> = userPreferences.userSession
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun updateProfile(name: String, email: String, avatarUri: String?) {
        viewModelScope.launch {
            userPreferences.saveSession(name, email, avatarUri)
        }
    }

    fun signOut() {
        viewModelScope.launch {
            userPreferences.clearSession()
        }
    }
}
