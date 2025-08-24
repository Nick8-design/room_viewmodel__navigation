package com.nickdieda.room_view.presentation.domain.data.local


import androidx.room.Database
import androidx.room.RoomDatabase

import com.nickdieda.room_view.presentation.domain.data.local.dao.UserDao
import com.nickdieda.room_view.presentation.domain.models.User

@Database(
    entities = [User::class],
    version = 1
)

abstract class AppDatabase: RoomDatabase() {
    abstract fun UserDao(): UserDao

}