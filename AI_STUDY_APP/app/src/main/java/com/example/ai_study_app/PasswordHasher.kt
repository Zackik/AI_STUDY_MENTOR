package com.example.ai_study_app

import java.security.MessageDigest

object PasswordHasher {
    /**
     * Mã hóa mật khẩu sử dụng thuật toán SHA-256 (Password Hashing)
     */
    fun hashPassword(password: String): String {
        val bytes = password.toByteArray(Charsets.UTF_8)
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(bytes)
        return digest.fold("") { str, it -> str + java.lang.String.format("%02x", it) }
    }

    /**
     * Xác thực mật khẩu nhập vào so với mã hash đã lưu
     */
    fun verifyPassword(inputPassword: String, storedHash: String): Boolean {
        return hashPassword(inputPassword).equals(storedHash, ignoreCase = true)
    }
}
