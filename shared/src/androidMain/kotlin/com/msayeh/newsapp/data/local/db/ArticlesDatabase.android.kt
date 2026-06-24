package com.msayeh.newsapp.data.local.db

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

lateinit var appContext: Context

actual fun getDatabaseBuilder(): RoomDatabase.Builder<ArticlesDatabase> {
    val dbFile = appContext.getDatabasePath(ArticlesDatabase.DB_NAME)
    return Room.databaseBuilder(
        appContext,
        ArticlesDatabase::class.java,
        dbFile.absolutePath
    )
}