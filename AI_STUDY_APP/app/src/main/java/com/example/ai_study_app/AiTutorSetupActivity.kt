package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AiTutorSetupActivity : AppCompatActivity() {

    private var selectedLevel = 1 // 0: Middle, 1: High, 2: Uni
    private var selectedStyle = 0 // 0: Step, 1: Quick, 2: Conceptual

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ai_tutor_setup)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.aiTutorSetupMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cardTutorLevelMiddle = findViewById<RelativeLayout>(R.id.cardTutorLevelMiddle)
        val cardTutorLevelHigh = findViewById<RelativeLayout>(R.id.cardTutorLevelHigh)
        val cardTutorLevelUni = findViewById<RelativeLayout>(R.id.cardTutorLevelUni)

        val cardStyleStep = findViewById<LinearLayout>(R.id.cardStyleStep)
        val cardStyleQuick = findViewById<LinearLayout>(R.id.cardStyleQuick)
        val cardStyleConceptual = findViewById<LinearLayout>(R.id.cardStyleConceptual)

        val btnContinueToProfile = findViewById<RelativeLayout>(R.id.btnContinueToProfile)
        val btnSkipSetup = findViewById<TextView>(R.id.btnSkipSetup)

        // Level selection
        val updateLevel = { level: Int ->
            selectedLevel = level
            cardTutorLevelMiddle?.setBackgroundResource(if (level == 0) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardTutorLevelHigh?.setBackgroundResource(if (level == 1) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardTutorLevelUni?.setBackgroundResource(if (level == 2) R.drawable.bg_pill_selected else R.drawable.bg_card)
        }

        cardTutorLevelMiddle?.setOnClickListener { updateLevel(0) }
        cardTutorLevelHigh?.setOnClickListener { updateLevel(1) }
        cardTutorLevelUni?.setOnClickListener { updateLevel(2) }

        // Explanation style selection
        val updateStyle = { style: Int ->
            selectedStyle = style
            cardStyleStep?.setBackgroundResource(if (style == 0) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardStyleQuick?.setBackgroundResource(if (style == 1) R.drawable.bg_pill_selected else R.drawable.bg_card)
            cardStyleConceptual?.setBackgroundResource(if (style == 2) R.drawable.bg_pill_selected else R.drawable.bg_card)
        }

        cardStyleStep?.setOnClickListener { updateStyle(0) }
        cardStyleQuick?.setOnClickListener { updateStyle(1) }
        cardStyleConceptual?.setOnClickListener { updateStyle(2) }

        btnSkipSetup?.setOnClickListener {
            val intent = Intent(this, ProfileSetupActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Continue CTA -> Step 3 of 3 (ProfileSetupActivity)
        btnContinueToProfile?.setOnClickListener {
            Toast.makeText(this, "Đã lưu thiết lập AI Tutor! +50 XP 🎁", Toast.LENGTH_SHORT).show()
            val intent = Intent(this, ProfileSetupActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}