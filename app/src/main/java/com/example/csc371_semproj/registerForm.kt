package com.example.csc371_semproj

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.csc371_semproj.databinding.ActivityRegisterFormBinding

/**
 * Registration form activity
 * Handles new user registration with validation
 */
class registerForm : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Initialize view binding
        binding = ActivityRegisterFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backToLogin.visibility = View.INVISIBLE

        binding.backButton.setOnClickListener {
            finish()
        }

        binding.registerBtn.setOnClickListener {
            handleRegister()
        }

        binding.backToLogin.setOnClickListener {
            backToLogin()
        }

        binding.clearFields.setOnClickListener {
            clearFields()
        }




        // Handle edge-to-edge display
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    private fun clearFields(){
        binding.regErrorLabel.text = ""
        binding.regFNameInput.setText("")
        binding.regLNameInput.setText("")
        binding.regUserInput.setText("")
        binding.regPassInput.setText("")
        binding.regEmailInput.setText("")
        binding.regDOBInput.setText("")


    }
    private fun backToLogin(){
        val intent = Intent(this, loginForm::class.java)
        startActivity(intent)
    }
    private fun handleRegister(){
        //collect inputs
        val fname = binding.regFNameInput.text.toString().trim()
        val lName = binding.regLNameInput.text.toString().trim()
        val email = binding.regEmailInput.text.toString().trim()
        val userName = binding.regUserInput.text.toString().trim()
        val pass = binding.regPassInput.text.toString().trim()
        val dob = binding.regDOBInput.text.toString().trim()

        //Check Empty Fields
        if(fname.isEmpty()){
            binding.regErrorLabel.text = "Error: First Name field is empty"
            return
        }
        if(lName.isEmpty()){
            binding.regErrorLabel.text = "Error: Last Name field is empty"
            return
        }
        if(email.isEmpty()){
            binding.regErrorLabel.text = "Error: Email field is Empty"
            return
        }
        if(userName.isEmpty()){
            binding.regErrorLabel.text = "Error: User Name field is empty"
            return
        }
        if(pass.isEmpty()){
            binding.regErrorLabel.text = "Error: Password field is empty"
            return
        }
        if(dob.isEmpty()){
            binding.regErrorLabel.text = "Error: Date of birth field is empty"
            return
        }

        //Check for valid farmingdale.edu email
        if(!email.endsWith("@farmingdale.edu")){
            binding.regErrorLabel.text = "Must be a @farmingdale.edu email"
            return
        }

        //Check for firstName and lastName valid length
        if(fname.length < 3){
            binding.regErrorLabel.text = "First name must be at least 3 characters"
            return
        }
        if(lName.length < 3){
            binding.regErrorLabel.text = "Last name must be at least 3 characters"
            return
        }
        if(fname.length >= 30){
            binding.regErrorLabel.text = "First name must be no more than 30 characters"
            return
        }
        if(lName.length >= 30){
            binding.regErrorLabel.text = "Last name must be no more than 30 characters"
            return
        }

        //successful Login and display back to login btn
        binding.regErrorLabel.text = "Successful Login"
        binding.regErrorLabel.setBackgroundColor(getColor(android.R.color.holo_green_light))
        binding.backToLogin.visibility = View.VISIBLE



    }

}