package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var sessionManager: SessionManager

    private lateinit var btnSignOut: Button
    private lateinit var btnViewRecipe: Button

    private var isGuest = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_home)

        auth = FirebaseAuth.getInstance()

        sessionManager =
            SessionManager(this)

        isGuest =
            intent.getBooleanExtra(
                "IS_GUEST",
                false
            )

        btnSignOut =
            findViewById(R.id.btnSignOut)

        btnViewRecipe =
            findViewById(R.id.btnViewRecipe)

        btnSignOut.setOnClickListener {

            signOut()
        }

        btnViewRecipe.setOnClickListener {

            // Recipe details navigation
            // will be implemented later
        }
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
}