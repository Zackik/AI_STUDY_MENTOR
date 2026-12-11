package com.example.ai_study_app

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import android.widget.Toast
import androidx.fragment.app.Fragment

class PracticeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_practice, container, false)

        view.findViewById<RelativeLayout>(R.id.btnStartExam1)?.setOnClickListener {
            Toast.makeText(context, "Đang mở Đề Thi Thử THPT Quốc Gia 2025 Môn Toán...", Toast.LENGTH_SHORT).show()
        }

        view.findViewById<RelativeLayout>(R.id.btnStartExam2)?.setOnClickListener {
            Toast.makeText(context, "Đang mở Đề Thi ĐGNL HSA...", Toast.LENGTH_SHORT).show()
        }

        view.findViewById<RelativeLayout>(R.id.btnStartExam3)?.setOnClickListener {
            Toast.makeText(context, "Đang mở Luyện Tập Giải Tích 11 Nâng Cao...", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}