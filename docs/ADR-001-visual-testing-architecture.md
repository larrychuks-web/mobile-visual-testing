# ADR-001: Cross-platform Visual Testing Architecture

- **Status:** Android demo implemented; iOS strategy proposed
- **Date:** 2026-12-01
- **Scope:** News-app screenshot strategy for Android and iOS

## Context

The challenge requires reproducible visual regression coverage for news feeds with breaking banners, tickers, teasers, ads, premium items, offline/error states, dark mode, dynamic type, long German headlines, and multiple devices. The repository had no mobile application at initial inspection; it now contains an Android Compose sample, but no iOS project.

## Decision

- Android: Kotlin + Jetpack Compose + Paparazzi/JUnit for component and state snapshots.
- iOS: SwiftUI + XCTest + Point-Free `swift-snapshot-testing` as the proposed native equivalent.
- Appium: device-level interaction/smoke coverage, separate from native component snapshots.
- BrowserStack App Automate: optional cloud compatibility tier; no cloud execution is claimed.
- Deterministic fixtures: local JSON with a debug-only Android fixture repository.

## Alternatives considered

| Approach | Strength | Limitation | Decision |
|---|---|---|---|
| Paparazzi | JVM-rendered Compose, fast, no normal emulator dependency | Android only | Implemented for Android demo |
| Roborazzi | JVM/Gradle integration, Compose support | Additional plugin setup | Viable alternative, not selected |
| XCTest/SnapshotTesting | Native SwiftUI/XCTest, explicit traits | Requires Xcode project/simulator | Proposed for iOS |
| Maestro/Appium | Cross-platform real-app flows | Slower and less precise for component snapshots | Appium reserved for device smoke |
| Cloud-first Percy/Applitools/Emerge | Hosted baselines and review workflow | Service/cost/network dependency | Optional production choice |

## Rationale

Native snapshots render real UI components with controlled state and fail quickly. Appium-only screenshot automation is slower and more timing/device sensitive for broad component permutations. Device automation complements snapshot tests by exercising app integration, navigation, and platform-specific behavior.

## Consequences

- Android component/state snapshots are executable and locally verified.
- Android debug JSON fixtures are excluded from the inspected unsigned release APK.
- Android and iOS teams will need platform-native rendering/tool versions and shared fixture conventions.
- iOS remains strategy-only until an Xcode target and usable simulator are available.
- CI is configured for Android, but no remote workflow execution is verified.
- A controlled regression was demonstrated: increasing breaking-banner vertical padding from 14.dp to 24.dp caused 5 of 16 screenshot scenarios to fail. Expected/actual/delta captures are in `docs/visual-regression/` and are illustrative, not approved goldens. The source was reverted; all 16 screenshot scenarios passed post-revert verification.

## Verification

The latest reported clean Gradle command succeeded with 17 total unit tests (16 Paparazzi screenshots plus one fixture-validation test) and 0 failures, Paparazzi verification, debug/release assembly, and debug lint. A physical Pixel 6a/Android 17 feed launch was manually inspected through Appium, including accessibility bounds and a screenshot showing the safe-area inset. This is not a committed Appium Java suite.
