package com.nickdieda.room_view.presentation.signup

sealed class SignupEvent(){
    data class FullNameChanged(val fullName: String): SignupEvent()
    data class UsernameChanged(val username: String): SignupEvent()
    data class PasswordChanged(val password: String): SignupEvent()
    object SignUp: SignupEvent()
    object TogglePasswordVisibility: SignupEvent()
    object ErrorDismissed: SignupEvent()



}
