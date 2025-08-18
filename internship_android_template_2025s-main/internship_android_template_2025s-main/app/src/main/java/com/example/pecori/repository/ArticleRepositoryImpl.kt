package com.example.pecori.repository

import com.example.pecori.api.PecoriAPI
import com.example.pecori.datastore.AccountDataStore

class ArticleRepositoryImpl(
    private val api: PecoriAPI,
    private val dataStore: AccountDataStore,
) : ArticleRepository {
    // TODO 記事一覧取得APIの呼び出しを実装する

}