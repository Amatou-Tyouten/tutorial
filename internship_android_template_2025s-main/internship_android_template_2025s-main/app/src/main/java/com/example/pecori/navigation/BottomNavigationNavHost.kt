package com.example.pecori.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pecori.ui.screen.main.announcementList.AnnouncementListPage
import com.example.pecori.ui.screen.main.articleList.ArticleListPage
import com.example.pecori.ui.screen.main.likedArticleList.LikedArticleListPage
import com.example.pecori.ui.screen.main.profile.ProfilePage

@Composable
fun BottomNavigationNavHost(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    moveToArticleDetailScreen: (Int) -> Unit,
) {
    NavHost(
        navController = navController,
        startDestination = MainDestination.ArticleList,
        modifier = Modifier.fillMaxSize(),
    ) {
        composable<MainDestination.ArticleList> {
            ArticleListPage(
                moveToDetailScreen = moveToArticleDetailScreen,
            )
        }

        composable<MainDestination.LikedArticleList> {
            LikedArticleListPage()
        }
        composable<MainDestination.AnnouncementList> {
            AnnouncementListPage()
        }

        composable<MainDestination.Profile> {
            ProfilePage()
        }
    }
}