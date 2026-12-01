# Prompts Used

This record documents the source instructions used to create the deliverables. It does not include secrets or private configuration values.

## Primary challenge prompt

- Read and treat `QA_Manager_Challenge_Screenshot_Testing.pdf` as the primary challenge source.
- Use `master-engineering-prompt.md` for engineering lifecycle expectations.
- Build a demonstrable cross-platform approach, but report only work actually executed.

## Repository task prompt

- Create or update only the requested deliverables under `docs/`.
- Inspect actual repository state.
- Do not modify application sources, build files, workflows, README, test code, secret/configuration files, or PetClinic paths.
- Preserve unrelated dirty files.
- Clearly distinguish planned and verified work.
- Avoid fabricated tests, metrics, golden images, or visual diffs.
- Include technically credible Swift/XCTest strategy, workflow tiers, deterministic fixtures, accessibility, and brand scaling.

## Verification prompts

- Inventory native projects, test targets, SDK/tool versions, and available devices/simulators.
- Extract challenge requirements from the PDF.
- Verify the Android sample using the clean Gradle command recorded in `TEST_EXECUTION_REPORT.md`.
- Inspect release APK fixture exclusion and record manual Pixel/Appium observations separately from automated test evidence.
- Parse the Android workflow definition without claiming a remote run.
- Keep iOS and cloud evidence pending until actually verified; distinguish the completed controlled regression and successful post-revert verification.

## Follow-up documentation update

The follow-up supplied the latest completed Android implementation, verification details, regression captures, post-revert verification, and local WireMock status. The docs record the intentional 5-of-16 snapshot failure and evidence directory while preserving iOS, remote CI, and BrowserStack limitations. WireMock is healthy but unused by snapshot tests; no mappings were added. No app implementation or test files were changed by this documentation update.
