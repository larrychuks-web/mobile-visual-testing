package com.example.newsvisuallab

import com.example.newsvisuallab.data.NewsFeedFixture
import com.example.newsvisuallab.data.toUiState
import org.junit.Assert.assertThrows
import org.junit.Test

class NewsModelsTest {
    @Test
    fun unsupportedFixtureStateFailsFast() {
        assertThrows(IllegalArgumentException::class.java) {
            NewsFeedFixture(state = "publshed").toUiState()
        }
    }
}
