package com.example.mealmate

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView

class SuccessActivity : AppCompatActivity() {

    private lateinit var animationView: LottieAnimationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_success)

        animationView = findViewById(R.id.successAnimation)

        animationView.addAnimatorListener(
            object : android.animation.Animator.AnimatorListener {

                override fun onAnimationStart(animation: android.animation.Animator) {
                }

                override fun onAnimationEnd(animation: android.animation.Animator) {

                    val intent = Intent(
                        this@SuccessActivity,
                        HomeActivity::class.java
                    )

                    startActivity(intent)
                    finish()
                }

                override fun onAnimationCancel(animation: android.animation.Animator) {
                }

                override fun onAnimationRepeat(animation: android.animation.Animator) {
                }
            }
        )
    }
}