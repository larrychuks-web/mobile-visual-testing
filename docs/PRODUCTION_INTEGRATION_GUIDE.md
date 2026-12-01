# Production Integration Guide

## Objectives

Bring the verified sample's deterministic snapshot approach into existing native apps without replacing release data paths or coupling tests to live services.

## Android demo pattern

The sample in `app/` provides a concrete pattern:

- Compose UI consumes UI state from a repository abstraction.
- `app/src/debug/assets/fixtures/` holds local JSON test/demo states.
- A debug-only `NewsRepositoryProvider` selects the populated fixture repository.
- Paparazzi tests load fixture states and render the same Compose components used by the app.
- The release APK was inspected and contains no `assets/fixtures` entries.

For production, retain the fixture provider only in an explicit debug/test source set or test module. Verify release packaging in CI whenever fixture resources are added.

## Establish seams in production apps

Use the repositories/data-source protocols already consumed by view models. Useful seams include:

- feed/article repository;
- entitlement and paywall service;
- image provider;
- feature flags and locale/time;
- ad/analytics integrations.

Inject deterministic repositories for visual tests. Do not fork production UI into special screenshot-only components.

## Fixture ownership

Keep stable, synthetic fixtures in platform test resources or a dedicated test-fixture module. Include fixed IDs, text, timestamps, state, locale, and local media. Use synthetic or appropriately licensed assets; avoid remote images, production credentials, and live ad responses.

The current Android fixtures are local debug JSON; the visual tests exercise those fixtures using Paparazzi. The demo does not depend on WireMock. WireMock Standalone 3.13.2 is healthy locally on `127.0.0.1:8080` with 0 mappings; none were added for the snapshot suite.

## iOS integration (proposed)

No iOS project exists yet. When introduced:

1. Define/inject a repository protocol into SwiftUI view models.
2. Provide deterministic fixture implementations in the test target.
3. Use XCTest and SnapshotTesting to render real views with explicit traits.
4. Add light/dark, Dynamic Type, and representative device coverage.
5. Execute on a supported simulator; do not treat current environment as iOS-verified because CoreSimulator is unavailable.

## CI promotion

The Android workflow exists at `.github/workflows/screenshot-tests.yml`. It runs unit/snapshot verification and uploads reports/snapshot output. YAML parsing was verified; remote GitHub Actions execution was not.

For production:

- PR: native snapshots, fixture validation, reviewable diff artifacts.
- Scheduled/release: broader Appium device matrix and cloud compatibility.
- Baseline changes: explicit explanation and visual approval.

No BrowserStack/cloud run is claimed.

## Device smoke

A manual Appium session launched the populated feed on a physical Pixel 6a running Android 17. Accessibility bounds and screenshot review confirmed the safe-area inset. This is not a committed Appium Java suite. If automating this tier, keep Appium for navigation/integration and preserve fast native tests for individual components.
