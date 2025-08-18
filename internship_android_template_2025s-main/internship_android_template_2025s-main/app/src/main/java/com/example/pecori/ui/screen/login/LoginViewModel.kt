package com.example.pecori.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pecori.api.ApiResult
import com.example.pecori.model.MessageDialogType
import com.example.pecori.repository.AccountRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * ログイン画面に表示する「状態」を保持する
 */
data class LoginUiState(
    val id: String = "aaaaaa", // TODO 自分のユーザIDに変更する
    val password: String = "bbbbbbb", // TODO 自分のパスワードに変更する
    val passwordVisible: Boolean = false,
    val isLoginError: Boolean = false,
    val isLoading: Boolean = false,
    val isError: MessageDialogType? = null,
    val isLoginSuccess: Boolean = false,
) {
    val buttonEnabled: Boolean = id.isNotBlank() && password.isNotBlank()
}

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val accountRepository: AccountRepository
) : ViewModel() {

    // 状態保持
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState

    // LoginViewModelのインスタンス生成時に走る処理
    init {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    // ローカルに保存済みのID/PWがあれば自動入力
                    id = accountRepository.fetchUserId().ifEmpty { it.id },
                    password = accountRepository.fetchPassword().ifEmpty { it.password }
                )
            }
        }
    }

    /** IDの入力欄更新 */
    fun setId(id: String) {
        _uiState.update {
            it.copy(id = id)
        }
    }

    /** IDの入力欄クリア */
    fun clearId() {
        _uiState.update {
            it.copy(id = "")
        }
    }

    /** パスワードの入力欄更新 */
    fun setPassword(pw: String) {
        _uiState.update {
            it.copy(password = pw)
        }
    }

    /** パスワードの表示非表示切り替え */
    fun togglePasswordVisible() {
        _uiState.update {
            it.copy(passwordVisible = it.passwordVisible.not())
        }
    }

    /** ログイン押下時の処理 */
    fun onLoginButtonTapped() {
        // インジケータ表示を通知
        _uiState.update {
            it.copy(isLoading = true)
        }

        // Coroutine起動
        viewModelScope.launch(Dispatchers.IO) {
            val id = _uiState.value.id
            val password = _uiState.value.password

            // ログイン処理実行
            accountRepository.login(loginId = id, password = password)
                .onEach { result ->
                    when (result) {
                        // 通信成功時の処理
                        is ApiResult.Success -> {
                            accountRepository.saveAccount(
                                userId = id,
                                password = password,
                                token = result.value.token
                            )
                            _uiState.update {
                                it.copy(isLoading = false, isLoginSuccess = true)
                            }
                        }

                        is ApiResult.BadRequest -> {
                            _uiState.update {
                                it.copy(isLoading = false, isLoginError = true)
                            }
                        }

                        // 他の通信失敗時の処理
                        // インターンのため、エラーの種類によるハンドリングは省略
                        else -> {
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    isError = MessageDialogType.UnexpectedErrorDialog(
                                        onConfirmButtonClick = {
                                            _uiState.update { state -> state.copy(isError = null) }
                                        })
                                )
                            }
                        }
                    }
                }.launchIn(viewModelScope)
        }
    }
}