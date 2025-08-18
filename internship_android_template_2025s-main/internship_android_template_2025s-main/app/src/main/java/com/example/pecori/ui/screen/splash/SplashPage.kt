package com.example.pecori.ui.screen.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pecori.R
import com.example.pecori.navigation.TopDestination
import com.example.pecori.ui.components.CenterProgressIndicator
import com.example.pecori.ui.components.MessageDialog
import com.example.pecori.ui.theme.Orange2

/**
 * スプラッシュ画面
 */
@Composable
fun SplashPage(
    splashViewModel: SplashViewModel = hiltViewModel(),
    moveToLoginScreen: () -> Unit,
    moveToMainTabScreen: () -> Unit,
) {
    val uiState by splashViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.nextDestination) {
        // 画面遷移
        uiState.nextDestination?.let {
            when (it) {
                TopDestination.Login -> moveToLoginScreen()
                TopDestination.MainScreen -> moveToMainTabScreen()
                else -> {}
            }
        }
    }

    SplashTemplate()

    if (uiState.isLoading) {
        // 通信中に表示するインジケーター
        CenterProgressIndicator(modifier = Modifier.padding(top = 70.dp))
    }

    uiState.isError?.let {
        // エラーダイアログ
        MessageDialog(
            dialogType = it
        )
    }
}


@Composable
private fun SplashTemplate(modifier: Modifier = Modifier) {
    Box(
        modifier
            .fillMaxSize()
            .background(color = Orange2)
            .wrapContentSize(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            modifier = Modifier
                .width(284.dp)
                .height(72.dp),
            painter = painterResource(R.drawable.logo_wht),
            contentDescription = null,
        )
    }
}

@Preview
@Composable
fun PreviewLogo() {
    SplashTemplate()
}
