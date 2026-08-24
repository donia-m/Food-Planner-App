package com.example.mealmate.ui.favorites

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.mealmate.R
import com.example.mealmate.data.local.FavoriteMealEntity

class FavoriteAdapter(
    private var meals:
    List<FavoriteMealEntity>,

    private val onMealClick:
        (FavoriteMealEntity) -> Unit
) : RecyclerView.Adapter<
        FavoriteAdapter.FavoriteViewHolder>() {


    fun updateList(
        newMeals:
        List<FavoriteMealEntity>
    ) {

        meals = newMeals

        notifyDataSetChanged()
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {

        val view =
            LayoutInflater
                .from(parent.context)
                .inflate(
                    R.layout.item_favorite,
                    parent,
                    false
                )

        return FavoriteViewHolder(view)
    }


    override fun onBindViewHolder(
        holder: FavoriteViewHolder,
        position: Int
    ) {

        holder.bind(
            meals[position]
        )
    }


    override fun getItemCount(): Int =
        meals.size


    inner class FavoriteViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        private val image =
            itemView.findViewById<ImageView>(
                R.id.imgFavoriteMeal
            )

        private val name =
            itemView.findViewById<TextView>(
                R.id.txtFavoriteMealName
            )

        private val info =
            itemView.findViewById<TextView>(
                R.id.txtFavoriteMealInfo
            )


        fun bind(
            meal: FavoriteMealEntity
        ) {

            name.text =
                meal.name

            info.text =
                when {

                    !meal.category.isNullOrBlank() &&
                            !meal.country.isNullOrBlank() ->
                        "${meal.category} | " +
                                meal.country

                    !meal.category.isNullOrBlank() ->
                        meal.category

                    !meal.country.isNullOrBlank() ->
                        meal.country

                    else ->
                        ""
                }


            Glide.with(
                itemView.context
            )
                .load(meal.imageUrl)
                .into(image)


            itemView.setOnClickListener {

                onMealClick(meal)
            }
        }
    }
}