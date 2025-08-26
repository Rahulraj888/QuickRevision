package com.example.quickrevision.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.*;
import androidx.compose.ui.unit.dp

@Composable
fun TextEntryDialog(
    title: String,
    initial: String = "",
    label: String,
    confirm: (String) -> Unit,
    dismiss: () -> Unit
) {
    var text by remember { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = dismiss,
        title = { Text(title) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = {text = it},
                label = { Text(label)},
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(enabled = text.isNotBlank(), onClick = { confirm(text.trim()) }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = {dismiss}) {
                Text("Cancel")
            }
        }
    )
}