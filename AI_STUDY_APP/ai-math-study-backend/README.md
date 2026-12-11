# AI Math Study - Backend Service

Node.js Express backend connecting the Android client to the Gemini Developer API.

## Setup & Installation

1. Install dependencies:
   ```bash
   npm install
   ```

2. Configure `.env` file:
   ```env
   PORT=3000
   GEMINI_API_KEY=your_gemini_api_key_here
   GEMINI_MODEL=gemini-flash-latest
   NODE_ENV=development
   ```

   Keep the API key on the backend; the Android app sends questions to this service and never needs the Gemini key.

3. Run development server:
   ```bash
   npm run dev
   ```

4. Run the Android app on an emulator. The app connects to the host machine at `http://10.0.2.2:3000`; for a physical device, change `API_URL` in `app/src/main/java/com/example/ai_study_app/AiApiService.kt` to the computer's LAN address.
