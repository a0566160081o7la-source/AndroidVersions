# Android Versions App

Assignment 2 for **Mobile App Development 1** (Instructor: Ibrahim O. Kaware). An Android application built with Java and XML that displays a list of Android version releases using `RecyclerView`, `CardView`, and `ConstraintLayout`.

## Implemented Features

- **Vertical RecyclerView:** Displays Android versions in a vertical list using `LinearLayoutManager`.
- **Custom Card Item Layout:** Uses `CardView` as the root element with `ConstraintLayout` inside, containing:
  - Version logo (`ImageView` loaded from `drawable`)
  - Code name (`TextView`)
  - Version number (`TextView`)
- **Data Model & Adapter:** `AndroidVersion` model (`imageResId`, `codeName`, `version`) bound through a custom `RecyclerView.Adapter`.
- **Item Click Feedback:** Shows a `Toast` or `Snackbar` displaying the selected version (for example, `You selected: Lollipop (5.0-5.1.1)`).
- **Android Versions Covered:** Donut (1.6) through Oreo (8.0-8.1).
- **UI & Extra Polish (update if not implemented):**
  - Alternate row colors for readability
  - Sort button (alphabetical by code name or descending by version)
  - Responsive layout across screen sizes

## Project Structure (Excludes Build Artifacts)

- `app/src/main/java/` — Activity, `AndroidVersion` model, and `RecyclerView` adapter
- `app/src/main/res/layout/` — Main screen and item card layouts
- `app/src/main/res/drawable/` — Local Android version logo resources
- `build.gradle` / `settings.gradle` — Gradle configuration (excluding `build/`, `.gradle/`, and `local.properties`)

## How to Run

1. Open the project in **Android Studio**.
2. Sync Gradle files and wait for indexing to finish.
3. Run the app on an emulator or physical Android device.

## Demo Video

- Add your Google Drive demo link (3–5 minutes, set to **Anyone with the link can view**) here before final submission.
