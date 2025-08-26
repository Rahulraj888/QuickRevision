package com.example.quickrevision.data

class SubcategoryRepository(private val subcategoryDao: SubcategoryDao) {

    fun observe(categoryId: Long) = subcategoryDao.observeForCategory(categoryId)

    suspend fun insert(subcategory: Subcategory) = subcategoryDao.insert(subcategory)

    suspend fun update(subcategory: Subcategory) = subcategoryDao.update(subcategory)

    suspend fun delete(subcategory: Subcategory) = subcategoryDao.delete(subcategory)

}
