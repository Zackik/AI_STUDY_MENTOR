export const validateSolveRequest = (req, res, next) => {
  const { question } = req.body;

  if (!question || typeof question !== 'string' || question.trim() === '') {
    return res.status(400).json({
      success: false,
      error: {
        code: 'INVALID_QUESTION',
        message: 'Trường "question" là bắt buộc và không được để trống.'
      },
      requestId: req.requestId
    });
  }

  if (question.length > 5000) {
    return res.status(400).json({
      success: false,
      error: {
        code: 'QUESTION_TOO_LONG',
        message: 'Câu hỏi quá dài (tối đa 5000 ký tự).'
      },
      requestId: req.requestId
    });
  }

  next();
};
