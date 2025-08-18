package com.example.pecori.ui.screen.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.pecori.R
import com.example.pecori.ui.components.CenterProgressIndicator
import com.example.pecori.ui.components.InputFormA
import com.example.pecori.ui.components.InputFormB
import com.example.pecori.ui.components.MessageDialog
import com.example.pecori.ui.components.PrimaryButton
import com.example.pecori.ui.components.TopBar
import com.example.pecori.ui.theme.Orange1
import com.example.pecori.ui.theme.Red1
import com.example.pecori.ui.theme.Text4Regular
import com.example.pecori.ui.theme.Text6Regular

/**
 * ログイン画面
 */
@Composable
fun LoginPage(
    viewModel: LoginViewModel = hiltViewModel(),
    moveNextScreen: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.isLoginSuccess) {
        LaunchedEffect(Unit) {
            // ログイン成功時画面遷移
            moveNextScreen()
        }
    }

    LoginTemplate(
        id = uiState.id,
        pw = uiState.password,
        isError = uiState.isLoginError,
        passwordVisible = uiState.passwordVisible,
        buttonEnabled = uiState.buttonEnabled,
        onIdValueChange = { viewModel.setId(it) },
        onIdTrailingIconClick = { viewModel.clearId() },
        onPwValueChange = { viewModel.setPassword(it) },
        onPwTrailingIconClick = { viewModel.togglePasswordVisible() },
        onLoginButtonClick = { viewModel.onLoginButtonTapped() },
    )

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

// ログイン画面のレイアウト
@Composable
private fun LoginTemplate(
    isError: Boolean = false,
    id: String,
    pw: String,
    passwordVisible: Boolean,
    buttonEnabled: Boolean,
    onIdValueChange: (String) -> Unit,
    onIdTrailingIconClick: () -> Unit,
    onPwValueChange: (String) -> Unit,
    onPwTrailingIconClick: () -> Unit,
    onLoginButtonClick: () -> Unit,
) {
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = { TopBar(title = stringResource(R.string.login_screen_title)) }
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .padding(horizontal = 28.dp)
        ) {
            Spacer(modifier = Modifier.height(32.dp))

            // 画面上部のロゴ
            Image(painter = painterResource(id = R.drawable.logo_org), contentDescription = "")

            if (isError) {
                // ID/PWが違ったときに表示するエラー文言
                Column {
                    Spacer(modifier = Modifier.padding(top = 20.dp))
                    Text(
                        text = stringResource(id = R.string.login_screen_error_message),
                        color = Red1,
                        style = Text6Regular
                    )
                }
            }

            Spacer(modifier = Modifier.padding(top = 30.dp))

            // ID入力欄
            InputFormA(
                value = id,
                labelText = stringResource(id = R.string.login_screen_input_form_id_label),
                isError = isError,
                supportingText = stringResource(id = R.string.login_screen_input_form_id_supporting_text),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email, imeAction = ImeAction.Next
                ),
                keyboardActions = KeyboardActions {
                    focusManager.moveFocus(FocusDirection.Down)
                },
                onTrailingIconClick = onIdTrailingIconClick,
                onValueChange = onIdValueChange,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            // パスワード入力欄
            InputFormB(
                value = pw,
                labelText = stringResource(id = R.string.login_screen_input_form_pw_label),
                isError = isError,
                passwordVisible = passwordVisible,
                supportingText = stringResource(id = R.string.login_screen_input_form_pw_supporting_text),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Password, imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions {
                    focusManager.clearFocus()
                },
                onTrailingIconClick = onPwTrailingIconClick,
                onValueChange = onPwValueChange,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(24.dp))

            // ログインボタン
            PrimaryButton(
                text = stringResource(id = R.string.login_screen_button_title),
                enabled = buttonEnabled,
                onClick = onLoginButtonClick
            )

            Spacer(modifier = Modifier.height(24.dp))

            // IDを忘れた場合
            TextButton(onClick = {}) {
                Text(
                    text = stringResource(id = R.string.login_screen_forget_id_pw_button_title),
                    style = Text4Regular,
                    color = Orange1
                )
            }

            // 会員登録する
            TextButton(onClick = {}) {
                Text(
                    text = stringResource(id = R.string.login_screen_register_button_title),
                    style = Text4Regular,
                    color = Orange1
                )
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Preview
@Composable
fun PreviewLoginContent() {
    LoginTemplate(
        id = "aaaa",
        pw = "bbbb",
        isError = false,
        passwordVisible = true,
        buttonEnabled = true,
        onIdValueChange = { },
        onIdTrailingIconClick = { },
        onPwValueChange = { },
        onPwTrailingIconClick = { },
        onLoginButtonClick = { },
    )
}