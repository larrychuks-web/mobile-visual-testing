package com.example.newsvisuallab

import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import com.example.newsvisuallab.data.FeedUiState
import com.example.newsvisuallab.data.FixtureNewsRepository
import com.example.newsvisuallab.data.NewsArticle
import com.example.newsvisuallab.ui.ArticleComponentScreen
import com.example.newsvisuallab.ui.BreakingBannerComponent
import com.example.newsvisuallab.ui.FeedStateComponent
import com.example.newsvisuallab.ui.TickerComponent
import org.junit.Rule
import org.junit.Test

class NewsFeedScreenshotTest {
    @get:Rule
    val paparazzi = Paparazzi(
        deviceConfig = DeviceConfig.PIXEL_5.copy(
            fontScale = 1f,
            locale = "de-rDE",
        ),
        theme = "android:Theme.Material.Light.NoActionBar",
        maxPercentDifference = 0.0,
        showSystemUi = false,
    )

    @Test
    fun breakingNewsBanner_light() {
        val banner = content("breaking_news").breaking!!
        paparazzi.snapshot {
            BreakingBannerComponent(news = banner)
        }
    }

    @Test
    fun breakingNewsBanner_dark() {
        val banner = content("breaking_news").breaking!!
        paparazzi.snapshot {
            BreakingBannerComponent(news = banner, dark = true)
        }
    }

    @Test
    fun articleTeaser_withImage() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("article_with_image"))
        }
    }

    @Test
    fun articleTeaser_withoutImage() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("article_without_image"))
        }
    }

    @Test
    fun videoTeaser() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("video_teaser"))
        }
    }

    @Test
    fun premiumTeaser_dark() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("premium_article"), dark = true)
        }
    }

    @Test
    fun premiumTeaser_light() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("premium_article"))
        }
    }

    @Test
    fun longGermanBreakingHeadline() {
        paparazzi.snapshot {
            BreakingBannerComponent(news = content("long_german_headline").breaking!!)
        }
    }

    @Test
    fun liveTicker() {
        paparazzi.snapshot {
            TickerComponent(items = content("live_ticker").tickerItems)
        }
    }

    @Test
    fun offlineFeed() {
        paparazzi.snapshot {
            FeedStateComponent(fixture("offline_feed"))
        }
    }

    @Test
    fun errorFeed() {
        paparazzi.snapshot {
            FeedStateComponent(fixture("error_feed"))
        }
    }

    @Test
    fun populatedFeed() {
        paparazzi.snapshot {
            FeedStateComponent(fixture("populated_feed"))
        }
    }

    @Test
    fun loadingFeed() {
        paparazzi.snapshot {
            FeedStateComponent(fixture("loading_feed"))
        }
    }

    @Test
    fun emptyFeed() {
        paparazzi.snapshot {
            FeedStateComponent(fixture("empty_feed"))
        }
    }

    @Test
    fun syntheticAdvertisement() {
        paparazzi.snapshot {
            ArticleComponentScreen(article("advertisement"))
        }
    }

    private fun fixture(name: String): FeedUiState =
        FixtureNewsRepository(paparazzi.context, "$name.json").loadFeed()

    private fun content(name: String): FeedUiState.Content =
        fixture(name) as FeedUiState.Content

    private fun article(name: String): NewsArticle =
        content(name).articles.single()
}
