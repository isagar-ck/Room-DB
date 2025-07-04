package com.example.roomdb.di

import android.content.Context
import androidx.room.Room
import com.example.roomdb.data.local.AppDataBase
import com.example.roomdb.data.local.dao.UserDeo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDataBase(@ApplicationContext context: Context): AppDataBase {
        return Room.databaseBuilder(context, AppDataBase::class.java, "app_database").build()
    }

    @Provides
    fun provideUserDao(appDataBase: AppDataBase): UserDeo = appDataBase.userDao()
}