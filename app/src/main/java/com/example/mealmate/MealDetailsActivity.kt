package com.example.mealmate

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.mealmate.home.MealDetailsContract
import com.example.mealmate.home.MealDetailsPresenter
import com.example.mealmate.model.Meal

class MealDetailsActivity : AppCompatActivity(), MealDetailsContract.View {

    private lateinit var imgMealDetail: ImageView
    private lateinit var txtMealNameDetail: TextView
    private lateinit var txtMealCategoryArea: TextView
    private lateinit var txtIngredients: TextView
    private lateinit var txtInstructions: TextView
    private lateinit var presenter: MealDetailsPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_meal_details)

        imgMealDetail = findViewById(R.id.imgMealDetail)
        txtMealNameDetail = findViewById(R.id.txtMealNameDetail)
        txtMealCategoryArea = findViewById(R.id.txtMealCategoryArea)
        txtIngredients = findViewById(R.id.txtIngredients)
        txtInstructions = findViewById(R.id.txtInstructions)

        val mealId = intent.getStringExtra("EXTRA_MEAL_ID")

        presenter = MealDetailsPresenter(this)
        if (mealId != null) {
            presenter.getMealDetails(mealId)
        } else {
            Toast.makeText(this, "Meal not found", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    override fun showMealDetails(meal: Meal?) {
        meal?.let {
            txtMealNameDetail.text = it.strMeal ?: ""
            txtMealCategoryArea.text = "${it.strCategory ?: ""} | ${it.strArea ?: ""}"
            txtInstructions.text = it.strInstructions ?: ""

            Glide.with(this)
                .load(it.strMealThumb)
                .into(imgMealDetail)

            txtIngredients.text = buildIngredientsText(it)
        }
    }

    private fun buildIngredientsText(meal: Meal): String {
        val ingredients = listOf(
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

        val sb = StringBuilder()
        for ((ingredient, measure) in ingredients) {
            if (!ingredient.isNullOrBlank()) {
                sb.append("• $ingredient")
                if (!measure.isNullOrBlank()) sb.append(" — $measure")
                sb.append("\n")
            }
        }
        return sb.toString().trim()
    }

    override fun showError(errorMsg: String?) {
        Toast.makeText(this, errorMsg ?: "An error occurred", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}