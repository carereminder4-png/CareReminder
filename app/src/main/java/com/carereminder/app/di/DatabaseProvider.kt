package com.carereminder.app.di

import android.content.Context
import androidx.room.Room
import com.carereminder.app.data.local.CareReminderDatabase

object DatabaseProvider {

    private var database:
            CareReminderDatabase? = null

    fun provideDatabase(
        context: Context
    ): CareReminderDatabase {

        return database ?: Room.databaseBuilder(
            context,
            CareReminderDatabase::class.java,
            "care_reminder.db"
        ).build().also {
            database = it
        }
    }
}
