package com.msayeh.newsapp.data.local.db

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import com.msayeh.newsapp.data.local.dao.ArticlesDao
import com.msayeh.newsapp.data.local.entity.ArticleEntity

@Database(entities = [ArticleEntity::class], version = 1)
@ConstructedBy(ArticlesDatabaseConstructor::class)
abstract class ArticlesDatabase : RoomDatabase() {
    abstract val dao: ArticlesDao

    companion object {
        const val DB_NAME = "articles_db"
    }
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object ArticlesDatabaseConstructor : RoomDatabaseConstructor<ArticlesDatabase>

expect fun getDatabaseBuilder(): RoomDatabase.Builder<ArticlesDatabase>