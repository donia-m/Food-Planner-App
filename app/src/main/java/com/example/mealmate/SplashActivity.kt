package com.example.mealmate

import android.animation.Animator
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView
import com.google.firebase.auth.FirebaseAuth

class SplashActivity : AppCompatActivity() {

    private lateinit var animationView: LottieAnimationView
    private lateinit var auth: FirebaseAuth
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_splash)

        animationView =
            findViewById(R.id.animationView)

        auth = FirebaseAuth.getInstance()

        sessionManager =
            SessionManager(this)

        animationView.addAnimatorListener(
            object : Animator.AnimatorListener {

                override fun onAnimationStart(
                    animation: Animator
                ) {
                }

                override fun onAnimationEnd(
                    animation: Animator
                ) {

                    checkUserSession()
                }

                override fun onAnimationCancel(
                    animation: Animator
                ) {
                }

                override fun onAnimationRepeat(
                    animation: Animator
                ) {
                }
            }
        )
    }

    private fun checkUserSession() {

        val firebaseUser =
            auth.currentUser

        val isLoggedIn =
            sessionManager.isLoggedIn()

        if (
            firebaseUser != null &&
            isLoggedIn
        ) {

            openHome()

        } else {

            sessionManager.clearSession()

            auth.signOut()

            openLogin()
        }
    }

    private fun openHome() {

        val intent = Intent(
            this,
            HomeActivity::class.java
        )

        intent.flags =
            Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK

        startActivity(intent)

        finish()
    }

    private fun openLogin() {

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