package com.example.roomdb.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.roomdb.data.local.entities.UserData

@Dao
interface UserDeo {
    @Insert
    suspend fun insertUser(vararg users: UserData)

    @Query("SELECT EXISTS(SELECT * FROM userData WHERE email = :email)")
    suspend fun isUserExists(email: String) : Boolean

    @Query("SELECT * FROM userData")
    suspend fun getAllUsers() : List<UserData>

    @Delete
    suspend fun delete(users: UserData)
}