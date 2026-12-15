/**
 * Beacon Cloud Functions entrypoint.
 *
 * Region and concrete handlers (SOS, commands, invites, cleanup) are added
 * in later phases. See docs/07-backend.md and docs/tasks/.
 *
 * Fan-out data (deviceViewers, /access, recipientUids) is written ONLY here,
 * never by clients — see AGENTS.md.
 */

import { initializeApp } from "firebase-admin/app";
import { setGlobalOptions } from "firebase-functions/v2";

initializeApp();

// TODO(human): set region after choosing it in docs/00-setup-checklist.md
// e.g. setGlobalOptions({ region: "europe-west1" });
setGlobalOptions({
  maxInstances: 10,
});

// Placeholder export so the package builds. Real functions land in:
//   sos.ts, commands.ts, geofence.ts, invites.ts, cleanup.ts
export {};
