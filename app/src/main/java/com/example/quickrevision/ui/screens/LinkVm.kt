package com.example.quickrevision.ui.screens

import androidx.lifecycle.ViewModel
import com.example.quickrevision.data.QuickLinkRepository
import com.example.quickrevision.data.QuickLink
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import androidx.lifecycle.viewModelScope

class LinkVm(private val repo: QuickLinkRepository, private val subId: Long): ViewModel() {
    val items = repo.observe(subId).stateIn(viewModelScope,
        SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(title: String, url: String) = viewModelScope.launch {
        repo.insert(QuickLink( subcategoryId =  subId, title=title, url=url) )}

    fun delete(item: QuickLink) = viewModelScope.launch { repo.delete(item) }
}