import express from 'express';
import { solveMathProblem } from '../controllers/ai.controller.js';
import { validateSolveRequest } from '../middleware/validate.middleware.js';

const router = express.Router();

router.post('/solve', validateSolveRequest, solveMathProblem);

export default router;
