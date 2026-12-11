import express from 'express';

const router = express.Router();

router.get('/health', (req, res) => {
  res.status(200).json({
    success: true,
    status: 'UP',
    timestamp: new Date().toISOString(),
    requestId: req.requestId
  });
});

router.get('/health/ready', (req, res) => {
  res.status(200).json({
    success: true,
    status: 'READY',
    timestamp: new Date().toISOString(),
    requestId: req.requestId
  });
});

export default router;
