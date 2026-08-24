package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mealmate.categories.CategoryAdapter
import com.example.mealmate.countries.CountryAdapter
import com.example.mealmate.home.HomeContract
import com.example.mealmate.home.HomePresenter
import com.example.mealmate.model.Category
import com.example.mealmate.model.Country
import com.example.mealmate.model.Meal
import com.example.mealmate.ui.favorites.FavoritesActivity
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity(), HomeContract.View {

    private lateinit var auth: FirebaseAuth
    private lateinit var sessionManager: SessionManager

    private lateinit var imgMeal: ImageView
    private lateinit var txtMealName: TextView
    private lateinit var txtMealDescription: TextView

    private lateinit var btnSignOut: Button
    private lateinit var btnViewRecipe: Button

    // New buttons
    private lateinit var btnFavorites: Button
    private lateinit var btnWeeklyPlan: Button

    private lateinit var rvCategories: RecyclerView
    private lateinit var rvCountries: RecyclerView

    private lateinit var presenter: HomePresenter

    private var isGuest = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()
        sessionManager = SessionManager(this)

        isGuest = intent.getBooleanExtra("IS_GUEST", false)

        // Bind Views
        imgMeal = findViewById(R.id.imgMeal)
        txtMealName = findViewById(R.id.txtMealName)
        txtMealDescription = findViewById(R.id.txtMealDescription)

        btnSignOut = findViewById(R.id.btnSignOut)
        btnViewRecipe = findViewById(R.id.btnViewRecipe)

        // Bind new buttons
        btnFavorites = findViewById(R.id.btnFavorites)
        btnWeeklyPlan = findViewById(R.id.btnWeeklyPlan)

        rvCategories = findViewById(R.id.rvCategories)
        rvCountries = findViewById(R.id.rvCountries)

        // Setup Layout Managers
        rvCategories.layoutManager = GridLayoutManager(this, 2)
        rvCategories.isNestedScrollingEnabled = false

        rvCountries.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)

        // Initialize Presenter & Fetch Data
        presenter = HomePresenter(this)

        presenter.getMealOfDay()
        presenter.getCategories()
        presenter.getCountries()

        // Sign Out
        btnSignOut.setOnClickListener {
            signOut()
        }

        // Favorites
        btnFavorites.setOnClickListener {

            if (isGuest) {

                Toast.makeText(
                    this,
                    "Please login to use Favorites",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val intent = Intent(
                    this,
                    FavoritesActivity::class.java
                )

                startActivity(intent)
            }
        }

        // Weekly Plan

    }

    override fun showMealOfDay(meal: Meal?) {

        meal?.let {

            txtMealName.text = it.strMeal ?: ""

            val category = it.strCategory ?: ""
            val area = it.strArea ?: ""

            txtMealDescription.text = when {

                category.isNotEmpty() && area.isNotEmpty() ->
                    "$category | $area"

                category.isNotEmpty() ->
                    category

                else ->
                    area
            }

            Glide.with(this)
                .load(it.strMealThumb)
                .into(imgMeal)

            // Open Meal Details
            btnViewRecipe.setOnClickListener {

                val intent = Intent(
                    this,
                    MealDetailsActivity::class.java
                )

                intent.putExtra(
                    "EXTRA_MEAL_ID",
                    meal.idMeal
                )

                startActivity(intent)
            }
        }
    }

    override fun showCategories(categories: MutableList<Category>?) {

        categories?.let {

            val adapter = CategoryAdapter(this, it) { category ->

                val intent = Intent(
                    this,
                    CategoryMealsActivity::class.java
                )

                intent.putExtra(
                    "EXTRA_CATEGORY_NAME",
                    category.strCategory
                )

                startActivity(intent)
            }

            rvCategories.adapter = adapter
            adapter.notifyDataSetChanged()
        }
    }

    override fun showCountries(countries: MutableList<Country>?) {

        countries?.let {

            val adapter = CountryAdapter(this, it) { country ->

                val intent = Intent(
                    this,
                    CountryMealsActivity::class.java
                )

                intent.putExtra(
                    "EXTRA_COUNTRY_NAME",
                    country.strArea
                )

                startActivity(intent)
            }

            rvCountries.adapter = adapter
        }
    }

    override fun showError(errorMsg: String?) {

        Toast.makeText(
            this,
            errorMsg ?: "An error occurred",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun signOut() {

        if (!isGuest) {

            auth.signOut()

            sessionManager.clearSession()
        }

        val intent = Intent(
            this,
            LoginActivity::class.java
        )

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)

        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        presenter.detachView()
    }
}