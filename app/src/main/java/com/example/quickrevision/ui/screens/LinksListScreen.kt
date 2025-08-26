package com.example.quickrevision.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.quickrevision.LocalRepos
import com.example.quickrevision.util.openUrl

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LinksListScreen(subcategoryId: Long, subcategoryName: String) {
    val repos = LocalRepos.current
    val vm = remember {
        LinkVm(repos.third, subcategoryId)
    }

    var showAdd by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopAppBar(title = {Text(subcategoryName)}) },
        floatingActionButton = {
            FloatingActionButton(onClick = {showAdd = true}) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { inner ->
        val list by vm.items.collectAsState()
        val ctx = LocalContext.current
        LazyColumn(contentPadding = inner, modifier = Modifier.fillMaxSize()) {
            items(list, key = { it.id }) { item ->
                ListItem(
                    headlineContent = { Text(item.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    supportingContent = { Text(item.url, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 4.dp),
                    trailingContent = {
                        Row {
                            TextButton(onClick = { openUrl(ctx, item.url) }) { Text("Open") }
                            IconButton(onClick = { vm.delete(item) }) { Icon(Icons.Default.Delete, contentDescription = "Delete") }
                        }
                    }
                )
                Divider()
            }
        }
    }

    if (showAdd) LinkEntryDialog(
        title = "New link",
        initialTitle = "",
        initialUrl = "https://",
        confirm = { t, u -> vm.add(t, u); showAdd = false },
        dismiss = { showAdd = false }
    )
}