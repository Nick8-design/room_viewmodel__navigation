package com.nickdieda.room_view.presentation.domain.data.local.dao


import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.nickdieda.room_view.presentation.domain.models.User
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Upsert
    suspend   fun upsertUser(user: User)

    @Query("SELECT COUNT(*) FROM User")
    fun getTotalSubjectCount(): Flow<Int>


    @Query("SELECT * From User Where username = :username")
    suspend fun getUserByUserName(username: String): User?

    @Query("DELETE FROM User Where username = :username")
    suspend fun deleteUser(username: String)

    @Query("SELECT * FROM User ")
    fun getAllUsers():Flow<List<User>>

}