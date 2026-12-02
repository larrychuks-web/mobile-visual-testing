# News Visual Lab

A Kotlin/Jetpack Compose news-feed demo for deterministic Android screenshot
testing. Debug builds load local JSON fixtures; Paparazzi renders the app's real
composables and compares them with reference images stored in the repository.

## Status

- **Implemented:** Compose feed, debug-only fixture repository, and 16 Paparazzi
  screenshot scenarios with goldens in `app/src/test/snapshots/`; strict
  rejection of unknown fixture states.
- **Verified locally:** 17 JVM tests (16 Paparazzi scenarios and 1 fixture
  validation test), the Java Android instrumentation smoke test, Paparazzi
  golden verification, Allure HTML report generation, lint, and debug/release
  APK builds. The release APK excludes debug fixture assets.
- **Manual device check:** An Appium smoke check on a physical Pixel 6a running
  Android 17 verified the fixture feed and safe-area bounds. This is not a
  device-cloud test. Screenshot: `docs/device-smoke/pixel6a-android17.png`.
- **Regression demonstration:** The `visual_regression` branch intentionally
  keeps the banner-padding defect; 5 of 16 screenshot scenarios failed before
  it was reverted and reintroduced there. Expected, actual, and diff evidence
  is in `docs/visual-regression/` and on that branch under
  `docs/visual-regression-feature-branch/`. The normal branch remains correct.
- **Hosted Android CI:** On commit `1b41736`, the screenshot and quality
  workflows passed. The `visual_regression` workflow failed as designed on five
  screenshot mismatches and uploaded diagnostics. The hosted emulator smoke
  workflow was still running when this status was recorded. iOS remains
  strategy-only because this workspace has no CoreSimulator; no device-cloud
  run is claimed.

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
The Java UI smoke test runs on a connected device or emulator:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon :app:connectedDebugAndroidTest
```

Generate the Allure HTML report after running the JVM tests:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon :app:allureReport --clean
```

The report is written to `app/build/reports/allure-report/allureReport/`.

## CI and limitations

The screenshot workflow runs unit tests, Paparazzi verification, and debug and
release builds, generates Allure HTML, and uploads reports and visual diffs. The
quality workflow runs lint and both builds. A separate emulator workflow runs
the Java instrumentation smoke test, and the `visual_regression` workflow
captures the expected failing diff from its deliberately broken branch. These
workflows use Java 21 and do not write commits, push changes, or approve pull
requests. Hosted screenshot and quality runs passed on `1b41736`; the
`visual_regression` run failed as expected after five screenshot mismatches.
The hosted emulator smoke run was still in progress at the time of this report.

The separate legacy Playwright workflow currently fails at `npm ci` because
the repository has no `package-lock.json`; it does not reach test execution.

WireMock Standalone 3.13.2 is healthy at `127.0.0.1:8080`, but has no mappings
configured. Paparazzi snapshots use local fixtures and do not depend on
WireMock. No iOS or device-cloud automation is configured.
