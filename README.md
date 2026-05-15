# Raitha Varta

Raitha Varta is an Android farming advisory app built with Kotlin and Jetpack Compose. It presents short, swipeable crop-care tips and success stories for farmers, with category filters and support for Kannada and English UI text.

## Features

- Swipeable flash-card interface for daily farming tips
- Crop filters for paddy, areca, coconut, tomato, and all crops
- Kannada/English language toggle
- Local tip storage using Room
- Success story cards mixed into the tip feed
- Expert advice flow with camera and gallery photo selection
- Modern Material 3 interface with Jetpack Compose

## Tech Stack

- Kotlin
- Android SDK 35
- Jetpack Compose
- Material 3
- Room Database
- Hilt dependency injection
- Kotlin Coroutines and Flow
- Coil for image loading
- Gradle Kotlin DSL

## Project Structure

```text
raitha_varta/
+-- app/
|   +-- src/main/java/com/example/raitha_varta/
|   |   +-- data/          # Room entities, DAO, database, repository
|   |   +-- di/            # Hilt modules
|   |   +-- domain/        # App models
|   |   +-- ui/            # Compose screens, cards, filters, theme
|   |   +-- utils/         # Localization and drawable helpers
|   +-- src/main/res/      # App resources, images, strings, themes
+-- gradle/                # Gradle wrapper and version catalog
+-- build.gradle.kts
+-- settings.gradle.kts
```

## Getting Started

### Prerequisites

- Android Studio
- JDK 17
- Android SDK with compile SDK 35

### Run the App

1. Clone the repository:

   ```bash
   git clone https://github.com/pallavi05pal/raitha_varta.git
   cd raitha_varta
   ```

2. Open the project in Android Studio.

3. Let Gradle sync the project.

4. Run the `app` configuration on an emulator or Android device.

### Build from Command Line

On Windows:

```powershell
.\gradlew.bat assembleDebug
```

On macOS/Linux:

```bash
./gradlew assembleDebug
```

## Testing

Run unit tests:

```bash
./gradlew test
```

Run Android instrumentation tests:

```bash
./gradlew connectedAndroidTest
```

## App Package

```text
com.example.raitha_varta
```

## License

No license has been added yet.
