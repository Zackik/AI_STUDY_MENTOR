package com.example.ai_study_app

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class StudyDatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "ai_study_app.db"
        private const val DATABASE_VERSION = 1

        const val TABLE_EXERCISES = "exercises"
        const val COLUMN_ID = "id"
        const val COLUMN_TITLE = "title"
        const val COLUMN_SUBJECT = "subject"
        const val COLUMN_CATEGORY = "category"
        const val COLUMN_QUESTION = "question"
        const val COLUMN_SOLUTION = "solution"
        const val COLUMN_USER_ANSWER = "user_answer"
        const val COLUMN_IS_COMPLETED = "is_completed"
        const val COLUMN_XP_EARNED = "xp_earned"
        const val COLUMN_CREATED_AT = "created_at"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createTableQuery = ("CREATE TABLE " + TABLE_EXERCISES + " ("
                + COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COLUMN_TITLE + " TEXT, "
                + COLUMN_SUBJECT + " TEXT, "
                + COLUMN_CATEGORY + " TEXT, "
                + COLUMN_QUESTION + " TEXT, "
                + COLUMN_SOLUTION + " TEXT, "
                + COLUMN_USER_ANSWER + " TEXT, "
                + COLUMN_IS_COMPLETED + " INTEGER, "
                + COLUMN_XP_EARNED + " INTEGER, "
                + COLUMN_CREATED_AT + " INTEGER)")
        db.execSQL(createTableQuery)

        // Seed initial sample exercises
        seedInitialData(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_EXERCISES")
        onCreate(db)
    }

    private fun seedInitialData(db: SQLiteDatabase) {
        val samples = listOf(
            Triple("Đề Thi Thử THPT Quốc Gia 2025 Môn Toán", "Toán", "MOCK_EXAM"),
            Triple("Đề Thi Đánh Giá Năng Lực HSA", "Toán & Tư duy", "MOCK_EXAM"),
            Triple("Luyện Tập Giải Tích 11 Nâng Cao", "Giải tích", "QUIZ"),
            Triple("Khảo sát hàm số bậc ba & Cực trị", "Đại số", "SOLVER")
        )

        for ((title, subject, category) in samples) {
            val values = ContentValues().apply {
                put(COLUMN_TITLE, title)
                put(COLUMN_SUBJECT, subject)
                put(COLUMN_CATEGORY, category)
                put(COLUMN_QUESTION, "Tính tích phân và khảo sát hàm số liên quan đến đề thi $title.")
                put(COLUMN_SOLUTION, "Bước 1: Đặt ẩn phụ.\nBước 2: Tính đạo hàm và xét dấu.\nBước 3: Kết luận nghiệm và cực trị.")
                put(COLUMN_USER_ANSWER, "")
                put(COLUMN_IS_COMPLETED, 0)
                put(COLUMN_XP_EARNED, 50)
                put(COLUMN_CREATED_AT, System.currentTimeMillis())
            }
            db.insert(TABLE_EXERCISES, null, values)
        }
    }

    fun insertExercise(exercise: ExerciseModel): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TITLE, exercise.title)
            put(COLUMN_SUBJECT, exercise.subject)
            put(COLUMN_CATEGORY, exercise.category)
            put(COLUMN_QUESTION, exercise.question)
            put(COLUMN_SOLUTION, exercise.solution)
            put(COLUMN_USER_ANSWER, exercise.userAnswer)
            put(COLUMN_IS_COMPLETED, if (exercise.isCompleted) 1 else 0)
            put(COLUMN_XP_EARNED, exercise.xpEarned)
            put(COLUMN_CREATED_AT, exercise.createdAt)
        }
        return db.insert(TABLE_EXERCISES, null, values)
    }

    fun getAllExercises(): List<ExerciseModel> {
        val exerciseList = mutableListOf<ExerciseModel>()
        val db = readableDatabase
        val cursor: Cursor = db.query(TABLE_EXERCISES, null, null, null, null, null, "$COLUMN_CREATED_AT DESC")

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID))
                val title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
                val subject = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBJECT))
                val category = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY))
                val question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION))
                val solution = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SOLUTION))
                val userAnswer = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ANSWER))
                val isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_COMPLETED)) == 1
                val xpEarned = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_XP_EARNED))
                val createdAt = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT))

                exerciseList.add(
                    ExerciseModel(id, title, subject, category, question, solution, userAnswer, isCompleted, xpEarned, createdAt)
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return exerciseList
    }

    fun getExercisesByCategory(category: String): List<ExerciseModel> {
        val exerciseList = mutableListOf<ExerciseModel>()
        val db = readableDatabase
        val cursor: Cursor = db.query(
            TABLE_EXERCISES,
            null,
            "$COLUMN_CATEGORY = ?",
            arrayOf(category),
            null,
            null,
            "$COLUMN_CREATED_AT DESC"
        )

        if (cursor.moveToFirst()) {
            do {
                val id = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_ID))
                val title = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_TITLE))
                val subject = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SUBJECT))
                val categoryVal = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_CATEGORY))
                val question = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_QUESTION))
                val solution = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SOLUTION))
                val userAnswer = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_USER_ANSWER))
                val isCompleted = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_IS_COMPLETED)) == 1
                val xpEarned = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_XP_EARNED))
                val createdAt = cursor.getLong(cursor.getColumnIndexOrThrow(COLUMN_CREATED_AT))

                exerciseList.add(
                    ExerciseModel(id, title, subject, categoryVal, question, solution, userAnswer, isCompleted, xpEarned, createdAt)
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return exerciseList
    }

    fun updateExercise(exercise: ExerciseModel): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_TITLE, exercise.title)
            put(COLUMN_SUBJECT, exercise.subject)
            put(COLUMN_CATEGORY, exercise.category)
            put(COLUMN_QUESTION, exercise.question)
            put(COLUMN_SOLUTION, exercise.solution)
            put(COLUMN_USER_ANSWER, exercise.userAnswer)
            put(COLUMN_IS_COMPLETED, if (exercise.isCompleted) 1 else 0)
            put(COLUMN_XP_EARNED, exercise.xpEarned)
        }
        return db.update(TABLE_EXERCISES, values, "$COLUMN_ID = ?", arrayOf(exercise.id.toString()))
    }

    fun deleteExercise(id: Long): Int {
        val db = writableDatabase
        return db.delete(TABLE_EXERCISES, "$COLUMN_ID = ?", arrayOf(id.toString()))
    }
}
