package com.example.pecori.ui.screen.main.articleList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pecori.ui.components.SearchBar
import com.example.pecori.ui.components.TopBar
import com.example.pecori.ui.theme.Gray5
import com.example.pecori.ui.theme.PecoriTheme

/**
 * 記事一覧画面
 */
@Composable
fun ArticleListPage(
    viewModel: ArticleListViewModel = hiltViewModel(),
    moveToDetailScreen: (Int) -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ArticleListTemplate(
        searchQuery = uiState.searchQuery,
        onSearchQueryChange = viewModel::onSearchQueryChanged,
        moveToDetailScreen = moveToDetailScreen,
    )
}


/**
 * レイアウト部分
 *
 * @param searchQuery 検索欄の入力値
 * @param onSearchQueryChange 検索欄の入力値が変更した際の処理
 * @param moveToDetailScreen 記事をタップして記事詳細画面へ遷移する処理
 *
 * TODO 内容を実装する
 */
@Composable
private fun ArticleListTemplate(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    moveToDetailScreen: (Int) -> Unit,
) {
    Scaffold(
        topBar = {
            TopBar("記事一覧")
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Gray5)
        ) {
            SearchBar(
                query = searchQuery,
                onQueryChange = onSearchQueryChange,
                onSearch = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(elevation = 2.dp),
            )
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // TODO 記事一覧用のカードを表示

            }
        }
    }
}

@Preview
@Composable
private fun ArticleListTemplatePreview() {
    PecoriTheme {
        ArticleListTemplate(
            searchQuery = "",
            onSearchQueryChange = {},
            moveToDetailScreen = {},
        )
    }
}