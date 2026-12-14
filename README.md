# site-visit-scan

![Kotlin](https://img.shields.io/badge/Kotlin-1.9-7F52FF) ![license](https://img.shields.io/badge/license-MIT-green)

Watches the live camera at the site visit desk and reports one decision per participant per cooldown window. Confirms the same participant attends each visit of a trial.

> Sample-quality code written against the SDK's Kotlin reference. Pin the aar build you use.

## Features

- Continuous camera stream with a throttled analyzer
- Liveness-gated identification
- Per-person cooldown so decisions do not repeat
- Front camera, portrait or landscape

## Quick start

- [ ] Grab `facerecognitionsdk.aar` from https://github.com/FaceOnLive/Face-Recognition-SDK-Android and drop it in `app/libs/`.
- [ ] Licence: ask FaceOnLive for a key for your machine code, then set `face.license=` in `local.properties`.
- [ ] Sync Gradle in Android Studio (JDK 17).
- [ ] Deploy to a phone, not an emulator.
- [ ] Grant the camera permission and stand in front of the phone. The banner changes when someone is recognised.

## Configuration

| Setting | Value | What it does |
|---|---|---|
| `Policy.MATCH` | 0.85 | similarity needed to count as the same participant |
| `Policy.LIVENESS` | 0.60 | liveness score needed before a match is even tried |
| `Policy.COOLDOWN_SEC` | 15 | seconds before the same participant can trigger again |
| `Policy.MAX_FAILS` | 2 | failed tries before it hands over to a person |

Tune these on photos from your own devices before trusting them.

## Project layout

- `App.kt`
- `FaceSdk.kt`
- `GateController.kt`
- `MainActivity.kt`
- `Policy.kt`
- `Ui.kt`

## Roadmap

- [x] Continuous camera stream with a throttled analyzer
- [ ] Hold-to-confirm to avoid walk-by triggers
- [ ] Sound and vibration feedback
- [ ] Per-person cooldown persisted across restarts
- [ ] Door relay output over HTTP

## Related

The biometric part is the FaceOnLive on-device SDK (https://github.com/FaceOnLive/Face-Recognition-SDK-Android); this repo is the app around it.

Want the document and the face checked together? That is what [idv-agent](https://github.com/faceonlive/idv-agent) is for.

## License

MIT. See `LICENSE`.
