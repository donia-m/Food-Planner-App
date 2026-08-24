package com.example.mealmate.data.repository

import com.example.mealmate.data.local.FavoriteMealEntity
import com.example.mealmate.data.local.PlannedMealEntity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class SyncRepository {

    private val auth =
        FirebaseAuth.getInstance()

    private val firestore =
        FirebaseFirestore.getInstance()

    suspend fun backupFavorites(
        favorites: List<FavoriteMealEntity>
    ) {

        val uid =
            auth.currentUser?.uid
                ?: return

        val collection =
            firestore
                .collection("users")
                .document(uid)
                .collection("favorites")

        for (meal in favorites) {

            val data =
                hashMapOf(
                    "idMeal" to meal.idMeal,
                    "name" to meal.name,
                    "imageUrl" to meal.imageUrl,
                    "category" to meal.category,
                    "country" to meal.country,
                    "instructions" to meal.instructions,


                    "ingredient1" to meal.ingredient1,
                    "ingredient2" to meal.ingredient2,
                    "ingredient3" to meal.ingredient3,
                    "ingredient4" to meal.ingredient4,
                    "ingredient5" to meal.ingredient5
                )

            collection
                .document(meal.idMeal)
                .set(data)
                .await()
        }
    }

    suspend fun backupPlan(
        plannedMeals:
        List<PlannedMealEntity>
    ) {

        val uid =
            auth.currentUser?.uid
                ?: return

        val collection =
            firestore
                .collection("users")
                .document(uid)
                .collection("weekly_plan")

        for (meal in plannedMeals) {

            val data =
                hashMapOf(
                    "date" to meal.date,
                    "mealId" to meal.mealId,
                    "name" to meal.name,
                    "imageUrl" to meal.imageUrl,
                    "category" to meal.category,
                    "country" to meal.country
                )

            val documentId =
                "${meal.date}_${meal.mealId}"

            collection
                .document(documentId)
                .set(data)
                .await()
        }
    }

}