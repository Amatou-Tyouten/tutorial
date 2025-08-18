package com.example.pecori.ui.screen.articleDetail

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.navigation.toRoute
import com.example.pecori.navigation.TopDestination
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class ArticleDetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val articleId = savedStateHandle.toRoute<TopDestination.ArticleDetail>().articleId

    init {
        Log.d("debug", "$articleId")
        // TODO articleIdを使ってAPIから詳細情報を取得する

    }
}