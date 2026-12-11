export const errorHandler = (err, req, res, next) => {
  const statusCode = err.status || err.statusCode || 500;
  const requestId = req.requestId || 'unknown';

  let errorCode = 'INTERNAL_SERVER_ERROR';
  let message = err.message || 'Đã xảy ra lỗi nội bộ trên hệ thống.';

  if (statusCode === 400) {
    errorCode = 'BAD_REQUEST';
  } else if (statusCode === 401) {
    errorCode = 'GEMINI_API_KEY_INVALID';
    message = 'Gemini đã từ chối API key của backend. Hãy thay GEMINI_API_KEY trong ai-math-study-backend/.env bằng khóa mới hợp lệ, sau đó khởi động lại backend.';
  } else if (statusCode === 403) {
    errorCode = 'FORBIDDEN';
    message = 'Không đủ quyền truy cập tài nguyên.';
  } else if (statusCode === 404) {
    errorCode = 'NOT_FOUND';
    message = 'Không tìm thấy tài nguyên hoặc endpoint yêu cầu.';
  } else if (statusCode === 429) {
    errorCode = 'AI_RATE_LIMITED';
    message = 'Gemini đã chạm giới hạn lượt gọi hoặc quota. Hãy chờ, giảm số yêu cầu hoặc kiểm tra quota của API key.';
  } else if (statusCode === 503 || statusCode === 502 || statusCode === 504) {
    errorCode = 'GEMINI_SERVICE_UNAVAILABLE';
    message = 'AI đang tạm thời bận hoặc mất kết nối. Vui lòng thử lại.';
  }

  console.error(`[Error] [${requestId}] [${statusCode}] ${message}`, err.stack || '');

  res.status(statusCode).json({
    success: false,
    error: {
      code: errorCode,
      message: message
    },
    requestId: requestId
  });
};
