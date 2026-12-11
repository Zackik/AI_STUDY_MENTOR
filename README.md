# 🎓 AI Study Mentor

**An AI-powered learning companion designed to support students in their learning journey.**

AI Study Mentor is an Android application project focused on creating a personalized and interactive learning experience. The application is designed to bring together student profiles, AI tutor configuration, learning progress tracking, and educational management features in one place.

---

## ✨ Features

The project includes the following application modules:

- **User Registration** – User registration interface.
- **OTP Verification** – Verification screen for account authentication.
- **Profile Setup** – Personalized student profile configuration.
- **AI Tutor Setup** – Initial configuration interface for an AI learning assistant.
- **Dashboard** – Central learning dashboard.
- **Profile Management** – View and edit personal information.
- **Learning Roadmap** – Learning roadmap interface.
- **Learning History** – Access to learning history.
- **Progress Statistics** – Learning progress and statistics interface.
- **Leaderboard** – Student ranking interface.

*Note: These modules represent the current application structure. Their implementation and backend integration may vary.*

---

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Android Studio | Development environment |
| Android SDK | Android application development |
| Gradle Kotlin DSL | Build configuration |
| AndroidX | Android compatibility and components |
| Material Components | UI components |
| ConstraintLayout | Responsive UI layouts |
| JUnit | Unit testing |
| Espresso | Android UI testing |

### Development Configuration

- Application ID: `com.example.ai_study_app`
- Minimum SDK: Android 7.0 (API 24)
- Target SDK: API 37
- Compile SDK: API 37
- Java Compatibility: Java 11
- Version: 1.0

---

## 📂 Project Structure

```text
AI_STUDY_MENTOR/
│
├── AI_STUDY_APP/
│   ├── app/
│   │   ├── src/
│   │   │   └── main/
│   │   │       ├── java/
│   │   │       ├── res/
│   │   │       └── AndroidManifest.xml
│   │   │
│   │   └── build.gradle.kts
│   │
│   ├── gradle/
│   │   ├── wrapper/
│   │   └── libs.versions.toml
│   │
│   ├── build.gradle.kts
│   └── settings.gradle.kts
│
└── README.md
```

---

## 🚀 Getting Started

### 1. Prerequisites

Make sure you have installed:

- Android Studio
- Android SDK
- JDK 11 or compatible JDK supported by the configured Gradle version
- Git

### 2. Clone the Repository

```bash
git clone https://github.com/Zackik/AI_STUDY_MENTOR.git
```

### 3. Open the Project

1. Launch Android Studio.
2. Select **Open**.
3. Navigate to the cloned repository.
4. Open the `AI_STUDY_APP` directory.
5. Wait for Gradle synchronization.

### 4. Run the Application

1. Connect an Android device or start an Android Emulator.
2. Enable USB Debugging if using a physical device.
3. Select the application run configuration.
4. Click **Run**.

---

## 🧪 Testing

The project includes testing dependencies for:

- JUnit – Unit testing.
- AndroidX JUnit – Android instrumentation testing.
- Espresso – UI interaction testing.

Run tests through Android Studio or Gradle:

```bash
./gradlew test
```

For Android instrumentation tests:

```bash
./gradlew connectedAndroidTest
```

---

## 🎯 Project Goals

AI Study Mentor aims to explore how mobile technology and AI-assisted learning can improve the student learning experience.

Key objectives:

- Provide a centralized learning environment.
- Support personalized learning experiences.
- Organize student learning activities.
- Visualize learning progress.
- Explore AI-powered educational assistance.

---

## 🔮 Future Improvements

- Integrate an AI-powered tutoring service.
- Implement secure user authentication.
- Develop a backend API and database.
- Add personalized learning recommendations.
- Improve learning analytics and progress visualization.
- Introduce interactive quizzes and exercises.
- Enhance application security and performance.

---

## 👨‍💻 Author

**Thanh Bui (Zackik)**

Software Engineering Student | Android Development | AI & Software Engineering

GitHub: [@Zackik](https://github.com/Zackik)

---

## 📄 License

No license has currently been specified for this project.

---

⭐ If you find this project interesting, feel free to explore the repository and follow its development.
