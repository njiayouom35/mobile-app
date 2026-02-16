package com.example.miguelapp

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SignupActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email = findViewById<EditText>(R.id.signupEmail)
        val phone = findViewById<EditText>(R.id.signupPhone)
        val gender = findViewById<Spinner>(R.id.signupGender)
        val password = findViewById<EditText>(R.id.signupPassword)
        val confirmPassword = findViewById<EditText>(R.id.signupConfirmPassword)
        val createBtn = findViewById<Button>(R.id.createAccountBtn)

        // Gender dropdown
        val genders = arrayOf("Male", "Female", "Other")
        gender.adapter =
            ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, genders)

        createBtn.setOnClickListener {

            val emailText = email.text.toString().trim()
            val phoneText = phone.text.toString().trim()
            val passText = password.text.toString().trim()
            val confirmPassText = confirmPassword.text.toString().trim()

            // Email validation
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                Toast.makeText(this, "Enter a valid email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Phone validation (exactly 9 digits)
            if (!phoneText.matches(Regex("^[0-9]{9}$"))) {
                Toast.makeText(this, "Phone number must be exactly 9 digits", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            // Password validation
            if (passText.length < 8) {
                Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            // Confirm password check
            if (passText != confirmPassText) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // SUCCESS → go to landing page with user's name
            Toast.makeText(this, "Account Created Successfully", Toast.LENGTH_LONG).show()

            val name = emailText.substringBefore("@")

            val intent = Intent(this, LandingActivity::class.java)
            intent.putExtra("USER_NAME", name)
            startActivity(intent)
            finish()
        }
    }
}
