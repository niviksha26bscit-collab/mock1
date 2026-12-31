# Carevia (Android)

Native Android application built with Kotlin and Jetpack Compose.

## Tech Stack
- **Language:** Kotlin 2.0.21
- **UI:** Jetpack Compose + Material 3 (Compose BOM `2024.10.01`)
- **Build System:** Gradle 8.9 (Kotlin DSL) with Version Catalog (`gradle/libs.versions.toml`)
- **Android Gradle Plugin:** 8.7.2
- **SDK Targets:** `minSdk = 24`, `compileSdk = 35`, `targetSdk = 35`
- **JVM Target:** Java 17

## Project Structure
```text
carevia/
├── app/
│   ├── build.gradle.kts
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/carevia/app/
│       │   ├── MainActivity.kt
│       │   └── ui/
│       │       ├── screens/HomeScreen.kt
│       │       └── theme/ (Color.kt, Theme.kt, Type.kt)
│       └── res/values/ (strings.xml, themes.xml)
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/gradle-wrapper.properties
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```
