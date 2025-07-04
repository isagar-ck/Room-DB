package com.example.roomdb.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.roomdb.data.local.dao.UserDeo
import com.example.roomdb.data.local.entities.UserData

@Database(entities = [UserData::class], version = 1, exportSchema = false)
abstract class AppDataBase : RoomDatabase() {
    abstract fun userDao(): UserDeo
}