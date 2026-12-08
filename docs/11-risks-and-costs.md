# 11. Risks and costs

## Risks
| Risk | Impact | Mitigation |
|---|---|---|
| Background service killed by OEM | Missing data | Onboarding, watchdog, health indicator |
| Play rejection or removal | Cannot distribute | Consent design, correct declarations |
| Battery complaints | Uninstalls | Adaptive intervals, activity recognition, modes |
| False SOS | Loss of trust | Hold-to-confirm, countdown, cancel |
| Misuse for stalking | Safety and legal harm | Mandatory notifications, consent, new-viewer alerts, block/report |
| Poor connectivity | Delayed alerts | Local queue, SMS fallback |
| Cost spikes | Budget overrun | Quotas, batching, budget alerts |
| Powered-off device | No location | Show last known position and time |

## Costs
- Google Maps Platform: usage-based with monthly credit; verify current pricing
- Firebase: free tier for testing; grows with RTDB bandwidth, Firestore writes, function calls
- Google Play developer account: one-time fee
- Levers: adaptive intervals, history batching, shorter retention, later custom backend
