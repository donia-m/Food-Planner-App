package com.example.mealmate

import com.google.firebase.firestore.FirebaseFirestore

object UserRepository {

    private val db =
        FirebaseFirestore.getInstance()

    fun saveLoginInfo(
        uid: String,
        name: String,
        email: String,
        provider: String,
        onSuccess: () -> Unit
    ) {

        val userData =
            hashMapOf(
                "uid" to uid,
                "name" to name,
                "email" to email,
                "provider" to provider
            )

        db.collection("users")
            .document(uid)
            .set(userData)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener {
                onSuccess()
            }
    }

    fun getUserData(
        uid: String,
        onSuccess: (Map<String, Any>) -> Unit,
        onError: (Exception) -> Unit
    ) {

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->

                if (document.exists()) {

                    onSuccess(
                        document.data
                            ?: emptyMap()
                    )

                } else {

                    onSuccess(emptyMap())
                }
            }
            .addOnFailureListener { exception ->

                onError(exception)
            }
    }
}