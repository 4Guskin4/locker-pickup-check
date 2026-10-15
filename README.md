# locker-pickup-check

_Working notes for a small project. Still being filled in. The roadmap below is what I intend to do next._

## Where it is at

Compares a live capture with one reference photo for the recipient and says pass or fail, with the reason. The use case I had in mind: opens the right locker for the person it was sent to, without a code.

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

## What I learned

- Every engine call is off the main thread on `FaceEngine.worker`. Calling from the UI thread freezes the screen.
- More than one face in a frame is a rejection, not a guess. Showing which face to use is on your UI.
- The reference photo's quality caps the result. A blurry ID photo gives low scores for the right person.
- Lockers are outdoors, so glare and rain decide your accuracy. Keep a PIN fallback for those days.

## Rough edges

- No instrumented tests that need a licence, so the SDK calls are only exercised by hand.
- The UI is deliberately plain.
- Thresholds (0.80 match, 0.55 liveness) are a first guess, not a measurement.

## Next

- [x] One reference photo against one live capture
- [ ] Show the reason as a coloured chip instead of plain text
- [ ] Optional second attempt before failing
- [ ] Export the last result as JSON
- [ ] Compare against the front-camera preview instead of a still

## Running it

- **SDK:** Download the Android SDK from the FaceOnLive repo (https://github.com/FaceOnLive/Face-Recognition-SDK-Android) and copy the aar files into `app/libs/`.
- **Licence:** Copy `local.properties.example` to `local.properties` and set `face.license`. Licences are issued against a machine code (see `FaceSdk.machineCode`).
- **Build:** Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync.
- **Device:** Plug in an arm64 phone and run the `app` configuration.
- **Try it:** Pick a reference photo and a live photo; the result shows up under the buttons.

## See also

This app only does the face. For a full ID verification flow, take a look at https://github.com/faceonlive/idv-agent.
