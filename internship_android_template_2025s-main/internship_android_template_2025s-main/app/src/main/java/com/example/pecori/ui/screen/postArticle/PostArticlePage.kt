package com.example.pecori.ui.screen.postArticle

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pecori.ui.components.TopBarWithBackButton
import com.example.pecori.ui.theme.PecoriTheme

/**
 * 新規記事投稿画面
 */
@Composable
fun PostArticlePage(
    moveToPreviousScreen: () -> Unit,
) {
    PostArticleTemplate(
        moveToPreviousScreen = moveToPreviousScreen
    )
}

@Composable
fun PostArticleTemplate(
    moveToPreviousScreen: () -> Unit,
) {
    Scaffold(
        topBar = { TopBarWithBackButton("新規投稿", onClickBack = moveToPreviousScreen) }
    ) {
        Column(modifier = Modifier.padding(it)) {
            Text("PostArticleScree")
        }
    }
}


@Preview
@Composable
fun PostArticleTemplatePreview() {
    PecoriTheme {
        PostArticleTemplate(
            moveToPreviousScreen = {},
        )
    }
}
