# Implementation Plan and Status

## Phase 1 — Challenge and repository inspection (complete)

- Read `master-engineering-prompt.md` and the complete challenge PDF.
- Confirm initial repository state and available toolchains.
- Preserve unrelated dirty/deleted files.

## Phase 2 — Android sample (implemented and locally verified)

- Added NewsVisualLab Android application using Kotlin and Jetpack Compose.
- Added deterministic debug-only JSON fixtures and fixture repository.
- Added Paparazzi/JUnit snapshot tests using the application's Compose components.
- Added 16 snapshot scenarios and 16 golden PNGs under `app/src/test/snapshots/images/`.
- Added Gradle 9.9.3 wrapper.

Latest verified command:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug \
  :app:assembleDebug :app:assembleRelease :app:lintDebug
```

Result: success; 17 total unit tests (16 Paparazzi screenshot scenarios plus 1 fixture-validation test), 0 failures. Paparazzi verification, debug/release assembly, and debug lint passed. Release APK at `app/build/outputs/apk/release/app-release-unsigned.apk` was inspected and contains no `assets/fixtures` entries.

## Phase 3 — Android device smoke (manual only)

A physical Pixel 6a running Android 17 was exercised through Appium. The populated fixture feed launched; accessibility bounds and screenshot confirmed the safe-area inset. This is not an automated Appium Java test suite and does not imply a committed test.

## Phase 4 — iOS implementation (blocked/not started)

The iOS strategy is documented, but no Xcode project or XCTest target exists. `xcrun simctl` is unusable in the current environment because the CoreSimulator binary is missing. Do not report iOS build or snapshot execution.

## Phase 5 — Golden review and regression demonstration (demonstrated and recovered)

- Golden images and baseline verification exist.
- Review process is documented in `GOLDEN_IMAGE_WORKFLOW.md`.
- Temporarily changed breaking-banner vertical padding from 14.dp to 24.dp and ran `:app:verifyPaparazziDebug`.
- Five of 16 snapshots failed; expected, actual, and delta captures are in `docs/visual-regression/`.
- The artifacts are illustrative, not approved golden baselines.
- Reverted source padding to 14.dp; all 16 screenshot scenarios passed post-revert `:app:verifyPaparazziDebug`.

## Phase 6 — CI/CD (workflow present; remote run unverified)

`.github/workflows/screenshot-tests.yml` runs Android unit/snapshot verification and uploads reports/artifacts. Its YAML parsed previously, but it has not been run remotely. Do not claim a passing GitHub Actions run.

## Phase 7 — Network mock service (available; not used by current demo)

WireMock Standalone 3.13.2 is healthy locally on `127.0.0.1:8080`; the Admin API reports 0 mappings. No mappings or fixtures were added. The screenshot demo uses local JSON fixtures and does not require the mock server.

## Remaining work

1. Add/verify an iOS target only when simulator/build prerequisites are available.
2. Run and inspect the CI workflow remotely; retain that result separately from local verification.
3. Add a dedicated Appium Java suite only if device smoke automation is required.
