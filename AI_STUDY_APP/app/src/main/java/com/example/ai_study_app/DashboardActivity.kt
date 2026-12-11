package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class DashboardActivity : AppCompatActivity() {

    private lateinit var homeScrollView: ScrollView
    private lateinit var fragmentContainer: FrameLayout

    private lateinit var tvNavHome: TextView
    private lateinit var tvNavTutor: TextView
    private lateinit var tvNavPractice: TextView
    private lateinit var tvNavProfile: TextView

    private lateinit var imgNavHome: ImageView
    private lateinit var imgNavTutor: ImageView
    private lateinit var imgNavPractice: ImageView
    private lateinit var imgNavProfile: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.dashboardMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        homeScrollView = findViewById(R.id.homeScrollView)
        fragmentContainer = findViewById(R.id.fragmentContainer)

        tvNavHome = findViewById(R.id.tvNavHome)
        tvNavTutor = findViewById(R.id.tvNavTutor)
        tvNavPractice = findViewById(R.id.tvNavPractice)
        tvNavProfile = findViewById(R.id.tvNavProfile)

        imgNavHome = findViewById(R.id.imgNavHome)
        imgNavTutor = findViewById(R.id.imgNavTutor)
        imgNavPractice = findViewById(R.id.imgNavPractice)
        imgNavProfile = findViewById(R.id.imgNavProfile)

        val tvDashUserName = findViewById<TextView>(R.id.tvDashUserName)
        val tvDashAvatar = findViewById<TextView>(R.id.tvDashAvatar)

        val name = AccountManager.getLastName(this)
        tvDashUserName?.text = name
        if (name.isNotEmpty()) {
            val parts = name.trim().split(" ")
            val initials = if (parts.size >= 2) {
                "${parts[0].first()}${parts.last().first()}".uppercase()
            } else {
                name.take(2).uppercase()
            }
            tvDashAvatar?.text = initials
        }

        findViewById<LinearLayout>(R.id.layoutDashProfile)?.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.cardAiRecommendation)?.setOnClickListener {
            val intent = Intent(this, RoadmapActivity::class.java)
            startActivity(intent)
        }

        val etAskAi = findViewById<EditText>(R.id.etAskAi)
        val btnPhotoSolve = findViewById<LinearLayout>(R.id.btnPhotoSolve)
        val btnVoiceSolve = findViewById<LinearLayout>(R.id.btnVoiceSolve)
        val btnTypeSolve = findViewById<LinearLayout>(R.id.btnTypeSolve)

        btnPhotoSolve?.setOnClickListener {
            showFragment(SolverFragment(), 1)
        }

        btnVoiceSolve?.setOnClickListener {
            showFragment(SolverFragment(), 1)
        }

        btnTypeSolve?.setOnClickListener {
            val query = etAskAi?.text.toString().trim()
            if (query.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập câu hỏi cho AI!", Toast.LENGTH_SHORT).show()
            } else {
                showFragment(SolverFragment(), 1)
            }
        }

        findViewById<LinearLayout>(R.id.cardToolTutor)?.setOnClickListener {
            showFragment(SolverFragment(), 1)
        }

        findViewById<LinearLayout>(R.id.cardToolTests)?.setOnClickListener {
            showFragment(PracticeFragment(), 2)
        }

        findViewById<LinearLayout>(R.id.cardToolStats)?.setOnClickListener {
            val intent = Intent(this, ProgressStatsActivity::class.java)
            startActivity(intent)
        }

        findViewById<LinearLayout>(R.id.cardToolLeaderboard)?.setOnClickListener {
            val intent = Intent(this, LeaderboardActivity::class.java)
            startActivity(intent)
        }

        // Bottom Navigation Item Clicks
        findViewById<LinearLayout>(R.id.navHome)?.setOnClickListener {
            showHome()
        }

        findViewById<LinearLayout>(R.id.navTutor)?.setOnClickListener {
            showFragment(SolverFragment(), 1)
        }

        findViewById<LinearLayout>(R.id.navPractice)?.setOnClickListener {
            showFragment(PracticeFragment(), 2)
        }

        findViewById<LinearLayout>(R.id.navProfile)?.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        refreshHeaderProfile()
    }

    private fun refreshHeaderProfile() {
        val tvDashUserName = findViewById<TextView>(R.id.tvDashUserName)
        val tvDashAvatar = findViewById<TextView>(R.id.tvDashAvatar)

        val name = AccountManager.getLastName(this)
        tvDashUserName?.text = name
        if (name.isNotEmpty()) {
            val parts = name.trim().split(" ")
            val initials = if (parts.size >= 2) {
                "${parts[0].first()}${parts.last().first()}".uppercase()
            } else {
                name.take(2).uppercase()
            }
            tvDashAvatar?.text = initials
        }
    }

    private fun showHome() {
        fragmentContainer.visibility = View.GONE
        homeScrollView.visibility = View.VISIBLE
        updateNavState(0)
    }

    private fun showFragment(fragment: Fragment, navIndex: Int) {
        homeScrollView.visibility = View.GONE
        fragmentContainer.visibility = View.VISIBLE

        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()

        updateNavState(navIndex)
    }

    private fun updateNavState(selectedIndex: Int) {
        val activeColor = ContextCompat.getColor(this, R.color.primary)
        val inactiveColor = ContextCompat.getColor(this, R.color.outline)

        tvNavHome.setTextColor(if (selectedIndex == 0) activeColor else inactiveColor)
        tvNavTutor.setTextColor(if (selectedIndex == 1) activeColor else inactiveColor)
        tvNavPractice.setTextColor(if (selectedIndex == 2) activeColor else inactiveColor)
        tvNavProfile.setTextColor(if (selectedIndex == 3) activeColor else inactiveColor)

        imgNavHome.setColorFilter(if (selectedIndex == 0) activeColor else inactiveColor)
        imgNavTutor.setColorFilter(if (selectedIndex == 0) activeColor else inactiveColor)
        imgNavPractice.setColorFilter(if (selectedIndex == 2) activeColor else inactiveColor)
        imgNavProfile.setColorFilter(if (selectedIndex == 3) activeColor else inactiveColor)
    }
}