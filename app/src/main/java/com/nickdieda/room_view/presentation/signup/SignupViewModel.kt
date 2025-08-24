package com.nickdieda.room_view.presentation.signup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nickdieda.room_view.common.ScreenRoutes

import com.nickdieda.room_view.common.hashPassword
import com.nickdieda.room_view.presentation.domain.models.User
import com.nickdieda.room_view.presentation.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.lang.System.console
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val userRepository: UserRepository
): ViewModel() {

    val _state = MutableStateFlow(SignUpScreenState())

    val state = _state.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), SignUpScreenState())





    fun onEvent(event: SignupEvent) {
        when(event){
            SignupEvent.ErrorDismissed -> {
                _state.update {
                    it.copy(
                        isError = false
                    )
                }
            }
            is SignupEvent.FullNameChanged -> {
                _state.update {
                    it.copy(
                        fullName = event.fullName
                    )
                }
            }

            is SignupEvent.PasswordChanged -> {
                _state.update {
                    it.copy(
                        password = event.password
                    )
                }
            }
            SignupEvent.SignUp -> addUser()
            SignupEvent.TogglePasswordVisibility -> {
                _state.update {
                    it.copy(
                        isPasswordVisible = !it.isPasswordVisible
                    )
                }
            }
            is SignupEvent.UsernameChanged -> {
             viewModelScope.launch {
                 val user = userRepository.getUserByUsername(event.username)
                 if (user != null) {
                     _state.update {
                         it.copy(
                             isError = true,
                             usernameError = "Username already exists"
                         )
                     }

                 } else {
                     _state.update {
                         it.copy(
                             isError = false,
                             usernameError = ""
                         )
                     }
                 }
                     _state.update {
                         it.copy(
                             username = event.username,

                         )
                     }
                 }
             }


            }


        }


    private val _navigationEvent = MutableSharedFlow<String>()
    val navigationEvent = _navigationEvent.asSharedFlow()


    private fun addUser() {
        viewModelScope.launch {
            try {


                if (state.value.fullName.isEmpty() || state.value.password.isEmpty() || state.value.username.isEmpty()||state.value.isError ) {
                    _state.update {
                        it.copy(
                            isError = true,

                        )
                    }
                    return@launch
                }


                userRepository.upsertUser(
                    User(
                        fullname = state.value.fullName,
                        username = state.value.username,
                        password = hashPassword(state.value.password),
                        signupDate = System.currentTimeMillis()
                    )
                )


                _navigationEvent.emit(ScreenRoutes.Login.route)

                _state.update {
                    it.copy(
                      "",
                        "",
                       "",
                    )
                }


            }catch (error: Exception){
                error.printStackTrace()
                _state.update {
                    it.copy(
                        isError = true,


                    )
                }


            }

        }

    }


}