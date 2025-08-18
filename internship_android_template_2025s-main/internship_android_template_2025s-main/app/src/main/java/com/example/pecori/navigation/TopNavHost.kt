package com.example.pecori.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pecori.ui.screen.articleDetail.ArticleDetailPage
import com.example.pecori.ui.screen.login.LoginPage
import com.example.pecori.ui.screen.main.MainScreen
import com.example.pecori.ui.screen.postArticle.PostArticlePage
import com.example.pecori.ui.screen.splash.SplashPage
import com.example.pecori.ui.theme.Orange2

@Composable
fun TopNavHost(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = TopDestination.Splash,
        modifier = Modifier
            .fillMaxSize()
            .background(Orange2)
            .statusBarsPadding(),
    ) {
        composable<TopDestination.Splash> {
            SplashPage(
                moveToLoginScreen = {
                    navController.navigate(TopDestination.Login) {
                        popUpTo(TopDestination.Splash) {
                            inclusive = true
                        }
                    }
                },
                moveToMainTabScreen = {
                    navController.navigate(TopDestination.MainScreen) {
                        popUpTo(TopDestination.Splash) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<TopDestination.Login> {
            LoginPage(
                moveNextScreen = {
                    navController.navigate(TopDestination.MainScreen) {
                        popUpTo(TopDestination.Login) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<TopDestination.MainScreen> {
            MainScreen(
                moveToPostArticleScreen = {
                    navController.navigate(TopDestination.PostArticle)
                },
                moveToArticleDetailScreen = { articleId ->
                    navController.navigate(TopDestination.ArticleDetail(articleId))
                }
            )
        }

        composable<TopDestination.ArticleDetail> {
            ArticleDetailPage(
                moveToPreviousScreen = {
                    navController.navigateUp()
                }
            )
        }

        composable<TopDestination.PostArticle> {
            PostArticlePage(
                moveToPreviousScreen = {
                    navController.navigateUp()
                }
            )
        }
    }
}
