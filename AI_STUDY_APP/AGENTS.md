# Repository Guidelines

## Project Structure

This repository contains an Android client and a separate Node.js service. Android application code is in `app/src/main/java/com/example/ai_study_app`; screen layouts and resources are in `app/src/main/res`. Unit tests belong in `app/src/test`, and device tests in `app/src/androidTest`. The backend is in `ai-math-study-backend/src`, organized into `routes`, `controllers`, `services`, `middleware`, and `config`.

## Build, Test, and Development

Run commands from the repository root unless noted. On Windows, use `gradlew.bat`; on macOS/Linux, use `./gradlew`.

- `gradlew.bat :app:assembleDebug` builds the Android debug APK.
- `gradlew.bat :app:testDebugUnitTest` runs local JVM unit tests.
- `gradlew.bat :app:connectedDebugAndroidTest` runs instrumentation tests on a connected device or emulator.
- `npm --prefix ai-math-study-backend install` installs backend dependencies.
- `npm --prefix ai-math-study-backend run dev` starts the backend with Node watch mode; configure its `.env` first (see backend README).

The backend currently has no test or lint script in `package.json`; add scripts when introducing those tools.

## Coding Style and Naming

Follow nearby code. Use four spaces in Kotlin and two spaces in JavaScript; keep Kotlin types and functions in `UpperCamelCase` and `lowerCamelCase` respectively. Use descriptive `snake_case` names for Android resource files (for example, `activity_dashboard.xml`) and lowercase dotted names for backend modules (for example, `health.routes.js`). Keep backend routes, request handling, business logic, and configuration in their existing directories.

## Testing Guidelines

Add JVM tests under `app/src/test` and device-dependent tests under `app/src/androidTest`, following the existing `*Test.kt` naming pattern. Run the relevant Gradle test task for changes. For backend changes, include focused manual or automated verification; do not claim a test suite exists until one is configured.

## Commits and Pull Requests

No Git history or PR template was available to establish local conventions. Use short, imperative commit subjects (for example, `Add AI tutor error handling`). PRs should explain the user-visible change, link related issues, list verification commands and results, and include screenshots for UI changes.

## Configuration and Secrets

Keep API keys in the backend `.env` and machine-specific Android SDK settings in `local.properties`. Do not commit secrets or generated build output.
