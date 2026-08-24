package com.example.mealmate.ui.favorites

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mealmate.MealDetailsActivity
import com.example.mealmate.R
import com.example.mealmate.data.local.FavoriteMealEntity
import com.example.mealmate.data.local.MealDatabase
import com.example.mealmate.repository.FavoriteRepository
import kotlinx.coroutines.launch

class FavoritesActivity :
    AppCompatActivity() {

    private lateinit var recyclerView:
            RecyclerView

    private lateinit var txtFavorites:
            TextView

    private lateinit var adapter:
            FavoriteAdapter

    private lateinit var repository:
            FavoriteRepository

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_favorites
        )

        recyclerView =
            findViewById(
                R.id.rvFavorites
            )

        txtFavorites =
            findViewById(
                R.id.txtFavorites
            )


        recyclerView.layoutManager =
            LinearLayoutManager(this)


        adapter =
            FavoriteAdapter(
                emptyList()
            ) { meal ->

                val intent =
                    Intent(
                        this,
                        MealDetailsActivity::class.java
                    )

                intent.putExtra(
                    "EXTRA_MEAL_ID",
                    meal.idMeal
                )

                startActivity(intent)
            }

        recyclerView.adapter =
            adapter


        val database =
            MealDatabase.getDatabase(this)

        repository =
            FavoriteRepository(
                database.favoriteMealDao()
            )


        observeFavorites()
    }


    private fun observeFavorites() {

        lifecycleScope.launch {

            repository
                .getFavorites()
                .collect { favorites ->

                    updateFavorites(
                        favorites
                    )
                }
        }
    }


    private fun updateFavorites(
        favorites:
        List<FavoriteMealEntity>
    ) {

        adapter.updateList(
            favorites
        )

        if (favorites.isEmpty()) {

            txtFavorites.visibility =
                TextView.VISIBLE

            recyclerView.visibility =
                RecyclerView.GONE

        } else {

            txtFavorites.visibility =
                TextView.GONE

            recyclerView.visibility =
                RecyclerView.VISIBLE
        }
    }
}