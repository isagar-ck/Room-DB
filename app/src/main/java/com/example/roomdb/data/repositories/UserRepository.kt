package com.example.roomdb.data.repositories

import com.example.roomdb.data.local.dao.UserDeo
import com.example.roomdb.data.local.entities.UserData
import javax.inject.Inject

class UserRepository @Inject constructor(
    val dao: UserDeo
) {
    suspend fun insertUser(user: UserData) = dao.insertUser(user)
    suspend fun isUserExists(email: String) = dao.isUserExists(email)
    suspend fun getAllUser() = dao.getAllUsers()
    suspend fun delete(user: UserData) = dao.delete(user)
}