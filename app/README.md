# News Visual Lab (Android)

The Android sample is a Kotlin/Jetpack Compose news feed with a debug-only, asset-backed fixture repository. Release builds use an offline repository; they do not package the debug fixture assets. The sample and Paparazzi tests never call a news API or fetch remote images.

## Run

```sh
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
```

The demo fixture is `app/src/debug/assets/fixtures/populated_feed.json`. Other named fixtures cover each teaser and loading, empty, offline, and error states. The app renders the same reusable composables used by `NewsFeedScreenshotTest`.

## Screenshot goldens

Snapshots are stored under `app/src/test/snapshots/` (Paparazzi's expected-image directory). The standard suite uses a fixed Pixel 5 configuration, German locale, 1.0 font scale, local fixture data, explicit appearance, and exact pixel comparison. `NewsFeedLargeFontScreenshotTest` separately captures a long German breaking headline at 1.5 font scale.

There are 16 Paparazzi scenarios covering breaking news in light/dark, image and no-image articles, video, premium in light/dark, a long headline at standard and large font scales, live ticker, synthetic ad, populated feed, and loading/empty/offline/error states.

```sh
./gradlew :app:verifyPaparazziDebug
./gradlew :app:recordPaparazziDebug
```

Verification does not update references. Recording is an explicit action: inspect and review all changed PNGs before accepting them. Paparazzi writes failure images and diffs under `app/build/paparazzi/`.
