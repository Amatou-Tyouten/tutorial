package com.example.pecori.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pecori.R
import com.example.pecori.navigation.MainDestination
import com.example.pecori.ui.theme.Gray3
import com.example.pecori.ui.theme.Green1
import com.example.pecori.ui.theme.White1

@Composable
fun PecoriBottomNavigation(
    navController: NavController,
    onDestinationChange: (MainDestination) -> Unit,
) {
    val tabItem = listOf(
        ScreenTab.ArticleList,
        ScreenTab.LikedArticleList,
        ScreenTab.AnnouncementList,
        ScreenTab.Profile,
    )

    NavigationBar(containerColor = White1) {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination

        tabItem.forEach { item ->
            val isSelected =
                currentDestination?.hierarchy?.any {
                    it.route?.split(".")?.last() == "${item.routeDestinations}"
                } == true
            NavigationBarItem(
                icon = {
                    if (isSelected) {
                        Icon(
                            painter = painterResource(id = item.tabOnIconResourceId),
                            contentDescription = "",
                            tint = Color.Unspecified
                        )
                    } else {
                        Icon(
                            painter = painterResource(id = item.tabOffIconResourceId),
                            contentDescription = "",
                            tint = Color.Unspecified
                        )
                    }
                },
                label = {
                    if (isSelected) {
                        Text(
                            text = stringResource(id = item.tabTextResourceId),
                            color = Green1
                        )
                    } else {
                        Text(text = stringResource(id = item.tabTextResourceId), color = Gray3)
                    }
                },
                selected = isSelected,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Green1,
                    unselectedIconColor = Gray3,
                    selectedTextColor = Green1,
                    unselectedTextColor = Gray3,
                    indicatorColor = Color.Transparent,
                ),
                onClick = {
                    onDestinationChange(item.routeDestinations)
                }
            )
        }
    }
}

@Preview
@Composable
fun PreviewPecoriBottomNavigation() {
    val navController = rememberNavController()
    PecoriBottomNavigation(navController = navController, onDestinationChange = {})
}


sealed class ScreenTab(
    val routeDestinations: MainDestination,
    @StringRes val tabTextResourceId: Int,
    @DrawableRes val tabOnIconResourceId: Int,
    @DrawableRes val tabOffIconResourceId: Int,
) {
    data object ArticleList :
        ScreenTab(
            MainDestination.ArticleList,
            R.string.article_list_screen_title,
            R.drawable.icn_tab_on_home,
            R.drawable.icn_tab_off_home
        )

    data object LikedArticleList :
        ScreenTab(
            MainDestination.LikedArticleList,
            R.string.like_article_list_screen_title,
            R.drawable.icn_tab_on_like,
            R.drawable.icn_tab_off_like
        )

    data object AnnouncementList :
        ScreenTab(
            MainDestination.AnnouncementList,
            R.string.notice_list_screen_title,
            R.drawable.icn_tab_on_notice,
            R.drawable.icn_tab_off_notice
        )

    data object Profile :
        ScreenTab(
            MainDestination.Profile,
            R.string.profile_screen_title,
            R.drawable.icn_tab_on_profile,
            R.drawable.icn_tab_off_profile
        )
}

