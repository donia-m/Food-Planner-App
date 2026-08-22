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
    private lateinit var sessionManager: SessionManager

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText

    private lateinit var btnLogin: Button
    private lateinit var btnGuest: Button

    private lateinit var txtGoSignup: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        sessionManager = SessionManager(this)

        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)

        btnLogin = findViewById(R.id.btnLogin)
        btnGuest = findViewById(R.id.btnGuest)

        txtGoSignup = findViewById(R.id.txtGoSignup)

        btnLogin.setOnClickListener {
            loginWithEmail()
        }

        btnGuest.setOnClickListener {
            continueAsGuest()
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

        btnLogin.isEnabled = false

        auth.signInWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener(this) { task ->

            if (task.isSuccessful) {

                val user = auth.currentUser

                if (user != null) {

                    loadUserDataAndSaveSession(user.uid)
                }

            } else {

                btnLogin.isEnabled = true

                Toast.makeText(
                    this,
                    task.exception?.message
                        ?: "Login failed",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun loadUserDataAndSaveSession(uid: String) {

        UserRepository.getUserData(
            uid = uid,

            onSuccess = { userData ->

                val name =
                    userData["name"] as? String
                        ?: auth.currentUser?.displayName
                        ?: ""

                val email =
                    userData["email"] as? String
                        ?: auth.currentUser?.email
                        ?: ""

                sessionManager.saveLoginSession(
                    uid = uid,
                    email = email,
                    name = name
                )

                Toast.makeText(
                    this,
                    "Login successful",
                    Toast.LENGTH_SHORT
                ).show()

                goToSuccess()
            },

            onError = {

                val user = auth.currentUser

                if (user != null) {

                    sessionManager.saveLoginSession(
                        uid = user.uid,
                        email = user.email ?: "",
                        name = user.displayName ?: ""
                    )
                }

                Toast.makeText(
                    this,
                    "Login successful",
                    Toast.LENGTH_SHORT
                ).show()

                goToSuccess()
            }
        )
    }

    private fun continueAsGuest() {

        val intent = Intent(
            this,
            HomeActivity::class.java
        )

        intent.putExtra(
            "IS_GUEST",
            true
        )

        startActivity(intent)

        finish()
    }

    private fun goToSuccess() {

        val intent = Intent(
            this,
            SuccessActivity::class.java
        )

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)

        finish()
    }
}


