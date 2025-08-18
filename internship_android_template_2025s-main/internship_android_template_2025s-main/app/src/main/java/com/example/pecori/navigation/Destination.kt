package com.example.pecori.navigation

import kotlinx.serialization.Serializable

/** ログイン画面までの画面 */
@Serializable
sealed class TopDestination {

    @Serializable
    data object Splash : TopDestination()

    @Serializable
    data object Login : TopDestination()

    @Serializable
    data object MainScreen : TopDestination()

    @Serializable
    data class ArticleDetail(val articleId: Int) : TopDestination()

    @Serializable
    data object PostArticle : TopDestination()
}


/** 記事一覧などタブのある画面 */
@Serializable
sealed class MainDestination {

    @Serializable
    data object ArticleList : MainDestination()

    @Serializable
    data object LikedArticleList : MainDestination()

    @Serializable
    data object AnnouncementList : MainDestination()

    @Serializable
    data object Profile : MainDestination()
}