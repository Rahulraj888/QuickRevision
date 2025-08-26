package com.example.quickrevision.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SubcategoryDao {

    @Query("Select * from subcategories where categoryId = :categoryId ORDER by name")
    fun observeForCategory(categoryId: Long): Flow<List<Subcategory>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(sub: Subcategory): Long

    @Update
    suspend fun update(sub: Subcategory)

    @Delete
    suspend fun delete(sub: Subcategory)
}