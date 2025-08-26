package com.example.quickrevision.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.quickrevision.LocalRepos




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(onOpenSubcategory: (Long, String) -> Unit) {

    var showAdd by remember { mutableStateOf(false) }
    val repos = LocalRepos.current
    val vm = remember {
        CategoryVm(repos.first) // manually create the ViewModel
    }

    Scaffold(
        topBar = {
            TopAppBar(title = {Text("Categories")})},
            floatingActionButton = {
                FloatingActionButton(onClick = {showAdd = true}) { Icon( Icons.Default.Add, contentDescription = null)}
            }
    ) { inner ->
        val list by vm.items.collectAsState()
        LazyColumn(contentPadding = inner, modifier = Modifier.fillMaxSize()){
            items(list, key = {it.id}) {
                item ->
                ListItem(
                    headlineContent = {Text(item.name)},
                    modifier = Modifier.clickable { onOpenSubcategory(item.id, item.name)},
                    trailingContent = {
                        IconButton(onClick = {vm.delete(item)}) {Icon(Icons.Default.Delete, contentDescription = "Delete")}
                    }
                )
            }
        }
    }

    if (showAdd) TextEntryDialog(
        title = "New category",
        label="Name",
        confirm = {vm.add(it); showAdd = false},
        dismiss={showAdd = false}
    )
}