package com.max_grank.sterzvezda_application.di

import android.content.Context
import androidx.room.Room
import com.max_grank.sterzvezda_application.data.models.TodoDataBase
import com.max_grank.sterzvezda_application.util.Constants
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Singleton
    @Provides
    fun provideDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(
        context,
        TodoDataBase::class.java,
        Constants.DATABASE_NAME
    ).build()

    @Singleton
    @Provides
    fun provideDao(dataBase: TodoDataBase) = dataBase.todoDao()
}