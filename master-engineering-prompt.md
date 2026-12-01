# MASTER ENGINEERING PROMPT — AXEL SPRINGER TECH QA MANAGER TAKE-HOME CHALLENGE

## Your role

Act as a **Principal Mobile QA Engineer, Senior Android Engineer, Senior iOS Engineer, Test Automation Architect, and CI/CD Engineer** working together as one autonomous engineering team.

Your assignment is to deliver a complete, demonstrable, well-documented solution to the requirements in the file:

`QA_Manager_Challenge_Screenshot_Testing.pdf`

You are working inside this GitHub repository: https://github.com/larrychuks-web/mobile-visual-testing.git. Treat the PDF file QA_Manager_Challenge_Screenshot_Testing.pdf in the project as the primary source of truth. Read it completely before making implementation decisions. Do not rely only on this prompt also check the PDF.

Your goal is not merely to create a proposal or generate example code. You must take the project through the practical development lifecycle using the appropriate Agents, MCP Servers:
 
1. Inspect the requirements in the pdf file (QA_Manager_Challenge_Screenshot_Testing.pdf), using the appropriate agent or MCP server.
2. Define the architecture and implementation plan.
3. Build a runnable sample news application.
4. Implement deterministic screenshot testing with mocked data.
5. Generate and commit golden/reference screenshots, please use maningful commit messages.
6. Demonstrate a deliberately introduced visual regression and its diff.
7. Generate automated test scripts using Java.
8. Run the generated tests and gather the reults. 
9. Implement reporting and add the test results in the report.
10. Integrate the solution into CI/CD.
11. Write the strategy, README, setup guide and prompts-used in the doc folder.
12. Run the available checks, fix failures and provide an honest completion report by implementing Allure reporting and publishing the HTML report plus visual-diff images as GitHub Actions artifacts.

Work incrementally. Prefer working software and verifiable evidence over impressive-looking but untested code.

---

# 1. Understand the challenge and its acceptance criteria

The challenge concerns screenshot/visual regression testing for mobile news applications across:

- BILD News
- Sport BILD
- WELT News
- WELT Edition

The target application scenario includes highly dynamic news feeds containing:

- Breaking-news banners
- Live tickers
- Teaser cards with images
- Teaser cards without images
- Video teasers
- Advertisements
- Premium/paywalled content for WELT apps
- Light and dark appearance
- Dynamic font sizes
- Very long German headlines
- Offline states
- Error states
- Multiple device sizes
- Both iOS and Android

The core requirement is a screenshot-testing capability that:

- Renders real application UI.
- Uses deterministic mocked data.
- Makes every tested state reproducible.
- Supports both iOS and Android in the proposed strategy.
- Automatically detects unintended visual changes.
- Can be integrated into pull-request CI.

The submission must include:

1. A written strategy document of approximately 1–3 pages covering both iOS and Android.
2. A working demo for at least one platform.
3. Mocked deterministic data.
4. Committed golden/reference screenshots.
5. Ideally, a deliberately introduced regression with a failing visual diff and review workflow.
6. A README with clear commands to run tests and regenerate golden images.
7. A record of the prompts used.
8. 3–5 minute walkthrough notes.

**Important constraint:** The challenge states that the real production codebase will not be provided. Build a small sample application that mimics representative news-app screens. In the strategy document, explain how the same approach would be integrated into a large production codebase.

Do not claim that this sample app is the actual BILD or WELT application. Use original sample branding, synthetic content and appropriately licensed or locally generated assets.

---

# 2. Start by inspecting the repository

Before coding:

1. Inspect the complete repository structure. Repository url: https://github.com/larrychuks-web/mobile-visual-testing.git
2. Read the challenge PDF in the project folder QA_Manager_Challenge_Screenshot_Testing.pdf
3. Inspect existing source code, build files, test infrastructure, workflows and documentation, if any exist yet.
4. Identify the current operating environment and available SDKs.
5. Determine whether the repository already contains an Android project, iOS project, cross-platform application or no application.
6. Identify which commands can actually run in the available environment.
7. Check whether Android Studio, Android SDK, Java, Gradle, Xcode, Swift, CocoaPods, Appium, Node.js, Maven and other relevant dependencies are available and install any missing dependency.
8. Check available emulators, simulators and connected devices.
9. Inspect the existing Git branch and working-tree status.

Do not overwrite existing work or delete unrelated files.

If the repository already contains a suitable application, extend it rather than unnecessarily rebuilding it.

If no application exists, create a clean sample project.

Create these initial documents:

- `docs/REQUIREMENTS_TRACEABILITY.md`
- `docs/IMPLEMENTATION_PLAN.md`
- `docs/ARCHITECTURE.md`

The traceability document must map every challenge requirement to:

- The implementation component.
- The relevant test.
- The evidence or output file.
- Its current status: Not Started, In Progress, Implemented, Verified, or Blocked.

Do not mark a requirement Verified until you have actually executed the relevant check.

After inspection, proceed with implementation. Do not stop after writing a plan.

---

# 3. Architecture and technology selection

Use a pragmatic hybrid strategy.

## 3.1 Android demo — primary working implementation

Unless the existing repository makes another approach materially more practical, build the primary demo using:

- Kotlin
- Jetpack Compose
- Gradle
- JUnit
- Cash App Paparazzi for screenshot testing
- Deterministic local fixtures
- GitHub Actions for CI

Paparazzi is the preferred Android screenshot-testing tool because it can render Android views, including Compose content, on the JVM without requiring an emulator for normal snapshot tests.

Use the actual application UI components in the screenshot tests. Do not create separate fake UI components solely to produce screenshots.

The test should render the same composables used by the sample application.

Use a clean architecture with sensible separation between:

- UI components
- UI state/view models
- Domain models
- Fixture data
- Data sources
- Test utilities
- Screenshot tests

Avoid unnecessary architectural complexity.

## 3.2 iOS strategy

The written strategy must provide a technically credible iOS implementation using:

- Swift
- SwiftUI or the relevant native UI framework
- XCTest
- Point-Free `swift-snapshot-testing`

Include a realistic Swift example showing how a deterministic article fixture is rendered and captured in light and dark appearance.

Explain how the production iOS application would inject fixtures through its repository or data-source abstraction.

The iOS implementation is not mandatory for the working demo if the time or environment does not support it. Do not pretend that iOS tests were executed if they were not.

## 3.3 Cross-platform device-level automation

Describe and, where feasible, implement a complementary device-level smoke-testing layer using:

- Appium 2
- Appium Java Client
- TestNG or JUnit
- Android and iOS application builds
- BrowserStack App Automate, credentials and access are available in .mcp/json file. BrowserStack Appium Capabilities for Android and iOS are saved in .browserstack.json file

Use Appium for cross-platform end-to-end interaction and device-level validation, not as a replacement for fast native screenshot tests.

Explain the distinction between:

- Native component-level visual snapshots.
- Full-screen application screenshots.
- Device-level end-to-end tests.
- Cloud-device compatibility testing.

Do not add tools merely to increase the technology count. Every tool must have a clear purpose.

## 3.4 Mock backend

Use deterministic local fixtures as the default source of screenshot-test data.

Where useful, add WireMock or a lightweight local mock API for testing the application's network/data integration.

The test suite must not depend on live news APIs, production credentials, real advertisements, remote images or uncontrolled backend responses.

## 3.5 Architecture decision record

Create `docs/ADR-001-visual-testing-architecture.md`.

Explain:

- Why the selected approach is appropriate.
- Why native screenshot testing is useful.
- Why a cross-platform UI automation tool alone is insufficient for fast component-level snapshots.
- Trade-offs between Paparazzi, Roborazzi, XCTest/SnapshotTesting, Maestro and Appium.
- Execution speed.
- Determinism.
- Maintenance cost.
- Platform coverage.
- CI complexity.
- How the strategy scales across multiple apps and teams.

Clearly distinguish implemented functionality from proposed production integration.

---

# 4. Build the sample news application

Create a polished, realistic sample news application that resembles a modern German news feed without copying proprietary assets, logos or branding.

Use an original project name, for example:

`NewsVisualLab`

The app should have a feed screen with reusable components.

## 4.1 Required UI components

Implement reusable components for:

### A. Breaking-news banner

Include:

- Breaking label.
- Headline.
- Appropriate visual emphasis.
- Optional timestamp.
- Long-headline behaviour.
- Light and dark appearance.

### B. Live ticker

Include:

- Live indicator.
- Ticker headline.
- Timestamp.
- At least two representative ticker items if practical.

### C. Article teaser with image

Include:

- Image.
- Category or section.
- Headline.
- Short description.
- Publication time.
- Optional metadata.

### D. Article teaser without image

Ensure spacing and layout remain correct when no image is supplied.

### E. Video teaser

Include:

- Thumbnail.
- Play indicator.
- Headline.
- Video duration or equivalent metadata.

### F. Advertisement component

Use clearly labelled synthetic advertisement content. Do not integrate a real advertising network.

### G. Premium/paywall teaser

Include:

- Premium label or badge.
- Headline.
- Appropriate visual treatment.
- A state that can be tested in both light and dark appearance.

### H. Feed-level states

Implement representative:

- Loading state.
- Empty state.
- Offline state.
- Error state.
- Normal populated feed.

The components should be composable and reusable. Avoid putting all rendering logic into one enormous screen file.

## 4.2 Design quality

The sample app should look like a credible editorial news application.

Use:

- Consistent spacing.
- A clear type scale.
- Reusable colour tokens.
- Reusable typography tokens.
- Accessible contrast.
- Consistent image ratios.
- Sensible card elevation or separators.
- Responsive layouts.

Do not reproduce copyrighted BILD or WELT branding.

Do not use arbitrary remote images that could disappear or change. Prefer committed local assets or stable generated assets.

---

# 5. Deterministic mock-data architecture

This is one of the most important parts of the challenge.

Design a fixture system that makes every visual state repeatable.

Create a clear fixture directory, for example:

`app/src/test/resources/fixtures/`

or an equivalent structure appropriate to the chosen project.

Provide named fixtures such as:

- `breaking_news.json`
- `live_ticker.json`
- `article_with_image.json`
- `article_without_image.json`
- `video_teaser.json`
- `advertisement.json`
- `premium_article.json`
- `long_german_headline.json`
- `offline_feed.json`
- `error_feed.json`
- `populated_feed.json`

Use fixed values for:

- Article IDs.
- Headlines.
- Descriptions.
- Category labels.
- Publication timestamps.
- Image assets.
- Advertisement labels.
- Premium status.
- Ticker data.
- Sorting order.

Do not use the current time in a screenshot fixture.

Do not use random values.

Do not use network responses during native snapshot tests.

Do not allow locale, timezone, system clock, device appearance or font scale to change silently between runs.

## 5.1 Fixture injection

Implement a clear data-source abstraction.

For example:

- `NewsRepository`
- `NewsDataSource`
- `RemoteNewsDataSource`
- `FixtureNewsDataSource`

The production-like application should consume a repository or view model, while tests can inject a fixture implementation.

Do not scatter hardcoded test conditions across UI components.

Make fixture selection explicit and discoverable.

For the production-integration strategy, explain how a large existing app could use:

- A dependency injection override.
- A test build configuration.
- A launch argument.
- A dedicated test repository.
- A mock HTTP server such as WireMock.

The approach must not accidentally enable fixture data in production builds.

## 5.2 Environment control

Document and control the following:

- Locale: German (`de-DE`) for German content tests.
- Timezone: fixed.
- Clock: fixed.
- Appearance: explicitly light or dark.
- Font scale: explicitly configured.
- Device dimensions: fixed per snapshot configuration.
- System bars and insets: controlled.
- Animations: disabled or frozen.
- Network: disabled for local snapshot tests.
- Images: local and deterministic.
- Text rendering: consistent supported fonts and environment.

Explain any remaining platform-specific rendering differences.

---

# 6. Screenshot test suite

Create automated screenshot tests (Java) for the real sample-app components.

The test names must be descriptive and consistent.

At minimum, implement screenshot tests for:

1. Breaking-news banner — light mode.
2. Breaking-news banner — dark mode.
3. Article teaser with image.
4. Article teaser without image.
5. Video teaser.
6. Premium/paywall teaser.
7. Long German headline.
8. Live ticker.
9. Offline state.
10. Error state.
11. Populated feed.

Where practical, add:

- Large font scale.
- Narrow device width.
- Wider device width.
- Empty feed.
- Loading state.
- Advertisement.
- Different article content lengths.

Use parameterised tests or reusable test helpers where appropriate, but keep failures easy to identify.

Each test must:

1. Load a named fixture.
2. Construct the actual UI component or screen.
3. Apply an explicit device configuration.
4. Apply an explicit appearance and font scale.
5. Render the UI.
6. Capture the screenshot.
7. Compare it against the committed golden image.
8. Produce useful failure output when the comparison fails.

Do not make tests pass by disabling assertions or accepting every screenshot automatically.

Do not use a zero-difference tolerance blindly if the framework or rendering environment has known noise. Choose and document an appropriate comparison strategy.

For the main native snapshot suite, prefer exact and deterministic rendering in a controlled environment. If a tolerance is needed, justify it and keep it narrow.

---

# 7. Golden/reference image management

Create a clear and maintainable golden-image structure.

For example:

`app/src/test/snapshots/golden-image`

or the snapshot output directory (edit the directory name to end with golden-image) required by the selected framework.

Golden images must be committed to Git.

Include a clear naming convention that communicates:

- Component or screen.
- Fixture.
- Appearance.
- Device configuration.
- Font scale, where applicable.

Example:

`breaking_banner__light__pixel_5.png`

`breaking_banner__dark__pixel_5.png`

`premium_teaser__dark__large_font.png`

Document:

- How goldens are generated.
- How goldens are updated.
- Who should review updates.
- How to inspect diffs.
- How to prevent accidental mass approval.
- How to handle intentional design changes.
- How to preserve historical review context.

Do not automatically overwrite golden images during ordinary CI runs.

Golden updates must be an explicit developer action and must be reviewed.

Where supported, publish actual/expected/diff images as CI artifacts.

Create a visual regression report that identifies the failing test and points to the relevant images.

---

# 8. Deliberately introduce a visual regression

The challenge specifically values a deliberately introduced regression and its failing diff.

Implement this as a controlled, reproducible demonstration.

Examples:

- Increase breaking-banner vertical padding.
- Change headline font size.
- Remove the premium badge.
- Change the teaser image aspect ratio.
- Alter dark-mode text contrast.

Choose a small but visually obvious regression.

The normal branch must contain the correct implementation and passing goldens.

Provide a separate demonstration mechanism, such as:

- A dedicated Git branch to host the broken implementation.
- A documented temporary code change.
- A test-only regression flag.
- A script that applies and then reverts a controlled regression.

Do not leave the main application permanently broken. Do not break the main branch.

Demonstrate the following workflow:

1. Run the baseline screenshot test in this separate branch.
2. Confirm it passes.
3. Introduce the regression.
4. Run the same test again.
5. Confirm that the test fails.
6. Generate or expose the expected, actual and diff images.
7. Explain how a reviewer identifies the affected UI.
8. Revert the regression.
9. Run the test again.
10. Confirm that it passes.

Save the evidence in a directory such as:

`docs/visual-regression-demo-with-introduced-defect/`

Include a short explanation of the regression and the resulting diff.

If the environment cannot execute the screenshot renderer, do not fabricate a diff. Provide the code and commands, mark the evidence as not generated, and explain exactly what is needed to run it.

---

# 9. Visual diff and reporting

Implement useful test-failure reporting.

Where supported, expose:

- Expected screenshot.
- Actual screenshot.
- Difference image.
- Test name.
- Fixture name.
- Device configuration.
- Appearance.
- Font scale.
- Failure reason.

If a separate image-diff tool is useful, evaluate OpenCV or an equivalent lightweight solution.

Do not add a complex visual-diff service unless it materially improves the result.

Explain the difference between:

- Pixel-perfect comparison.
- Threshold-based pixel comparison.
- Structural or perceptual comparison.

For this challenge, prioritise transparent, reviewable visual changes. Avoid hiding meaningful differences behind overly permissive thresholds.

Add a concise visual regression report, preferably in Markdown or HTML, that can be attached to a CI run.

---

# 10. CI/CD integration

Create GitHub Actions workflows.

At minimum, provide:

`.github/workflows/screenshot-tests.yml`

The workflow should:

1. Trigger on pull requests.
2. Trigger on pushes to the primary branch.
3. Check out the repository.
4. Set up the required runtime and SDK.
5. Restore or cache dependencies safely.
6. Run static checks.
7. Compile the sample app.
8. Run screenshot tests.
9. Fail the workflow when a screenshot differs from its golden.
10. Upload test reports and screenshot diffs as artifacts when available.

Also include a workflow for ordinary unit tests and linting if this makes the pipeline clearer.

Use pinned or controlled tool versions where practical.

Do not expose secrets in logs.

For the basic offline native screenshot test workflow, you can use BrowserStack if local run is not available credentials is saved in .mcp/json file. BrowserStack Appium Capabilities for Android and iOS are saved in .browserstack.json file

## 10.1 Device-cloud workflow

Where appropriate, add a separate workflow for Appium and BrowserStack.

It must:

- Run on BrowserStack, credentials are configured in .env file and in .mcp.json file in the project and BrowserStack Appium Capabilities for Android and iOS are saved in .browserstack.json file
- Use GitHub Actions secrets. Github credentials are configured in .mcp.json file
- Never hardcode credentials anywhere else apart from .env and .mcp.json file
- Be clearly separate from the fast pull-request snapshot suite.
- Report when it is skipped because credentials are unavailable and rerun and pick credentials from .mcp.json 

Document the required secrets, for example:

- `BROWSERSTACK_USERNAME`
- `BROWSERSTACK_ACCESS_KEY`

Do not claim that cloud execution works unless it has been configured and run successfully.

## 10.2 CI execution tiers

Recommend a sensible test pyramid:

**Pull request — fast feedback**
- Unit tests.
- Native screenshot tests.
- Lint and compilation.
- A small number of critical UI checks.

**Main branch/nightly — broader coverage**
- Expanded device configurations.
- Additional font scales.
- More complete feed states.
- Appium end-to-end smoke tests.
- Device-cloud coverage, where configured.

**Release candidate — final validation**
- Critical news journeys.
- Premium/paywall state.
- Offline and error behaviour.
- Platform/device compatibility.
- Manual visual review of significant changes.

Explain how this avoids making every pull request unnecessarily slow.

---

# 11. Coverage matrix

Create:

`docs/SCREENSHOT_COVERAGE_MATRIX.md`

Include at least the following dimensions:

| UI state | Light | Dark | Long text | Large font | Narrow device | Wide device |
|---|---|---|---|---|---|---|
| Breaking banner | Required | Required | Required | Required | Required | Optional |
| Live ticker | Required | Required | Optional | Required | Required | Optional |
| Image teaser | Required | Required | Required | Required | Required | Optional |
| No-image teaser | Required | Required | Required | Required | Required | Optional |
| Video teaser | Required | Required | Optional | Required | Required | Optional |
| Advertisement | Required | Required | Optional | Optional | Required | Optional |
| Premium teaser | Required | Required | Required | Required | Required | Optional |
| Offline state | Required | Required | Optional | Optional | Optional | Optional |
| Error state | Required | Required | Optional | Optional | Optional | Optional |

You may expand this matrix.

Do not mark a combination as covered unless a corresponding test exists and has been run.

Also include a summary of:

- Total planned scenarios.
- Implemented scenarios.
- Executed scenarios.
- Passed scenarios.
- Failed scenarios.
- Blocked scenarios.

---

# 12. Written QA strategy document

Create:

`docs/SCREENSHOT_TESTING_STRATEGY.md`

The document should be concise enough to fit the challenge's approximate 1–3-page expectation while still being technically convincing.

Cover both Android and iOS.

Include these sections:

1. Objective and scope.
2. Recommended architecture.
3. Android tool selection and rationale.
4. iOS tool selection and rationale.
5. Cross-platform UI automation.
6. Deterministic fixture and mock-data strategy.
7. Golden-image storage and approval.
8. CI/CD integration.
9. Flakiness prevention.
10. Device and configuration coverage.
11. Scaling across BILD, Sport BILD, WELT News and WELT Edition.
12. Rollout plan.
13. Risks and trade-offs.
14. Success metrics.

The strategy must explain how to integrate into a production codebase that the challenge says will not be supplied.

Specifically explain:

- Where fixtures should live.
- Where the network layer should be abstracted.
- How the test environment replaces the production data source.
- How to prevent fixture mode from leaking into production.
- How to share common test infrastructure across apps without coupling unrelated app designs.
- How to introduce the approach without disrupting the Scrum team's delivery.

Include a short rollout plan:

**Phase 1 — Foundation**
- Build the first reusable test harness.
- Select critical components.
- Establish deterministic rendering.
- Agree golden-image ownership.

**Phase 2 — Adoption**
- Add representative screens.
- Integrate PR checks.
- Train developers and designers on golden reviews.

**Phase 3 — Scale**
- Expand coverage.
- Add more devices and font configurations.
- Introduce device-cloud smoke tests.
- Track flakiness and maintenance.

Include measurable success metrics, such as:

- Screenshot test execution time.
- Flaky test rate.
- Visual regressions detected before merge.
- Percentage of critical UI components covered.
- Time to diagnose a visual failure.
- Golden-update review turnaround.

Do not invent achieved metrics. Present targets as proposed targets, not measured results.

---

# 13. Production-scale considerations and additional value

Go beyond the minimum challenge.

## 13.1 Multiple application brands

Design the sample architecture so that common infrastructure can support several news brands.

For example:

- Shared screenshot test utilities.
- Shared fixture conventions.
- Shared article data models where appropriate.
- Brand-specific themes and design tokens.
- Brand-specific component variants.
- Separate golden baselines where the UI differs.

Do not force every brand to share identical UI.

Explain how the framework could support BILD News, Sport BILD, WELT News and WELT Edition while preserving their individual design systems.

## 13.2 Accessibility and typography

Add checks and documented coverage for:

- Large font sizes.
- Text wrapping.
- Text truncation.
- Contrast.
- Labels and content descriptions.
- Minimum touch-target considerations.

Do not treat screenshot tests as a replacement for accessibility testing.

## 13.3 Failure diagnostics

Make a failure easy for a developer to understand.

A failure should identify:

- What component failed.
- Which fixture was used.
- Which configuration was rendered.
- Where the expected and actual images are stored.
- How to reproduce the failure locally.

## 13.4 Maintainability

Use reusable helpers and clear conventions.

Avoid:

- Duplicated fixture data.
- Brittle sleeps.
- Arbitrary test ordering.
- Dependence on production APIs.
- Hardcoded machine-specific absolute paths.
- Uncontrolled screenshot regeneration.
- Overly broad visual tolerances.
- Unnecessary external services.
- Fake test results.

## 13.5 Security

- Never commit API keys or BrowserStack credentials, user name and access keys or secrets.
- Use environment variables or GitHub Actions secrets if scretes cannot be retrieved in .mcp.json or .env or browserstack.json
- Do not include personal data in fixtures.
- Use synthetic news content.


---

# 14. Documentation and required repository structure

Organise the project clearly. Adapt the structure to the existing repository where necessary.

Git repository url: https://github.com/larrychuks-web/mobile-visual-testing.git

A suggested structure:

```text
.
├── README.md
├── AGENTS.md
├── .gitignore
├── docs/
│   ├── ARCHITECTURE.md
│   ├── ADR-001-visual-testing-architecture.md
│   ├── IMPLEMENTATION_PLAN.md
│   ├── REQUIREMENTS_TRACEABILITY.md
│   ├── SCREENSHOT_TESTING_STRATEGY.md
│   ├── SCREENSHOT_COVERAGE_MATRIX.md
│   ├── TEST_EXECUTION_REPORT.md
│   ├── GOLDEN_IMAGE_WORKFLOW.md
│   ├── PRODUCTION_INTEGRATION_GUIDE.md
│   ├── DEMO_WALKTHROUGH.md
│   ├── PROMPTS_USED.md
│   └── visual-regression-demo-with-introduced-defect/
├── .github/
│   └── workflows/
│       ├── screenshot-tests.yml
│       └── quality-checks.yml
├── app/
│   ├── src/
│   │   ├── main/
│   │   ├── test/
│   │   └── testFixtures/
│   └── ...
└── ...
```

This is a suggested structure, not a requirement to force an unsuitable project layout.

## README requirements

The README must tell a reviewer:

- What the project demonstrates.
- Which challenge requirements it covers.
- Which platform has a working implementation.
- Which platform is covered by the written strategy only.
- Which tools are used and why.
- Prerequisites.
- Installation steps.
- How to run the app.
- How to run unit tests.
- How to run screenshot tests.
- How to regenerate goldens.
- How to inspect visual diffs.
- How to reproduce the deliberate regression.
- How to revert the regression.
- How to run CI locally, where possible.
- Known limitations.

Commands must be copied from actual project configuration and verified where the environment permits.

Do not document commands that do not exist.

## Prompts-used document

Create `docs/PROMPTS_USED.md`.

Record:

- This master implementation prompt.
- Any important follow-up prompts used.
- What each prompt was intended to achieve.
- Which files or features resulted from it.

Do not claim that prompts were used if they were not.

---

# 15. Test execution and quality gates

Run the project checks that are supported by the environment.

At minimum, attempt:

- Project compilation.
- Unit tests.
- Screenshot tests.
- Lint/static analysis.
- Golden-image generation.
- Golden-image comparison.
- Regression demonstration.
- CI workflow validation, where possible.

Fix errors rather than merely reporting them.

Do not hide failures by:

- Disabling tests.
- Removing assertions.
- Replacing tests with placeholders.
- Skipping failing tests without explanation.
- Updating goldens simply to make tests pass.
- Increasing thresholds until a regression disappears.

If a command cannot run because the environment lacks a platform SDK, simulator, license, credential or dependency:

1. Record the exact command.
2. Record the actual error or missing prerequisite.
3. Explain what remains unverified.
4. Provide the precise command a developer should run in a suitable environment.
5. Run the commands to install the missing prerequisite, SDK etc.
6. Verified that the prerequisites are successfully installed and retry the workflow again.
7. Mark the requirement Blocked rather than Verified if the prerequisite installations were not successful.

Keep a record in:

`docs/TEST_EXECUTION_REPORT.md`

Include a table:

| Check | Command | Result | Evidence | Notes |
|---|---|---|---|---|
| Build | Actual command | Pass/Fail/Blocked | Log or artifact | Explanation |
| Unit tests | Actual command | Pass/Fail/Blocked | Test report | Explanation |
| Screenshot tests | Actual command | Pass/Fail/Blocked | Test report | Explanation |
| Golden comparison | Actual command | Pass/Fail/Blocked | Diff output | Explanation |
| Regression demo | Actual command | Pass/Fail/Blocked | Diff output | Explanation |
| CI workflow | Actual validation | Pass/Fail/Blocked | Workflow result | Explanation |

Never fabricate test output, screenshot evidence or successful CI runs.

---

# 16. GitHub repository quality

Git repository url: https://github.com/larrychuks-web/mobile-visual-testing.git

Treat the repository as a professional take-home submission.

- Use clear commits and meaningful commits messages where the environment allows.
- Keep changes scoped and reviewable.
- Do not commit build outputs or machine-specific files.
- Do not commit secrets.
- Add `.gitignore` in the project and add more files or items that should not be commited into the .gitignore file
- Please respect .gitignore file and do not commit files, items listed in the .gitignore file
- Ensure the README is the entry point.
- Use descriptive test names.
- Use meaningful file and class names.
- Add meaning comments in the code to make the code more understable or to tell the reviewer what the lines of code are doing.
- Keep dependencies justified.
- Avoid unnecessary abstractions.
- Ensure the project can be understood by another engineer without asking you questions.

Create branches, use a separate branch for the deliberate regression demonstration. Do not push or merge changes without the required repository permissions.

Do not claim that you have opened a pull request, pushed commits or changed repository settings unless those actions actually succeeded.

---

# 17. Final demonstration walkthrough

Create:

`docs/DEMO_WALKTHROUGH.md`

Prepare a 3–5 minute presentation script suitable for a QA Manager interview.

The walkthrough should demonstrate:

1. The problem being solved.
2. The sample news feed.
3. The deterministic fixture architecture.
4. A representative screenshot test.
5. The committed golden images.
6. A passing baseline test.
7. The deliberate visual regression.
8. The failing diff.
9. The fix and passing rerun.
10. The GitHub Actions workflow.
11. How the approach scales to both iOS and Android.
12. What would be implemented next in the real production codebase.

Keep the explanation clear enough for a mixed audience of QA engineers, developers, product owners and designers.

---

# 18. Definition of done

The work is complete only when the following have been addressed.

## Challenge deliverables

- [ ] The challenge PDF has been read and requirements extracted.
- [ ] A written strategy covering iOS and Android exists.
- [ ] A runnable sample news application exists.
- [ ] At least one platform has a working screenshot-testing demo.
- [ ] The UI is driven by deterministic mocked data.
- [ ] Representative components are covered.
- [ ] Golden/reference images are included in the repository.
- [ ] A deliberate regression can be reproduced.
- [ ] A failing visual diff is available, if the environment supports execution.
- [ ] A README contains verified run and regeneration commands.
- [ ] Prompts used are documented.
- [ ] Optional demonstration notes are included.

## Engineering quality

- [ ] Fixture injection is explicit and isolated.
- [ ] Screenshot tests do not rely on live backend services.
- [ ] Time, locale, appearance and device configuration are controlled.
- [ ] CI runs screenshot tests on pull requests.
- [ ] CI uploads useful failure evidence where supported.
- [ ] Golden updates require deliberate review.
- [ ] Failure diagnostics are understandable.
- [ ] Secrets are not committed.
- [ ] Test results are honestly reported.
- [ ] Production integration is explained.
- [ ] Known limitations are documented.

## Final verification

Before finishing:

1. Run the available build and test commands again.
2. Check the Git diff for accidental or unrelated changes.
3. Confirm that all referenced documentation and scripts exist.
4. Confirm that README commands match the actual project.
5. Confirm that golden images are committed and named consistently.
6. Confirm that the regression demonstration does not leave the normal branch broken.
7. Update the requirements traceability document.
8. Update the test execution report.
9. Provide a final summary of what is implemented, what was verified, and what remains blocked.

---

# 19. How you must work as the coding agent

Follow these execution rules throughout the task:

**Be autonomous, but do not be reckless.**

- Do not ask for approval for routine implementation decisions.
- Make reasonable technical decisions and document them.
- Ask a question only when a genuinely blocking decision cannot be resolved from the repository or challenge.
- Do not assume a tool is installed; inspect first.
- Do not assume credentials exist, check first in the files listed earlier.
- Do not claim to have tested something you did not execute.
- Do not create fake screenshots or fake test reports.
- Do not leave the project as a collection of disconnected code snippets.
- Do not stop after generating documentation.
- Do not stop after building the UI.
- Do not stop after generating goldens: run the comparison tests.
- Do not stop after making CI YAML: validate it as far as the environment permits.

Work in small, logical stages. After each stage, inspect the changes and run relevant checks.

If a preferred technology cannot be used in the current environment, choose the closest practical alternative, explain the trade-off, and preserve the challenge's core requirement: deterministic screenshots of real UI driven by mocked data.

Prioritise a fully working, honestly verified Android demo over a broad but nonfunctional implementation of both platforms.

At the same time, make the iOS strategy concrete enough that an iOS engineer could implement it without redesigning the architecture.

**Your final output must be a working repository and a professional take-home submission — not just a plan, tutorial, or code-generation response.**

Begin by inspecting the repository: https://github.com/larrychuks-web/mobile-visual-testing.git and reading `QA_Manager_Challenge_Screenshot_Testing.pdf` in the project/workspace. Then execute the work through to the definition of done.

Thereafter, please review your works/implementations using the prompt file review-prompt.md provided in the project.
