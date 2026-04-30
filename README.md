# Mood Tracker

A simple, private mood tracking app for Android.

## Features

- Daily mood logging (5-point emoji scale)
- Optional notes per entry
- 7-day history with chart visualization
- Mood distribution statistics
- Material 3 design with dynamic theming
- Fully offline — your data stays on your device

## Tech Stack

- Kotlin + Jetpack Compose
- Material 3
- Room database (local persistence)
- Navigation Compose
- AdMob (banner)

## Build

Requires Android Studio and JDK 17+.

```bash
./gradlew :app:assembleRelease
```

APK output: `app/build/outputs/apk/release/`

## License

MIT
