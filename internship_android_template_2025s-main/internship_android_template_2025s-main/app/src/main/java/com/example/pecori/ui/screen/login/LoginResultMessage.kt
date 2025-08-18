package com.example.pecori.ui.screen.login

import android.content.Context
import androidx.annotation.StringRes
import com.example.pecori.R
import com.example.pecori.model.Token

sealed class LoginResultMessage(
    @StringRes val text: Int,
) {
    open fun createMessage(context: Context): String = ""

    data class Success(val token: Token) : LoginResultMessage(R.string.login_success) {
        override fun createMessage(context: Context): String = context.getString(text, token.value)
    }

    data class Failure(val throwable: Throwable) : LoginResultMessage(R.string.login_failure) {
        override fun createMessage(context: Context): String = context.getString(text, throwable.message)
    }
}
