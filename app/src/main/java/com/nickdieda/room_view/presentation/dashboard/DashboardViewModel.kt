package com.nickdieda.room_view.presentation.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.navArgument
import com.nickdieda.room_view.presentation.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {

val _state = MutableStateFlow(DashboardState())
    val state = _state.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DashboardState())



    fun getUserDetails(username: String){
        viewModelScope.launch {
            val user = userRepository.getUserByUsername(username)

            _state.value = _state.value.copy(
                fullName = user?.fullname ?: "Session is over",
                username = user?.username ?: "user"
            )

        }
    }

}

