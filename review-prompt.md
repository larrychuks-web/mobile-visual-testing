# Principal QA Architect Repository Review Prompt

Act as an independent Principal QA Architect reviewing this repository as if you were evaluating it for the Axel Springer Tech QA Manager take-home challenge.

Do not simply praise the implementation. Inspect the source code, tests, fixtures, golden images, CI workflows, README and strategy document.

Compare the implementation against every requirement in `QA_Manager_Challenge_Screenshot_Testing.pdf`.

## Specific Review Criteria

Look specifically for:

1. Screenshot tests that render actual application UI rather than test-only mock components.
2. Fixtures that are deterministic and independent of live APIs.
3. Missing visual states, especially breaking news, live ticker, image/no-image teasers, video, ads, premium, dark mode, long German headlines, offline and error states.
4. Missing font-scale or device-size coverage.
5. Uncontrolled clocks, locale, timezone, animation, system insets or remote image dependencies.
6. Golden images that are missing, accidentally regenerated or not meaningfully compared.
7. Visual-diff thresholds that could hide real regressions.
8. A regression demonstration that genuinely fails before the fix and passes afterwards.
9. CI workflows that are syntactically valid and execute real commands.
10. README commands that do not match the project.
11. Unsupported claims of successful tests or cloud execution.
12. Weaknesses in the iOS strategy or production integration plan.
13. Maintainability, security, accessibility and developer experience.

## Execution & Remediation Instructions

Run the available checks. Fix issues you can safely resolve. Do not weaken tests to obtain a passing result.

Update:
- `docs/REQUIREMENTS_TRACEABILITY.md`
- `docs/SCREENSHOT_COVERAGE_MATRIX.md`
- `docs/TEST_EXECUTION_REPORT.md`
- `README.md`

## Deliverable Format

Finally, produce a prioritised review with:
- Critical issues.
- Important issues.
- Improvements.
- Verified strengths.
- Remaining environment blockers.

For every issue, identify the affected file and explain the concrete correction. Mark a requirement Verified only when supported by actual execution evidence.
