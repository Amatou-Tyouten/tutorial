package com.example.pecori.ui.screen.main.likedArticleList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pecori.ui.components.TopBar
import com.example.pecori.ui.theme.Gray5
import com.example.pecori.ui.theme.PecoriTheme

/**
 * 稲記事一覧画面
 */
@Composable
fun LikedArticleListPage() {
    LikedArticleListTemplate()
}

@Composable
private fun LikedArticleListTemplate() {
    Scaffold(
        topBar = {
            TopBar("いいね記事一覧")
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(Gray5)
        ) {
            Text("LikeArticleListScreen")
        }
    }
}

@Preview
@Composable
private fun LikedArticleListTemplatePreview() {
    PecoriTheme {
        LikedArticleListTemplate()
    }
}