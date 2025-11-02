package com.example.rickandmorty.ui.component

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.rickandmorty.R

@Composable
fun ErrorScreen(message: String, onRetry: () -> Unit) {
    val openAlertDialog = remember { mutableStateOf(true) }

    if (openAlertDialog.value) {
        AlertDialog(
            onDismissRequest = onRetry,
            title = {
                Text(
                    text = stringResource(id = R.string.error_title),
                    style = MaterialTheme.typography.bodyLarge,
                )
            },
            text = {
                Text(
                    text = message,
                    style = MaterialTheme.typography.labelMedium,
                )
            },
            confirmButton = {
                Button(
                    onClick = onRetry,
                    colors = ButtonColors(
                        containerColor = Color.DarkGray,
                        contentColor = Color.White,
                        disabledContainerColor = Color.DarkGray,
                        disabledContentColor = Color.White,
                    )
                ) {
                    Text(text = stringResource(id = R.string.error_retry))
                }
            },
            containerColor = Color.White,
            titleContentColor = Color.Black,
            textContentColor = Color.DarkGray
        )
    }
}