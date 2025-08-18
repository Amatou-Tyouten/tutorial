package com.example.pecori.ui.screen.articleDetail

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.pecori.ui.components.TopBarWithBackButton

/**
 * 記事詳細画面
 */
@Composable
fun ArticleDetailPage(
    moveToPreviousScreen: () -> Unit,
    viewModel: ArticleDetailViewModel = hiltViewModel()
) {
    Scaffold(
        topBar = { TopBarWithBackButton("記事詳細", onClickBack = moveToPreviousScreen) }
    ) {
        Column(modifier = Modifier.padding(it)) {
            Text("ArticleDetailScree")
        }
    }
}