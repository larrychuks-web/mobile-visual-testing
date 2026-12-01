# Test Execution Report

## Report date

2026-12-01

## Android clean verification

Command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug \
  :app:assembleDebug :app:assembleRelease :app:lintDebug
```

**Result:** succeeded. There were 17 total unit tests with 0 failures: 16 Paparazzi screenshot tests and 1 fixture-validation unit test. Paparazzi verification, debug/release assembly, and Android debug lint completed successfully.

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

## Android test coverage

The 16 screenshot scenarios cover breaking banner light/dark; article teaser with/without image; video teaser; premium teaser light/dark; long German breaking headline; live ticker; offline, error, populated, loading, and empty feed; synthetic advertisement; and a large-font long German breaking headline. The additional unit test verifies that an unsupported fixture state fails fast rather than being treated as content.

## Physical device observation (manual)

A Pixel 6a running Android 17 was exercised through Appium. The populated fixture feed launched. Accessibility bounds and a screenshot confirmed the safe-area inset. This is manual device evidence only: no committed Appium Java suite or automated pass count is claimed.

Screenshot evidence: `docs/device-smoke/pixel6a-android17.png` (manual device capture).

## iOS

No iOS project or XCTest target exists. `xcrun simctl` could not be used because the CoreSimulator binary is missing. No iOS test/build result is available.

## Controlled visual regression demonstration

The regression demonstration is complete. `BreakingNewsBanner` vertical padding was temporarily changed from `14.dp` to `24.dp`, then the following command was run:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon :app:verifyPaparazziDebug
```

Paparazzi failed as expected: 5 of 16 snapshots differed (breaking banner light and dark, long headline, large-font long headline, and populated feed). The light banner reported a 3.282516% difference; the German locale rendered a comma in the captured percentage. Expected, actual, and delta images are in `docs/visual-regression/`:

- `expected-breaking-banner.png`
- `actual-breaking-banner-padding-regression.png`
- `diff-breaking-banner-padding-regression.png`

These are illustrative regression artifacts, **not an approved or updated golden baseline**. The source change was reverted to `14.dp`; post-revert `:app:verifyPaparazziDebug` succeeded with all 16 screenshot scenarios passing.

## CI and cloud

- `.github/workflows/screenshot-tests.yml` exists and its YAML parsed previously.
- No remote GitHub Actions run has been verified.
- No BrowserStack/cloud-device run is claimed.

## WireMock

WireMock Standalone 3.13.2 is running locally on `127.0.0.1:8080`. MCP `wiremock_status` reported healthy, and the Admin API reported 0 mappings. No WireMock mappings or fixtures were added; snapshot tests continue to use local JSON fixtures and do not require WireMock.

## Scope and limitations

This report covers the Android sample verification and controlled regression capture described above. It does not assert browser/Playwright results, iOS results, remote CI results, or cloud compatibility.
