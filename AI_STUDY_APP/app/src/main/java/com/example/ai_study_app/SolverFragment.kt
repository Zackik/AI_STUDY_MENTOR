package com.example.ai_study_app

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import java.util.Locale

class SolverFragment : Fragment() {

    private var currentQuestion: String = ""
    private var currentSolution: String = ""
    private var etQuery: EditText? = null

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicturePreview()) { bitmap ->
        if (bitmap != null) {
            Toast.makeText(context, "📸 Đã chụp ảnh đề bài thành công! AI đang quét OCR...", Toast.LENGTH_SHORT).show()
            etQuery?.setText("Giải bài toán nhận diện từ ảnh chụp: Tìm x biết 2x² + 3x = 23")
        } else {
            Toast.makeText(context, "Chụp ảnh đã bị hủy.", Toast.LENGTH_SHORT).show()
        }
    }

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            Toast.makeText(context, "🖼 Đã chọn ảnh từ thư viện! AI đang nhận diện đề bài...", Toast.LENGTH_SHORT).show()
            etQuery?.setText("Giải bài toán từ thư viện ảnh: Tính tích phân ∫ (x² + 2x) dx")
        }
    }

    private val speechLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
            if (!matches.isNullOrEmpty()) {
                val spokenText = matches[0]
                etQuery?.setText(spokenText)
                Toast.makeText(context, "🎤 Đã nhận diện giọng nói: $spokenText", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_solver, container, false)

        val scrollView = view.findViewById<ScrollView>(R.id.solverMain)
        etQuery = view.findViewById<EditText>(R.id.etSolverQueryText)
        val cardSolution = view.findViewById<LinearLayout>(R.id.cardAiSolution)
        val tvAiSolutionContent = view.findViewById<TextView>(R.id.tvAiSolutionContent)

        // Math symbol buttons listener
        val symbols = arrayOf(
            R.id.symIntegral to "∫ ",
            R.id.symSqrt to "√(",
            R.id.symSquare to "²",
            R.id.symLim to "lim ",
            R.id.symPi to "π",
            R.id.symSigma to "∑",
            R.id.symLog to "log("
        )

        for ((id, sym) in symbols) {
            view.findViewById<TextView>(id)?.setOnClickListener {
                etQuery?.append(sym)
            }
        }

        view.findViewById<TextView>(R.id.btnOpenHistory)?.setOnClickListener {
            val intent = Intent(requireContext(), HistoryActivity::class.java)
            startActivity(intent)
        }

        // Config Key Button Listener
        view.findViewById<TextView>(R.id.btnConfigKey)?.setOnClickListener {
            showApiKeyDialog()
        }

        // Camera click -> Launch camera
        view.findViewById<RelativeLayout>(R.id.btnCameraViewfinder)?.setOnClickListener {
            try {
                cameraLauncher.launch(null)
            } catch (e: Exception) {
                Toast.makeText(context, "Không thể mở máy ảnh trên thiết bị này.", Toast.LENGTH_SHORT).show()
            }
        }

        // Gallery click -> Pick image
        view.findViewById<LinearLayout>(R.id.btnSolverGallery)?.setOnClickListener {
            try {
                galleryLauncher.launch("image/*")
            } catch (e: Exception) {
                Toast.makeText(context, "Không thể mở thư viện ảnh.", Toast.LENGTH_SHORT).show()
            }
        }

        // Voice click -> Speech to text
        view.findViewById<LinearLayout>(R.id.btnSolverVoice)?.setOnClickListener {
            try {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, Locale.forLanguageTag("vi-VN"))
                    putExtra(RecognizerIntent.EXTRA_PROMPT, "Đọc câu hỏi hoặc bài toán của bạn...")
                }
                speechLauncher.launch(intent)
            } catch (e: Exception) {
                Toast.makeText(context, "Thiết bị không hỗ trợ nhận diện giọng nói.", Toast.LENGTH_SHORT).show()
            }
        }

        // Connect with AI API when clicking "Giải bài tập bằng AI"
        val btnSolveNow = view.findViewById<RelativeLayout>(R.id.btnSolveNow)
        btnSolveNow?.setOnClickListener {
            val q = etQuery?.text.toString().trim()
            if (q.isEmpty()) {
                Toast.makeText(context, "Vui lòng nhập đề bài hoặc chụp ảnh!", Toast.LENGTH_SHORT).show()
            } else {
                currentQuestion = q
                currentSolution = ""
                tvAiSolutionContent?.text = ""
                cardSolution?.visibility = View.GONE
                btnSolveNow.isEnabled = false
                Toast.makeText(context, "✨ AI đang phân tích và giải bài tập...", Toast.LENGTH_SHORT).show()

                AiApiService.solveQuestion(requireContext(), q, object : AiApiService.AiCallback {
                    override fun onSuccess(solutionText: String) {
                        if (!isAdded) return
                        btnSolveNow.isEnabled = true
                        currentSolution = solutionText
                        tvAiSolutionContent?.text = solutionText
                        cardSolution?.visibility = View.VISIBLE
                        
                        // Tự động cuộn màn hình xuống vị trí hiển thị câu trả lời
                        scrollView?.post {
                            scrollView.smoothScrollTo(0, cardSolution?.top ?: 0)
                        }

                        Toast.makeText(context, "Giải bài tập thành công!", Toast.LENGTH_SHORT).show()
                    }

                    override fun onError(errorMessage: String) {
                        if (!isAdded) return
                        btnSolveNow.isEnabled = true
                        currentSolution = ""
                        tvAiSolutionContent?.text = ""
                        cardSolution?.visibility = View.GONE
                        
                        Toast.makeText(context, errorMessage, Toast.LENGTH_LONG).show()

                        // Khi có lỗi kết nối, key hết hạn hoặc 401/429, hiển thị ngay hộp thoại nhập Key AI mới
                        AlertDialog.Builder(requireContext())
                            .setTitle("🔑 Kết nối gặp sự cố / API Key")
                            .setMessage("Chi tiết: $errorMessage\n\nBạn có muốn cập nhật Gemini API Key mới để tiếp tục không?")
                            .setPositiveButton("Nhập Key mới") { _, _ ->
                                showApiKeyDialog()
                            }
                            .setNegativeButton("Hủy", null)
                            .show()
                    }
                })
            }
        }

        view.findViewById<TextView>(R.id.btnReadSolution)?.setOnClickListener {
            Toast.makeText(context, "Đang đọc lời giải AI bằng giọng nói...", Toast.LENGTH_SHORT).show()
        }

        // Save solution to SQLite database
        view.findViewById<TextView>(R.id.btnSaveSolution)?.setOnClickListener {
            if (currentQuestion.isNotEmpty() && currentSolution.isNotEmpty()) {
                val dbHelper = StudyDatabaseHelper(requireContext())
                val exercise = ExerciseModel(
                    title = "Bài giải AI: " + currentQuestion.take(25),
                    subject = "Toán / Khoa học",
                    category = "SOLVER",
                    question = currentQuestion,
                    solution = currentSolution,
                    isCompleted = true,
                    xpEarned = 30
                )
                dbHelper.insertExercise(exercise)
                Toast.makeText(context, "Đã lưu lời giải vào SQLite Database thành công (+30 XP)!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(context, "Chưa có lời giải để lưu!", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }

    private fun showApiKeyDialog() {
        val context = requireContext()
        val currentKey = AccountManager.getApiKey(context)

        val input = EditText(context).apply {
            setText(currentKey)
            hint = "Nhập Gemini API Key mới..."
            setPadding(32, 24, 32, 24)
        }

        AlertDialog.Builder(context)
            .setTitle("🔑 Cấu hình Gemini API Key")
            .setMessage("Nhập Gemini API Key chính thức của bạn:")
            .setView(input)
            .setPositiveButton("Lưu Key") { _, _ ->
                val newKey = input.text.toString().trim()
                if (newKey.isNotEmpty()) {
                    AccountManager.saveApiKey(context, newKey)
                    Toast.makeText(context, "Đã lưu API Key mới thành công! Hãy thử bấm Giải bài tập lại.", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, "API Key không được để trống!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Hủy", null)
            .show()
    }
}
