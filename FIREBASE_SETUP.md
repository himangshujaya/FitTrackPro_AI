# Firebase setup for FitTrack AI Pro

The app is Firebase-ready, but I did not include `google-services.json` because it is private to your Firebase project.

## Steps

1. Go to Firebase Console.
2. Create a project named `FitTrack AI Pro`.
3. Add an Android app with package name:

```text
com.example.fittrackpro
```

4. Download `google-services.json`.
5. Put it here:

```text
FitTrackPro_AI/app/google-services.json
```

6. Open root `build.gradle.kts` and keep this line:

```kotlin
id("com.google.gms.google-services") version "4.4.2" apply false
```

7. Open `app/build.gradle.kts` and add this plugin inside `plugins { }` only after the JSON file is added:

```kotlin
id("com.google.gms.google-services")
```

8. In Firebase Console, enable:

```text
Authentication → Email/Password
Firestore Database → Start in test mode for development
```

## Interview explanation

This project currently uses local onboarding for guaranteed demo reliability and includes Firebase Auth/Firestore dependencies plus setup instructions. After adding your Firebase JSON and enabling the plugin, you can connect the profile and food entries to Firebase.
