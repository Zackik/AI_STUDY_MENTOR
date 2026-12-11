package com.example.ai_study_app

import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_history)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.historyMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<ImageView>(R.id.btnHistoryBack)?.setOnClickListener {
            finish()
        }

        loadHistoryList()
    }

    override fun onResume() {
        super.onResume()
        loadHistoryList()
    }

    private fun loadHistoryList() {
        val container = findViewById<LinearLayout>(R.id.layoutHistoryContainer)
        container?.removeAllViews()

        val dbHelper = StudyDatabaseHelper(this)
        val exercises = dbHelper.getAllExercises()

        if (exercises.isEmpty()) {
            val emptyTv = TextView(this).apply {
                text = "Chưa có lịch sử bài giải nào được lưu.\nHãy giải bài tập bằng AI và bấm nút 'Lưu bài'!"
                setTextColor(resources.getColor(R.color.outline, null))
                textSize = 14f
                setPadding(32, 64, 32, 32)
                gravity = Gravity.CENTER
            }
            container?.addView(emptyTv)
            return
        }

        for (exercise in exercises) {
            val itemView = LayoutInflater.from(this).inflate(R.layout.item_history_exercise, container, false) as LinearLayout

            val tvTitle = itemView.findViewById<TextView>(R.id.tvItemTitle)
            val tvQuestion = itemView.findViewById<TextView>(R.id.tvItemQuestion)
            val tvSolution = itemView.findViewById<TextView>(R.id.tvItemSolution)
            val btnDelete = itemView.findViewById<TextView>(R.id.btnItemDelete)

            tvTitle?.text = exercise.title
            tvQuestion?.text = "Đề bài: ${exercise.question}"
            tvSolution?.text = exercise.solution

            btnDelete?.setOnClickListener {
                dbHelper.deleteExercise(exercise.id)
                Toast.makeText(this, "Đã xóa bài giải khỏi lịch sử!", Toast.LENGTH_SHORT).show()
                loadHistoryList()
            }

            container?.addView(itemView)
        }
    }
}
