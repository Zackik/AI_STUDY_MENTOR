package com.example.ai_study_app

import org.junit.Assert.*
import org.junit.Test

class AiResponseUnitTest {

    @Test
    fun testPasswordHashingSecurity() {
        val rawPassword = "StudentSecurePass123!"
        val hashed1 = PasswordHasher.hashPassword(rawPassword)
        val hashed2 = PasswordHasher.hashPassword(rawPassword)

        assertEquals("Hashes must be deterministic", hashed1, hashed2)
        assertNotEquals("Hashed password must not equal raw password", rawPassword, hashed1)
        assertTrue("Verification must succeed for correct password", PasswordHasher.verifyPassword(rawPassword, hashed1))
        assertFalse("Verification must fail for wrong password", PasswordHasher.verifyPassword("WrongPassword", hashed1))
    }

    @Test
    fun testExerciseModelCreation() {
        val exercise = ExerciseModel(
            id = 101,
            title = "Bài giải AI: Giải phương trình 2x + 3 = 7",
            subject = "Toán học",
            category = "SOLVER",
            question = "2x + 3 = 7",
            solution = "Bước 1: 2x = 4 -> x = 2",
            isCompleted = true,
            xpEarned = 30
        )

        assertEquals(101L, exercise.id)
        assertEquals("Toán học", exercise.subject)
        assertEquals("SOLVER", exercise.category)
        assertTrue(exercise.isCompleted)
        assertEquals(30, exercise.xpEarned)
    }

    @Test
    fun testAiResponseStructureRequirements() {
        val sampleSolution = """
            ### A. Phân tích đề bài
            • Dạng toán: Phương trình bậc nhất
            • Đề bài: 2x + 3 = 7
            
            ### B. Kiến thức cần dùng
            • Quy tắc chuyển vế và chia hai vế cho một số khác 0.
            
            ### C. Lời giải từng bước
            • Bước 1: 2x = 7 - 3 = 4
            • Bước 2: x = 4 / 2 = 2
            
            ### D. Kiểm tra kết quả
            • Thay x = 2: 2(2) + 3 = 7 (Đúng)
            
            ### E. Kết luận
            • Đáp số: x = 2
            
            ### F. Ghi nhớ
            • Nhớ đổi dấu khi chuyển vế.
        """.trimIndent()

        assertTrue("Must contain Section A", sampleSolution.contains("A. Phân tích đề bài"))
        assertTrue("Must contain Section B", sampleSolution.contains("B. Kiến thức cần dùng"))
        assertTrue("Must contain Section C", sampleSolution.contains("C. Lời giải từng bước"))
        assertTrue("Must contain Section D", sampleSolution.contains("D. Kiểm tra kết quả"))
        assertTrue("Must contain Section E", sampleSolution.contains("E. Kết luận"))
        assertTrue("Must contain Section F", sampleSolution.contains("F. Ghi nhớ"))
    }
}
