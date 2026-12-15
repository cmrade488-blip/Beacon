# Android app

Kotlin + Jetpack Compose. Package: `com.wagon.beacon`.

## Prerequisites
- Android Studio (latest stable), JDK 17
- A Firebase project with an Android app registered (`com.wagon.beacon`)
- A Google Maps API key (Maps SDK for Android enabled)

## Setup
1. Download `google-services.json` from Firebase and place it in `android/app/` (git-ignored).
2. Create `android/local.properties` (git-ignored):
   ```
   sdk.dir=/path/to/Android/sdk
   MAPS_API_KEY=your_key_here
   ```
3. Restrict the Maps key by package name (`com.wagon.beacon`) and SHA-1 in Google Cloud Console.
4. Open `android/` in Android Studio and run on a device (location and OEM battery behavior are not reliable on emulators).

## Structure
```
app/src/main/java/com/wagon/beacon/
  di/  core/{location,network,sms,security}/
  data/{local,remote,repository}/
  domain/{model,usecase}/
  ui/{auth,map,devices,groups,sos,history,settings,theme,navigation}/
  service/  worker/
```
See [docs/03-architecture.md](../docs/03-architecture.md) and [docs/06-android-implementation.md](../docs/06-android-implementation.md).

## Build variants
- `play`: store build, no `SEND_SMS`
- `direct`: private distribution, optional `SEND_SMS` (`applicationId` becomes `com.wagon.beacon.direct`)

## Useful commands
```
./gradlew assemblePlayDebug
./gradlew testPlayDebugUnitTest
./gradlew lintPlayDebug
./gradlew ktlintCheck detekt
```

## Gradle wrapper
The wrapper jar may still need local generation:
```
cd android && gradle wrapper --gradle-version 8.10.2
```
Commit `gradlew`, `gradlew.bat` and `gradle/wrapper/`. CI starts running automatically once `android/gradlew` exists.

## Notes
- `libs.versions.toml` versions are a starting point; bump to latest stable.
- `google-services.json` is optional until Phase 1; the Firebase plugin is applied only when the file exists.
