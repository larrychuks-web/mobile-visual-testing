# 3–5 Minute Demo Walkthrough

## 0:00–0:35 — Repository and scope

Explain that the repository now includes a NewsVisualLab Android sample. iOS remains strategy-only because there is no Xcode project and CoreSimulator is unavailable.

## 0:35–1:20 — Android architecture

Show `app/src/main/kotlin/` Compose UI and the repository/data source. Explain that debug builds select deterministic JSON fixtures under `app/src/debug/assets/fixtures/`; the release APK was inspected and has no `assets/fixtures` entries.

## 1:20–2:15 — Paparazzi tests and coverage

Show `NewsFeedScreenshotTest.kt` and the large-font test. There are 16 test scenarios covering banners, ticker, teasers, video, premium, ad, feed states, and a 1.5x large-font long headline. Baselines are under `app/src/test/snapshots/images/`.

## 2:15–3:00 — Local verification and Java smoke test

Show the verified command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug \
  :app:assembleDebug :app:assembleRelease :app:lintDebug
```

Report 17 JVM tests, 0 failures: 16 Paparazzi screenshot scenarios plus 1
fixture-validation test. Snapshot verification, debug/release assembly, and
debug lint succeeded. The Java instrumentation smoke test also passed on the
connected Pixel 6a / Android 17, asserting the masthead, breaking-news label,
and fixture headline.

## 3:00–3:40 — Reporting and CI

Show the generated Allure HTML report in
`app/build/reports/allure-report/allureReport/`. Describe the screenshot,
quality, emulator instrumentation, and `visual_regression` workflows. Explain
that CI uploads reports and Paparazzi failure images but has not yet been run
on GitHub Actions.

## 3:40–4:30 — Regression and remaining limitations

Show `docs/visual-regression/expected-breaking-banner.png`,
`actual-breaking-banner-padding-regression.png`, and
`diff-breaking-banner-padding-regression.png`. Explain that increasing banner
vertical padding from 14.dp to 24.dp made 5 of 16 screenshot scenarios fail;
the light banner difference was 3.282516% (comma-formatted under the German
locale). The `visual_regression` branch keeps this defect isolated and its
workflow uploads the expected-failure evidence. These captures are not an
approved baseline. The normal branch remains correct and passes snapshot
verification. iOS and BrowserStack/cloud execution remain unavailable or
unverified. WireMock Standalone 3.13.2 is healthy locally with zero mappings;
snapshots still use local JSON fixtures.
