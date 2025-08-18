package com.example.pecori.ui.components

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.pecori.model.MessageDialogType
import com.example.pecori.ui.theme.Orange2
import com.example.pecori.ui.theme.Text6Regular

@Composable
fun MessageDialog(
    dialogType: MessageDialogType, modifier: Modifier = Modifier
) {
    AlertDialog(title = {
        dialogType.title?.let {
            Text(text = stringResource(id = it))
        }
    }, text = {
        dialogType.message?.let {
            Text(text = stringResource(id = it))
        }
        dialogType.messageString?.let {
            Text(text = it)
        }
    }, onDismissRequest = {}, confirmButton = {
        TextButton(onClick = dialogType.onConfirmButtonClick) {
            Text(
                text = stringResource(id = dialogType.positiveButtonText),
                style = Text6Regular,
                color = Orange2
            )
        }
    }, dismissButton = {
        dialogType.negativeButtonText?.let {
            TextButton(onClick = dialogType.onDismissButtonCLick) {
                Text(text = stringResource(id = it), style = Text6Regular, color = Orange2)

            }
        }
    })
}

@Preview
@Composable
fun PreviewMessageDialog() {
    MessageDialog(
        MessageDialogType.ServerErrorDialog()
    )
}