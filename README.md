# Bhojan

A Java Android menu board for a weekly meal schedule. The display looks up the current weekday in Marathi and reads the lunch and dinner entries from Firebase.

## How it works

| Source | Responsibility |
| --- | --- |
| [MainActivity.java](app/src/main/java/com/dailylife/bhojan/MainActivity.java) | Resolves the current day and reads its `Lunch` and `Dinner` snapshots. |
| [AddUpdateActivity.java](app/src/main/java/com/dailylife/bhojan/AddUpdateActivity.java) | Uses day and meal selectors to write a menu item to the corresponding database path. |

## Local setup

Open the repository root in Android Studio with Android SDK 34 installed. Use a device or emulator running API 24 or later.

Register `com.dailylife.bhojan` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits.

Sync Gradle and run the `app` configuration. To build a debug APK from the root, use `./gradlew :app:assembleDebug` or `.\gradlew.bat :app:assembleDebug` on Windows.

## Walkthrough

Select today’s Marathi weekday in the editor, save a lunch item, then add a different dinner item. Reopen the day view and compare both entries.

## Menu structure

Each weekday is a top-level key. The child keys `Lunch` and `Dinner` are case-sensitive. Updating one of these paths replaces its existing value.
