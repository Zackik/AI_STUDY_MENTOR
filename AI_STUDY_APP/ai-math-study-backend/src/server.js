import express from 'express';
import cors from 'cors';
import crypto from 'crypto';
import { config } from './config/env.js';
import healthRoutes from './routes/health.routes.js';
import aiRoutes from './routes/ai.routes.js';
import { errorHandler } from './middleware/error.middleware.js';
import { apiLimiter } from './middleware/rate-limit.middleware.js';

const app = express();

// Request ID middleware
app.use((req, res, next) => {
  req.requestId = crypto.randomUUID();
  res.setHeader('X-Request-ID', req.requestId);
  next();
});

// Middleware
app.use(cors());
app.use(express.json({ limit: '1mb' }));
app.use(apiLimiter);

// Routes
app.use('/', healthRoutes);
app.use('/api/v1/ai', aiRoutes);

// 404 handler for unknown routes
app.use((req, res, next) => {
  const error = new Error(`Không tìm thấy endpoint: ${req.method} ${req.originalUrl}`);
  error.status = 404;
  next(error);
});

// Global Error Handler
app.use(errorHandler);

// Start Server
app.listen(config.port, () => {
  console.log(`[Server] AI Math Study Backend is running on port ${config.port} (${config.nodeEnv})`);
  console.log(`[Server] Configured Gemini Model: ${config.geminiModel}`);
});
