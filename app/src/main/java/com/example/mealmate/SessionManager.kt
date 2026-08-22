package com.example.mealmate

import android.content.Context

class SessionManager(context: Context) {

    private val sharedPreferences =
        context.getSharedPreferences(
            "MealMateSession",
            Context.MODE_PRIVATE
        )

    companion object {
        private const val KEY_IS_LOGGED_IN = "isLoggedIn"
        private const val KEY_USER_UID = "userUid"
        private const val KEY_USER_EMAIL = "userEmail"
        private const val KEY_USER_NAME = "userName"
    }

    fun saveLoginSession(
        uid: String,
        email: String,
        name: String
    ) {

        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_USER_UID, uid)
            .putString(KEY_USER_EMAIL, email)
            .putString(KEY_USER_NAME, name)
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(
            KEY_IS_LOGGED_IN,
            false
        )
    }

    fun getUserUid(): String? {
        return sharedPreferences.getString(
            KEY_USER_UID,
            null
        )
    }

    fun getUserEmail(): String? {
        return sharedPreferences.getString(
            KEY_USER_EMAIL,
            null
        )
    }

    fun getUserName(): String? {
        return sharedPreferences.getString(
            KEY_USER_NAME,
            null
        )
    }

    fun clearSession() {

        sharedPreferences.edit()
            .clear()
            .apply()
    }
}