package com.example.pecori.ui.screen.main.announcementList

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.pecori.ui.components.TopBar
import com.example.pecori.ui.theme.Gray5
import com.example.pecori.ui.theme.PecoriTheme

/**
 * お知らせ一覧画面
 */
@Composable
fun AnnouncementListPage() {
    AnnouncementListTemplate()
}

@Composable
private fun AnnouncementListTemplate() {
    Scaffold(
        topBar = { TopBar(title = "お知らせ一覧") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
                .background(Gray5)
        ) {
            Text("AnnouncementListScree", fontWeight = FontWeight.Medium, fontSize = 18.sp)
        }
    }
}

@Preview
@Composable
private fun AnnouncementListTemplatePreview() {
    PecoriTheme {
        AnnouncementListTemplate()
    }
}