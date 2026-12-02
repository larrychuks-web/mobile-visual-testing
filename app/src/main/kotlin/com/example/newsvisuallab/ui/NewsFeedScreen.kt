package com.example.newsvisuallab.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.newsvisuallab.data.BreakingNews
import com.example.newsvisuallab.data.FeedUiState
import com.example.newsvisuallab.data.NewsArticle
import com.example.newsvisuallab.data.TickerItem

@Composable
fun NewsFeedScreen(
    state: FeedUiState,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        Masthead()
        when (state) {
            FeedUiState.Loading -> LoadingFeedState(Modifier.weight(1f))
            FeedUiState.Empty -> EmptyFeedState(Modifier.weight(1f))
            is FeedUiState.Offline -> FeedMessageState(
                title = "Du bist offline",
                message = state.message,
                marker = "⌁",
                modifier = Modifier.weight(1f),
            )
            is FeedUiState.Error -> FeedMessageState(
                title = "Nachrichten nicht verfügbar",
                message = state.message,
                marker = "!",
                modifier = Modifier.weight(1f),
            )
            is FeedUiState.Content -> PopulatedFeed(state)
        }
    }
}

@Composable
private fun Masthead() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 20.dp, vertical = 14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "MORGEN",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 25.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 1.8.sp,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "DIENSTAG · 08:42",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.7.sp,
            )
        }
        Spacer(Modifier.height(7.dp))
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(MaterialTheme.colorScheme.outlineVariant),
        )
    }
}

@Composable
private fun PopulatedFeed(state: FeedUiState.Content) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        if (state.breaking != null) BreakingNewsBanner(state.breaking)
        if (state.tickerItems.isNotEmpty()) LiveTicker(state.tickerItems)
        state.articles.forEach { article ->
            when (article.kind.lowercase()) {
                "video" -> VideoTeaser(article)
                "ad" -> AdvertisementCard(article)
                "premium" -> PremiumArticleTeaser(article)
                else -> ArticleTeaser(article)
            }
        }
    }
}

@Composable
fun BreakingNewsBanner(
    news: BreakingNews,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.primary)
            .padding(horizontal = 16.dp, vertical = 24.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.onPrimary),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "EILMELDUNG",
                color = MaterialTheme.colorScheme.onPrimary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.1.sp,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = news.publishedAt,
                color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.88f),
                fontSize = 11.sp,
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = news.headline,
            color = MaterialTheme.colorScheme.onPrimary,
            fontSize = 19.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Composable
fun LiveTicker(
    items: List<TickerItem>,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(horizontal = 13.dp, vertical = 11.dp),
        verticalArrangement = Arrangement.spacedBy(9.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFD7473C)),
            )
            Spacer(Modifier.width(7.dp))
            Text(
                text = "LIVE",
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                fontSize = 11.sp,
                letterSpacing = 0.8.sp,
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "DIE LAGE IM ÜBERBLICK",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 10.sp,
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.45.sp,
            )
        }
        items.take(2).forEachIndexed { index, item ->
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = item.publishedAt,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 11.sp,
                    modifier = Modifier.width(48.dp),
                )
                Text(
                    text = item.headline,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp,
                    lineHeight = 17.sp,
                    fontWeight = if (index == 0) FontWeight.SemiBold else FontWeight.Normal,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

@Composable
fun ArticleTeaser(
    article: NewsArticle,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(12.dp),
    ) {
        if (article.imageStyle != null) {
            ArticleThumbnail(
                style = article.imageStyle,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(164.dp)
                    .clip(RoundedCornerShape(8.dp)),
            )
            Spacer(Modifier.height(11.dp))
        }
        ArticleMetadata(category = article.category, publishedAt = article.publishedAt)
        Spacer(Modifier.height(5.dp))
        Text(
            text = article.headline,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 20.sp,
            lineHeight = 25.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
        if (article.summary.isNotBlank()) {
            Spacer(Modifier.height(5.dp))
            Text(
                text = article.summary,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun VideoTeaser(
    article: NewsArticle,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(12.dp),
    ) {
        Box {
            ArticleThumbnail(
                style = article.imageStyle ?: "studio",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(164.dp)
                    .clip(RoundedCornerShape(8.dp)),
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.72f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = "▶", color = Color.White, fontSize = 18.sp)
            }
            Text(
                text = article.duration,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color.Black.copy(alpha = 0.78f))
                    .padding(horizontal = 7.dp, vertical = 3.dp),
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        Spacer(Modifier.height(10.dp))
        ArticleMetadata(category = "VIDEO · ${article.category}", publishedAt = article.publishedAt)
        Spacer(Modifier.height(5.dp))
        Text(
            text = article.headline,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 19.sp,
            lineHeight = 24.sp,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
fun AdvertisementCard(
    article: NewsArticle,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(14.dp),
    ) {
        Text(
            text = "ANZEIGE",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = article.headline,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = article.summary,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 13.sp,
            lineHeight = 18.sp,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "Mehr erfahren  →",
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
fun PremiumArticleTeaser(
    article: NewsArticle,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
            .padding(14.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "✦",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 13.sp,
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = "PREMIUM",
                color = MaterialTheme.colorScheme.primary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp,
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = article.publishedAt,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 11.sp,
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = article.category.uppercase(),
            color = MaterialTheme.colorScheme.secondary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.65.sp,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = article.headline,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 20.sp,
            lineHeight = 25.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 3,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = article.summary,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 13.sp,
            lineHeight = 18.sp,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
        )
        Spacer(Modifier.height(10.dp))
        Text(
            text = "JETZT LESEN  →",
            color = MaterialTheme.colorScheme.primary,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.65.sp,
        )
    }
}

@Composable
private fun ArticleMetadata(
    category: String,
    publishedAt: String,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = category.uppercase(),
            color = MaterialTheme.colorScheme.primary,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.65.sp,
        )
        Spacer(Modifier.width(7.dp))
        Text("·", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 12.sp)
        Spacer(Modifier.width(7.dp))
        Text(
            text = publishedAt,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 11.sp,
        )
    }
}

@Composable
private fun ArticleThumbnail(
    style: String,
    modifier: Modifier = Modifier,
) {
    val palette = when (style.lowercase()) {
        "harbor" -> listOf(Color(0xFF6FA1B0), Color(0xFF234A60))
        "city" -> listOf(Color(0xFFDBB888), Color(0xFF7C5142))
        "studio" -> listOf(Color(0xFF8796A8), Color(0xFF343E50))
        else -> listOf(Color(0xFF8BA2A0), Color(0xFF405A59))
    }
    Box(
        modifier = modifier.background(Brush.verticalGradient(palette)),
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val horizon = size.height * 0.66f
            drawRect(Color(0xFF243C4B).copy(alpha = 0.55f), topLeft = Offset(0f, horizon))
            drawCircle(
                color = Color(0xFFFFE2A2).copy(alpha = 0.82f),
                radius = size.minDimension * 0.12f,
                center = Offset(size.width * 0.78f, size.height * 0.27f),
            )
            drawRect(
                color = Color(0xFF2C434E).copy(alpha = 0.8f),
                topLeft = Offset(size.width * 0.12f, size.height * 0.46f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.19f, size.height * 0.24f),
            )
            drawRect(
                color = Color(0xFF405C63).copy(alpha = 0.88f),
                topLeft = Offset(size.width * 0.36f, size.height * 0.38f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.18f, size.height * 0.32f),
            )
            drawRect(
                color = Color(0xFF304751).copy(alpha = 0.9f),
                topLeft = Offset(size.width * 0.61f, size.height * 0.5f),
                size = androidx.compose.ui.geometry.Size(size.width * 0.22f, size.height * 0.2f),
            )
        }
        Text(
            text = "MORGEN · BILD DES TAGES",
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(9.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color.Black.copy(alpha = 0.48f))
                .padding(horizontal = 7.dp, vertical = 4.dp),
            color = Color.White,
            fontSize = 9.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.4.sp,
        )
    }
}

@Composable
private fun LoadingFeedState(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(14.dp))
        Text(
            text = "Nachrichten werden geladen",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp,
        )
    }
}

@Composable
private fun EmptyFeedState(modifier: Modifier = Modifier) {
    FeedMessageState(
        title = "Noch keine Nachrichten",
        message = "Schau später wieder vorbei.",
        marker = "—",
        modifier = modifier,
    )
}

@Composable
private fun FeedMessageState(
    title: String,
    message: String,
    marker: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Box(
            modifier = Modifier
                .size(54.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.12f)),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = marker,
                color = MaterialTheme.colorScheme.primary,
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }
        Spacer(Modifier.height(14.dp))
        Text(
            text = title,
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
        )
        Spacer(Modifier.height(5.dp))
        Text(
            text = message,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 14.sp,
            lineHeight = 20.sp,
        )
    }
}

@Composable
fun ArticleComponentScreen(
    article: NewsArticle,
    dark: Boolean = false,
) {
    NewsTheme(dark = dark) {
        Surface(
            modifier = Modifier
                .width(393.dp)
                .background(MaterialTheme.colorScheme.background),
            color = MaterialTheme.colorScheme.background,
        ) {
            when (article.kind.lowercase()) {
                "video" -> VideoTeaser(article, Modifier.padding(16.dp))
                "premium" -> PremiumArticleTeaser(article, Modifier.padding(16.dp))
                "ad" -> AdvertisementCard(article, Modifier.padding(16.dp))
                else -> ArticleTeaser(article, Modifier.padding(16.dp))
            }
        }
    }
}

@Composable
fun BreakingBannerComponent(
    news: BreakingNews,
    dark: Boolean = false,
) {
    NewsTheme(dark = dark) {
        Surface(
            modifier = Modifier.width(393.dp).padding(16.dp),
            color = MaterialTheme.colorScheme.background,
        ) {
            BreakingNewsBanner(news)
        }
    }
}

@Composable
fun TickerComponent(items: List<TickerItem>) {
    NewsTheme {
        Surface(
            modifier = Modifier.width(393.dp).padding(16.dp),
            color = MaterialTheme.colorScheme.background,
        ) {
            LiveTicker(items)
        }
    }
}

@Composable
fun FeedStateComponent(state: FeedUiState) {
    NewsTheme {
        NewsFeedScreen(state)
    }
}
