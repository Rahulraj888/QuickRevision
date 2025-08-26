package com.example.quickrevision.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun LinkEntryDialog(
    title: String,
    initialTitle: String = "",
    initialUrl: String = "https://",
    confirm: (String, String) -> Unit,
    dismiss: () -> Unit
) {
    var t by remember { mutableStateOf(initialTitle) }
    var u by remember { mutableStateOf(initialUrl) }

    AlertDialog(
        onDismissRequest = dismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement= Arrangement.spacedBy(12.dp))  {
                OutlinedTextField(
                    value = t,
                    onValueChange = {t=it},
                    label={Text("Display name")},
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(value = u,
                    onValueChange = { u = it },
                    label = { Text("URL") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            val valid = t.isNotBlank() && u.startsWith("http") && u.length > 10
            TextButton(enabled = valid, onClick = {confirm(t.trim(), u.trim())}) {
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