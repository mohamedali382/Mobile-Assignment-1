package com.example.mobile_assignment1
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Database

@Database(entities = [recipes::class], version = 1)
abstract class AppDB : RoomDatabase() {

    abstract fun dao(): recipesDao

    companion object {
        private var instance: AppDB? = null

        fun getDB(context: Context): AppDB {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    context,
                    AppDB::class.java,
                    "recipe.db"
                ).allowMainThreadQueries().build()
            }
            return instance!!
        }
    }
}