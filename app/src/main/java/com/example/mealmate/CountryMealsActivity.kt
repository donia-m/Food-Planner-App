package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mealmate.categories.MealAdapter
import com.example.mealmate.countries.CountryMealsContract
import com.example.mealmate.countries.CountryMealsPresenter
import com.example.mealmate.model.Meal

class CountryMealsActivity : AppCompatActivity(), CountryMealsContract.View {

    private lateinit var txtCountryTitle: TextView
    private lateinit var rvCountryMeals: RecyclerView
    private lateinit var presenter: CountryMealsPresenter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_country_meals)

        txtCountryTitle = findViewById(R.id.txtCountryTitle)
        rvCountryMeals = findViewById(R.id.rvCountryMeals)

        val countryName = intent.getStringExtra("EXTRA_COUNTRY_NAME") ?: ""
        txtCountryTitle.text = countryName

        rvCountryMeals.layoutManager = GridLayoutManager(this, 2)

        presenter = CountryMealsPresenter(this)
        presenter.getMealsByCountry(countryName)
    }

    override fun showCountryMeals(meals: MutableList<Meal>?) {
        meals?.let {
            val adapter = MealAdapter(this, it, object : MealAdapter.OnMealClickListener {
                override fun onMealClick(meal: Meal) {
                    val intent = Intent(this@CountryMealsActivity, MealDetailsActivity::class.java)
                    intent.putExtra("EXTRA_MEAL_ID", meal.idMeal)
                    startActivity(intent)
                }
            })
            rvCountryMeals.adapter = adapter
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