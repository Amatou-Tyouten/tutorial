package com.example.pecori.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pecori.R
import com.example.pecori.ui.theme.Orange2
import com.example.pecori.ui.theme.PecoriTheme
import com.example.pecori.ui.theme.Text1Bold
import com.example.pecori.ui.theme.White1

/**
 * タイトルのみのTopBar
 */
@Composable
fun TopBar(
    title: String,
) {
    AppBar(
        title = {
            Text(
                text = title,
                style = Text1Bold,
                fontSize = 18.sp
            )
        },
    )
}

/**
 * 戻るボタン付きのTopBar
 */
@Composable
fun TopBarWithBackButton(
    title: String,
    onClickBack: () -> Unit,
) {
    AppBar(
        title = {
            Text(
                text = title,
                style = Text1Bold,
                fontSize = 18.sp
            )
        },
        navigationIcon = {
            IconButton(onClick = onClickBack) {
                Icon(
                    painter = painterResource(R.drawable.icn_arrow_back),
                    contentDescription = null,
                    tint = White1,
                )
            }
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AppBar(
    title: @Composable () -> Unit,
    navigationIcon: @Composable () -> Unit = {},
    action: @Composable RowScope.() -> Unit = {},
) {
    Surface(shadowElevation = 4.dp) {
        TopAppBar(
            title = title,
            navigationIcon = navigationIcon,
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Orange2,
                navigationIconContentColor = White1,
                titleContentColor = White1,
            ),
            actions = action
        )
    }
}


@Preview
@Composable
private fun AppbarPreview() {
    PecoriTheme {
        TopBar(
            title = "Backボタン付き",
        )
    }
}


@Preview
@Composable
private fun AppbarPreview_Back() {
    PecoriTheme {
        TopBarWithBackButton(
            title = "Backボタン付き",
            onClickBack = {}
        )
    }
}
