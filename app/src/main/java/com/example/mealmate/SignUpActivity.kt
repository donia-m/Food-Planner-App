package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

class SignUpActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var sessionManager: SessionManager

    private lateinit var edtName: EditText
    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText

    private lateinit var btnSignup: Button
    private lateinit var txtGoLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_signup)

        auth = FirebaseAuth.getInstance()

        sessionManager = SessionManager(this)

        edtName = findViewById(R.id.edtName)
        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)

        btnSignup = findViewById(R.id.btnSignup)
        txtGoLogin = findViewById(R.id.txtGoLogin)

        btnSignup.setOnClickListener {
            createAccount()
        }

        txtGoLogin.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }
    }

    private fun createAccount() {

        val name =
            edtName.text.toString().trim()

        val email =
            edtEmail.text.toString().trim()

        val password =
            edtPassword.text.toString()

        if (name.isEmpty()) {

            edtName.error = "Enter your name"
            return
        }

        if (email.isEmpty()) {

            edtEmail.error = "Enter your email"
            return
        }

        if (password.length < 6) {

            edtPassword.error =
                "Password must be at least 6 characters"

            return
        }

        btnSignup.isEnabled = false

        auth.createUserWithEmailAndPassword(
            email,
            password
        ).addOnCompleteListener(this) { task ->

            if (task.isSuccessful) {

                val user = auth.currentUser

                if (user == null) {

                    btnSignup.isEnabled = true

                    Toast.makeText(
                        this,
                        "Account creation failed",
                        Toast.LENGTH_LONG
                    ).show()

                    return@addOnCompleteListener
                }

                val profileUpdates =
                    UserProfileChangeRequest.Builder()
                        .setDisplayName(name)
                        .build()

                user.updateProfile(profileUpdates)
                    .addOnCompleteListener {

                        UserRepository.saveLoginInfo(
                            uid = user.uid,
                            name = name,
                            email = email,
                            provider = "email"
                        ) {

                            sessionManager.saveLoginSession(
                                uid = user.uid,
                                email = email,
                                name = name
                            )

                            Toast.makeText(
                                this,
                                "Account created successfully",
                                Toast.LENGTH_SHORT
                            ).show()

                            goToSuccess()
                        }
                    }

            } else {

                btnSignup.isEnabled = true

                Toast.makeText(
                    this,
                    task.exception?.message
                        ?: "Registration failed",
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

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)

        finish()
    }
}