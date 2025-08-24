package com.nickdieda.room_view.presentation.domain.di


import android.app.Application
import androidx.room.Room
import com.nickdieda.room_view.presentation.domain.data.local.AppDatabase
import com.nickdieda.room_view.presentation.domain.data.local.dao.UserDao
import dagger.Module

import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        application: Application
    ): AppDatabase {
        return Room
            .databaseBuilder(
                application,
                AppDatabase::class.java,
                "room_view.db"
            )
            .build()
    }

    @Provides
    @Singleton
    fun provideUserDao(database: AppDatabase): UserDao{
        return database.UserDao()
    }


}