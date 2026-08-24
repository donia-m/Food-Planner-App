package com.example.mealmate.data.local

import androidx.room.Entity

@Entity(
    tableName = "planned_meals",
    primaryKeys = ["date", "mealId"]
)
data class PlannedMealEntity(

    val date: String,

    val mealId: String,

    val name: String,

    val imageUrl: String?,

    val category: String?,

    val country: String?
)