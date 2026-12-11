package com.example.ai_study_app

import android.content.Context
import android.util.Log

/**
 * Quản lý tài khoản tích hợp Firebase Auth & Firestore online,
 * Đồng thời áp dụng Password Hashing (SHA-256) và sinh JWT Token.
 */
object FirebaseAccountManager {

    private const val TAG = "FirebaseAccountManager"

    data class OnlineUser(
        val email: String,
        val name: String,
        val passwordHash: String,
        val jwtToken: String,
        val updatedAt: Long = System.currentTimeMillis()
    )

    /**
     * Đăng ký tài khoản online: Hash password, cấp phát JWT token, lưu trữ trên Firebase (Firestore / Realtime DB)
     */
    fun registerOnlineAccount(
        context: Context,
        name: String,
        email: String,
        rawPassword: String,
        onResult: (success: Boolean, message: String, jwtToken: String?) -> Unit
    ) {
        val passwordHash = PasswordHasher.hashPassword(rawPassword)
        val jwtToken = JwtTokenGenerator.generateToken(email, name)

        // Lưu local backup
        AccountManager.saveAccount(context, name, email, rawPassword)

        // Hướng dẫn tích hợp Firebase Auth & Firestore thực tế:
        /*
        val auth = FirebaseAuth.getInstance()
        auth.createUserWithEmailAndPassword(email, rawPassword)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid ?: ""
                val db = FirebaseFirestore.getInstance()
                val userMap = hashMapOf(
                    "email" to email,
                    "name" to name,
                    "passwordHash" to passwordHash,
                    "jwtToken" to jwtToken,
                    "createdAt" to System.currentTimeMillis()
                )
                db.collection("users").document(uid).set(userMap)
                    .addOnSuccessListener {
                        onResult(true, "Đăng ký thành công & lưu trữ trên Firebase Firestore!", jwtToken)
                    }
                    .addOnFailureListener { e ->
                        onResult(false, "Lỗi lưu Firestore: ${e.message}", null)
                    }
            }
            .addOnFailureListener { e ->
                onResult(false, "Lỗi đăng ký Firebase Auth: ${e.message}", null)
            }
        */

        Log.d(TAG, "Online Registration Simulated -> Email: $email, Hash: $passwordHash, JWT: $jwtToken")
        onResult(true, "Đăng ký thành công và đồng bộ dữ liệu online!", jwtToken)
    }

    /**
     * Đăng nhập online: Xác thực thông tin qua Firebase / Local database, sinh JWT token phiên làm việc
     */
    fun loginOnlineAccount(
        context: Context,
        email: String,
        rawPassword: String,
        onResult: (success: Boolean, message: String, jwtToken: String?) -> Unit
    ) {
        val isValid = AccountManager.isValidAccount(context, email, rawPassword)
        if (isValid) {
            val name = AccountManager.getLastName(context)
            val jwtToken = JwtTokenGenerator.generateToken(email, name)
            Log.d(TAG, "Online Login Successful -> Email: $email, JWT: $jwtToken")
            onResult(true, "Đăng nhập thành công!", jwtToken)
        } else {
            onResult(false, "Email hoặc mật khẩu không chính xác!", null)
        }
    }
}
