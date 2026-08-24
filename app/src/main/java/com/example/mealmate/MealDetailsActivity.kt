package com.example.mealmate

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.example.mealmate.data.local.MealDatabase
import com.example.mealmate.data.local.toFavoriteEntity
import com.example.mealmate.home.MealDetailsContract
import com.example.mealmate.home.MealDetailsPresenter
import com.example.mealmate.model.Meal
import com.example.mealmate.repository.FavoriteRepository
import com.example.mealmate.viewmodel.FavoriteViewModel
import com.example.mealmate.viewmodel.FavoriteViewModelFactory


class MealDetailsActivity :
    AppCompatActivity(),
    MealDetailsContract.View {

    private lateinit var imgMealDetail: ImageView
    private lateinit var txtMealNameDetail: TextView
    private lateinit var txtMealCategoryArea: TextView
    private lateinit var txtIngredients: TextView
    private lateinit var txtInstructions: TextView

    private lateinit var btnFavorite: Button
    private lateinit var btnAddToPlan: Button

    private lateinit var presenter: MealDetailsPresenter

    private lateinit var favoriteViewModel:
            FavoriteViewModel

    private var currentMeal: Meal? = null

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_meal_details
        )

        imgMealDetail =
            findViewById(R.id.imgMealDetail)

        txtMealNameDetail =
            findViewById(R.id.txtMealNameDetail)

        txtMealCategoryArea =
            findViewById(R.id.txtMealCategoryArea)

        txtIngredients =
            findViewById(R.id.txtIngredients)

        txtInstructions =
            findViewById(R.id.txtInstructions)

        btnFavorite =
            findViewById(R.id.btnFavorite)

        btnAddToPlan =
            findViewById(R.id.btnAddToPlan)


        // =========================
        // Room Database
        // =========================

        val database =
            MealDatabase.getDatabase(this)

        val repository =
            FavoriteRepository(
                database.favoriteMealDao()
            )

        val factory =
            FavoriteViewModelFactory(
                repository
            )

        favoriteViewModel =
            ViewModelProvider(
                this,
                factory
            )[FavoriteViewModel::class.java]


        // =========================
        // Observe Favorite
        // =========================

        favoriteViewModel
            .isFavorite
            .observe(this) { isFavorite ->

                btnFavorite.text =
                    if (isFavorite) {
                        "♥ Remove from Favorites"
                    } else {
                        "♥ Add to Favorites"
                    }
            }


        // =========================
        // Favorite Button
        // =========================

        btnFavorite.setOnClickListener {

            val meal = currentMeal

            if (meal == null) {

                Toast.makeText(
                    this,
                    "Meal data is not ready",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val mealId =
                meal.idMeal ?: ""

            if (mealId.isEmpty()) {

                Toast.makeText(
                    this,
                    "Invalid meal",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val currentlyFavorite =
                favoriteViewModel
                    .isFavorite
                    .value == true

            if (currentlyFavorite) {

                favoriteViewModel
                    .removeFavorite(mealId)

            } else {

                favoriteViewModel
                    .addFavorite(
                        meal.toFavoriteEntity()
                    )
            }
        }


        // =========================
        // Action Result
        // =========================

        favoriteViewModel
            .favoriteActionResult
            .observe(this) { success ->

                if (success == true) {

                    val isFavorite =
                        favoriteViewModel
                            .isFavorite
                            .value == true

                    Toast.makeText(
                        this,
                        if (isFavorite) {
                            "Added to Favorites"
                        } else {
                            "Removed from Favorites"
                        },
                        Toast.LENGTH_SHORT
                    ).show()
                }

                if (success == false) {

                    Toast.makeText(
                        this,
                        "Could not update Favorites",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }


        // =========================
        // Get Meal ID
        // =========================

        val mealId =
            intent.getStringExtra(
                "EXTRA_MEAL_ID"
            )

        presenter =
            MealDetailsPresenter(this)

        if (!mealId.isNullOrEmpty()) {

            favoriteViewModel
                .checkFavorite(mealId)

            presenter.getMealDetails(
                mealId
            )

        } else {

            Toast.makeText(
                this,
                "Meal not found",
                Toast.LENGTH_SHORT
            ).show()

            finish()
        }
    }


    override fun showMealDetails(
        meal: Meal?
    ) {

        if (meal == null) {
            return
        }

        currentMeal = meal

        txtMealNameDetail.text =
            meal.strMeal ?: ""

        txtMealCategoryArea.text =
            "${meal.strCategory ?: ""} | " +
                    "${meal.strArea ?: ""}"

        txtInstructions.text =
            meal.strInstructions ?: ""

        Glide.with(this)
            .load(meal.strMealThumb)
            .into(imgMealDetail)

        txtIngredients.text =
            buildIngredientsText(meal)
    }


    private fun buildIngredientsText(
        meal: Meal
    ): String {

        val ingredients =
            listOf(

                meal.strIngredient1 to meal.strMeasure1,
                meal.strIngredient2 to meal.strMeasure2,
                meal.strIngredient3 to meal.strMeasure3,
                meal.strIngredient4 to meal.strMeasure4,
                meal.strIngredient5 to meal.strMeasure5,
                meal.strIngredient6 to meal.strMeasure6,
                meal.strIngredient7 to meal.strMeasure7,
                meal.strIngredient8 to meal.strMeasure8,
                meal.strIngredient9 to meal.strMeasure9,
                meal.strIngredient10 to meal.strMeasure10,

                meal.strIngredient11 to meal.strMeasure11,
                meal.strIngredient12 to meal.strMeasure12,
                meal.strIngredient13 to meal.strMeasure13,
                meal.strIngredient14 to meal.strMeasure14,
                meal.strIngredient15 to meal.strMeasure15,
                meal.strIngredient16 to meal.strMeasure16,
                meal.strIngredient17 to meal.strMeasure17,
                meal.strIngredient18 to meal.strMeasure18,
                meal.strIngredient19 to meal.strMeasure19,
                meal.strIngredient20 to meal.strMeasure20
            )

        val result =
            StringBuilder()

        for (
        pair in ingredients
        ) {

            val ingredient =
                pair.first

            val measure =
                pair.second

            if (!ingredient.isNullOrBlank()) {

                result.append(
                    "• $ingredient"
                )

                if (!measure.isNullOrBlank()) {

                    result.append(
                        " — $measure"
                    )
                }

                result.append("\n")
            }
        }

        return result
            .toString()
            .trim()
    }


    override fun showError(
        errorMsg: String?
    ) {

        Toast.makeText(
            this,
            errorMsg ?: "An error occurred",
            Toast.LENGTH_SHORT
        ).show()
    }


    override fun onDestroy() {

        presenter.detachView()

        super.onDestroy()
    }
}