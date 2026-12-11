package com.example.ai_study_app

import android.util.Base64
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

object JwtTokenGenerator {
    private const val SECRET_KEY = "AIStudyAppSuperSecretJWTKey2025"

    /**
     * Tạo JSON Web Token (JWT) cho người dùng sau khi đăng nhập/đăng ký thành công
     */
    fun generateToken(email: String, name: String): String {
        val header = "{\"alg\":\"HS256\",\"typ\":\"JWT\"}"
        val issuedAt = System.currentTimeMillis() / 1000
        val expiration = issuedAt + (7 * 24 * 60 * 60) // Hết hạn sau 7 ngày
        val payload = "{\"sub\":\"$email\",\"name\":\"$name\",\"iat\":$issuedAt,\"exp\":$expiration}"

        val encodedHeader = base64UrlEncode(header.toByteArray(Charsets.UTF_8))
        val encodedPayload = base64UrlEncode(payload.toByteArray(Charsets.UTF_8))

        val dataToSign = "$encodedHeader.$encodedPayload"
        val signature = hmacSha256(dataToSign, SECRET_KEY)
        val encodedSignature = base64UrlEncode(signature)

        return "$encodedHeader.$encodedPayload.$encodedSignature"
    }

    private fun base64UrlEncode(input: ByteArray): String {
        return Base64.encodeToString(input, Base64.URL_SAFE or Base64.NO_WRAP or Base64.NO_PADDING)
    }

    private fun hmacSha256(data: String, secret: String): ByteArray {
        val mac = Mac.getInstance("HmacSHA256")
        val secretKeySpec = SecretKeySpec(secret.toByteArray(Charsets.UTF_8), "HmacSHA256")
        mac.init(secretKeySpec)
        return mac.doFinal(data.toByteArray(Charsets.UTF_8))
    }
}
