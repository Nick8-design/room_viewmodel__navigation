package com.nickdieda.room_view.presentation.signup

data class SignUpScreenState(
    val fullName: String = "",
    val username: String = "",
    val password: String = "",
    val isPasswordVisible: Boolean = false,
    val isError: Boolean = false,
    val usernameError : String= "",

    )
