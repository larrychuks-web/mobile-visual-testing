package com.example.newsvisuallab.data

import android.content.Context

object NewsRepositoryProvider {
    fun create(context: Context): NewsRepository = OfflineNewsRepository()
}
