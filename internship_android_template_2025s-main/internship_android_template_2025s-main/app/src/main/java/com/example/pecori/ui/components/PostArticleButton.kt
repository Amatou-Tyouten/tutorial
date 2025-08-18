package com.example.pecori.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pecori.R
import com.example.pecori.ui.theme.Orange2

@Composable
fun PostArticleButton(onClick: () -> Unit) {
    FloatingActionButton(
        onClick = onClick,
        shape = CircleShape,
        containerColor = Orange2,
    ) {
        Icon(
            painter = painterResource(R.drawable.btn_fab_icn),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.padding(all = 10.dp),
        )
    }
}

@Preview
@Composable
fun PostArticleButtonPreview() {
    PostArticleButton(
        onClick = { },
    )
}
