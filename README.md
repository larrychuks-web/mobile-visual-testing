# News Visual Lab

A Kotlin/Jetpack Compose news-feed demo for deterministic Android screenshot
testing. Debug builds load local JSON fixtures; Paparazzi renders the app's real
composables and compares them with reference images stored in the repository.

## Status

- **Implemented:** Compose feed, debug-only fixture repository, and 16 Paparazzi
  screenshot scenarios with goldens in `app/src/test/snapshots/`; strict
  rejection of unknown fixture states.
- **Verified locally:** 17 unit tests (16 Paparazzi scenarios and 1 fixture
  validation test), 0 failures, lint, and debug/release APK builds. The release
  APK excludes debug fixture assets.
- **Manual device check:** An Appium smoke check on a physical Pixel 6a running
  Android 17 verified the fixture feed and safe-area bounds. This is not a
  device-cloud or CI test. Screenshot: `docs/device-smoke/pixel6a-android17.png`.
- **Regression demonstration:** A temporary banner-padding change failed 5 of
  16 screenshot scenarios; reverting it restored a passing baseline. Expected,
  actual, and diff evidence is in `docs/visual-regression/`.
- **Not complete:** iOS and device-cloud automation.

## Run and verify

JDK 21 and the Android SDK are required at build runtime. On macOS, run the
verified check/build command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest \
  :app:verifyPaparazziDebug \
  :app:lintDebug \
  :app:assembleDebug \
  :app:assembleRelease
```

Paparazzi compares against the stored reference images; verification does not
update them. To explicitly regenerate the goldens, review every resulting image
before accepting changes:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon :app:recordPaparazziDebug
```

Paparazzi failure images and diffs are written under `app/build/paparazzi/`.

## CI and limitations

The screenshot workflow runs unit tests, Paparazzi verification, and debug and
release builds; the quality workflow runs lint and both builds. Both use Java 21,
are scoped to Android/Gradle changes, and upload reports when available. YAML
parsing passed locally; **the hosted GitHub Actions workflows have not been
run**, so no hosted CI pass is claimed.

WireMock Standalone 3.13.2 is healthy at `127.0.0.1:8080`, but has no mappings
configured. Paparazzi snapshots use local fixtures and do not depend on
WireMock. No iOS or device-cloud automation is configured.
