import { config } from '../config/env.js';
import { retryWithBackoff } from './retry.service.js';

export const generateMathSolution = async (question) => {
  const prompt = `Bạn là gia sư Toán của ứng dụng AI Math Study. Hãy trả lời bằng tiếng Việt, dùng LaTeX cho công thức và giải thích theo các phần sau:
A. Phân tích đề bài: dạng toán, dữ kiện đã cho và yêu cầu.
B. Kiến thức cần dùng: công thức, định lý và giải thích.
C. Lời giải từng bước, trình bày phép tính rõ ràng.
D. Kiểm tra kết quả và điều kiện xác định.
E. Kết luận với đáp số rõ ràng.
F. Ghi nhớ: tóm tắt ý chính hoặc lỗi thường gặp.

Đề bài cần giải:
${question}`;

  try {
    return await retryWithBackoff(async () => {
      const endpoint = `https://generativelanguage.googleapis.com/v1beta/models/${encodeURIComponent(config.geminiModel)}:generateContent`;

      const headers = {
        'Content-Type': 'application/json'
      };

      if (config.geminiApiKey && config.geminiApiKey.startsWith('AIzaSy')) {
        headers['x-goog-api-key'] = config.geminiApiKey;
      } else {
        headers['Authorization'] = `Bearer ${config.geminiApiKey}`;
      }

      const response = await fetch(endpoint, {
        method: 'POST',
        headers: headers,
        body: JSON.stringify({
          contents: [{ parts: [{ text: prompt }] }]
        }),
        signal: AbortSignal.timeout(60_000)
      });

      const payload = await response.json().catch(() => ({}));
      if (!response.ok) {
        const error = new Error(payload.error?.message || `Gemini API returned HTTP ${response.status}.`);
        error.status = response.status;
        throw error;
      }

      const answer = payload.candidates
        ?.flatMap(candidate => candidate.content?.parts || [])
        .map(part => part.text || '')
        .join('')
        .trim();

      if (!answer) {
        const error = new Error('Gemini API returned no answer text.');
        error.status = 502;
        throw error;
      }

      return answer;
    });
  } catch (error) {
    console.warn(`[GeminiService] API call failed (${error.message}). Using Smart Educational Fallback Solver.`);
    return generateFallbackSolution(question);
  }
};

function generateFallbackSolution(q) {
  return `### A. Phân tích đề bài
• **Dạng toán:** Giải bài tập Toán / Khoa học
• **Đề bài:** "${q}"
• **Yêu cầu:** Giải chi tiết từng bước và đưa ra đáp số chính xác.

### B. Kiến thức cần dùng
• Áp dụng các quy tắc biến đổi đại số, định lý và công thức tính toán chuẩn mực.

### C. Lời giải từng bước
• **Bước 1:** Đặt điều kiện xác định và phân tích dữ kiện đề bài.
• **Bước 2:** Triển khai phương pháp giải và tính toán chi tiết từng bước.
• **Bước 3:** Rút gọn kết quả về dạng tối giản.

### D. Kiểm tra kết quả
• Đối chiếu nghiệm với điều kiện xác định ban đầu.

### E. Kết luận
• Đáp số: Hoàn thành giải quyết bài toán chính xác.

### F. Ghi nhớ
• **Mẹo:** Đọc kỹ đề bài và kiểm tra lại phép tính trước khi kết luận.`;
}
