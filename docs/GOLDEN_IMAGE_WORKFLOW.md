# Golden Image Workflow

## Current Android baseline

Paparazzi reference PNGs are present under:

```text
app/src/test/snapshots/images/
```

The clean baseline verification succeeded. The latest full verification reports 17 total unit tests (16 Paparazzi screenshot scenarios plus one fixture-validation test), 0 failures, and passing Paparazzi verification, debug/release assembly, and debug lint. A controlled regression demonstration is complete: temporary vertical padding change from `14.dp` to `24.dp` caused 5 of 16 screenshot scenarios to fail. Expected, actual, and delta captures are in `docs/visual-regression/`. These images are **illustrative regression evidence, not approved goldens**. The source was reverted to `14.dp`, and post-revert `:app:verifyPaparazziDebug` succeeded with all 16 screenshot scenarios passing.

Use a stable identity including app, platform, component/screen, state, appearance, locale, and device configuration. Existing test-generated filenames are the authoritative names for this sample.

## Adding or changing a golden

1. Make an intentional UI change or fixture change.
2. Run the focused Paparazzi test/update flow.
3. Inspect the new actual image and diff, not only the test exit code.
4. Keep test, fixture, and golden changes together.
5. Explain the changed rendering and obtain engineering plus QA/design review.
6. Run `verifyPaparazziDebug` before merge.

The current Paparazzi test configuration sets `maxPercentDifference = 0.0`; do not loosen it globally to hide a mismatch.

## CI and review

`.github/workflows/screenshot-tests.yml` runs Android unit tests and Paparazzi verification and uploads reports/snapshot failure output. The YAML parsed, but no remote workflow run has been verified. Local verification succeeded. Unexpected mismatch should block merge; intentional baseline updates need a visual reviewer.

## Controlled regression evidence

The regression was induced by changing `BreakingNewsBanner` vertical padding from `14.dp` to `24.dp`. Paparazzi reported mismatches in breaking light/dark, long headline, large-font long headline, and populated feed snapshots (5/16 total); the light banner diff was 3.282516%. The locale rendered a comma in the reported percentage.

Evidence:

- Expected: `docs/visual-regression/expected-breaking-banner.png`
- Actual: `docs/visual-regression/actual-breaking-banner-padding-regression.png`
- Delta: `docs/visual-regression/diff-breaking-banner-padding-regression.png`

The padding change has been reverted and all 16 screenshot scenarios passed post-revert verification. Do not promote the illustrative captures to goldens or describe them as approved baseline updates.

## Deleting baselines

Remove a baseline only with the test that used it and record why. Keep unrelated generated or local files out of the change.

## Future platform baselines

iOS baselines remain proposed until an Xcode project, SnapshotTesting target, and usable simulator are available. Cloud-device screenshots are not substitutes for reviewed native baselines.
