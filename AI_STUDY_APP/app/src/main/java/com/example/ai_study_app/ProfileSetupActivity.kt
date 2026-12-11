package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RelativeLayout
import android.widget.SeekBar
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class ProfileSetupActivity : AppCompatActivity() {

    private var selectedLevel = 1 // 0: THCS, 1: THPT, 2: Uni
    private var selectedGrade = 1 // 0: Grade 10, 1: Grade 11, 2: Grade 12
    private var selectedTrack = 1 // 0: GD&DT, 1: Chuyen, 2: Quoc te

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile_setup)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.profileSetupMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnProfileBack = findViewById<ImageView>(R.id.btnProfileBack)
        val btnProfileLang = findViewById<LinearLayout>(R.id.btnProfileLang)
        val cardLevelMiddle = findViewById<RelativeLayout>(R.id.cardLevelMiddle)
        val cardLevelHigh = findViewById<RelativeLayout>(R.id.cardLevelHigh)
        val cardLevelUni = findViewById<RelativeLayout>(R.id.cardLevelUni)

        val btnGrade10 = findViewById<LinearLayout>(R.id.btnGrade10)
        val btnGrade11 = findViewById<LinearLayout>(R.id.btnGrade11)
        val btnGrade12 = findViewById<LinearLayout>(R.id.btnGrade12)

        val btnTrack1 = findViewById<RelativeLayout>(R.id.btnTrack1)
        val btnTrack2 = findViewById<RelativeLayout>(R.id.btnTrack2)
        val btnTrack3 = findViewById<RelativeLayout>(R.id.btnTrack3)
        val rbTrack1 = findViewById<RadioButton>(R.id.rbTrack1)
        val rbTrack2 = findViewById<RadioButton>(R.id.rbTrack2)
        val rbTrack3 = findViewById<RadioButton>(R.id.rbTrack3)

        val sbGpa = findViewById<SeekBar>(R.id.sbGpa)
        val tvGpaValue = findViewById<TextView>(R.id.tvGpaValue)
        val btnSaveProfile = findViewById<RelativeLayout>(R.id.btnSaveProfile)

        // Back button
        btnProfileBack?.setOnClickListener {
            finish()
        }

        btnProfileLang?.setOnClickListener {
            Toast.makeText(this, "Language switched!", Toast.LENGTH_SHORT).show()
        }

        // Level selection
        val updateLevel = { level: Int ->
            selectedLevel = level
            cardLevelMiddle?.setBackgroundResource(if (level == 0) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardLevelHigh?.setBackgroundResource(if (level == 1) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardLevelUni?.setBackgroundResource(if (level == 2) R.drawable.bg_pill_selected else R.drawable.bg_card)
        }

        cardLevelMiddle?.setOnClickListener { updateLevel(0) }
        cardLevelHigh?.setOnClickListener { updateLevel(1) }
        cardLevelUni?.setOnClickListener { updateLevel(2) }

        // Grade selection
        val updateGrade = { grade: Int ->
            selectedGrade = grade
            btnGrade10?.setBackgroundResource(if (grade == 0) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
            btnGrade11?.setBackgroundResource(if (grade == 1) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
            btnGrade12?.setBackgroundResource(if (grade == 2) R.drawable.bg_level_btn_selected else R.drawable.bg_level_btn)
        }

        btnGrade10?.setOnClickListener { updateGrade(0) }
        btnGrade11?.setOnClickListener { updateGrade(1) }
        btnGrade12?.setOnClickListener { updateGrade(2) }

        // Track selection
        val updateTrack = { track: Int ->
            selectedTrack = track
            rbTrack1?.isChecked = (track == 0)
            rbTrack2?.isChecked = (track == 1)
            rbTrack3?.isChecked = (track == 2)

            btnTrack1?.setBackgroundResource(if (track == 0) R.drawable.bg_otp_box_focused else R.drawable.bg_input)
            btnTrack2?.setBackgroundResource(if (track == 1) R.drawable.bg_otp_box_focused else R.drawable.bg_input)
            btnTrack3?.setBackgroundResource(if (track == 2) R.drawable.bg_otp_box_focused else R.drawable.bg_input)
        }

        btnTrack1?.setOnClickListener { updateTrack(0) }
        btnTrack2?.setOnClickListener { updateTrack(1) }
        btnTrack3?.setOnClickListener { updateTrack(2) }

        // GPA Seekbar change listener
        sbGpa?.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val gpa = 7.0 + (progress / 10.0)
                tvGpaValue?.text = String.format(Locale.US, "%.1f / 10", gpa)
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Save Profile CTA -> Open Dashboard Activity
        btnSaveProfile?.setOnClickListener {
            Toast.makeText(this, "Hồ sơ đã được lưu thành công! +150 XP 🚀", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, DashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}