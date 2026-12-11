package com.example.ai_study_app

import org.junit.Test
import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun addition_isCorrect() {
        assertEquals(4, 2 + 2)
    }

    @Test
    fun testPasswordHashing() {
        val pass = "SecurePass123!"
        val hash1 = PasswordHasher.hashPassword(pass)
        val hash2 = PasswordHasher.hashPassword(pass)
        assertEquals(hash1, hash2)
        assertTrue(PasswordHasher.verifyPassword(pass, hash1))
    }
}
