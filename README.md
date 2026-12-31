# Dropora (Android / Kotlin)

## App Description
**Dropora** is a modern Android application built with **Kotlin**, **Jetpack Compose**, and **Material 3** designed for fast relief coordination and quick drop management. Featuring a clean **Blue, White, and Orange** interface, Dropora connects **Admins** and **Volunteers** to submit and manage relief requests, track supply resources, allocate materials, plan multi-stop delivery routes with Google Maps & GPS, monitor live deliveries, access disaster safety guides, and review delivery history and reports.

## Features
- **Modern UI & Onboarding:** Blue, white, and orange Material 3 theme, animated splash screen with custom vector Dropora logo, and a welcome page with a *Get Started* flow.
- **Authentication & Roles:** Separate **Login** and **Sign In** screens with **Forgot Password** reset dialog, plus **Admin** and **Volunteer** role selection.
- **User Profile:** View and edit profile details (name, email, phone, bio) with role badge and logout.
- **Role-Based Dashboards:** Dedicated **Admin Dashboard** (metrics and management hub) and **Volunteer Dashboard** (daily task checklist and quick actions).
- **Drops Workspace:** Save, filter (`All`, `Note`, `Link`, `File`), and delete quick drops.
- **Relief Request Form & Management:** Submit categorized/urgent relief requests and manage them with status filters (`Pending`, `In Progress`, `Completed`).
- **Relief Resource Management:** Track supply inventory across categories with `+`/`-` stock controls and an add-resource dialog.
- **Volunteer Management:** Add volunteers, filter by availability (`All`, `Available`, `Busy`), and toggle active status.
- **Material Allocation:** Assign relief supplies to volunteers and track `Dispatched` / `Delivered` status.
- **Google Maps & GPS Integration:** Runtime GPS permission handling, live coordinate lookup, and Google Maps navigation links.
- **Multi-Stop Route Planner:** Add, reorder, and remove delivery stops and launch multi-stop driving routes in Google Maps.
- **Smart Delivery Route Sheet & PDF:** Track stop-by-stop progress with a live progress bar, plus **PDF route sheet generation, download, and sharing** via `FileProvider`.
- **Live Delivery Status Tracking:** Animated 4-step timeline with a pulsing `LIVE` indicator.
- **Disaster Safety Guides & Emergency Contacts:** Expandable safety guides (Flood, Earthquake, Fire, First-Aid) and one-tap emergency dialing (`112`, `108`, `101`, `1070`).
- **Delivery History & Reports:** Past delivery records with completion statistics and status filters.
- **Firebase Ready:** Centralized `FirebaseRepository` connecting features to **Firebase Authentication** and **Cloud Firestore**.

## Workflow
```text
Splash Screen (animated logo)
        │
        ▼
Welcome Screen (Get Started)
        │
        ▼
Login / Sign In (Forgot Password + Role Selection: Admin / Volunteer)
        │
        ├──────────────────────────────┐
        ▼                              ▼
 Admin Dashboard               Volunteer Dashboard
  ├─ Relief Request Form        ├─ Daily Task Checklist
  ├─ Manage Relief Requests     ├─ Drops Workspace
  ├─ Manage Resources           ├─ Submit Relief Request
  ├─ Manage Volunteers          ├─ Safety Guides & Emergency
  ├─ Material Allocation        └─ User Profile / Edit Profile
  ├─ Google Maps & GPS
  ├─ Multi-Stop Route Planner
  ├─ Smart Delivery Route Sheet (PDF Download & Share)
  ├─ Live Delivery Tracking
  ├─ Safety Guides & Emergency
  ├─ Delivery History & Reports
  └─ User Profile / Edit Profile
```

## Outcome
- Delivered a complete, modular Kotlin & Jetpack Compose Android application covering end-to-end relief request, resource, volunteer, routing, tracking, and reporting workflows.
- Integrated Google Maps, GPS location lookup, PDF route sheet generation/sharing, and Firebase Auth/Firestore repository scaffolding.
- Automated Android APK builds via **GitHub Actions** (`.github/workflows/android.yml`) so the debug APK (`dropora-apk`) can be built and downloaded directly from the Actions tab.

## Tech Stack
- Kotlin `2.0.21`
- Android Gradle Plugin `8.7.3`
- Jetpack Compose BOM `2024.12.01`
- Material 3 (`material3`, `material-icons-extended`)
- Firebase BoM `33.7.0` (`firebase-auth-ktx`, `firebase-firestore-ktx`)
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
