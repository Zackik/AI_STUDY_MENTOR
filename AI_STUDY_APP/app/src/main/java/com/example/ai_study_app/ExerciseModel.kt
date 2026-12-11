package com.example.ai_study_app

data class ExerciseModel(
    val id: Long = 0,
    val title: String,            // Tên bài tập / Đề thi
    val subject: String,          // Môn học (Toán, Vật Lý, Hóa Học,...)
    val category: String,         // Thể loại (QUIZ, SOLVER, MOCK_EXAM, FLASHCARD)
    val question: String,         // Đề bài / Câu hỏi chi tiết
    val solution: String,         // Lời giải AI / Hướng dẫn giải
    val userAnswer: String = "",  // Câu trả lời của học sinh
    val isCompleted: Boolean = false, // Trạng thái hoàn thành
    val xpEarned: Int = 0,        // Điểm XP thưởng
    val createdAt: Long = System.currentTimeMillis() // Thời gian tạo
)
