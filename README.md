# Dropora (Android / Kotlin)

A modern Android app built with **Kotlin**, **Jetpack Compose**, and **Material 3** for quickly saving and filtering notes, links, and file drops.

## Features
- Material 3 UI with clean card layout
- Filter drops by type (`All`, `Note`, `Link`, `File`)
- Add new drops via a floating action button and dialog
- Delete drops from the feed

## Tech Stack
- Kotlin `2.0.21`
- Android Gradle Plugin `8.7.3`
- Jetpack Compose BOM `2024.12.01`
- Material 3 (`material3`, `material-icons-extended`)
- Min SDK `24` / Target SDK `35`

## Getting Started
1. Open the `dropora` folder in **Android Studio**.
2. Let Gradle sync the project.
3. Run the `app` configuration on an emulator or physical Android device.

## Firebase Setup
1. Create a project in the [Firebase Console](https://console.firebase.google.com/).
2. Register an Android app with package name `com.dropora.app`.
3. Download `google-services.json` and place it inside `dropora/app/`.
4. Enable **Email/Password** in Firebase Authentication and create a **Cloud Firestore** database.
5. `FirebaseRepository.kt` connects Auth, Profiles, Drops, Relief Requests, Resources, Volunteers, Material Allocations, and Delivery History to Firebase.

## Documentation
- [Architecture Overview](ARCHITECTURE.md)
- [Screens List](docs/SCREENS.md)
- [Firebase Firestore Schema](docs/FIREBASE_SCHEMA.md)
- [Changelog](CHANGELOG.md)
- [Contributing Guide](CONTRIBUTING.md)
- [Security Policy](SECURITY.md)

## Push to GitHub
```bash
git remote add origin https://github.com/<your-username>/<your-repo>.git
git branch -M main
git push -u origin main
```
