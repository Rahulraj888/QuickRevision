package com.example.quickrevision.ui.screens

import androidx.lifecycle.ViewModel
import com.example.quickrevision.data.SubcategoryRepository
import androidx.lifecycle.viewModelScope
import com.example.quickrevision.data.Subcategory
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SubcategoryVm(private val repo: SubcategoryRepository, private val catId: Long): ViewModel() {

    val items = repo.observe(catId).stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(name: String) = viewModelScope.launch {
        repo.insert(Subcategory(categoryId = catId, name = name))
    }

    fun delete(item: Subcategory) = viewModelScope.launch { repo.delete(item) }
}