# Principal QA Architect Review

## Review outcome

No critical defect was found in the implemented Android screenshot demo. The
Android sample is locally verified, but the challenge is not fully cross-platform:
iOS, hosted CI, and cloud-device automation remain unverified or unavailable.

## Critical issues

None identified in the implemented Android demo.

## Important issues and limitations

- **iOS is strategy-only.** There is no SwiftUI/XCTest target, and CoreSimulator
  could not be used because the local CoreSimulator binary is unavailable.
- **Device automation is not yet a repeatable suite.** Appium was used manually
  against a Pixel 6a running Android 17; there is no committed Appium Java or
  instrumentation smoke suite. The screenshot evidence is
  [`device-smoke/pixel6a-android17.png`](device-smoke/pixel6a-android17.png).
- **CI and cloud results are not established.** Both GitHub Actions workflow
  files parse and contain real Gradle tasks, but neither a hosted workflow nor a
  BrowserStack run was executed.
- **WireMock is available but unused by the demo.** WireMock Standalone 3.13.2
  is healthy on `127.0.0.1:8080`; it currently has zero mappings. Paparazzi uses
  local JSON fixtures and does not depend on WireMock.
- **The release repository is intentionally offline.** The release provider
  displays an offline state; no production API integration is implemented.
- **Android lint has non-blocking production-readiness warnings.** The latest
  run reported 9 warnings: target SDK 35, newer dependency versions, missing
  application icon, and missing data-extraction rules. Review these before
  treating the demo as a shippable app.
- **Local credential hygiene:** the ignored workstation `.mcp.json` contains
  BrowserStack credential values. Do not commit or share it; rotate any live
  credentials and prefer environment/input references.
- **Submission safety:** no commit or push was made. The configured Git origin
  points to the unrelated PetClinic repository, and the worktree contains
  unrelated pre-existing deletions and untracked files.

## Improvements

- Expand snapshots to additional device sizes, orientations, and more than one
  large-font layout. Current fixed-device coverage includes one 1.5x-font
  breaking-banner case.
- Add semantic descriptions for meaningful editorial imagery and automated
  accessibility checks when the sample is integrated into a production app.
- Add a repeatable Android device smoke test and execute it in a controlled CI
  device tier; keep Paparazzi as the fast component-level visual gate.
- Resolve the 9 non-blocking lint warnings (including target SDK, app icon,
  backup/data-extraction policy, and dependency updates) after validating
  behavior against the target platform.
- Implement the documented iOS fixture seam and snapshot suite when an Xcode
  project and usable simulator are available.

## Verified strengths

- Paparazzi renders the app's reusable Compose components and populated feed,
  not test-only placeholder views. Local fixtures remove live API and image
  dependencies.
- There are 16 screenshot scenarios plus one invalid-fixture-state unit test.
  The latest clean verification ran 17 unit tests with zero failures, snapshot
  verification, debug/release assembly, and Android lint.
- Paparazzi uses exact comparison (`maxPercentDifference = 0.0`). A temporary
  banner-padding regression caused five snapshots to fail; reverting it restored
  all 16 screenshot snapshots. Expected, actual, and delta images are retained
  under [`visual-regression/`](visual-regression/) and are explicitly not
  approved goldens.
- The release APK was inspected and contains no `assets/fixtures` entries.
- A physical-device screenshot and accessibility bounds confirmed the populated
  feed respects the system safe area.

## Verification command

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon clean \
  :app:testDebugUnitTest \
  :app:verifyPaparazziDebug \
  :app:assembleDebug \
  :app:assembleRelease \
  :app:lintDebug
```
