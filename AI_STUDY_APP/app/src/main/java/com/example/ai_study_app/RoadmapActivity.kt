package com.example.ai_study_app

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RoadmapActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_roadmap)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.roadmapMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.btnRoadmapBack)?.setOnClickListener {
            finish()
        }

        findViewById<LinearLayout>(R.id.nodeActive21)?.setOnClickListener {
            Toast.makeText(this, "Mở bài học Đạo hàm hàm số hợp & Quy tắc chuỗi (Chain Rule)...", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.cardBossChallenge)?.setOnClickListener {
            Toast.makeText(this, "Hoàn thành các bài Cấp độ 2 để mở khóa Boss Challenge (+150 XP)!", Toast.LENGTH_SHORT).show()
        }
    }
}