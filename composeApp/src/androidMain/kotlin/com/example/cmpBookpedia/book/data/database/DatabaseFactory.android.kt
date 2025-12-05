package com.example.cmpBookpedia.book.data.database

import android.content.Context
import androidx.room.Room.databaseBuilder
import androidx.room.RoomDatabase

actual class DatabaseFactory(
    private val context: Context
) {
    actual fun create(): RoomDatabase.Builder<FavoriteBookDatabase> {
        val appContext = context.applicationContext
        val dbFile = appContext.getDatabasePath(FavoriteBookDatabase.DB_NAME)

        return databaseBuilder(
            context = appContext,
            name = dbFile.absolutePath
        )
    }
}