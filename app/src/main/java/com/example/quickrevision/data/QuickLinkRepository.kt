package com.example.quickrevision.data

class QuickLinkRepository(private val quickLinkDao: QuickLinkDao) {

    fun observe(subcategoryId: Long) = quickLinkDao.observeForSubcategory(subcategoryId)

    suspend fun insert(quickLink: QuickLink) = quickLinkDao.insert(quickLink)

    suspend fun update(quickLink: QuickLink) = quickLinkDao.update(quickLink)

    suspend fun delete(quickLink: QuickLink) = quickLinkDao.delete(quickLink)

}