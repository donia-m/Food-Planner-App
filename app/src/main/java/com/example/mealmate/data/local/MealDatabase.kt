package com.example.mealmate.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        FavoriteMealEntity::class,
        PlannedMealEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MealDatabase : RoomDatabase() {

    abstract fun favoriteMealDao():
            FavoriteMealDao

    abstract fun plannedMealDao():
            PlannedMealDao

    companion object {

        @Volatile
        private var INSTANCE: MealDatabase? = null

        fun getDatabase(
            context: Context
        ): MealDatabase {

            return INSTANCE
                ?: synchronized(this) {

                    val instance =
                        Room.databaseBuilder(
                            context.applicationContext,
                            MealDatabase::class.java,
                            "mealmate_favorites_database"
                        )
                            .fallbackToDestructiveMigration()
                            .build()

                    INSTANCE = instance

                    instance
                }
        }
    }
}