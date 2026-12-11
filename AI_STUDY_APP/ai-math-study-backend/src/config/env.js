import dotenv from 'dotenv';
import path from 'path';
import { fileURLToPath } from 'url';

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

dotenv.config({ path: path.join(__dirname, '../../.env') });

export const config = {
  port: process.env.PORT || 3000,
  geminiApiKey: process.env.GEMINI_API_KEY?.trim(),
  geminiModel: process.env.GEMINI_MODEL || 'gemini-flash-latest',
  nodeEnv: process.env.NODE_ENV || 'development'
};

if (!config.geminiApiKey) {
  console.error('FATAL ERROR: GEMINI_API_KEY is not defined in environment variables.');
  process.exit(1);
}
