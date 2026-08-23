package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mealmate.categories.CategoryMealsContract
import com.example.mealmate.categories.CategoryMealsPresenter
import com.example.mealmate.categories.MealAdapter
import com.example.mealmate.model.Meal

class CategoryMealsActivity : AppCompatActivity(), CategoryMealsContract.View {

    private lateinit var txtCategoryTitle: TextView
    private lateinit var rvCategoryMeals: RecyclerView
    private lateinit var presenter: CategoryMealsPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_category_meals)

        txtCategoryTitle = findViewById(R.id.txtCategoryTitle)
        rvCategoryMeals = findViewById(R.id.rvCategoryMeals)

        val categoryName = intent.getStringExtra("EXTRA_CATEGORY_NAME") ?: ""
        txtCategoryTitle.text = categoryName

        rvCategoryMeals.layoutManager = GridLayoutManager(this, 2)

        presenter = CategoryMealsPresenter(this)
        presenter.getMealsByCategory(categoryName)
    }

    override fun showCategoryMeals(meals: MutableList<Meal>?) {
        meals?.let {
            val adapter = MealAdapter(this, it, object : MealAdapter.OnMealClickListener {
                override fun onMealClick(meal: Meal) {
                    val intent = Intent(this@CategoryMealsActivity, MealDetailsActivity::class.java)
                    intent.putExtra("EXTRA_MEAL_ID", meal.idMeal)
                    startActivity(intent)
                }
            })
            rvCategoryMeals.adapter = adapter
        }
    }

    override fun showError(errorMsg: String?) {
        Toast.makeText(this, errorMsg ?: "An error occurred", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}
//done