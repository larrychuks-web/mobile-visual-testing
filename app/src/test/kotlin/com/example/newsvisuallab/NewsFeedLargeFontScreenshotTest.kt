package com.example.newsvisuallab

import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.example.newsvisuallab.data.FeedUiState
import com.example.newsvisuallab.data.FixtureNewsRepository
import com.example.newsvisuallab.ui.BreakingBannerComponent
import org.junit.Rule
import org.junit.Test

class NewsFeedLargeFontScreenshotTest {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5.copy(
            fontScale = 1.5f,
            locale = "de-rDE",
        ),
        theme = "android:Theme.Material.Light.NoActionBar",
        maxPercentDifference = 0.0,
        showSystemUi = false,
    )

    @Test
    fun breakingNewsBanner_largeFont_longGermanHeadline() {
        val state = FixtureNewsRepository(
            paparazzi.context,
            "long_german_headline.json",
        ).loadFeed() as FeedUiState.Content

        paparazzi.snapshot {
            BreakingBannerComponent(news = requireNotNull(state.breaking))
        }
    }
}
