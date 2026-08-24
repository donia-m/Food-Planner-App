package com.example.mealmate.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteMealDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(
        meal: FavoriteMealEntity
    )

    @Query("DELETE FROM favorite_meals WHERE idMeal = :mealId")
    suspend fun removeFavoriteById(
        mealId: String
    )

    @Query("SELECT * FROM favorite_meals ORDER BY name ASC")
    fun getAllFavorites(): Flow<List<FavoriteMealEntity>>

    // Needed by repository.kt
    @Query("SELECT * FROM favorite_meals ORDER BY name ASC")
    suspend fun getAllFavoritesOnce(): List<FavoriteMealEntity>

    @Query(
        "SELECT * FROM favorite_meals " +
                "WHERE idMeal = :mealId LIMIT 1"
    )
    suspend fun getFavoriteById(
        mealId: String
    ): FavoriteMealEntity?

    @Query(
        "SELECT EXISTS(" +
                "SELECT 1 FROM favorite_meals " +
                "WHERE idMeal = :mealId)"
    )
    fun isFavorite(
        mealId: String
    ): Flow<Boolean>
}