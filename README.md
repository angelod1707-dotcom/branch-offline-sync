# branch-offline-sync — offline queue and sync for customers

Works with no signal at the teller window and syncs decision results to your server whenever a connection appears.

## When to use this

- A teller confirms a walk-in customer matches the account photo before a larger cash transaction.
- You want everything on the phone, with no server round trip
- You are happy to read and change about a dozen small Kotlin files

## When not to

- You need to check ID documents as well. Use https://github.com/faceonlive/idv-agent instead.
- You need central matching across many sites. This keeps its data on one device.
- You need a security-certified product. This is example code.

## Setup

- [ ] The SDK is not in this repo. Get it from FaceOnLive (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and put the aar in `app/libs/`.
- [ ] Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`.
- [ ] Android Studio Hedgehog or newer with JDK 17. Open the project and wait for the sync.
- [ ] Deploy to a phone, not an emulator.
- [ ] Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Under the hood

Each decision goes into a small SQLite outbox. A WorkManager `CoroutineWorker` posts pending rows to your endpoint when the network is available, backs off on failure, and deletes rows only after a 2xx. Only the result and ids are sent, never an image.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android
