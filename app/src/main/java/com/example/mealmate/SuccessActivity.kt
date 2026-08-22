package com.example.mealmate

import android.animation.Animator
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView

class SuccessActivity : AppCompatActivity() {

    private lateinit var animationView: LottieAnimationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_success
        )

        animationView =
            findViewById(R.id.successAnimation)

        animationView.addAnimatorListener(
            object : Animator.AnimatorListener {

                override fun onAnimationStart(
                    animation: Animator
                ) {
                }

                override fun onAnimationEnd(
                    animation: Animator
                ) {

                    openHome()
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
}