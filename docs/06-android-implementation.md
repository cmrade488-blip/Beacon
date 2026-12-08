# 06. Android implementation

## Permissions
```xml
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION"/>
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION"/>
<uses-permission android:name="android.permission.ACCESS_BACKGROUND_LOCATION"/>
<uses-permission android:name="android.permission.FOREGROUND_SERVICE"/>
<uses-permission android:name="android.permission.FOREGROUND_SERVICE_LOCATION"/>
<uses-permission android:name="android.permission.POST_NOTIFICATIONS"/>
<uses-permission android:name="android.permission.USE_FULL_SCREEN_INTENT"/>
<uses-permission android:name="android.permission.INTERNET"/>
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE"/>
<uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED"/>
<uses-permission android:name="android.permission.WAKE_LOCK"/>
<uses-permission android:name="android.permission.VIBRATE"/>
```
`SEND_SMS` is intentionally not in the default build; see [ADR 0004](adr/0004-sms-fallback.md).

The service must declare `android:foregroundServiceType="location"`.

## Permission request order
1. Explain, then request foreground location.
2. Show the prominent disclosure, then request background location (separate prompt).
3. Request notifications (Android 13+).
4. Guide the user through battery optimization settings.

## Foreground service
- Start only from a visible user action or an allowed trigger (Android 12+ restrictions).
- Persistent notification "Sharing your location" with a Pause action.
- `START_STICKY`, handle restarts gracefully.

## Maps
- `GoogleMap` (Maps Compose), `MapType.HYBRID` default, `SATELLITE` optional.
- Animate markers, draw a `Polyline` trail, cluster when many devices.
- Maps API key in `local.properties`, restricted by package name and SHA-1.

## Aggressive OEM battery management
Tecno, Infinix, Itel, Xiaomi, Oppo, Vivo and Samsung can kill background apps. Mitigations: manufacturer-aware onboarding steps, link to battery settings, a watchdog WorkManager task, and a visible "Tracking health" indicator.

## Libraries
Compose, Navigation, Lifecycle, Hilt, Coroutines/Flow, Room, WorkManager, DataStore, Firebase BoM (Auth, Firestore, RTDB, Messaging, Functions, Crashlytics), Maps Compose, Play Services Location, ML Kit Barcode Scanning, Coil, Timber.
