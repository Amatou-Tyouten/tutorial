package com.example.pecori.ui.screen.main.articleList

import androidx.lifecycle.ViewModel
import com.example.pecori.repository.ArticleRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

/**
 * 画面の状態を保持するデータクラス
 */
data class ArticleUiState(
    val searchQuery: String = "",
    val articleList: List<Unit> = listOf(), // TODO 適切な型を指定する, listOf()の中でインスタンスを複数作る
)

/**
 * ロジック実装やデータ保持を行うViewModel
 *
 * ※Composeはレイアウトのみ担当し、ViewModelはそれ以外を担当する
 */
@HiltViewModel
class ArticleListViewModel @Inject constructor(
    private val articleRepository: ArticleRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(ArticleUiState())
    val uiState: StateFlow<ArticleUiState> = _uiState

    // 検索欄の入力状態を更新する
    fun onSearchQueryChanged(query: String) {
        _uiState.update {
            it.copy(searchQuery = query)
        }
    }

    // TODO 記事一覧画面に必要な処理を実装する

}