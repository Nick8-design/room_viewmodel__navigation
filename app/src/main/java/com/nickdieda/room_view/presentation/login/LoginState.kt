package com.nickdieda.room_view.presentation.login

data class LoginState(
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isError: Boolean = false,
    val passwordError:String = "",
)
