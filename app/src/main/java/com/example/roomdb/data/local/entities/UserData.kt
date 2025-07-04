package com.example.roomdb.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "userData")
data class UserData(
    @PrimaryKey(autoGenerate = true) @ColumnInfo("user_id") val userID: Int = 0,
    @ColumnInfo("user_name") val userName: String,
    @ColumnInfo("email") val email: String,
    @ColumnInfo("password") val password: String
)
