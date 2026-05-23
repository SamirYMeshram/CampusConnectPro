# Campus Connect Pro

A premium native Android campus super-app built with Kotlin, Jetpack Compose and Material 3.

This ZIP is designed to open in Android Studio and run immediately in demo mode. Firebase libraries, DTOs, security rules and setup notes are included, but the Google Services plugin is intentionally not applied so the project does not fail when `google-services.json` is missing.

## What is inside

- Splash, onboarding and demo auth flow
- Home dashboard with gradient header, search, quick actions, metrics and carousels
- 5-tab main shell: Home, Explore, Create, Chat, Profile
- Premium create bottom sheet
- Feed with post cards, hashtags, pinned notices and details
- Events with registration progress and generated QR pass screen
- Notes library with verified faculty notes
- Lost & Found with status cards and claim-ready structure
- Marketplace with safe seller cards and listing form
- Complaint box with ticket generation and timeline tracking
- Real-time-chat-style UI with message bubbles
- Announcements, clubs, gamification, notifications, settings
- Admin dashboard and faculty dashboard
- Placement and study planner modules
- AI assistant screen with secure backend note
- Safety SOS screen
- MVVM ViewModel + repository pattern + StateFlow
- Firebase-ready DTOs and collection constants
- Firestore and Storage security rules
- WorkManager upload retry worker skeleton
- Room-ready cache entity placeholders

## Tech stack

- Kotlin 2.0.21
- Android Gradle Plugin 8.7.3
- Jetpack Compose + Compose Compiler Gradle plugin
- Material 3
- Navigation Compose
- Lifecycle ViewModel Compose
- Kotlin Coroutines + Flow
- WorkManager
- Firebase Auth, Firestore, Storage, Messaging, Analytics, Crashlytics dependencies

## How to run

1. Extract the ZIP.
2. Open the `CampusConnectPro` folder in Android Studio.
3. Let Gradle sync finish.
4. Run the app on emulator or phone.
5. Tap through splash → onboarding → demo login.

No Firebase file is required for the first run.

## Firebase setup for production mode

1. Create a Firebase project.
2. Add an Android app with package name `com.example.campusconnect`.
3. Download `google-services.json` and place it in `app/`.
4. Add Google Services / Crashlytics Gradle plugins only after the demo build is running.
5. Replace `DemoCampusRepository` in `AppContainer` with a real Firebase repository implementation.
6. Deploy `firebase/firestore.rules` and `firebase/storage.rules`.
7. Import sample data from `sample_data/firestore_seed.json` or seed manually.

Never place admin SDK keys, service-role keys, OpenAI keys or other secrets inside the Android app. Use Cloud Functions or your own secure backend for privileged operations and AI calls.

## Architecture

```text
com.example.campusconnect
├── core
│   ├── navigation
│   ├── result
│   └── ui
│       ├── components
│       └── theme
├── data
│   ├── local/entity
│   ├── mapper
│   ├── remote/dto
│   ├── remote/firebase
│   └── repository
├── domain
│   ├── model
│   └── usecase
├── presentation
│   ├── navigation
│   ├── screens
│   └── viewmodel
├── work
└── di
```

## Manual testing checklist

- Open splash and onboarding
- Login using demo account
- Browse Home quick actions
- Open Feed, Events, Notes, Lost & Found, Marketplace, Complaints
- Create a post
- Upload note metadata
- Add marketplace listing
- Add lost/found item
- Submit complaint and check new ticket
- Register event and view QR pass
- Open chat and send message
- Open Admin, Faculty, Placement, Study Planner, Safety and AI screens
- Toggle settings switches
- Test dark mode/system theme

## Final-year presentation points

- Problem: campus information is fragmented across WhatsApp, notice boards, PDFs, complaint registers and informal groups.
- Solution: one native Android super-app for communication, academics, events, marketplace, complaint tracking, safety, AI and admin control.
- Architecture: MVVM + Repository + StateFlow + Firebase-ready backend + Firestore rules.
- Security: role-based access, blocked-user checks, participant-only chat, complaint privacy and storage restrictions.
- Uniqueness: combines social networking, ERP-like workflows, marketplace, event QR, notes verification, safety and gamification.
