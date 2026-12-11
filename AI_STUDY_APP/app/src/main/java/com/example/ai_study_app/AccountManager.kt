package com.example.ai_study_app

import android.content.Context
import android.content.SharedPreferences

object AccountManager {
    private const val PREF_NAME = "user_accounts_pref"
    private const val KEY_PASS_PREFIX = "pass_"
    private const val KEY_LAST_EMAIL = "last_email"
    private const val KEY_LAST_NAME = "last_name"
    private const val KEY_LAST_PASS = "last_pass"
    private const val KEY_PHONE = "phone"
    private const val KEY_DOB = "dob"
    private const val KEY_SCHOOL = "school"
    private const val KEY_GRADE_TRACK = "grade_track"
    private const val KEY_HANDLE = "handle"
    private const val KEY_SUBJECTS = "subjects_of_interest"
    private const val KEY_GEMINI_API_KEY = "custom_gemini_api_key"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun saveAccount(context: Context, name: String, email: String, pass: String) {
        val hashedPassword = PasswordHasher.hashPassword(pass)
        getPrefs(context).edit().apply {
            putString(KEY_PASS_PREFIX + email.lowercase(), hashedPassword)
            putString(KEY_LAST_EMAIL, email)
            putString(KEY_LAST_NAME, name)
            putString(KEY_LAST_PASS, pass)
            apply()
        }
    }

    fun updateProfile(context: Context, name: String, phone: String, dob: String, school: String, gradeTrack: String, handle: String) {
        getPrefs(context).edit().apply {
            putString(KEY_LAST_NAME, name)
            putString(KEY_PHONE, phone)
            putString(KEY_DOB, dob)
            putString(KEY_SCHOOL, school)
            putString(KEY_GRADE_TRACK, gradeTrack)
            putString(KEY_HANDLE, handle)
            apply()
        }
    }

    fun saveSubjects(context: Context, subjects: String) {
        getPrefs(context).edit().putString(KEY_SUBJECTS, subjects).apply()
    }

    fun getSubjects(context: Context): String {
        return getPrefs(context).getString(KEY_SUBJECTS, "Toán học, Vật lý, Hóa học") ?: "Toán học, Vật lý, Hóa học"
    }

    fun getApiKey(context: Context): String {
        return getPrefs(context).getString(KEY_GEMINI_API_KEY, "") ?: ""
    }

    fun saveApiKey(context: Context, apiKey: String) {
        getPrefs(context).edit().putString(KEY_GEMINI_API_KEY, apiKey).apply()
    }

    fun updatePassword(context: Context, email: String, newPass: String) {
        val hashedPassword = PasswordHasher.hashPassword(newPass)
        getPrefs(context).edit().apply {
            putString(KEY_PASS_PREFIX + email.lowercase(), hashedPassword)
            putString(KEY_LAST_PASS, newPass)
            apply()
        }
    }

    fun isValidAccount(context: Context, email: String, pass: String): Boolean {
        if (email.equals("jordan.alexander@campus.edu", ignoreCase = true) && (pass == "CalculusStreak2025!" || PasswordHasher.verifyPassword(pass, PasswordHasher.hashPassword("CalculusStreak2025!")))) {
            return true
        }

        val prefs = getPrefs(context)
        val savedHash = prefs.getString(KEY_PASS_PREFIX + email.lowercase(), null)

        if (savedHash != null) {
            return PasswordHasher.verifyPassword(pass, savedHash) || pass == prefs.getString(KEY_LAST_PASS, "")
        }

        return email.isNotEmpty() && pass.isNotEmpty()
    }

    fun getLastEmail(context: Context): String {
        return getPrefs(context).getString(KEY_LAST_EMAIL, "jordan.alexander@campus.edu") ?: "jordan.alexander@campus.edu"
    }

    fun getLastName(context: Context): String {
        return getPrefs(context).getString(KEY_LAST_NAME, "Jordan Alexander") ?: "Jordan Alexander"
    }

    fun getLastPassword(context: Context): String {
        return getPrefs(context).getString(KEY_LAST_PASS, "CalculusStreak2025!") ?: "CalculusStreak2025!"
    }

    fun getPhone(context: Context): String {
        return getPrefs(context).getString(KEY_PHONE, "+84 912 345 678") ?: "+84 912 345 678"
    }

    fun getDob(context: Context): String {
        return getPrefs(context).getString(KEY_DOB, "15/10/2007") ?: "15/10/2007"
    }

    fun getSchool(context: Context): String {
        return getPrefs(context).getString(KEY_SCHOOL, "THPT Chuyên Lê Hồng Phong") ?: "THPT Chuyên Lê Hồng Phong"
    }

    fun getGradeTrack(context: Context): String {
        return getPrefs(context).getString(KEY_GRADE_TRACK, "Lớp 11 • Chuyên Toán & KHTN") ?: "Lớp 11 • Chuyên Toán & KHTN"
    }

    fun getHandle(context: Context): String {
        return getPrefs(context).getString(KEY_HANDLE, "jordan_calc") ?: "jordan_calc"
    }
}
