package com.nickdieda.room_view.presentation.domain.di



import com.nickdieda.room_view.presentation.domain.data.repository.UserRepositoryImp
import com.nickdieda.room_view.presentation.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Singleton
    @Binds
    abstract fun bindUserRepository(
        imp: UserRepositoryImp
    ): UserRepository


}