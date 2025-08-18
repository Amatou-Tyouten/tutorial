package com.example.pecori.ui.screen.main.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pecori.ui.components.TopBar
import com.example.pecori.ui.theme.Gray5
import com.example.pecori.ui.theme.PecoriTheme

/**
 * プロフィール画面
 */
@Composable
fun ProfilePage() {
    ProfileTemplate()
}

@Composable
private fun ProfileTemplate() {
    Scaffold(
        topBar = {
            TopBar("プロフィール")
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(Gray5)
        ) {
            Text("ProfileScreen")
        }
    }
}

@Preview
@Composable
private fun ProfileTemplatePreview() {
    PecoriTheme {
        ProfileTemplate()
    }
}
