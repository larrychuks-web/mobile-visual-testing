# Test Execution Report

## Report date

2026-12-01

## Android clean verification

Command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug :app:lintDebug \
  :app:assembleDebug :app:assembleRelease \
  :app:connectedDebugAndroidTest :app:allureReport
```

**Result:** succeeded locally. There were 17 JVM tests with 0 failures: 16 Paparazzi screenshot tests and 1 fixture-validation unit test. The Java Android instrumentation smoke test, Paparazzi verification, debug/release assembly, Android debug lint, and Allure HTML report generation completed successfully.

| Check | Result | Evidence |
|---|---|---|
| Android app | Present | `app/`, Kotlin + Compose |
| Wrapper/toolchain | Verified | Gradle 9.9.3 wrapper; Java 21 command above |
| Total unit tests | 17 tests, 0 failures | `:app:testDebugUnitTest` |
| Paparazzi screenshot tests | 16 scenarios, 0 failures | `NewsFeedScreenshotTest` and `NewsFeedLargeFontScreenshotTest` |
| Fixture-validation unit test | 1 test passed | `NewsModelsTest.unsupportedFixtureStateFailsFast` |
| Snapshot baseline check | Succeeded | `:app:verifyPaparazziDebug` |
| Debug APK assembly | Succeeded | `:app:assembleDebug` |
| Release APK assembly | Succeeded | `:app:assembleRelease` |
| Android debug lint | Succeeded with 9 non-blocking warnings | `:app:lintDebug`; target API, newer dependencies, app icon, and backup-rule warnings |
| Release fixture exclusion | Verified | APK inspection found no `assets/fixtures` entries |
| Golden PNGs | Present | `app/src/test/snapshots/images/` |
| Java Android instrumentation smoke | Passed | `:app:connectedDebugAndroidTest` on Pixel 6a / Android 17 |
| Allure HTML report | Generated | `app/build/reports/allure-report/allureReport/index.html` |

## Android test coverage

The 16 screenshot scenarios cover breaking banner light/dark; article teaser with/without image; video teaser; premium teaser light/dark; long German breaking headline; live ticker; offline, error, populated, loading, and empty feed; synthetic advertisement; and a large-font long German breaking headline. The additional unit test verifies that an unsupported fixture state fails fast rather than being treated as content.

## Java instrumentation and physical device observation

A Java test in `app/src/androidTest/java/com/example/newsvisuallab/NewsFeedSmokeTest.java` launched `MainActivity` and verified the masthead, breaking-news label, and fixture headline using UI Automator. `:app:connectedDebugAndroidTest` passed on a connected Pixel 6a running Android 17. The Allure HTML report covers the JVM/JUnit 4 results; instrumentation XML results remain separately available in Gradle's Android test reports.

The same physical-device feed launch was also manually inspected through Appium. Accessibility bounds and a screenshot confirmed the safe-area inset. This manual observation is supplemental evidence, not a separate automated test.

Screenshot evidence: `docs/device-smoke/pixel6a-android17.png` (manual device capture).

## iOS

No iOS project or XCTest target exists. `xcrun simctl` could not be used because the CoreSimulator binary is missing. No iOS test/build result is available.

## Controlled visual regression demonstration

The `visual_regression` branch was created from the passing main baseline.
Before changing the UI, `:app:verifyPaparazziDebug --rerun-tasks` passed on the
branch. `BreakingNewsBanner` vertical padding was then changed from `14.dp` to
`24.dp`, and the following command was run:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon :app:verifyPaparazziDebug
```

Paparazzi failed as expected: 5 of 16 screenshot scenarios differed (5 of 17
JVM tests failed): breaking banner light and dark, long headline, large-font
long headline, and populated feed. Expected, actual, and delta images for all
five cases are in `docs/visual-regression-feature-branch/`. The light banner
reported a 3.282516% difference; the German locale rendered a comma in the
captured percentage. Earlier representative captures are also in
`docs/visual-regression/`:

- `expected-breaking-banner.png`
- `actual-breaking-banner-padding-regression.png`
- `diff-breaking-banner-padding-regression.png`

The regression was reverted to `14.dp`; rerunning
`:app:verifyPaparazziDebug --rerun-tasks` passed all 16 screenshot scenarios.
The change was then reintroduced and committed to `visual_regression`, which is
left intentionally broken for review. The normal branch remains correct and
its goldens were not updated. These captures are regression evidence, **not an
approved or updated golden baseline**.

## CI and cloud

- On `main` commit `1b41736`, the [screenshot workflow](https://github.com/larrychuks-web/mobile-visual-testing/actions/runs/46864513509) and [quality workflow](https://github.com/larrychuks-web/mobile-visual-testing/actions/runs/46864513489) passed, including Allure report generation and artifact upload.
- The [hosted Android emulator smoke run](https://github.com/larrychuks-web/mobile-visual-testing/actions/runs/46864513532) was still in progress when this report was updated; local connected-device execution passed.
- The [visual regression workflow](https://github.com/larrychuks-web/mobile-visual-testing/actions/runs/46864537268) on `visual_regression` failed as intended: five screenshot tests detected the padding regression, and the diagnostic artifact uploaded successfully.
- The separate legacy Playwright workflow failed during `npm ci` because this repository has no `package-lock.json`; it did not reach test execution and was not changed as part of the Android work.
- No BrowserStack/cloud-device run is claimed.

## WireMock

WireMock Standalone 3.13.2 is running locally on `127.0.0.1:8080`. MCP `wiremock_status` reported healthy, and the Admin API reported 0 mappings. No WireMock mappings or fixtures were added; snapshot tests continue to use local JSON fixtures and do not require WireMock.

## Scope and limitations

This report covers the Android sample verification and controlled regression capture described above. It does not assert browser/Playwright results, iOS results, remote CI results, or cloud compatibility.
