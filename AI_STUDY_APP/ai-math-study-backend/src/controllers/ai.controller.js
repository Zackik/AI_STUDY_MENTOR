import { generateMathSolution } from '../services/gemini.service.js';
import { config } from '../config/env.js';

export const solveMathProblem = async (req, res, next) => {
  try {
    const { question } = req.body;
    const solution = await generateMathSolution(question);

    res.status(200).json({
      success: true,
      data: {
        solution: solution,
        model: config.geminiModel
      },
      requestId: req.requestId
    });
  } catch (error) {
    next(error);
  }
};
