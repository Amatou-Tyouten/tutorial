package com.example.pecori.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pecori.ui.theme.Gray3
import com.example.pecori.ui.theme.Orange2
import com.example.pecori.ui.theme.Text4Bold
import com.example.pecori.ui.theme.White1


@Composable
fun PrimaryButton(text: String, enabled: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .height(44.dp)
            .fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(
            containerColor = Orange2,
            disabledContainerColor = Gray3
        ),
        enabled = enabled
    ) {
        Text(text = text, color = White1, style = Text4Bold)
    }
}

@Preview
@Composable
fun PreviewPrimaryButton() {
    PrimaryButton(text = "プレビュー", enabled = false) {}
}