package com.example.quickrevision

import android.app.Application
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.quickrevision.data.AppDatabase
import com.example.quickrevision.data.CategoryRepository
import com.example.quickrevision.data.QuickLinkRepository
import com.example.quickrevision.data.SubcategoryDao
import com.example.quickrevision.data.SubcategoryRepository

class QuickRevisionApp: Application() {
    lateinit var database: AppDatabase; private set
    lateinit var categories: CategoryRepository; private set
    lateinit var subs: SubcategoryRepository; private set
    lateinit var links: QuickLinkRepository; private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.get(this)
        categories = CategoryRepository(database.categoryDao())
        subs  = SubcategoryRepository(database.subcategoryDao())
        links = QuickLinkRepository(database.quickLinkDao())
    }
}

val LocalRepos = staticCompositionLocalOf<Triple<CategoryRepository, SubcategoryRepository, QuickLinkRepository>> {
    error("Repos not provided")
}