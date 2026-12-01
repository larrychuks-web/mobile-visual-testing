# 3–5 Minute Demo Walkthrough

## 0:00–0:35 — Repository and scope

Explain that the repository now includes a NewsVisualLab Android sample. iOS remains strategy-only because there is no Xcode project and CoreSimulator is unavailable.

## 0:35–1:20 — Android architecture

Show `app/src/main/kotlin/` Compose UI and the repository/data source. Explain that debug builds select deterministic JSON fixtures under `app/src/debug/assets/fixtures/`; the release APK was inspected and has no `assets/fixtures` entries.

## 1:20–2:15 — Paparazzi tests and coverage

Show `NewsFeedScreenshotTest.kt` and the large-font test. There are 16 test scenarios covering banners, ticker, teasers, video, premium, ad, feed states, and a 1.5x large-font long headline. Baselines are under `app/src/test/snapshots/images/`.

## 2:15–2:55 — Local verification

Show the verified command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug \
  :app:assembleDebug :app:assembleRelease :app:lintDebug
```

Report 17 total unit tests, 0 failures: 16 Paparazzi screenshot scenarios plus 1 fixture-validation test. Snapshot verification, debug/release assembly, and debug lint succeeded.

## 2:55–3:35 — Physical-device observation and CI

Describe the manual Appium launch on Pixel 6a / Android 17 and the safe-area screenshot/accessibility-bound review. Clarify that it is not a committed Appium Java suite. Show the Android GitHub Actions workflow; YAML parsed, but no remote workflow run was verified.

## 3:35–4:20 — Regression and remaining limitations

Show `docs/visual-regression/expected-breaking-banner.png`, `actual-breaking-banner-padding-regression.png`, and `diff-breaking-banner-padding-regression.png`. Explain that temporarily increasing banner vertical padding from 14.dp to 24.dp made 5 of 16 screenshot scenarios fail; the light banner difference was 3.282516% (comma-formatted under the German locale). These captures illustrate the regression and are not an approved baseline. After reverting the source, all 16 screenshot scenarios passed `:app:verifyPaparazziDebug`. iOS and BrowserStack/cloud execution remain unavailable/unverified. WireMock Standalone 3.13.2 is healthy locally with zero mappings; snapshots still use local JSON fixtures.
