package com.example.mealmate.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealmate.data.local.FavoriteMealEntity
import com.example.mealmate.repository.FavoriteRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class FavoriteViewModel(
    private val repository: FavoriteRepository
) : ViewModel() {

    private val _isFavorite =
        MutableLiveData<Boolean>()

    val isFavorite: LiveData<Boolean> =
        _isFavorite

    private val _favoriteActionResult =
        MutableLiveData<Boolean>()

    val favoriteActionResult: LiveData<Boolean> =
        _favoriteActionResult

    private var favoriteJob: Job? = null

    fun checkFavorite(
        mealId: String
    ) {

        favoriteJob?.cancel()

        favoriteJob =
            viewModelScope.launch {

                repository
                    .isFavorite(mealId)
                    .collect { result ->

                        _isFavorite.value =
                            result
                    }
            }
    }

    fun addFavorite(
        meal: FavoriteMealEntity
    ) {

        viewModelScope.launch {

            try {

                repository.addFavorite(meal)

                _isFavorite.value = true
                _favoriteActionResult.value = true

            } catch (e: Exception) {

                _favoriteActionResult.value = false
            }
        }
    }

    fun removeFavorite(
        mealId: String
    ) {

        viewModelScope.launch {

            try {

                repository.removeFavorite(mealId)

                _isFavorite.value = false
                _favoriteActionResult.value = true

            } catch (e: Exception) {

                _favoriteActionResult.value = false
            }
        }
    }

    override fun onCleared() {

        favoriteJob?.cancel()

        super.onCleared()
    }
}