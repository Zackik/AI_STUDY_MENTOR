package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var isPasswordVisible = false
    private lateinit var etEmail: EditText
    private lateinit var etPassword: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        etEmail = findViewById(R.id.etEmail)
        etPassword = findViewById(R.id.etPassword)
        val btnTogglePassword = findViewById<ImageView>(R.id.btnTogglePassword)
        val btnQuickFill = findViewById<TextView>(R.id.btnQuickFill)
        val btnSignIn = findViewById<LinearLayout>(R.id.btnSignIn)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)
        val btnGoogle = findViewById<LinearLayout>(R.id.btnGoogle)
        val btnApple = findViewById<LinearLayout>(R.id.btnApple)
        val tvForgotPassword = findViewById<TextView>(R.id.tvForgotPassword)

        // Pre-fill inputs if account exists
        loadSavedAccountData()

        // Password Toggle Logic
        btnTogglePassword?.setOnClickListener {
            if (isPasswordVisible) {
                etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                btnTogglePassword.setImageResource(R.drawable.ic_visibility)
            } else {
                etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                btnTogglePassword.setImageResource(R.drawable.ic_visibility_off)
            }
            isPasswordVisible = !isPasswordVisible
            etPassword.setSelection(etPassword.text.length)
        }

        // Quick Fill Logic
        btnQuickFill?.setOnClickListener {
            loadSavedAccountData()
            Toast.makeText(this, "Quick fill applied for ${etEmail.text}!", Toast.LENGTH_SHORT).show()
        }

        // Sign In CTA Click Listener -> Open Dashboard Experience directly
        btnSignIn?.setOnClickListener {
            val email = etEmail.text.toString().trim()
            val password = etPassword.text.toString().trim()

            if (email.isEmpty()) {
                etEmail.error = "Please enter your email"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                etPassword.error = "Please enter your password"
                return@setOnClickListener
            }

            if (AccountManager.isValidAccount(this, email, password)) {
                val name = AccountManager.getLastName(this)
                Toast.makeText(this, "Welcome back, $name! Sign-in successful.", Toast.LENGTH_SHORT).show()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Invalid email or password!", Toast.LENGTH_LONG).show()
            }
        }

        // Navigate to Register Activity on Sign Up click
        tvSignUp?.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        // Social Logins -> Directly open Dashboard for quick experience
        btnGoogle?.setOnClickListener {
            Toast.makeText(this, "Signed in with Google!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }

        btnApple?.setOnClickListener {
            Toast.makeText(this, "Signed in with Apple ID!", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }

        tvForgotPassword?.setOnClickListener {
            Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        loadSavedAccountData()
    }

    private fun loadSavedAccountData() {
        if (::etEmail.isInitialized && ::etPassword.isInitialized) {
            val email = AccountManager.getLastEmail(this)
            val pass = AccountManager.getLastPassword(this)
            etEmail.setText(email)
            etPassword.setText(pass)
        }
    }
}