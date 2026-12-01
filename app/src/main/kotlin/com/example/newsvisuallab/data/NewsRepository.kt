package com.example.newsvisuallab.data

import android.content.Context
import com.google.gson.Gson

interface NewsRepository {
    fun loadFeed(): FeedUiState
}

class FixtureNewsRepository(
    private val context: Context,
    private val fixtureName: String,
) : NewsRepository {
    override fun loadFeed(): FeedUiState = context.assets
        .open("fixtures/$fixtureName")
        .bufferedReader()
        .use { Gson().fromJson(it, NewsFeedFixture::class.java).toUiState() }
}

class OfflineNewsRepository : NewsRepository {
    override fun loadFeed(): FeedUiState = FeedUiState.Offline(
        message = "Verbinde dich mit dem Internet, um die neuesten Nachrichten zu laden.",
    )
}
