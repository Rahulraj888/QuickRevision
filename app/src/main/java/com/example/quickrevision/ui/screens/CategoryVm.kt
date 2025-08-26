package com.example.quickrevision.ui.screens

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quickrevision.LocalRepos
import com.example.quickrevision.data.Category
import com.example.quickrevision.data.CategoryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CategoryVm(private val repo: CategoryRepository): ViewModel() {

    val items = repo.observeAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(name: String) = viewModelScope.launch {
        repo.insert(Category(name=name))
    }

    fun delete(category: Category) = viewModelScope.launch {
        repo.delete(category)
    }
}