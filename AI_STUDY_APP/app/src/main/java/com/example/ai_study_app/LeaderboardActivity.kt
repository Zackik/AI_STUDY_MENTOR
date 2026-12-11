package com.example.ai_study_app

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LeaderboardActivity : AppCompatActivity() {

    private var selectedScope = 0 // 0: Week, 1: Month, 2: All

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_leaderboard)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.leaderboardMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnLeaderboardBack = findViewById<ImageView>(R.id.btnLeaderboardBack)
        val tvLeaderSelfName = findViewById<TextView>(R.id.tvLeaderSelfName)
        val tvLeaderSelfInitials = findViewById<TextView>(R.id.tvLeaderSelfInitials)

        val name = AccountManager.getLastName(this)
        tvLeaderSelfName?.text = name

        if (name.isNotEmpty()) {
            val parts = name.trim().split(" ")
            val initials = if (parts.size >= 2) {
                "${parts[0].first()}${parts.last().first()}".uppercase()
            } else {
                name.take(2).uppercase()
            }
            tvLeaderSelfInitials?.text = initials
        }

        btnLeaderboardBack?.setOnClickListener {
            finish()
        }

        val tabScopeWeek = findViewById<LinearLayout>(R.id.tabScopeWeek)
        val tabScopeMonth = findViewById<LinearLayout>(R.id.tabScopeMonth)
        val tabScopeAll = findViewById<LinearLayout>(R.id.tabScopeAll)

        val updateTabScope = { scope: Int ->
            selectedScope = scope
            tabScopeWeek?.setBackgroundResource(if (scope == 0) R.drawable.bg_pill_selected else R.drawable.bg_card)
            tabScopeMonth?.setBackgroundResource(if (scope == 1) R.drawable.bg_pill_selected else R.drawable.bg_card)
            tabScopeAll?.setBackgroundResource(if (scope == 2) R.drawable.bg_pill_selected else R.drawable.bg_card)
        }

        tabScopeWeek?.setOnClickListener { updateTabScope(0) }
        tabScopeMonth?.setOnClickListener { updateTabScope(1) }
        tabScopeAll?.setOnClickListener { updateTabScope(2) }

        findViewById<TextView>(R.id.btnBoostXpNow)?.setOnClickListener {
            Toast.makeText(this, "Bắt đầu làm bài tập nhận ngay +180 XP!", Toast.LENGTH_SHORT).show()
            finish()
        }

        findViewById<TextView>(R.id.btnTaskScanner)?.setOnClickListener {
            Toast.makeText(this, "Chuyển sang Camera Chụp đề...", Toast.LENGTH_SHORT).show()
            finish()
        }

        findViewById<TextView>(R.id.btnTaskFlashcard)?.setOnClickListener {
            Toast.makeText(this, "Bắt đầu ôn Flashcards...", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnTaskInvite)?.setOnClickListener {
            Toast.makeText(this, "Mở liên kết mời bạn bè (+100 XP)", Toast.LENGTH_SHORT).show()
        }
    }
}