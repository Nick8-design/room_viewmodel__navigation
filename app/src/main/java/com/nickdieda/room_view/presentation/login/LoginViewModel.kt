package com.nickdieda.room_view.presentation.login


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nickdieda.room_view.common.ScreenRoutes
import com.nickdieda.room_view.common.hashPassword
import com.nickdieda.room_view.presentation.domain.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
private val userRepository: UserRepository
): ViewModel() {


    val _state = MutableStateFlow(LoginState())
    val state = _state.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LoginState())


    private val _navigationEvent = MutableSharedFlow<String>()
    val navigationEvent = _navigationEvent.asSharedFlow()



    fun onEvent(event: LoginEvent) {
        when(event){
            LoginEvent.ErrorDismissed -> {
                _state.update {
                    it.copy(
                        isError = false
                    )
                }
            }
            LoginEvent.Login -> loginuser()
            is LoginEvent.PasswordChanged -> {
                _state.update {
                    it.copy(
                        password = event.password
                    )
                }
            }
            LoginEvent.TogglePasswordVisibility -> {
                _state.update {
                    it.copy(
                        isPasswordVisible = !it.isPasswordVisible
                    )
                }
            }
            is LoginEvent.UsernameChanged -> {
                _state.update {
                    it.copy(
                        username = event.username
                    )
                }

            }
        }
    }

    private fun loginuser() {
      viewModelScope.launch {
          try {
              if (state.value.username.isEmpty() || state.value.password.isEmpty()) {
                  _state.update {
                      it.copy(
                          isError = true
                      )
                  }
                  return@launch
              }

              val user =userRepository.getUserByUsername(state.value.username)

              if (user != null) {

                  if (user.password == hashPassword( state.value.password)) {
                      _navigationEvent.emit(ScreenRoutes.Dashboard.route)
                      _state.update {
                          it.copy(
                              isError = false,
                              passwordError = ""
                          )
                      }
                  } else {
                      _state.update {
                          it.copy(
                              isError = true,
                              passwordError = "Incorrect password"

                          )
                      }
                  }
              }else {
                  _state.update {
                      it.copy(
                          isError = true,
                          passwordError = "User does not exist."

                      )
                  }
              }


          }catch (error: Exception  ){
           error.printStackTrace()
              _state.update {
                  it.copy(
                      isError = true,
                      passwordError = "An error occurred"
                  )
              }
          }




      }




    }
}