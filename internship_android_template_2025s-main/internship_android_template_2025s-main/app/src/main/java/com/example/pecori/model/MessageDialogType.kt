package com.example.pecori.model

import androidx.annotation.Keep
import com.example.pecori.R
import java.io.Serializable


@Keep
sealed class MessageDialogType : Serializable {
    abstract val title: Int?
    abstract val message: Int?
    abstract val messageString: String?
    abstract val positiveButtonText: Int
    abstract val negativeButtonText: Int?
    abstract val onConfirmButtonClick: () -> Unit
    abstract val onDismissButtonCLick: () -> Unit

    // エラー系

    data class BadRequestDialog(
        override val title: Int? = R.string.bad_request_title,
        override val message: Int? = null,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()

    data class ServerErrorDialog(
        override val title: Int? = R.string.server_error_title,
        override val message: Int? = R.string.server_error_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()

    data class SessionTimeOutDialog(
        override val title: Int? = R.string.session_time_out_title,
        override val message: Int? = R.string.session_time_out_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()

    data class LoginErrorDialog(
        override val title: Int? = R.string.login_error_title,
        override val message: Int? = R.string.login_error_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()

    data class NetworkErrorDialog(
        override val title: Int? = R.string.network_error_title,
        override val message: Int? = R.string.network_error_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()

    data class PayloadTooLargeErrorDialog(
        override val title: Int? = R.string.payload_too_large_title,
        override val message: Int? = R.string.payload_too_large_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.close,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()


    data class UnexpectedErrorDialog(
        override val title: Int? = R.string.unexpected_error_title,
        override val message: Int? = R.string.unexpected_error_message,
        override val messageString: String? = null,
        override val positiveButtonText: Int = R.string.ok,
        override val negativeButtonText: Int? = null,
        override val onConfirmButtonClick: () -> Unit = {},
        override val onDismissButtonCLick: () -> Unit = {},
    ) : MessageDialogType()
}
