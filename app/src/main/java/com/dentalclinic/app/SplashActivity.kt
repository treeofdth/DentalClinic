package com.dentalclinic.app

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import com.dentalclinic.app.databinding.ActivitySplashBinding

class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val splashDuration = 2800L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Transparent status bar
        window.decorView.systemUiVisibility = (
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or
                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                )

        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        animateSplash()

        Handler(Looper.getMainLooper()).postDelayed({
            navigateToMain()
        }, splashDuration)
    }

    private fun animateSplash() {
        with(binding) {
            // Start invisible
            ivLogo.alpha = 0f
            ivLogo.scaleX = 0.5f
            ivLogo.scaleY = 0.5f
            tvAppName.alpha = 0f
            tvAppName.translationY = 40f
            tvTagline.alpha = 0f
            tvTagline.translationY = 30f
            viewBottomIndicator.alpha = 0f

            // Logo animation
            val logoAlpha = ObjectAnimator.ofFloat(ivLogo, "alpha", 0f, 1f).apply {
                duration = 600
                startDelay = 200
                interpolator = DecelerateInterpolator()
            }
            val logoScaleX = ObjectAnimator.ofFloat(ivLogo, "scaleX", 0.5f, 1f).apply {
                duration = 700
                startDelay = 200
                interpolator = OvershootInterpolator(1.2f)
            }
            val logoScaleY = ObjectAnimator.ofFloat(ivLogo, "scaleY", 0.5f, 1f).apply {
                duration = 700
                startDelay = 200
                interpolator = OvershootInterpolator(1.2f)
            }

            // App name
            val nameAlpha = ObjectAnimator.ofFloat(tvAppName, "alpha", 0f, 1f).apply {
                duration = 500
                startDelay = 700
            }
            val nameY = ObjectAnimator.ofFloat(tvAppName, "translationY", 40f, 0f).apply {
                duration = 500
                startDelay = 700
                interpolator = DecelerateInterpolator()
            }

            // Tagline
            val tagAlpha = ObjectAnimator.ofFloat(tvTagline, "alpha", 0f, 1f).apply {
                duration = 500
                startDelay = 950
            }
            val tagY = ObjectAnimator.ofFloat(tvTagline, "translationY", 30f, 0f).apply {
                duration = 500
                startDelay = 950
                interpolator = DecelerateInterpolator()
            }

            // Bottom indicator
            val indicatorAlpha = ObjectAnimator.ofFloat(viewBottomIndicator, "alpha", 0f, 1f).apply {
                duration = 600
                startDelay = 1300
            }

            AnimatorSet().apply {
                playTogether(logoAlpha, logoScaleX, logoScaleY, nameAlpha, nameY,
                    tagAlpha, tagY, indicatorAlpha)
                start()
            }
        }
    }

    private fun navigateToMain() {
        startActivity(Intent(this, MainActivity::class.java))
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out)
        finish()
    }
}