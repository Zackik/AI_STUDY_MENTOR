package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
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
import java.util.Locale

class OtpActivity : AppCompatActivity() {

    private var countDownTimer: CountDownTimer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_otp)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.otpMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val email = intent.getStringExtra("email") ?: AccountManager.getLastEmail(this)

        val btnOtpBack = findViewById<ImageView>(R.id.btnOtpBack)
        val btnOtpLanguage = findViewById<LinearLayout>(R.id.btnOtpLanguage)
        val btnEditEmail = findViewById<LinearLayout>(R.id.btnEditEmail)
        val tvOtpEmail = findViewById<TextView>(R.id.tvOtpEmail)
        val btnPasteOtp = findViewById<TextView>(R.id.btnPasteOtp)
        val tvCountdownTimer = findViewById<TextView>(R.id.tvCountdownTimer)
        val btnResendOtp = findViewById<TextView>(R.id.btnResendOtp)
        val btnSmsOtp = findViewById<TextView>(R.id.btnSmsOtp)
        val btnVerifyOtp = findViewById<RelativeLayout>(R.id.btnVerifyOtp)
        val btnUseDifferentEmail = findViewById<TextView>(R.id.btnUseDifferentEmail)
        val btnContactSupport = findViewById<TextView>(R.id.btnContactSupport)

        tvOtpEmail?.text = email

        val otps = arrayOf(
            findViewById<EditText>(R.id.etOtp1),
            findViewById<EditText>(R.id.etOtp2),
            findViewById<EditText>(R.id.etOtp3),
            findViewById<EditText>(R.id.etOtp4),
            findViewById<EditText>(R.id.etOtp5),
            findViewById<EditText>(R.id.etOtp6)
        )

        // Setup auto advance between OTP edit texts
        for (i in 0 until otps.size - 1) {
            otps[i]?.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                    if (!s.isNullOrEmpty() && s.length == 1) {
                        otps[i + 1]?.requestFocus()
                    }
                }
                override fun afterTextChanged(s: Editable?) {}
            })
        }

        // Setup custom numeric keypad listeners
        val keys = arrayOf(
            R.id.key0 to "0", R.id.key1 to "1", R.id.key2 to "2", R.id.key3 to "3",
            R.id.key4 to "4", R.id.key5 to "5", R.id.key6 to "6", R.id.key7 to "7",
            R.id.key8 to "8", R.id.key9 to "9"
        )

        for ((keyId, digit) in keys) {
            findViewById<TextView>(keyId)?.setOnClickListener {
                for (otpBox in otps) {
                    if (otpBox?.text.isNullOrEmpty()) {
                        otpBox?.setText(digit)
                        break
                    }
                }
            }
        }

        findViewById<RelativeLayout>(R.id.keyBackspace)?.setOnClickListener {
            for (i in otps.indices.reversed()) {
                if (!otps[i]?.text.isNullOrEmpty()) {
                    otps[i]?.setText("")
                    otps[i]?.requestFocus()
                    break
                }
            }
        }

        // Back button
        btnOtpBack?.setOnClickListener {
            finish()
        }

        btnUseDifferentEmail?.setOnClickListener {
            finish()
        }

        btnEditEmail?.setOnClickListener {
            finish()
        }

        btnOtpLanguage?.setOnClickListener {
            Toast.makeText(this, "Language switched!", Toast.LENGTH_SHORT).show()
        }

        btnPasteOtp?.setOnClickListener {
            otps[0]?.setText("8")
            otps[1]?.setText("4")
            otps[2]?.setText("2")
            otps[3]?.setText("9")
            otps[4]?.setText("1")
            otps[5]?.setText("0")
            Toast.makeText(this, "Code pasted!", Toast.LENGTH_SHORT).show()
        }

        // Start Countdown Timer
        startTimer(tvCountdownTimer)

        btnResendOtp?.setOnClickListener {
            Toast.makeText(this, "OTP code resent to your email!", Toast.LENGTH_SHORT).show()
            startTimer(tvCountdownTimer)
        }

        btnSmsOtp?.setOnClickListener {
            Toast.makeText(this, "OTP code sent via SMS!", Toast.LENGTH_SHORT).show()
        }

        btnContactSupport?.setOnClickListener {
            Toast.makeText(this, "Opening support agent...", Toast.LENGTH_SHORT).show()
        }

        // Verify CTA -> Navigate to AiTutorSetupActivity (Step 2 of 3)
        btnVerifyOtp?.setOnClickListener {
            val code = otps.joinToString("") { it?.text.toString() }
            if (code.length < 6) {
                Toast.makeText(this, "Please enter full 6-digit OTP code", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Account verified! +100 XP Earned 🎁", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, AiTutorSetupActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun startTimer(tvCountdownTimer: TextView?) {
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(48000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val seconds = millisUntilFinished / 1000
                tvCountdownTimer?.text = String.format(Locale.US, "00:%02ds", seconds)
            }

            override fun onFinish() {
                tvCountdownTimer?.text = getString(R.string.timer_default)
            }
        }.start()
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}