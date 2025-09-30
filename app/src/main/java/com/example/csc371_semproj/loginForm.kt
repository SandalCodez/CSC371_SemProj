package com.example.csc371_semproj

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.csc371_semproj.databinding.ActivityLoginFormBinding

/**
 * Login form activity
 * Handles user authentication and navigation to registration
 */
class loginForm : AppCompatActivity() {

    private lateinit var binding: ActivityLoginFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize view binding
        binding = ActivityLoginFormBinding.inflate(layoutInflater)
        setContentView(binding.root)


        // Set up login button
        binding.LogInBtn.setOnClickListener {
            handleLogin()
        }

        // Set up register button
        binding.RegisterBtn.setOnClickListener {
            goToRegistration()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }


    /**
     * Validates and processes login input
     */
    private fun handleLogin(){
        // Clear previous error message
        binding.errorLabel.text = ""

        // Get user input
        val user = binding.userNameInput.text.toString().trim()
        val password = binding.passInput.text.toString().trim()

        // Validate username/email field
        if(user.isEmpty()){
            binding.errorLabel.text = "Please fill in email field"
            return
        }

        // Validate password field
        if(password.isEmpty()){
            binding.errorLabel.text = "Please fill in password field"
            return
        }

        // If validation passes, show success
        binding.errorLabel.text = "You logged in!\n But nothing happened... STAY TUNED"
    }

    private fun goToRegistration(){
        //go to registration button
        val intent = Intent(this, registerForm::class.java)
        startActivity(intent)
    }
}