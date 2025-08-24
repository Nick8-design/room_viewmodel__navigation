package com.nickdieda.room_view.presentation.domain.repository

import com.nickdieda.room_view.presentation.domain.models.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    suspend   fun upsertUser(user: User)


    fun getAllUser(): Flow<List<User>>


    suspend fun getUserByUsername(username: String): User?

    suspend fun deleteUser(username: String)



}