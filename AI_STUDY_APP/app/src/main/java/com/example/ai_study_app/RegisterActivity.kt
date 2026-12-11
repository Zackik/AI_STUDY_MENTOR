package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegisterActivity : AppCompatActivity() {

    private var isPasswordVisible = false
    private var selectedLevel = 1 // 0: Middle, 1: High, 2: Uni

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registerMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnLanguage = findViewById<LinearLayout>(R.id.btnLanguage)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etRegEmail = findViewById<EditText>(R.id.etRegEmail)
        val etRegPassword = findViewById<EditText>(R.id.etRegPassword)
        val btnRegTogglePassword = findViewById<ImageView>(R.id.btnRegTogglePassword)
        val btnLevelMiddle = findViewById<LinearLayout>(R.id.btnLevelMiddle)
        val btnLevelHigh = findViewById<LinearLayout>(R.id.btnLevelHigh)
        val btnLevelUni = findViewById<LinearLayout>(R.id.btnLevelUni)
        val btnChangeGrade = findViewById<LinearLayout>(R.id.btnChangeGrade)
        val cbAgreeTerms = findViewById<CheckBox>(R.id.cbAgreeTerms)
        val btnCreateAccountCTA = findViewById<RelativeLayout>(R.id.btnCreateAccountCTA)
        val tvSignIn = findViewById<TextView>(R.id.tvSignIn)

        // Back button
        btnBack?.setOnClickListener {
            finish()
        }

        // Return to Sign In / Login
        tvSignIn?.setOnClickListener {
            finish()
        }

        // Language Switcher
        btnLanguage?.setOnClickListener {
            Toast.makeText(this, "Language switched!", Toast.LENGTH_SHORT).show()
        }

        // Password Toggle
        btnRegTogglePassword?.setOnClickListener {
            if (isPasswordVisible) {
                etRegPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                btnRegTogglePassword.setImageResource(R.drawable.ic_visibility)
            } else {
                etRegPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                btnRegTogglePassword.setImageResource(R.drawable.ic_visibility_off)
            }
            isPasswordVisible = !isPasswordVisible
            etRegPassword.setSelection(etRegPassword.text.length)
        }

        // Level selection handling
        val updateLevelSelection = { level: Int ->
            selectedLevel = level
            btnLevelMiddle?.setBackgroundResource(if (level == 0) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
            btnLevelHigh?.setBackgroundResource(if (level == 1) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
            btnLevelUni?.setBackgroundResource(if (level == 2) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
        }

        btnLevelMiddle?.setOnClickListener { updateLevelSelection(0) }
        btnLevelHigh?.setOnClickListener { updateLevelSelection(1) }
        btnLevelUni?.setOnClickListener { updateLevelSelection(2) }

        btnChangeGrade?.setOnClickListener {
            Toast.makeText(this, "Select Grade & Academic Track", Toast.LENGTH_SHORT).show()
        }

        // Submit registration -> Save account & Open OTP Verification Screen
        btnCreateAccountCTA?.setOnClickListener {
            val fullName = etFullName.text.toString().trim()
            val email = etRegEmail.text.toString().trim()
            val password = etRegPassword.text.toString().trim()

            if (fullName.isEmpty()) {
                etFullName.error = "Please enter your name"
                return@setOnClickListener
            }
            if (email.isEmpty()) {
                etRegEmail.error = "Please enter your email"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                etRegPassword.error = "Please enter a password"
                return@setOnClickListener
            }
            if (!cbAgreeTerms.isChecked) {
                Toast.makeText(this, "Please agree to the Honor Code & Terms", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save user account locally
            AccountManager.saveAccount(this, fullName, email, password)

            // Navigate to OtpActivity
            val intent = Intent(this, OtpActivity::class.java).apply {
                putExtra("email", email)
            }
            startActivity(intent)
        }
    }
}