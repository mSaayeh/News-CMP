package com.msayeh.newsapp.data.local.db

import androidx.room.Room
import androidx.room.RoomDatabase
import platform.Foundation.NSHomeDirectory

actual fun getDatabaseBuilder(): RoomDatabase.Builder<ArticlesDatabase> {
    val dbFile = NSHomeDirectory() + "/" + ArticlesDatabase.DB_NAME
    return Room.databaseBuilder<ArticlesDatabase>(
        name = dbFile,
        factory = { ArticlesDatabaseConstructor.initialize() }
    )
}