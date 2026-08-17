package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText

    private lateinit var btnLogin: Button
    private lateinit var btnGuest: Button

    private lateinit var txtGoSignup: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)

        btnLogin = findViewById(R.id.btnLogin)
        btnGuest = findViewById(R.id.btnGuest)

        txtGoSignup = findViewById(R.id.txtGoSignup)

        btnLogin.setOnClickListener {
            loginWithEmail()
        }

        btnGuest.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra("IS_GUEST", true)
            startActivity(intent)
            finish()
        }

        txtGoSignup.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SignUpActivity::class.java
                )
            )
        }
    }

    private fun loginWithEmail() {

        val email = edtEmail.text.toString().trim()
        val password = edtPassword.text.toString()

        if (email.isEmpty()) {
            edtEmail.error = "Enter your email"
            return
        }

        if (password.isEmpty()) {
            edtPassword.error = "Enter your password"
            return
        }

        auth.signInWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener(this) { task ->

            if (task.isSuccessful) {

                goToSuccess()

            } else {

                Toast.makeText(
                    this,
                    task.exception?.message ?: "Login failed",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun continueAsGuest() {

        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->

                if (task.isSuccessful) {

                    goToSuccess()

                } else {

                    Toast.makeText(
                        this,
                        task.exception?.message
                            ?: "Guest login failed",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
    }

    private fun goToSuccess() {

        val intent = Intent(
            this,
            SuccessActivity::class.java
        )

        startActivity(intent)

        finish()
    }
}



