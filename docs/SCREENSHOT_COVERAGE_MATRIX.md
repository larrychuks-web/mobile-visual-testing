# Screenshot Coverage Matrix

Status reflects executable evidence in the Android demo only. All 16 Paparazzi tests passed in the latest reported clean run. iOS and cloud columns are proposals, not executed coverage.

| Coverage area | Android Paparazzi | iOS native snapshot | Device/cloud tier | Status |
|---|---|---|---|---|
| Breaking-news banner, light | `breakingNewsBanner_light` | Proposed | Device smoke optional | Verified |
| Breaking-news banner, dark | `breakingNewsBanner_dark` | Proposed | Device smoke optional | Verified |
| Long German breaking headline | `longGermanBreakingHeadline` | Proposed | Optional | Verified |
| Long headline, large font | `breakingNewsBanner_largeFont_longGermanHeadline` at 1.5 font scale | Proposed Dynamic Type | Accessibility/device check | Verified |
| Live ticker | `liveTicker` | Proposed | Optional | Verified |
| Teaser with image | `articleTeaser_withImage` | Proposed | Optional | Verified |
| Teaser without image | `articleTeaser_withoutImage` | Proposed | Optional | Verified |
| Video teaser | `videoTeaser` | Proposed | Optional | Verified |
| Premium teaser, light | `premiumTeaser_light` | Proposed | Interaction test proposed | Verified |
| Premium teaser, dark | `premiumTeaser_dark` | Proposed | Interaction test proposed | Verified |
| Synthetic advertisement | `syntheticAdvertisement` | Proposed | Optional | Verified |
| Offline feed | `offlineFeed` | Proposed | Network behavior proposed | Verified |
| Error feed | `errorFeed` | Proposed | Network behavior proposed | Verified |
| Populated feed | `populatedFeed` | Proposed | Manual Pixel feed launch observed | Verified |
| Loading feed | `loadingFeed` | Proposed | Optional | Verified |
| Empty feed | `emptyFeed` | Proposed | Optional | Verified |
| Broader font scales / Dynamic Type | Current Android test has one 1.5x case | Proposed | Not run | Partial |
| Multiple Android device sizes | Fixed Paparazzi Pixel 5 configuration | n/a | One Pixel 6a manually exercised | Partial |
| iOS device/appearance matrix | n/a | No project/test target | CoreSimulator unavailable | Blocked |
| BrowserStack compatibility | n/a | n/a | No cloud run | Not started |
| Controlled regression capture | 14.dp → 24.dp banner padding; 5/16 screenshot scenarios fail; expected/actual/delta in `docs/visual-regression/` | n/a | n/a | Demonstrated; artifacts illustrative, not approved baseline |
| Post-revert baseline verification | Source reverted to 14.dp; all 16 screenshot scenarios passed `:app:verifyPaparazziDebug` | n/a | n/a | Verified |

Manual Appium evidence means the app was launched and inspected on a physical Pixel 6a / Android 17; it is not an automated Appium Java test.
