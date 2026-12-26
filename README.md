# Bhojan

A Java Android menu board for a weekly meal schedule. The display lists all seven weekdays in Marathi and reads their lunch and dinner entries from Firebase.

**Java · Android SDK 34 · Gradle 8.4 · Firebase Realtime Database**

## Why I built this

A weekly mess menu changes one meal at a time. I wanted a student to be able to check the whole week while the person maintaining it could replace dinner without retyping lunch or editing the other six days.

## How it works

| Source | Responsibility |
| --- | --- |
| [MainActivity.java](app/src/main/java/com/dailylife/bhojan/MainActivity.java) | Iterates Monday through Sunday and reads each day’s `Lunch` and `Dinner` snapshots. |
| [AddUpdateActivity.java](app/src/main/java/com/dailylife/bhojan/AddUpdateActivity.java) | Uses day and meal selectors to write a menu item to the corresponding database path. |

## Design decisions and trade-offs

The display iterates a fixed Marathi weekday array from Monday to Sunday. This keeps presentation order independent of database key ordering. The editor writes at the selected weekday and meal path. A leaf write changes one dish without replacing its sibling.

Using the displayed Marathi names as database keys simplifies the first version. It also couples translation to storage. A spelling change in one screen can make a valid meal appear missing in another.

## Minimal sample data

```json
{
  "सोमवार": {
    "Lunch": "Dal and rice",
    "Dinner": "Roti and vegetables"
  }
}
```

The screen should show both items under Monday. This example also checks Unicode handling across Java and Firebase.

## Local setup

### 1. Get the source

```sh
git clone https://github.com/itsroshan09/Bhojan.git
cd Bhojan
```

### 2. Configure Android Studio

Open the cloned folder containing `settings.gradle.kts`. Install Android SDK Platform 34 in SDK Manager, select JDK 17 as the Gradle JDK and use the included Gradle 8.4 wrapper. Use a device or emulator running Android 7.0 (API 24) or later.

### 3. Connect a development database

Register `com.dailylife.bhojan` in an isolated Firebase project, configure Realtime Database with restricted rules and replace `app/google-services.json` locally. Use synthetic records and keep the replacement configuration out of commits. Create the database before downloading the configuration so it points at the intended instance. If access is denied, check which identity the client presents and test against a restricted development instance. Keep production rules closed.

Seed one day in the development database using the example below. The app reads weekday names directly from the root, so do not add an extra parent key.

### 4. Build and launch

Sync the project and select the `app` run configuration. To check compilation independently from a connected device, run the following from the root.

```powershell
.\gradlew.bat :app:assembleDebug
```

On macOS or Linux use `sh gradlew :app:assembleDebug`. Look in `app/build/outputs/apk/debug/` for the debug artifact. Launch the app from Android Studio to exercise the screens.

## Walkthrough

Select today’s Marathi weekday in the editor, save a lunch item, then add a different dinner item. Reopen the weekly view and compare both entries.

## What to verify

These are manual checks for a local build.

| Scenario | What to inspect |
| --- | --- |
| Change Monday dinner | Check that Monday lunch and every other weekday stay unchanged. |
| Remove the dinner entry in a disposable test database | Inspect the partial day. The reader checks each meal snapshot separately. |
| Edit from two devices | Observe which value is visible after both writes to the same meal. |

## What I would improve next

Store language-independent weekday IDs and translate them only in the UI. Add a week identifier to preserve earlier menus and an editor role to keep read access separate from write access.

## Menu structure

Each weekday is a top-level key. The child keys `Lunch` and `Dinner` are case-sensitive. Updating one of these paths replaces its existing value.
