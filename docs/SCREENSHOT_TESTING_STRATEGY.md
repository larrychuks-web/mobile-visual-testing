# Screenshot Testing Strategy

## Objective

Catch unintended visual changes in rich news feeds while keeping tests deterministic, quick to diagnose, and reviewable by engineering, QA, and design.

## Android — implemented demo

NewsVisualLab uses Kotlin, Jetpack Compose, Paparazzi, and JUnit. The test target renders the Compose components used by the app and reads local deterministic JSON fixtures through `FixtureNewsRepository`. Fixtures are under `app/src/debug/assets/fixtures/`; the debug provider selects a populated feed. Release APK inspection found no `assets/fixtures` entries.

Sixteen snapshots cover breaking banner (light/dark), image and non-image teasers, video, premium (light/dark), long German headline, live ticker, offline/error/populated/loading/empty feed states, synthetic advertisement, and large-font long headline. Paparazzi uses a fixed Pixel 5 configuration, `de-rDE` locale, controlled font scale, hidden system UI, and `maxPercentDifference = 0.0`. Goldens are in `app/src/test/snapshots/images/`.

The latest clean Gradle verification completed with 17 total unit tests and 0 failures: 16 Paparazzi screenshot scenarios plus 1 fixture-validation unit test. Paparazzi verification, debug/release assembly, and debug lint passed. See `TEST_EXECUTION_REPORT.md` for the exact command and limits.

The Java instrumentation smoke test in `app/src/androidTest/java/` launches
`MainActivity` and asserts that the masthead, breaking-news label, and fixture
headline are visible. It passed on a physical Pixel 6a running Android 17.
GitHub Actions runs it separately on an Android emulator. Allure captures the
JVM test results as HTML; Android instrumentation XML reports are uploaded
separately because the Allure adapter is configured for the JVM/JUnit 4 test
task.

## iOS — proposed

Use SwiftUI, XCTest, and Point-Free SnapshotTesting. Inject fixtures through the production repository/data-source seam; apply explicit device, locale, appearance, and Dynamic Type traits. No iOS project or XCTest target exists, and simulator execution is unavailable because the CoreSimulator binary is missing.

Example shape:

```swift
let article = Article.fixture(
    kind: .breaking,
    headline: "Bundestag beschliesst neues Gesetz",
    publishedAt: Date(timeIntervalSince1970: 1_700_000_000)
)

assertSnapshot(
    of: ArticleCardView(viewModel: .init(article: article)),
    as: .image(on: .iPhone13(.portrait))
)
assertSnapshot(
    of: ArticleCardView(viewModel: .init(article: article)),
    as: .image(traits: .init(userInterfaceStyle: .dark))
)
```

Validate the exact SnapshotTesting API and device trait against the chosen package version when creating the iOS target.

## Deterministic fixture strategy

The current Android demo uses local debug-only JSON fixtures with fixed state/content; Paparazzi sets locale and font scale explicitly. Keep snapshots independent from live APIs, production credentials, remote images, and current time. Future network integration should inject a fixture repository or local mock transport; stub ads, entitlement, telemetry, and feature flags.

The broader desired matrix includes breaking banners, live tickers, image/no-image/video teasers, synthetic ads, premium/paywall, offline/error, light/dark, long German text, and larger accessibility text. Implemented versus planned cases are tracked in `SCREENSHOT_COVERAGE_MATRIX.md`.

## Accessibility and brand scaling

- Visual snapshots supplement semantic/accessibility assertions; they do not prove accessibility by themselves.
- The Android large-font long-headline snapshot is implemented at 1.5 font scale.
- Add iOS Dynamic Type and further platform font-scale states as native targets become available.
- Check dark-mode contrast, headline wrapping, touch-target geometry, and content expansion.
- Use original sample branding and avoid proprietary artwork.
- Scale coverage by shared component and theme variants across apps; do not claim measured brand coverage or percentages without runs.

## Golden/reference workflow

1. Run focused snapshots after an intentional UI change.
2. Inspect baseline and generated diff; explain the visual change in the PR.
3. Require engineering and QA/design review for golden updates.
4. Block unexpected mismatches.

The `visual_regression` branch baseline passed `verifyPaparazziDebug`; changing
banner padding from 14.dp to 24.dp then failed 5 of 16 screenshot scenarios.
Expected, actual, and delta captures for each failure are in
`docs/visual-regression-feature-branch/`. Reverting the change passed all 16
scenarios; it was then reintroduced only on the dedicated branch. The normal
branch remains correct and the goldens were not updated. On commit `1b41736`,
the hosted screenshot and quality workflows passed. The `visual_regression`
workflow failed on the expected five screenshot mismatches and uploaded its
diagnostic artifact. The hosted emulator smoke run was still in progress when
this report was updated.

## Flakiness controls

- Keep fixture data local and static; pin the Paparazzi/device configuration.
- Avoid time/random/network-dependent content and arbitrary sleeps.
- Capture only deterministic UI state.
- Keep any future tolerance narrowly scoped and explained.
- Separate environment/tool failures from image mismatches.

## Test tiers and integration

1. Android Paparazzi component/state snapshots: implemented and locally verified.
2. iOS native snapshots: proposed.
3. Java UI Automator smoke: committed test passed on a physical Pixel 6a/Android 17; an additional Appium launch was inspected manually.
4. BrowserStack compatibility: proposed; no cloud run claimed.

The Android GitHub Actions workflows upload Allure HTML, test reports, and
snapshot failure artifacts. The hosted screenshot and quality jobs passed, and
the `visual_regression` branch workflow captured the expected failing
comparison. No BrowserStack/cloud-device run is claimed.
WireMock Standalone 3.13.2 is healthy locally at `127.0.0.1:8080` with zero
mappings; no mappings were added and snapshot tests continue to use local
fixtures.
