package com.example.pecori.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.pecori.R
import com.example.pecori.ui.theme.Gray1
import com.example.pecori.ui.theme.Gray3
import com.example.pecori.ui.theme.Gray5
import com.example.pecori.ui.theme.Orange2
import com.example.pecori.ui.theme.PecoriTheme
import com.example.pecori.ui.theme.Text2Regular
import com.example.pecori.ui.theme.White1

@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    var isFocused by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .background(White1)
            .fillMaxWidth()
    ) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .padding(12.dp)
                    .onFocusChanged { focusState ->
                        isFocused = focusState.isFocused
                    },
            placeholder = {
                Text(
                    text = "コメントで検索",
                    style = Text2Regular,
                    color = Gray3,
                )
            },
            leadingIcon =
                if (!isFocused) {
                    {
                        Icon(
                            painter = painterResource(R.drawable.icn_search),
                            contentDescription = null,
                            tint = Color.Unspecified,
                            modifier =
                                Modifier
                                    .padding(start = 12.dp)
                                    .size(24.dp),
                        )
                    }
                } else {
                    null
                },
            trailingIcon =
                if (query.isNotEmpty()) {
                    {
                        IconButton(
                            onClick = { onQueryChange("") },
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.icn_delete),
                                contentDescription = null,
                                tint = Color.Unspecified,
                            )
                        }
                    }
                } else {
                    null
                },
            shape = RoundedCornerShape(100),
            singleLine = true,
            keyboardOptions =
                KeyboardOptions.Default.copy(
                    imeAction = ImeAction.Search,
                ),
            keyboardActions =
                KeyboardActions(
                    onSearch = {
                        onSearch()
                        keyboardController?.hide()
                    },
                ),
            colors =
                OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Orange2,
                    unfocusedBorderColor = Gray5,
                    focusedTextColor = Gray1,
                    unfocusedTextColor = Gray3,
                    focusedContainerColor = White1,
                    unfocusedContainerColor = Gray5,
                ),
        )
    }
}

@Preview
@Composable
fun PreviewPecoriSearchBar() {
    PecoriTheme {
        SearchBar(
            query = "",
            onQueryChange = {},
            onSearch = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
