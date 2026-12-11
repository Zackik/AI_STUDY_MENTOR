package com.example.ai_study_app

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class EditProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_edit_profile)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.editProfileMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnEditProfileBack = findViewById<ImageView>(R.id.btnEditProfileBack)
        val btnHeaderSave = findViewById<LinearLayout>(R.id.btnHeaderSave)
        val btnCancelEdit = findViewById<TextView>(R.id.btnCancelEdit)
        val btnSaveEditProfile = findViewById<LinearLayout>(R.id.btnSaveEditProfile)

        val etEditFullName = findViewById<EditText>(R.id.etEditFullName)
        val etEditHandle = findViewById<EditText>(R.id.etEditHandle)
        val etEditEmail = findViewById<EditText>(R.id.etEditEmail)
        val etEditPhone = findViewById<EditText>(R.id.etEditPhone)
        val etEditDob = findViewById<EditText>(R.id.etEditDob)
        val etEditGradeTrack = findViewById<EditText>(R.id.etEditGradeTrack)
        val etEditSchool = findViewById<EditText>(R.id.etEditSchool)

        val tvEditNameHeader = findViewById<TextView>(R.id.tvEditNameHeader)
        val tvEditAvatarInitials = findViewById<TextView>(R.id.tvEditAvatarInitials)

        // Load current data
        val email = AccountManager.getLastEmail(this)
        val name = AccountManager.getLastName(this)
        val handle = AccountManager.getHandle(this)
        val phone = AccountManager.getPhone(this)
        val dob = AccountManager.getDob(this)
        val school = AccountManager.getSchool(this)
        val gradeTrack = AccountManager.getGradeTrack(this)

        etEditFullName?.setText(name)
        etEditHandle?.setText(handle)
        etEditEmail?.setText(email)
        etEditPhone?.setText(phone)
        etEditDob?.setText(dob)
        etEditSchool?.setText(school)
        etEditGradeTrack?.setText(gradeTrack)
        tvEditNameHeader?.text = name

        if (name.isNotEmpty()) {
            val parts = name.trim().split(" ")
            val initials = if (parts.size >= 2) {
                "${parts[0].first()}${parts.last().first()}".uppercase()
            } else {
                name.take(2).uppercase()
            }
            tvEditAvatarInitials?.text = initials
        }

        // Subject selection handling
        val subjectButtons = arrayOf(
            findViewById<TextView>(R.id.btnSubjectMath),
            findViewById<TextView>(R.id.btnSubjectPhysics),
            findViewById<TextView>(R.id.btnSubjectChemistry),
            findViewById<TextView>(R.id.btnSubjectEnglish),
            findViewById<TextView>(R.id.btnSubjectBiology),
            findViewById<TextView>(R.id.btnSubjectCS)
        )

        val savedSubjectsStr = AccountManager.getSubjects(this)
        val selectedSubjects = savedSubjectsStr.split(", ").toMutableSet()

        for (btn in subjectButtons) {
            if (btn == null) continue
            val text = btn.text.toString()
            val isSelected = selectedSubjects.any { text.contains(it.substringAfter(" "), ignoreCase = true) || it.contains(text) }
            if (isSelected) {
                btn.setBackgroundResource(R.drawable.bg_pill_selected)
                btn.setTextColor(ContextCompat.getColor(this, R.color.primary))
            } else {
                btn.setBackgroundResource(R.drawable.bg_level_btn)
                btn.setTextColor(ContextCompat.getColor(this, R.color.on_surface))
            }

            btn.setOnClickListener {
                val currentText = btn.text.toString()
                if (selectedSubjects.contains(currentText)) {
                    selectedSubjects.remove(currentText)
                    btn.setBackgroundResource(R.drawable.bg_level_btn)
                    btn.setTextColor(ContextCompat.getColor(this, R.color.on_surface))
                } else {
                    selectedSubjects.add(currentText)
                    btn.setBackgroundResource(R.drawable.bg_pill_selected)
                    btn.setTextColor(ContextCompat.getColor(this, R.color.primary))
                }
                AccountManager.saveSubjects(this, selectedSubjects.joinToString(", "))
                Toast.makeText(this, "Đã cập nhật môn học quan tâm!", Toast.LENGTH_SHORT).show()
            }
        }

        btnEditProfileBack?.setOnClickListener {
            finish()
        }

        btnCancelEdit?.setOnClickListener {
            finish()
        }

        val performSave = {
            val newName = etEditFullName?.text.toString().trim()
            val newHandle = etEditHandle?.text.toString().trim()
            val newPhone = etEditPhone?.text.toString().trim()
            val newDob = etEditDob?.text.toString().trim()
            val newSchool = etEditSchool?.text.toString().trim()
            val newGradeTrack = etEditGradeTrack?.text.toString().trim()

            if (newName.isEmpty()) {
                etEditFullName?.error = "Vui lòng nhập họ tên"
                Toast.makeText(this, "Vui lòng nhập đầy đủ họ tên!", Toast.LENGTH_SHORT).show()
            } else {
                AccountManager.updateProfile(this, newName, newPhone, newDob, newSchool, newGradeTrack, newHandle)
                val currentPass = AccountManager.getLastPassword(this)
                AccountManager.saveAccount(this, newName, email, currentPass)

                Toast.makeText(this, getString(R.string.toast_profile_updated), Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        btnHeaderSave?.setOnClickListener { performSave() }
        btnSaveEditProfile?.setOnClickListener { performSave() }

        // Change Password Button Click
        findViewById<LinearLayout>(R.id.btnChangePassword)?.setOnClickListener {
            showChangePasswordDialog(email)
        }

        findViewById<TextView>(R.id.btnAiAvatar)?.setOnClickListener {
            Toast.makeText(this, "Mở trình tạo Avatar AI...", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnUploadPhoto)?.setOnClickListener {
            Toast.makeText(this, "Mở thư viện ảnh để tải avatar lên...", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.btnDangerZone)?.setOnClickListener {
            Toast.makeText(this, "Yêu cầu đồng bộ dữ liệu đã được gửi!", Toast.LENGTH_SHORT).show()
        }

        findViewById<LinearLayout>(R.id.btnLogoutProfile)?.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle(R.string.logout_dialog_title)
                .setMessage(R.string.logout_dialog_message)
                .setPositiveButton(R.string.logout_dialog_confirm) { _, _ ->
                    AccountManager.saveAccount(this, "", "", "")
                    Toast.makeText(this, getString(R.string.toast_logged_out), Toast.LENGTH_SHORT).show()
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                    finish()
                }
                .setNegativeButton(R.string.cancel_btn, null)
                .show()
        }
    }

    private fun showChangePasswordDialog(email: String) {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 32, 48, 16)
        }

        val etOldPass = EditText(this).apply {
            hint = getString(R.string.old_password_hint)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        val etNewPass = EditText(this).apply {
            hint = getString(R.string.new_password_hint)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }
        val etConfirmPass = EditText(this).apply {
            hint = getString(R.string.confirm_new_password_hint)
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        container.addView(etOldPass)
        container.addView(etNewPass)
        container.addView(etConfirmPass)

        AlertDialog.Builder(this)
            .setTitle(R.string.change_password_dialog_title)
            .setView(container)
            .setPositiveButton("Đổi mật khẩu") { _, _ ->
                val oldPass = etOldPass.text.toString()
                val newPass = etNewPass.text.toString()
                val confirmPass = etConfirmPass.text.toString()

                if (oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                    Toast.makeText(this, R.string.toast_empty_password, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                if (!AccountManager.isValidAccount(this, email, oldPass)) {
                    Toast.makeText(this, R.string.toast_wrong_old_password, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                if (newPass.length < 6) {
                    Toast.makeText(this, "Mật khẩu mới phải có ít nhất 6 ký tự!", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                if (newPass != confirmPass) {
                    Toast.makeText(this, R.string.toast_password_mismatch, Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                AccountManager.updatePassword(this, email, newPass)
                Toast.makeText(this, R.string.toast_password_changed, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.cancel_btn, null)
            .show()
    }
}
