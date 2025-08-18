package com.example.pecori.ui.screen.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pecori.api.ApiResult
import com.example.pecori.model.MessageDialogType
import com.example.pecori.navigation.TopDestination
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

data class SplashUiState(
    val isLoading: Boolean = true,
    val isError: MessageDialogType? = null,
    val nextDestination: TopDestination? = null
)

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val accountRepository: AccountRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(SplashUiState())
    val uiState: StateFlow<SplashUiState> = _uiState

    init {
        viewModelScope.launch(Dispatchers.IO) {
            // ローカルに保存済みの情報を読み込み
            val savedId = accountRepository.fetchUserId()
            val savedPassword = accountRepository.fetchPassword()

            // アカウント情報が保存されていなければログイン画面へ
            if (savedId.isBlank() || savedPassword.isBlank()) {
                _uiState.update {
                    it.copy(nextDestination = TopDestination.Login)
                }
                return@launch
            }

            // 自動でログイン処理実行
            accountRepository.login(loginId = savedId, password = savedPassword)
                .onEach { result ->
                    when (result) {
                        is ApiResult.Success -> {
                            accountRepository.saveToken(result.value.token)

                            // 自動ログイン成功したら記事一覧画面へ遷移
                            _uiState.update {
                                it.copy(
                                    isLoading = false,
                                    nextDestination = TopDestination.MainScreen
                                )
                            }
                        }

                        else -> {
                            // エラー時はダイアログを表示しログイン画面へ遷移
                            _uiState.update { state ->
                                state.copy(
                                    isError = MessageDialogType.LoginErrorDialog(
                                        onConfirmButtonClick = {
                                            _uiState.update {
                                                it.copy(
                                                    isLoading = false,
                                                    nextDestination = TopDestination.Login
                                                )
                                            }
                                        }
                                    )
                                )
                            }
                        }
                    }
                }.launchIn(viewModelScope)
        }
    }
}
