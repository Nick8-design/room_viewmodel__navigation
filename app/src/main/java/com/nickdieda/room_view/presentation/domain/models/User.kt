package com.nickdieda.room_view.presentation.domain.models

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class User(
    val fullname: String,
    @PrimaryKey
    val username: String,
    val password: String,
    val signupDate: Long
)
