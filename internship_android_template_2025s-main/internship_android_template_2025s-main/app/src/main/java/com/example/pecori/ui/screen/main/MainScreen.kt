package com.example.pecori.ui.screen.main

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.rememberNavController
import com.example.pecori.navigation.BottomNavigationNavHost
import com.example.pecori.ui.components.PecoriBottomNavigation
import com.example.pecori.ui.components.PostArticleButton

/**
 * BottomNavigationのある画面に利用するMain画面
 */
@Composable
fun MainScreen(
    moveToPostArticleScreen: () -> Unit,
    moveToArticleDetailScreen: (Int) -> Unit,
) {
    // BottomNavigation内の移動を管理するNavController
    val mainNavController = rememberNavController()

    Scaffold(
        floatingActionButton = {
            PostArticleButton(
                onClick = moveToPostArticleScreen
            )
        },
        bottomBar = {
            PecoriBottomNavigation(
                navController = mainNavController
            ) { destination ->
                mainNavController.navigate(destination) {
                    popUpTo(mainNavController.graph.findStartDestination().id) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            }
        }
    ) { innerPadding ->
        BottomNavigationNavHost(
            navController = mainNavController,
            modifier = Modifier.padding(innerPadding),
            moveToArticleDetailScreen = moveToArticleDetailScreen
        )
    }
}