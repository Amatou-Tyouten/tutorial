package com.example.pecori.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.example.pecori.R
import com.example.pecori.ui.theme.Gray3
import com.example.pecori.ui.theme.Orange2
import com.example.pecori.ui.theme.Red1
import com.example.pecori.ui.theme.Text2Regular
import com.example.pecori.ui.theme.Text3Bold
import com.example.pecori.ui.theme.Text6Regular
import com.example.pecori.ui.theme.White1

@Composable
fun InputFormA(
    value: String,
    labelText: String,
    isError: Boolean = false,
    supportingText: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTrailingIconClick: () -> Unit,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        label = {
            Text(text = labelText, style = Text3Bold)
        },
        isError = isError,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Orange2, unfocusedBorderColor = Gray3
        ),
        textStyle = Text2Regular,
        supportingText = { Text(text = supportingText, style = Text6Regular) },
        trailingIcon = {
            if (isError) {
                Icon(painterResource(R.drawable.icn_error), "error", tint = Red1)
            } else {
                if (value.isNotBlank()) {
                    Icon(
                        painterResource(
                            R.drawable.delete
                        ),
                        contentDescription = "",
                        modifier = Modifier.clickable { onTrailingIconClick() },
                        tint = Gray3
                    )
                }
            }
        },
        keyboardActions = keyboardActions,
        keyboardOptions = keyboardOptions,
        singleLine = true,
        onValueChange = onValueChange,
        modifier = modifier,
    )
}

@Preview
@Composable
fun PreviewInputForm() {
    Box(Modifier.background(White1)) {
        InputFormA(
            value = "preview",
            labelText = "ID",
            supportingText = "半角英数1~15字以内",
            onTrailingIconClick = {},
            onValueChange = {},
        )
    }
}

@Composable
fun InputFormB(
    value: String,
    passwordVisible: Boolean,
    labelText: String,
    isError: Boolean = false,
    supportingText: String,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    onTrailingIconClick: () -> Unit,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        label = {
            Text(text = labelText, style = Text3Bold)
        },
        isError = isError,
        textStyle = Text2Regular,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Orange2, unfocusedBorderColor = Gray3
        ),
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        supportingText = { Text(text = supportingText, style = Text6Regular) },
        trailingIcon = {
            if (isError) {
                Icon(painterResource(R.drawable.icn_error), "error", tint = Red1)
            } else {
                Icon(
                    painterResource(if (passwordVisible) R.drawable.icn_view_on else R.drawable.icn_view_off),
                    contentDescription = "",
                    modifier = Modifier.clickable { onTrailingIconClick() },
                    tint = if (passwordVisible) Orange2 else Gray3
                )
            }
        },
        singleLine = true,
        keyboardActions = keyboardActions,
        keyboardOptions = keyboardOptions,
        onValueChange = onValueChange,
        modifier = modifier,
    )
}

@Preview
@Composable
fun PreviewPwInputForm() {
    Box(Modifier.background(Color.White)) {
        InputFormB(
            value = "preview",
            labelText = "PW",
            passwordVisible = false,
            supportingText = "半角英数1~15字以内",
            onTrailingIconClick = {},
            onValueChange = {},
        )
    }
}