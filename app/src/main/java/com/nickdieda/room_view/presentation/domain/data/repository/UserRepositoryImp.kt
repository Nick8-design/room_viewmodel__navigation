package com.nickdieda.room_view.presentation.domain.data.repository

import com.nickdieda.room_view.presentation.domain.data.local.dao.UserDao
import com.nickdieda.room_view.presentation.domain.models.User
import com.nickdieda.room_view.presentation.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class UserRepositoryImp  @Inject constructor(
    private val userDao: UserDao
): UserRepository {
    override suspend fun upsertUser(user: User) {
        userDao.upsertUser(user)
    }

    override fun getAllUser(): Flow<List<User>> {
      return  userDao.getAllUsers()
    }

    override suspend fun getUserByUsername(username: String): User? {
     return   userDao.getUserByUserName(username)

    }

    override suspend fun deleteUser(username: String) {
        userDao.deleteUser(username)

    }


}