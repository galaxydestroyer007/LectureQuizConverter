# LectureQuizConverter

Android app built with Kotlin, Jetpack Compose, Retrofit, OkHttp, and Gson.

## What it does

1. Paste lecture notes on the input screen.
2. Tap **Generate**.
3. The app calls the Gemini API directly from the device.
4. Results are displayed as Summary, Key Points, and Quiz sections.

## API key

Add your Gemini API key to `local.properties`:

```properties
geminiApiKey=YOUR_GEMINI_API_KEY
```

This is a no-backend classroom/demo style setup. A key included in a shipped Android app can be extracted from the APK, so do not use this pattern for a production public app.

## Build

Open this folder in Android Studio, sync Gradle, then run the `app` configuration on an emulator or Android device.
