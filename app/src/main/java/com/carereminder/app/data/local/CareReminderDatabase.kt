package com.carereminder.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [TaskEntity::class],
    version = 1
)
abstract class CareReminderDatabase :
    RoomDatabase() {

    abstract fun taskDao(): TaskDao
}
