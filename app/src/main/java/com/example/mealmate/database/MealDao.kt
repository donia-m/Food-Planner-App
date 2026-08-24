package com.example.mealmate.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MealDao {

    // -------------------------
    // Favorites
    // -------------------------

    @Query(
        "SELECT * FROM saved_meals " +
                "WHERE isFavorite = 1"
    )
    fun getFavoriteMeals(): List<MealEntity>

    @Query(
        "SELECT * FROM saved_meals " +
                "WHERE idMeal = :mealId AND isFavorite = 1 " +
                "LIMIT 1"
    )
    fun getFavoriteMeal(mealId: String): MealEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertMeal(meal: MealEntity)

    @Query(
        "UPDATE saved_meals " +
                "SET isFavorite = 1 " +
                "WHERE idMeal = :mealId"
    )
    fun addToFavorites(mealId: String)

    @Query(
        "UPDATE saved_meals " +
                "SET isFavorite = 0 " +
                "WHERE idMeal = :mealId"
    )
    fun removeFromFavorites(mealId: String)

    // -------------------------
    // Weekly Plan
    // -------------------------


}