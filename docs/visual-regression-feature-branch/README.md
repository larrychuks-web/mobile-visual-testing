# `visual_regression` branch evidence

The `visual_regression` branch deliberately increases the breaking-news
banner's vertical padding from `14.dp` to `24.dp`; the normal branch and its
approved Paparazzi goldens remain unchanged. The banner, long-headline, and
populated-feed snapshots are expected to fail on this branch.

Run the reproduction from the repository root:

```sh
JAVA_HOME=$(/usr/libexec/java_home -v 21) ./gradlew --no-daemon \
  :app:testDebugUnitTest :app:verifyPaparazziDebug
```

The workflow is `.github/workflows/visual-regression.yml`. It first runs lint
and assembles the app, then runs the screenshot suite without masking the
expected failure. The Actions artifact `visual-regression-feature-branch`
contains the Paparazzi expected/actual/diff captures, Gradle reports, and
Allure results. This directory also contains committed captures from the local
regression run: expected, actual, and diff PNGs for the light and dark banners,
long headline, large-font headline, and populated feed.

Review the expected and actual images side by side, then inspect the diff image
to identify the changed vertical banner bounds and the affected feed snapshots.
Do not update goldens on this branch. The regression is isolated from the
normal branch; the workflow only reads repository contents and does not commit,
push, merge, or approve pull requests.
