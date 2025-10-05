# ImburoCare Rwanda

A mobile application designed to assist farmers and agricultural communities in Rwanda by providing AI-powered plant disease detection and care solutions.

## Features

- **Plant Disease Detection**: Capture images of crops and get AI-powered analysis
- **Bilingual Support**: English and Kinyarwanda language support
- **Treatment Recommendations**: Get specific treatment advice and pesticide recommendations
- **Care Instructions**: Detailed care instructions for healthy plant growth
- **Analysis History**: Keep track of all your plant analyses
- **Offline Support**: Local storage for offline functionality

## Technology Stack

- **Language**: Kotlin
- **Framework**: Android SDK with Jetpack components
- **Architecture**: MVVM (Model-View-ViewModel)
- **Database**: Room Database for local storage
- **Camera**: CameraX for image capture
- **Networking**: Retrofit with OkHttp
- **UI**: Material Design Components

## Prerequisites

- Android Studio Arctic Fox (2020.3.1) or later
- Android SDK 24 (Android 7.0) or higher
- Kotlin 1.8.0 or later
- Gradle 8.2 or later

## Setup Instructions

### 1. Clone the Repository

```bash
git clone <repository-url>
cd imburocare-rwanda
```

### 2. Open in Android Studio

1. Open Android Studio
2. Select "Open an existing Android Studio project"
3. Navigate to the project directory and select it
4. Wait for Gradle sync to complete

### 3. Configure API Key

1. Open `app/build.gradle.kts`
2. Replace `YOUR_AI_API_KEY_HERE` with your actual AI API key:

```kotlin
buildConfigField("String", "AI_API_KEY", "\"your-actual-api-key-here\"")
```

3. Update the `BASE_URL` if needed:

```kotlin
buildConfigField("String", "BASE_URL", "\"https://your-api-endpoint.com/\"")
```

### 4. Build and Run

1. Click "Build" → "Make Project" (or press Ctrl+F9)
2. Connect an Android device or start an emulator
3. Click "Run" → "Run 'app'" (or press Shift+F10)

## Project Structure

```
com.imburocare.rwanda/
├── data/
│   ├── local/
│   │   └── database/     # Room database entities and DAOs
│   ├── model/            # Data models
│   ├── remote/           # API service interfaces
│   └── repository/       # Data repository
├── ui/
│   ├── main/             # Main activity and viewmodel
│   ├── camera/           # Camera functionality
│   ├── results/          # Analysis results display
│   ├── history/          # Analysis history
│   └── settings/         # App settings
├── utils/                # Utility classes
└── ImburoCareApplication.kt
```

## Key Components

### 1. MainActivity
- Main entry point of the application
- Displays list of plant analyses
- Provides camera access for new analyses

### 2. CameraActivity
- Handles image capture using CameraX
- Supports both front and back cameras
- Saves captured images for analysis

### 3. AnalysisResultsActivity
- Displays detailed analysis results
- Shows plant name, disease, symptoms, treatment
- Provides bilingual support (English/Kinyarwanda)

### 4. HistoryActivity
- Shows history of all plant analyses
- Search and filter functionality
- Delete old analyses

### 5. SettingsActivity
- Language preferences
- Notification settings
- Data management options

## API Integration

The app expects the following API endpoints:

1. **Analyze Plant Image**
   - `POST /analyze`
   - Multipart form data with image file

2. **Get Plant Info**
   - `GET /plants/{plantId}`

3. **Get Disease Info**
   - `GET /diseases/{diseaseId}`

4. **Get Care Recommendations**
   - `GET /recommendations`

## Database Schema

The app uses Room database with the following entities:

### PlantAnalysis
- id (Primary Key)
- imageUri
- plantName, plantNameKinyarwanda
- diseaseName, diseaseNameKinyarwanda
- confidence
- description, descriptionKinyarwanda
- symptoms, symptomsKinyarwanda
- treatment, treatmentKinyarwanda
- prevention, preventionKinyarwanda
- recommendedPesticides, recommendedPesticidesKinyarwanda
- careInstructions, careInstructionsKinyarwanda
- severity
- analysisDate
- location, notes

## Permissions Required

- **CAMERA**: For capturing plant images
- **WRITE_EXTERNAL_STORAGE**: For saving captured images
- **READ_EXTERNAL_STORAGE**: For accessing saved images
- **INTERNET**: For API communication
- **ACCESS_NETWORK_STATE**: For checking network connectivity

## Building for Production

1. **Update API Keys**: Replace test API keys with production keys
2. **Configure ProGuard**: Ensure proper ProGuard rules are in place
3. **Build Release APK**:
   ```bash
   ./gradlew assembleRelease
   ```
4. **Build Release AAB** (for Google Play Store):
   ```bash
   ./gradlew bundleRelease
   ```

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Test thoroughly
5. Submit a pull request

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For support or questions:
- Email: support@imburocare.rwanda
- Create an issue in the repository
- Contact your local agricultural extension officer

## Acknowledgments

- Rwandan farmers and agricultural communities
- Local farming cooperatives
- Agricultural extension officers
- Open source community

---

**Note**: This app is specifically designed for Rwandan agricultural conditions and includes local language support (Kinyarwanda) and crops relevant to Rwanda.