package com.max_grank.sterzvezda_application.data.models

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [TodoTask::class],
    version = 1,
    exportSchema = false)
abstract class TodoDataBase: RoomDatabase() {

    abstract fun todoDao(): ToDoDao
}