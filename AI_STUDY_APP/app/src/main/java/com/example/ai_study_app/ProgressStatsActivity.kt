package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProgressStatsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_progress_stats)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.progressStatsMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnProgressBack = findViewById<ImageView>(R.id.btnProgressBack)
        val btnProgressProfile = findViewById<RelativeLayout>(R.id.btnProgressProfile)
        val tvProgressAvatarInitials = findViewById<TextView>(R.id.tvProgressAvatarInitials)

        val name = AccountManager.getLastName(this)
        if (name.isNotEmpty()) {
            val parts = name.trim().split(" ")
            val initials = if (parts.size >= 2) {
                "${parts[0].first()}${parts.last().first()}".uppercase()
            } else {
                name.take(2).uppercase()
            }
            tvProgressAvatarInitials?.text = initials
        }

        btnProgressBack?.setOnClickListener {
            finish()
        }

        btnProgressProfile?.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        loadUserProgressStats()

        findViewById<RelativeLayout>(R.id.btnFixWeakness)?.setOnClickListener {
            Toast.makeText(this, "Mở Quick Fix Quiz bài Dao động điều hòa (+30 XP)...", Toast.LENGTH_SHORT).show()
        }

        findViewById<RelativeLayout>(R.id.cardModeFlash)?.setOnClickListener {
            Toast.makeText(this, "Bắt đầu Thử thách chớp nhoáng 5 phút...", Toast.LENGTH_SHORT).show()
        }

        findViewById<RelativeLayout>(R.id.cardModeTopic)?.setOnClickListener {
            Toast.makeText(this, "Mở Chuyên đề Luyện tập nâng cao...", Toast.LENGTH_SHORT).show()
        }

        findViewById<RelativeLayout>(R.id.cardModeMock)?.setOnClickListener {
            Toast.makeText(this, "Mở Mô phỏng đề thi ĐGNL & THPT 90 phút...", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        loadUserProgressStats()
    }

    private fun loadUserProgressStats() {
        val dbHelper = StudyDatabaseHelper(this)
        val exercises = dbHelper.getAllExercises()
        val solvedCount = exercises.size
        val totalXp = 450 + (solvedCount * 30) // Base XP + XP from solved problems

        // Cập nhật thống kê tiến độ học tập thực tế từ SQLite
        Toast.makeText(this, "📊 Tiến độ: Đã giải $solvedCount bài tập | Tổng XP: $totalXp XP", Toast.LENGTH_SHORT).show()
    }
}
