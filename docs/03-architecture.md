# 03. Architecture

## Diagram
```mermaid
flowchart LR
  A[Android app - tracked device] -->|Location stream| RTDB[(Realtime Database)]
  A -->|Events, SOS| FS[(Firestore)]
  A -->|Auth| AUTH[Firebase Auth]
  FS --> CF[Cloud Functions]
  CF -->|Push| FCM[Firebase Cloud Messaging]
  FCM --> B[Android app - contact device]
  RTDB -->|Live listeners| B
  A -->|Offline fallback| SMS[Carrier SMS]
```

## Client layers
- **UI**: Compose screens and ViewModels, UI state only.
- **Domain**: use cases (`StartTracking`, `TriggerSos`, `SendRemoteCommand`, `ObserveGroupLocations`).
- **Data**: repositories combining Firebase, Room and the location provider.
- **Services**: foreground location service, FCM service, boot receiver, WorkManager workers.

Dependency direction: `ui -> domain -> data`. The backend is hidden behind repository interfaces so it can be replaced later (for example by Node.js + PostGIS).

## Android source layout
```
android/app/src/main/java/com/example/safetrack/
  di/  core/{location,network,sms,security}/
  data/{local,remote,repository}/
  domain/{model,usecase}/
  ui/{auth,map,devices,groups,sos,history,settings,theme}/
  service/  worker/
```
