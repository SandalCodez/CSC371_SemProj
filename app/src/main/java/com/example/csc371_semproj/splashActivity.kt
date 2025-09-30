package com.example.csc371_semproj

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.csc371_semproj.databinding.ActivitySplashBinding

/**
 * Splash screen activity with fade-in logo animation
 * Logo fades in and stays in place
 */
class splashActivity : AppCompatActivity() {  // Also rename class to match your file

    private lateinit var binding: ActivitySplashBinding
    private val SPLASH_DELAY: Long = 3500

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Start with logo invisible
        binding.fscLogo.alpha = 0f  // Fixed: use actual ID from your XML
        binding.appNameLabel.alpha = 0f  // Fixed: use actual ID from your XML

        // Fade in the logo
        animateLogo()

        // Navigate to next screen
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, loginForm::class.java)  // Fixed: matches your actual class name
            startActivity(intent)
            finish()
        }, SPLASH_DELAY)
    }

    /**
     * Animates logo and app name with fade-in effect
     */
    private fun animateLogo() {
        // Fade in logo
        binding.fscLogo.animate()
            .alpha(1f)              // Fade to fully visible
            .setDuration(1500)      // Animation duration in milliseconds
            .setStartDelay(200)     // Delay before starting
            .start()

        // Fade in app name slightly after logo
        binding.appNameLabel.animate()
            .alpha(1f)
            .setDuration(1500)
            .setStartDelay(800)
            .start()
    }
}