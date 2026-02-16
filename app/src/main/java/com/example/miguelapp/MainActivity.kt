package com.example.miguelapp


import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class MainActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val email = findViewById<EditText>(R.id.emailEdit)
        val phone = findViewById<EditText>(R.id.phoneEdit)
        val gender = findViewById<Spinner>(R.id.genderSpinner)
        val password = findViewById<EditText>(R.id.passwordEdit)
        val loginBtn = findViewById<Button>(R.id.loginBtn)
        val signupBtn = findViewById<Button>(R.id.signupBtn)


// Gender dropdown
        val genders = arrayOf("Male", "Female", "Other")
        gender.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, genders)


        loginBtn.setOnClickListener {

            val emailText = email.text.toString().trim()
            val phoneText = phone.text.toString().trim()
            val passText = password.text.toString().trim()

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                Toast.makeText(this, "Enter a valid email address", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!phoneText.matches(Regex("^[0-9]{9}$"))) {
                Toast.makeText(this, "Phone number must be exactly 9 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (passText.length < 8) {
                Toast.makeText(this, "Password must be at least 8 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Extract name from email before @
            val name = emailText.substringBefore("@")

            val intent = Intent(this, LandingActivity::class.java)
            intent.putExtra("USER_NAME", name)
            startActivity(intent)
        }



        signupBtn.setOnClickListener {
            val intent = Intent(this, SignupActivity::class.java)
            startActivity(intent)
        }

    }
}