# Requirements Traceability

Status values: **Not Started**, **In Progress**, **Implemented**, **Verified**, **Blocked**. Verified refers only to the evidence stated in the report; planned cross-platform scope is not implied by an Android result.

| Requirement | Component/evidence | Test or verification | Status |
|---|---|---|---|
| Written cross-platform strategy | `SCREENSHOT_TESTING_STRATEGY.md`, `ARCHITECTURE.md` | Documentation reviewed; Android implementation and iOS proposal distinguished | Implemented |
| Android sample app with representative UI | `app/` Compose application | Debug/release APK assembly succeeded | Verified |
| Deterministic Android fixtures | `app/src/debug/assets/fixtures/`, `FixtureNewsRepository` | Paparazzi tests run against local JSON fixtures | Verified |
| Release excludes debug fixture assets | release APK | Inspected APK; no `assets/fixtures` entries | Verified |
| Android screenshot scenarios | `app/src/test/kotlin/.../NewsFeedScreenshotTest.kt` and large-font test | 16 Paparazzi screenshot scenarios passed; latest run has 17 total unit tests (including fixture validation), 0 failures | Verified |
| Invalid fixture state handling | `NewsModelsTest.unsupportedFixtureStateFailsFast` | Unsupported state throws instead of silently mapping to content; unit test passed | Verified |
| Android golden images | `app/src/test/snapshots/images/` | Paparazzi baseline verification succeeded | Verified |
| iOS XCTest/SnapshotTesting implementation | Not present | No iOS project; CoreSimulator binary unavailable | Blocked |
| Accessibility large-text case | large-font breaking banner snapshot | 1.5 font scale, long German headline scenario passed in test run | Verified |
| Physical-device Android smoke | Manual Appium observation on Pixel 6a / Android 17; screenshot: `docs/device-smoke/pixel6a-android17.png` | Feed launch, accessibility bounds, screenshot/safe-area review; supplemental to the Java instrumentation test | Implemented (manual evidence) |
| Java Android device smoke test | `app/src/androidTest/java/.../NewsFeedSmokeTest.java` | `:app:connectedDebugAndroidTest` passed on Pixel 6a / Android 17 | Verified locally |
| Allure HTML report | Allure Gradle integration and `.github/workflows/screenshot-tests.yml` | `:app:allureReport` generated HTML from JVM test results | Verified locally |
| CI workflow for Android screenshots | `.github/workflows/screenshot-tests.yml` | Hosted run passed on `main` commit `1b41736`; Paparazzi verification, Allure generation, and diagnostic artifact upload succeeded | Verified locally and remotely |
| CI workflow for Java device test | `.github/workflows/android-instrumented-smoke.yml` | Local connected-device test passed; hosted emulator run `46864513532` was still in progress when this report was updated | Verified locally; remote run in progress |
| Dedicated regression branch workflow | `.github/workflows/visual-regression.yml`; `visual_regression` branch | Hosted run detected 5 screenshot mismatches as intended and uploaded diagnostics; normal `main` remains correct | Verified locally and remotely |
| BrowserStack cloud coverage | Proposed in strategy | No cloud run | Not Started |
| WireMock-backed network integration | Optional integration path; no mappings added | WireMock Standalone 3.13.2 healthy at 127.0.0.1:8080; Admin API mappings total 0; app snapshots do not use it | Not Started |
| Controlled visual regression and diff | `docs/visual-regression-feature-branch/` and `docs/visual-regression/` | On `visual_regression`, 14.dp → 24.dp failed 5/16 screenshots; reverting passed all 16, then the defect was reintroduced. Main remains correct. | Verified locally; branch intentionally broken |
| 3–5 minute walkthrough | `DEMO_WALKTHROUGH.md` | Documentation reviewed | Implemented |
| Prompts-used record | `PROMPTS_USED.md` | Documentation reviewed | Implemented |
| Honest execution report | `TEST_EXECUTION_REPORT.md` | Latest clean Gradle and manual device evidence recorded | Implemented |

No iOS, remote CI, BrowserStack, or browser-suite success is inferred from Android local verification. Regression captures are illustrative evidence, not approved or updated goldens.
