# Visual Testing Architecture

## 1. Verified repository state

At initial inspection the repository had no native Android or iOS project. It now includes a runnable Android sample, **NewsVisualLab**, in `app/`:

- Kotlin + Jetpack Compose application with deterministic JSON fixtures loaded from Android debug assets.
- Paparazzi/JUnit: 16 screenshot scenarios plus 1 fixture-validation unit test; 17 total unit tests, 0 failures in the latest clean verification.
- Golden PNGs under `app/src/test/snapshots/images/`.
- Root Gradle wrapper, Java 21, and Gradle 9.9.3.
- A GitHub Actions workflow at `.github/workflows/screenshot-tests.yml`; its YAML was parsed, but no remote workflow run has been verified.
- A physical Pixel 6a running Android 17 was exercised manually through Appium. The fixture feed rendered; accessibility bounds and a screenshot confirmed the safe-area inset. This is manual device evidence, not an automated/committed Appium Java suite.

The latest verified build command was:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest :app:verifyPaparazziDebug \
  :app:assembleDebug :app:assembleRelease :app:lintDebug
```

It succeeded: 17 total unit tests (16 Paparazzi screenshots plus `NewsModelsTest.unsupportedFixtureStateFailsFast`), 0 failures; Paparazzi verification, debug/release assembly, and debug lint passed. The release artifact is `app/build/outputs/apk/release/app-release-unsigned.apk`; APK inspection confirmed there are no `assets/fixtures` entries. The fixture provider is debug-specific.

There is still no iOS project or XCTest target. `xcrun simctl` could not be used because the CoreSimulator binary is missing. Do not infer iOS execution from the installed Swift/Xcode command-line tooling.

## 2. Target architecture

```text
Pull request
  |
  +-- Android native snapshots (implemented)
  |     Compose + Paparazzi + JUnit + deterministic debug JSON fixtures
  |
  +-- iOS native snapshots (proposed)
  |     SwiftUI + XCTest + SnapshotTesting
  |
  +-- Device smoke (manual evidence only today)
  |     Appium on representative Android/iOS builds
  |
  +-- Cloud compatibility (proposed)
        BrowserStack App Automate
```

Native snapshots catch component and state rendering changes quickly. Appium is complementary for interaction, platform integration, and full-screen behavior; it does not replace component snapshots.

## 3. Android implementation

The sample uses Compose components with fixture-backed presentation state. `app/src/debug/assets/fixtures/` contains fixed JSON examples; the debug repository provider selects the populated feed. Release uses a separate repository provider, and the release APK was inspected to confirm debug fixture assets are absent.

Paparazzi renders the Compose UI on the JVM. Tests use a fixed Pixel 5 device configuration, German locale, controlled font scale, hidden system UI, and zero configured percent difference. The 16 screenshot scenarios cover breaking banner light/dark, image and text-only teasers, video, premium light/dark, long German headline, live ticker, offline/error/populated/loading/empty feeds, synthetic advertisement, and large-font long headline. A separate unit test verifies unsupported fixture state fails fast. Baselines live in `app/src/test/snapshots/images/`.

The command above verified clean test, screenshot-baseline, debug assembly, and release assembly tasks. The CI workflow exists and its YAML parsed, but its remote execution has not been verified.

## 4. iOS (proposed production integration)

Use SwiftUI, XCTest, and Point-Free `swift-snapshot-testing`:

- UI view models expose presentation state.
- Repositories/data-source protocols accept deterministic fixture implementations.
- `assertSnapshot` captures real SwiftUI views with explicit device traits.
- Separate tests cover light/dark appearance, content size, and locale.
- Keep baselines under test resources and require visual review for changes.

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

The exact device trait and SnapshotTesting API must be validated against the dependency version selected during implementation. There is no iOS project or test execution evidence.

## 5. Determinism boundaries

- Fix fixture content and locale/font scale in snapshot tests.
- Keep debug JSON fixtures local; do not use live news APIs or remote media.
- Keep release fixture assets excluded, as verified in the release APK.
- Stub advertisements, entitlement responses, and telemetry in any future networked test path.
- Freeze time and randomness if introduced by later screens.
- Wait on semantic UI completion rather than arbitrary sleeps.
- Document any platform-specific rendering tolerance per test.

## 6. Test tiers

1. **Android component/state snapshots:** implemented and locally verified with Paparazzi.
2. **iOS native snapshots:** proposed; no iOS target.
3. **Device-level smoke:** Android feed launch manually observed through Appium on a Pixel 6a; no committed Appium Java suite. iOS device execution is unavailable.
4. **Cloud compatibility:** proposed. No BrowserStack run is claimed.

WireMock Standalone 3.13.2 is healthy on `127.0.0.1:8080`; its Admin API reports 0 mappings. No mappings or fixtures were added. The demo uses local JSON fixtures and does not depend on WireMock.

## 7. Golden governance and regression evidence

Golden PNGs exist in the Android test snapshot directory. A controlled regression was demonstrated by temporarily changing `BreakingNewsBanner` vertical padding from `14.dp` to `24.dp`; 5 of 16 screenshot scenarios failed. Expected, actual, and delta captures are in `docs/visual-regression/`. They are illustrative evidence, **not approved baseline images**. The source was reverted, and all 16 screenshot scenarios passed post-revert `:app:verifyPaparazziDebug`. Intentional baseline updates still require the test/fixture change, generated diff, and reviewer approval.
