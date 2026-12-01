package com.example.newsvisuallab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.activity.compose.setContent
import com.example.newsvisuallab.data.NewsRepositoryProvider
import com.example.newsvisuallab.ui.NewsFeedScreen
import com.example.newsvisuallab.ui.NewsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
        )
        val feed = NewsRepositoryProvider.create(this).loadFeed()
        setContent {
            NewsTheme {
                NewsFeedScreen(state = feed)
            }
        }
    }
}
