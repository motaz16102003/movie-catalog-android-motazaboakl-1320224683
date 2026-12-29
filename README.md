# Movie Catalog
An Android app (Java) to browse, add, edit, delete and share movies, stored locally with Room.

## Build and run
1. Open this folder in Android Studio (JDK 17, Android SDK 34) and let Gradle sync.
2. Run on a device or emulator (Android 7.0+).

## APK distribution
1. **Build > Generate Signed App Bundle / APK > APK**, choose `release`. Keep the keystore out of Git.
2. On GitHub: **Releases > Draft a new release**, tag `v1.0`, attach `app-release.apk`, publish.

APKs are distributed through GitHub Releases, not Google Drive.

## Architecture (MVVM)
`Activity -> MovieViewModel -> MovieRepository -> MovieDao -> Room`

- LiveData updates the UI whenever the table changes.
- Writes run on a background ExecutorService.
- Sample movies are inserted once, when the database is created.
- The list/grid choice is saved in SharedPreferences.
- Implicit intents open the movie page and share details.
- Posters are bundled placeholder gradients.

## Test checklist
Add, edit, delete; invalid input; toggle layout and restart; rotate every screen.

## Demo video (8–10 minutes)
_Link: TODO_
