package com.example.newsvisuallab.data

data class BreakingNews(
    val headline: String,
    val publishedAt: String,
)

data class TickerItem(
    val headline: String,
    val publishedAt: String,
)

data class NewsArticle(
    val id: String = "",
    val category: String = "",
    val headline: String = "",
    val summary: String = "",
    val publishedAt: String = "",
    val imageStyle: String? = null,
    val kind: String = "article",
    val duration: String = "",
)

data class NewsFeedFixture(
    val state: String = "content",
    val message: String = "",
    val breaking: BreakingNews? = null,
    val tickerItems: List<TickerItem> = emptyList(),
    val articles: List<NewsArticle> = emptyList(),
    val article: NewsArticle? = null,
)

sealed interface FeedUiState {
    data object Loading : FeedUiState
    data object Empty : FeedUiState
    data class Offline(val message: String) : FeedUiState
    data class Error(val message: String) : FeedUiState
    data class Content(
        val breaking: BreakingNews? = null,
        val tickerItems: List<TickerItem> = emptyList(),
        val articles: List<NewsArticle> = emptyList(),
    ) : FeedUiState
}

fun NewsFeedFixture.toUiState(): FeedUiState = when (state.lowercase()) {
    "loading" -> FeedUiState.Loading
    "empty" -> FeedUiState.Empty
    "offline" -> FeedUiState.Offline(message)
    "error" -> FeedUiState.Error(message)
    "content" -> FeedUiState.Content(
        breaking = breaking,
        tickerItems = tickerItems,
        articles = articles.ifEmpty { listOfNotNull(article) },
    )
    else -> throw IllegalArgumentException("Unsupported news feed fixture state: '$state'")
}
