package com.example.mealmate.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PlannedMealDao {

    @Insert(
        onConflict = OnConflictStrategy.REPLACE
    )
    suspend fun addPlannedMeal(
        meal: PlannedMealEntity
    )

    @Delete
    suspend fun removePlannedMeal(
        meal: PlannedMealEntity
    )

    @Query(
        """
        SELECT * FROM planned_meals
        WHERE date BETWEEN :startDate AND :endDate
        ORDER BY date ASC
        """
    )
    fun getCurrentWeekPlan(
        startDate: String,
        endDate: String
    ): Flow<List<PlannedMealEntity>>

    @Query(
        "SELECT * FROM planned_meals"
    )
    suspend fun getAllPlannedMeals():
            List<PlannedMealEntity>

    @Query(
        """
        DELETE FROM planned_meals
        WHERE date = :date
        AND mealId = :mealId
        """
    )
    suspend fun deleteMealFromPlan(
        date: String,
        mealId: String
    )
}